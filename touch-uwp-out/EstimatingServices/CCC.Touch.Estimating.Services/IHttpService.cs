using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Messaging;
using CCC.Touch.DomainObjects.Messaging.Interface;

namespace CCC.Touch.Estimating.Services;

public interface IHttpService
{
	Task<bool> PingConnectionAsync();

	Task<byte[]> GetBinaryDataAsync(string url, Action<Exception> onError = null);

	Task PutAsync<TRequest>(FunctionDefinitionType function, TRequest request);

	Task<TResponse> PostAsync<TRequest, TResponse>(FunctionDefinitionType function, TRequest request) where TResponse : class;

	Task<TResponse> PostAsync<TResponse>(string url, object requestContent, string requestContentType = "application/json", string acceptContentType = "application/json", int requestTimeoutSeconds = 30, Dictionary<string, string> requestHeaders = null) where TResponse : class;

	Task<LoginResponse> PostLoginAsync(LoginRequest loginRequest, int? timeoutOverrideMs = null);

	Task PostErrorAsync(ErrorReport errorReport);

	Task<byte[]> GetImageAsync(Guid guid, bool highPriority);

	Task<byte[]> GetThumbnailAsync(Guid guid, bool highPriority);

	Task PostImageAsync(AttachmentUploadRequest request, bool highPriority);

	Task PostThumbnailAsync(AttachmentUploadRequest request, bool highPriority);

	Task PostFileAsync(AttachmentUploadRequest request, bool highPriority);

	Task<string> PostSoapRequestAsync<T>(T TSoapRequest, string soapEndpoint, string requestBodyXml, bool includeMustUnderstand = true, bool includeXmlHeader = false, int timeoutMilliseconds = 60000);

	string UrlEncode(string data);

	Task<byte[]> GetFileAsync(Guid guid, bool highPriority);

	Task<TResponse> GetAsync<TResponse>(string url, string acceptContentType = "application/json", int requestTimeoutSeconds = 30, Dictionary<string, string> requestHeaders = null) where TResponse : class;
}
