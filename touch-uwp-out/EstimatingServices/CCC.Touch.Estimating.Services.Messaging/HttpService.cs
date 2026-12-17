using System;
using System.Collections.Generic;
using System.IO;
using System.Net;
using System.Runtime.InteropServices.WindowsRuntime;
using System.ServiceModel;
using System.Text;
using System.Threading;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Messaging;
using CCC.Touch.DomainObjects.Messaging.Interface;
using CCC.Touch.DomainObjects.Settings;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Compression;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Exceptions;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Serialization;
using CCC.Touch.Framework.Windows.Web;
using Newtonsoft.Json;
using Newtonsoft.Json.Bson;
using Windows.Web.Http;
using Windows.Web.Http.Headers;

namespace CCC.Touch.Estimating.Services.Messaging;

public sealed class HttpService : IHttpService
{
	private readonly IIdentityService _identityService;

	private readonly INetworkConnectivityService _networkConnectionService;

	private readonly IEndpointService _endpointService;

	public HttpService(IContainer container)
	{
		_endpointService = container.Resolve<IEndpointService>();
		_identityService = container.Resolve<IIdentityService>();
		_networkConnectionService = container.Resolve<INetworkConnectivityService>();
	}

	public string UrlEncode(string data)
	{
		return WebUtility.UrlEncode(data);
	}

	public Task<bool> PingConnectionAsync()
	{
		return Task.Run(async () =>
		{
			try
			{
				_networkConnectionService.EnsureNetworkConnected();
				ServiceSetting settings = _endpointService.GetSettings("Touch");
				Uri uri = new Uri(settings.Url + "/api/connection");
				HttpClient httpClient = new HttpClient();
				try
				{
					CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(settings.Timeout);
					HttpResponseMessage val = await httpClient.GetAsync(uri).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
					Guard.Require<ArgumentNullException>(val != null, "responseMessage");
					return val.IsSuccessStatusCode;
				}
				finally
				{
					((IDisposable)httpClient)?.Dispose();
				}
			}
			catch (TaskCanceledException)
			{
			}
			catch (Exception ex2)
			{
				Tracer.Error(ex2);
			}
			return false;
		});
	}

	public Task<byte[]> GetBinaryDataAsync(string url, Action<Exception> onError = null)
	{
		return Task.Run(async () =>
		{
			_ = 1;
			try
			{
				Guard.Require<ArgumentNullException>(url != null, "url");
				_networkConnectionService.EnsureNetworkConnected();
				using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(MessagePriority.Normal);
				token.WaitOne();
				HttpClient httpClient = new HttpClient();
				try
				{
					((ICollection<HttpMediaTypeWithQualityHeaderValue>)httpClient.DefaultRequestHeaders.Accept).Add(new HttpMediaTypeWithQualityHeaderValue("application/octet-stream"));
					try
					{
						CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(60000);
						HttpResponseMessage val = await httpClient.GetAsync(new Uri(url)).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
						if (!val.IsSuccessStatusCode)
						{
							throw ExceptionFactory.Create((int)val.StatusCode);
						}
						return await val.Content.ReadAsByteArrayAsync();
					}
					catch (TaskCanceledException)
					{
						throw ExceptionFactory.Create(504);
					}
				}
				finally
				{
					((IDisposable)httpClient)?.Dispose();
				}
			}
			catch (Exception ex2)
			{
				if (ex2.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
				{
					throw ExceptionFactory.Create(ex2, webStatusCode);
				}
				if (onError != null)
				{
					Tracer.Error(ex2);
					onError(ex2);
					return (byte[])null;
				}
				throw new CCCException("Error getting data", ex2);
			}
		});
	}

	public Task<LoginResponse> PostLoginAsync(LoginRequest loginRequest, int? timeoutOverrideMs = null)
	{
		return Task.Run(async () =>
		{
			Guard.Require<ArgumentNullException>(loginRequest != null, "loginRequest");
			_networkConnectionService.EnsureNetworkConnected();
			ServiceSetting settings = _endpointService.GetSettings("Touch");
			using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(MessagePriority.High);
			token.WaitOne();
			HttpClient httpClient = new HttpClient();
			try
			{
				Uri uri = new Uri(settings.Url + "/api/login");
				HttpBufferContent val = new HttpBufferContent((await Compressor.CompressAsync(CCC.Touch.Framework.Serialization.JsonSerializer.Serialize(loginRequest))).AsBuffer());
				((IDictionary<string, string>)val.Headers).Add("Content-Type", "application/octet-stream");
				((ICollection<HttpMediaTypeWithQualityHeaderValue>)httpClient.DefaultRequestHeaders.Accept).Add(new HttpMediaTypeWithQualityHeaderValue("application/octet-stream"));
				HttpResponseMessage responseMessage;
				try
				{
					CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(settings.Timeout);
					responseMessage = await httpClient.PostAsync(uri, (IHttpContent)(object)val).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
					if (!responseMessage.IsSuccessStatusCode)
					{
						throw ExceptionFactory.Create((int)responseMessage.StatusCode);
					}
				}
				catch (TaskCanceledException)
				{
					throw ExceptionFactory.Create(504);
				}
				byte[] array = await Compressor.DecompressAsync(await responseMessage.Content.ReadAsByteArrayAsync());
				string text = Encoding.UTF8.GetString(array, 0, array.Length);
				Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(text), "response");
				LoginResponse loginResponse = CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<LoginResponse>(text, new JsonConverter[0]);
				Guard.RequireIsNotNull(loginResponse, "loginResponse");
				return loginResponse;
			}
			finally
			{
				((IDisposable)httpClient)?.Dispose();
			}
		});
	}

	public Task PostErrorAsync(ErrorReport errorReport)
	{
		return Task.Run(async () =>
		{
			Guard.Require<ArgumentNullException>(errorReport != null, "errorReport");
			_networkConnectionService.EnsureNetworkConnected();
			ServiceSetting settings = _endpointService.GetSettings("Touch");
			using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(MessagePriority.Low);
			token.WaitOne();
			HttpClient httpClient = new HttpClient();
			try
			{
				Uri uri = new Uri(settings.Url + "/api/errorreport");
				HttpBufferContent val = new HttpBufferContent((await Compressor.CompressAsync(CCC.Touch.Framework.Serialization.JsonSerializer.Serialize(errorReport))).AsBuffer());
				((IDictionary<string, string>)val.Headers).Add("Content-Type", "application/octet-stream");
				((ICollection<HttpMediaTypeWithQualityHeaderValue>)httpClient.DefaultRequestHeaders.Accept).Add(new HttpMediaTypeWithQualityHeaderValue("application/octet-stream"));
				try
				{
					CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(settings.Timeout);
					HttpResponseMessage val2 = await httpClient.PostAsync(uri, (IHttpContent)(object)val).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
					if (!val2.IsSuccessStatusCode)
					{
						throw ExceptionFactory.Create((int)val2.StatusCode);
					}
				}
				catch (TaskCanceledException)
				{
					throw ExceptionFactory.Create(504);
				}
			}
			finally
			{
				((IDisposable)httpClient)?.Dispose();
			}
		});
	}

	public Task<TResponse> PostAsync<TRequest, TResponse>(FunctionDefinitionType function, TRequest request) where TResponse : class
	{
		return Task.Run(async () =>
		{
			try
			{
				Guard.RequireIsNotNull(request, "request");
				_networkConnectionService.EnsureNetworkConnected();
				ServiceSetting settings = _endpointService.GetSettings("Touch");
				MessagePriority messagePriority = CCC.Touch.Framework.Extensions.EnumExtensions.GetAttribute<MessagePriorityAttribute>(function)?.MessagePriority ?? MessagePriority.High;
				using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(messagePriority);
				token.WaitOne();
				HttpClient httpClient = new HttpClient();
				try
				{
					Uri uri = new Uri(settings.Url + "/api/function/" + function.GetShortName());
					HttpBufferContent val = new HttpBufferContent((await Compressor.CompressAsync(CCC.Touch.Framework.Serialization.JsonSerializer.Serialize(createRequest(request)))).AsBuffer());
					((IDictionary<string, string>)val.Headers).Add("Content-Type", "application/octet-stream");
					((ICollection<HttpMediaTypeWithQualityHeaderValue>)httpClient.DefaultRequestHeaders.Accept).Add(new HttpMediaTypeWithQualityHeaderValue("application/octet-stream"));
					HttpResponseMessage responseMessage;
					try
					{
						CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(settings.Timeout);
						responseMessage = await httpClient.PostAsync(uri, (IHttpContent)(object)val).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
						if (!responseMessage.IsSuccessStatusCode)
						{
							throw ExceptionFactory.Create((int)responseMessage.StatusCode);
						}
					}
					catch (TaskCanceledException)
					{
						throw ExceptionFactory.Create(504);
					}
					byte[] array = await Compressor.DecompressAsync(await responseMessage.Content.ReadAsByteArrayAsync());
					string text = Encoding.UTF8.GetString(array, 0, array.Length);
					Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(text), "response");
					ResponseWrapper<TResponse> responseWrapper = CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<ResponseWrapper<TResponse>>(text, new JsonConverter[0]);
					Guard.Require<ArgumentNullException>(responseWrapper != null, "responseWrapper");
					Guard.Require<ArgumentNullException>(responseWrapper.Payload != null, "responseWrapper.Payload");
					return responseWrapper.Payload;
				}
				finally
				{
					((IDisposable)httpClient)?.Dispose();
				}
			}
			catch (CCCCommunicationException)
			{
				throw;
			}
			catch (CCCAuthorizationException)
			{
				throw;
			}
			catch (Exception ex4)
			{
				if (ex4.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
				{
					throw ExceptionFactory.Create(ex4, webStatusCode);
				}
				throw new CCCException($"Error executing function [{function}]", ex4);
			}
		});
	}

	public Task<string> PostSoapRequestAsync<T>(T TSoapRequest, string soapEndpoint, string requestBodyXml, bool includeMustUnderstand = true, bool includeXmlHeader = false, int timeoutMilliseconds = 60000)
	{
		return Task.Run(async () =>
		{
			_ = 1;
			try
			{
				string username = _identityService.UserCredentials.Username;
				string password = _identityService.UserCredentials.Password;
				MessageContractAttribute customAttribute = TSoapRequest.GetType().GetCustomAttribute<MessageContractAttribute>();
				Guard.Require(customAttribute != null, "messageContractAtrribute");
				Guard.Require(TSoapRequest != null, "TSoapRequest");
				Guard.Require(soapEndpoint != null, "soapEndpoint");
				using MemoryStream memoryStream = new MemoryStream();
				using StreamWriter writer = new StreamWriter(memoryStream, Encoding.UTF8);
				if (includeXmlHeader)
				{
					writer.WriteLine("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
				}
				writer.WriteLine("<s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\">");
				writer.WriteLine("<s:Header>");
				writer.Write(getSoapSecurityBindingXml(username, password, includeMustUnderstand));
				writer.WriteLine("</s:Header>");
				writer.WriteLine("<s:Body xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\">");
				writer.Write(requestBodyXml);
				writer.WriteLine("</s:Body>");
				writer.WriteLine("</s:Envelope>");
				writer.Flush();
				memoryStream.Position = 0L;
				HttpStreamContent content = new HttpStreamContent(memoryStream.AsInputStream());
				try
				{
					((IDictionary<string, string>)content.Headers).Add("Content-Type", "text/xml; charset=utf-8");
					HttpClient httpClient = new HttpClient();
					try
					{
						((IDictionary<string, string>)httpClient.DefaultRequestHeaders).Add("SOAPAction", $"\"{customAttribute.WrapperName}\"");
						CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(TimeSpan.FromMilliseconds(timeoutMilliseconds));
						HttpResponseMessage response = await httpClient.PostAsync(new Uri(soapEndpoint), (IHttpContent)(object)content).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
						string text = await response.Content.ReadAsStringAsync();
						if (!response.IsSuccessStatusCode)
						{
							throw ExceptionFactory.Create(string.Format("Response: {0}, Content: {1}", new object[2] { response, text }), (int)response.StatusCode);
						}
						return text;
					}
					finally
					{
						((IDisposable)httpClient)?.Dispose();
					}
				}
				finally
				{
					((IDisposable)content)?.Dispose();
				}
			}
			catch (TaskCanceledException)
			{
				throw ExceptionFactory.Create(504);
			}
			catch (Exception ex2)
			{
				if (ex2.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
				{
					throw ExceptionFactory.Create(ex2, webStatusCode);
				}
				throw;
			}
		});
	}

	public string XmlEncode(string text)
	{
		StringBuilder stringBuilder = new StringBuilder();
		foreach (char c in text)
		{
			switch (c)
			{
			case '&':
				stringBuilder.Append("&amp;");
				break;
			case '<':
				stringBuilder.Append("&lt;");
				break;
			case '>':
				stringBuilder.Append("&gt;");
				break;
			case '"':
				stringBuilder.Append("&quot;");
				break;
			case '\'':
				stringBuilder.Append("&apos;");
				break;
			default:
				stringBuilder.Append(c);
				break;
			}
		}
		return stringBuilder.ToString();
	}

	private string getSoapSecurityBindingXml(string userName, string password, bool includeMustUnderstand = true)
	{
		Guard.Require(userName != null, "userName");
		Guard.Require(password != null, "password");
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.AppendFormat("<o:Security{0}xmlns:o=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\">", new object[1] { includeMustUnderstand ? " s:mustUnderstand=\"1\" " : " " });
		stringBuilder.AppendFormat("<o:UsernameToken wsu:Id=\"uuid-{0}-1\">", new object[1] { Guid.NewGuid().ToString() });
		stringBuilder.AppendFormat("<o:Username>{0}</o:Username>", new object[1] { XmlEncode(userName) });
		stringBuilder.AppendFormat("<o:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">{0}</o:Password>", new object[1] { XmlEncode(password) });
		stringBuilder.Append("</o:UsernameToken>");
		stringBuilder.Append("</o:Security>");
		return stringBuilder.ToString();
	}

	public Task PutAsync<TRequest>(FunctionDefinitionType function, TRequest request)
	{
		return Task.Run(async () =>
		{
			_ = 1;
			try
			{
				Guard.RequireIsNotNull(request, "request");
				_networkConnectionService.EnsureNetworkConnected();
				ServiceSetting settings = _endpointService.GetSettings("Touch");
				MessagePriority messagePriority = CCC.Touch.Framework.Extensions.EnumExtensions.GetAttribute<MessagePriorityAttribute>(function)?.MessagePriority ?? MessagePriority.High;
				using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(messagePriority);
				token.WaitOne();
				HttpClient httpClient = new HttpClient();
				try
				{
					Uri uri = new Uri(settings.Url + "/api/function/" + function.GetShortName());
					HttpBufferContent val = new HttpBufferContent((await Compressor.CompressAsync(CCC.Touch.Framework.Serialization.JsonSerializer.Serialize(createRequest(request)))).AsBuffer());
					((IDictionary<string, string>)val.Headers).Add("Content-Type", "application/octet-stream");
					((ICollection<HttpMediaTypeWithQualityHeaderValue>)httpClient.DefaultRequestHeaders.Accept).Add(new HttpMediaTypeWithQualityHeaderValue("application/octet-stream"));
					try
					{
						CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(settings.Timeout);
						HttpResponseMessage val2 = await httpClient.PutAsync(uri, (IHttpContent)(object)val).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
						if (!val2.IsSuccessStatusCode)
						{
							throw ExceptionFactory.Create((int)val2.StatusCode);
						}
					}
					catch (TaskCanceledException)
					{
						throw ExceptionFactory.Create(504);
					}
				}
				finally
				{
					((IDisposable)httpClient)?.Dispose();
				}
			}
			catch (CCCCommunicationException)
			{
				throw;
			}
			catch (CCCAuthorizationException)
			{
				throw;
			}
			catch (Exception ex4)
			{
				if (ex4.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
				{
					throw ExceptionFactory.Create(ex4, webStatusCode);
				}
				throw new CCCException($"Error executing function [{function}]", ex4);
			}
		});
	}

	public Task<byte[]> GetFileAsync(Guid guid, bool highPriority)
	{
		return getAttachmentAsync("/api/file?attachmentguid=" + guid, highPriority);
	}

	public Task<byte[]> GetImageAsync(Guid guid, bool highPriority)
	{
		return getAttachmentAsync("/api/image?attachmentguid=" + guid, highPriority);
	}

	public Task<byte[]> GetThumbnailAsync(Guid guid, bool highPriority)
	{
		return getAttachmentAsync("/api/thumbnail?attachmentguid=" + guid, highPriority);
	}

	public Task PostImageAsync(AttachmentUploadRequest request, bool highPriority)
	{
		return postAttachmentAsync(request, "/api/image", highPriority);
	}

	public Task PostThumbnailAsync(AttachmentUploadRequest request, bool highPriority)
	{
		return postAttachmentAsync(request, "/api/thumbnail", highPriority);
	}

	public Task PostFileAsync(AttachmentUploadRequest request, bool highPriority)
	{
		return postAttachmentAsync(request, "/api/file", highPriority);
	}

	public Task postAttachmentAsync(AttachmentUploadRequest request, string url, bool highPriority)
	{
		return Task.Run(async () =>
		{
			try
			{
				ServiceSetting settings = _endpointService.GetSettings("Touch");
				MessagePriority messagePriority = (highPriority ? MessagePriority.High : MessagePriority.Low);
				using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(messagePriority);
				token.WaitOne();
				HttpClient httpClient = new HttpClient();
				try
				{
					string text = CCC.Touch.Framework.Serialization.JsonSerializer.Serialize(createRequest(request));
					HttpMultipartFormDataContent val = new HttpMultipartFormDataContent();
					HttpStringContent val2 = new HttpStringContent(text);
					HttpBufferContent val3 = new HttpBufferContent(request.ImageBuffer.AsBuffer());
					val2.Headers.put_ContentType(new HttpMediaTypeHeaderValue("application/json"));
					((IDictionary<string, string>)val3.Headers).Add("Content-Type", "application/octet-stream");
					val.Add((IHttpContent)(object)val2);
					val.Add((IHttpContent)(object)val3);
					try
					{
						CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(settings.Timeout);
						HttpResponseMessage val4 = await httpClient.PostAsync(new Uri(settings.Url + url), (IHttpContent)(object)val).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
						if (!val4.IsSuccessStatusCode)
						{
							throw ExceptionFactory.Create((int)val4.StatusCode);
						}
					}
					catch (TaskCanceledException)
					{
						throw ExceptionFactory.Create(504);
					}
				}
				finally
				{
					((IDisposable)httpClient)?.Dispose();
				}
			}
			catch (Exception ex2)
			{
				if (ex2.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
				{
					throw ExceptionFactory.Create(ex2, webStatusCode);
				}
				throw;
			}
		});
	}

	public Task<TResponse> PostAsync<TResponse>(string url, object requestContent, string requestContentType = "application/json", string acceptContentType = "application/json", int requestTimeoutSeconds = 30, Dictionary<string, string> requestHeaders = null) where TResponse : class
	{
		return Task.Run(() => postInternalAsync<TResponse>(url, requestContent, requestContentType, acceptContentType, requestTimeoutSeconds, requestHeaders));
	}

	public Task<TResponse> GetAsync<TResponse>(string url, string acceptContentType = "application/json", int requestTimeoutSeconds = 30, Dictionary<string, string> requestHeaders = null) where TResponse : class
	{
		return Task.Run(() => getInternalAsync<TResponse>(url, acceptContentType, requestTimeoutSeconds, requestHeaders));
	}

	private async Task<TResponse> postInternalAsync<TResponse>(string url, object requestContent, string requestContentType = "application/json", string acceptContentType = "application/json", int requestTimeoutSeconds = 30, Dictionary<string, string> requestHeaders = null)
	{
		try
		{
			using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(MessagePriority.Normal);
			token.WaitOne();
			HttpClient httpClient = new HttpClient();
			try
			{
				if (requestHeaders != null && requestHeaders.Count > 0)
				{
					foreach (KeyValuePair<string, string> requestHeader in requestHeaders)
					{
						((IDictionary<string, string>)httpClient.DefaultRequestHeaders).Add(requestHeader.Key, requestHeader.Value);
					}
				}
				string text = requestContentType;
				IHttpContent httpContent;
				if (!(text == "application/x-www-form-urlencoded"))
				{
					if (text == "application/octet-stream")
					{
						throw new NotImplementedException();
					}
					string text2 = CCC.Touch.Framework.Serialization.JsonSerializer.Serialize(requestContent);
					httpContent = (IHttpContent)new HttpStringContent(text2);
				}
				else
				{
					IEnumerable<KeyValuePair<string, string>> enumerable = requestContent as IEnumerable<KeyValuePair<string, string>>;
					httpContent = (IHttpContent)new HttpFormUrlEncodedContent(enumerable);
				}
				((ICollection<KeyValuePair<string, string>>)httpContent.Headers).Clear();
				((IDictionary<string, string>)httpContent.Headers).Add("Content-Type", requestContentType);
				((ICollection<HttpMediaTypeWithQualityHeaderValue>)httpClient.DefaultRequestHeaders.Accept).Add(new HttpMediaTypeWithQualityHeaderValue(acceptContentType));
				CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(TimeSpan.FromMilliseconds(requestTimeoutSeconds * 1000));
				HttpResponseMessage val = await httpClient.PostAsync(new Uri(url), httpContent).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
				if (!val.IsSuccessStatusCode)
				{
					throw ExceptionFactory.Create((int)val.StatusCode);
				}
				byte[] buffer = await val.Content.ReadAsByteArrayAsync();
				text = acceptContentType;
				string response;
				if (text == "application/octet-stream")
				{
					byte[] array = await Compressor.DecompressAsync(buffer);
					response = Encoding.UTF8.GetString(array, 0, array.Length);
					Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(response), "response");
				}
				else
				{
					response = Encoding.UTF8.GetString(buffer, 0, buffer.Length);
					Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(response), "response");
				}
				Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(response), "response");
				TResponse val2 = CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<TResponse>(response, new JsonConverter[0]);
				Guard.RequireIsNotNull(val2, "result");
				return val2;
			}
			catch (TaskCanceledException)
			{
				throw ExceptionFactory.Create(504);
			}
			finally
			{
				((IDisposable)httpClient)?.Dispose();
			}
		}
		catch (Exception ex2)
		{
			if (ex2.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
			{
				throw ExceptionFactory.Create(ex2, webStatusCode);
			}
			throw new CCCException("Error getting data", ex2);
		}
	}

	private async Task<TResponse> getInternalAsync<TResponse>(string url, string acceptContentType = "application/json", int requestTimeoutSeconds = 30, Dictionary<string, string> requestHeaders = null) where TResponse : class
	{
		try
		{
			using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(MessagePriority.Normal);
			token.WaitOne();
			HttpClient httpClient = new HttpClient();
			try
			{
				if (requestHeaders != null && requestHeaders.Count > 0)
				{
					foreach (KeyValuePair<string, string> requestHeader in requestHeaders)
					{
						((IDictionary<string, string>)httpClient.DefaultRequestHeaders).Add(requestHeader.Key, requestHeader.Value);
					}
				}
				((ICollection<HttpMediaTypeWithQualityHeaderValue>)httpClient.DefaultRequestHeaders.Accept).Add(new HttpMediaTypeWithQualityHeaderValue(acceptContentType));
				CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(TimeSpan.FromMilliseconds(requestTimeoutSeconds * 1000));
				HttpResponseMessage val = await httpClient.GetAsync(new Uri(url)).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
				if (!val.IsSuccessStatusCode)
				{
					throw ExceptionFactory.Create((int)val.StatusCode);
				}
				byte[] buffer = await val.Content.ReadAsByteArrayAsync();
				string response;
				if (!(acceptContentType == "application/octet-stream"))
				{
					if (acceptContentType == "application/bson")
					{
						using MemoryStream stream = new MemoryStream(buffer);
						using BsonReader reader = new BsonReader(stream, readRootValueAsArray: true, DateTimeKind.Utc);
						return new Newtonsoft.Json.JsonSerializer().Deserialize<TResponse>(reader);
					}
					response = Encoding.UTF8.GetString(buffer, 0, buffer.Length);
					Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(response), "response");
				}
				else
				{
					byte[] array = await Compressor.DecompressAsync(buffer);
					response = Encoding.UTF8.GetString(array, 0, array.Length);
					Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(response), "response");
				}
				Guard.Require<ArgumentNullException>(!string.IsNullOrEmpty(response), "response");
				TResponse val2 = CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<TResponse>(response, new JsonConverter[0]);
				Guard.RequireIsNotNull(val2, "result");
				return val2;
			}
			catch (TaskCanceledException)
			{
				throw ExceptionFactory.Create(504);
			}
			finally
			{
				((IDisposable)httpClient)?.Dispose();
			}
		}
		catch (Exception ex2)
		{
			if (ex2.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
			{
				throw ExceptionFactory.Create(ex2, webStatusCode);
			}
			throw new CCCException("Error getting data", ex2);
		}
	}

	private Task<byte[]> getAttachmentAsync(string url, bool highPriority)
	{
		return Task.Run(async () =>
		{
			_ = 1;
			try
			{
				_networkConnectionService.EnsureNetworkConnected();
				try
				{
					ServiceSetting settings = _endpointService.GetSettings("Touch");
					MessagePriority messagePriority = (highPriority ? MessagePriority.High : MessagePriority.Low);
					using MessagePrioritizationToken token = MessagePrioritizationService.Allocate(messagePriority);
					token.WaitOne();
					HttpClient httpClient = new HttpClient();
					try
					{
						CancellationTokenSource cancellationTokenSource = new CancellationTokenSource(settings.Timeout);
						HttpResponseMessage val = await httpClient.GetAsync(new Uri(settings.Url + url)).AsTask<HttpResponseMessage, HttpProgress>(cancellationTokenSource.Token);
						return (!val.IsSuccessStatusCode) ? null : (await val.Content.ReadAsByteArrayAsync());
					}
					finally
					{
						((IDisposable)httpClient)?.Dispose();
					}
				}
				catch (TaskCanceledException)
				{
					throw ExceptionFactory.Create(504);
				}
			}
			catch (CCCCommunicationException)
			{
				throw;
			}
			catch (CCCAuthorizationException)
			{
				throw;
			}
			catch (Exception ex4)
			{
				if (ex4.IsCommunicationException(WebStatusCodeFactory.GetStatus, out var webStatusCode))
				{
					throw ExceptionFactory.Create(ex4, webStatusCode);
				}
				Tracer.Error(ex4);
				throw;
			}
		});
	}

	private RequestWrapper<TRequest> createRequest<TRequest>(TRequest request)
	{
		return new RequestWrapper<TRequest>
		{
			AuthorizationData = _identityService.Principal.AsRequestAuthorizationData(),
			Data = request
		};
	}
}
