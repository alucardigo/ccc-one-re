using System;
using System.Collections.Generic;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Compression;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Patterns.IoC;
using CCC.Touch.Framework.Serialization;
using Newtonsoft.Json;

namespace CCC.Touch.Estimating.Services;

public class DataBundleService : IDataBundleService
{
	public const int IdentifierCacheHours = 12;

	public const string DataBundleEndpointName = "DataBundle";

	public const string MotorFileName = "_MOTOR.bin";

	public const string AftermarketFileNameFormat = "_{0}.ARO.bin";

	private IContainer _container;

	private static DataBundleIdentifierResponseWrapper _motorDataBundleIdentifiers;

	private static readonly Dictionary<string, DataBundleIdentifierResponseWrapper> _aftermarketDataBundleIdentifiers = new Dictionary<string, DataBundleIdentifierResponseWrapper>();

	public DataBundleService(IContainer container)
	{
		_container = container;
	}

	public async Task<DataBundleIdentifierResponseWrapper> GetMotorDataBundleIdentifiersAsync()
	{
		string url = _container.Resolve<IEndpointService>().GetSettings("DataBundle").Url;
		if (_motorDataBundleIdentifiers != null && DateTime.Now.Subtract(_motorDataBundleIdentifiers.RequestedDateTime).TotalHours <= 12.0)
		{
			return _motorDataBundleIdentifiers;
		}
		byte[] compressedData = null;
		string url2 = string.Empty;
		try
		{
			IHttpService httpService = _container.Resolve<IHttpService>();
			url2 = url + "/" + httpService.UrlEncode("_MOTOR.bin");
			compressedData = await httpService.GetBinaryDataAsync(url2).ConfigureAwait(continueOnCapturedContext: false);
			byte[] array = await Compressor.DecompressAsync(compressedData);
			List<MotorDataBundleIdentifier> list = CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<List<MotorDataBundleIdentifier>>(Encoding.UTF8.GetString(array, 0, array.Length), new JsonConverter[0]);
			Guard.RequireIsNotNull(list, "motorDataBundleIdentifiers");
			_motorDataBundleIdentifiers = new DataBundleIdentifierResponseWrapper
			{
				DataBundleIdentifiers = ((IEnumerable<MotorDataBundleIdentifier>)list).Select((Func<MotorDataBundleIdentifier, IDataBundleIdentifier>)((MotorDataBundleIdentifier x) => x)).ToList(),
				RequestedDateTime = DateTime.Now
			};
		}
		catch (InvalidDataException innerException)
		{
			if (compressedData == null || compressedData.Length == 0)
			{
				throw new CCCException(string.Format("Invalid Data Exception from gzip...{0}compressedData = null{0}url ={1}{0}", new object[2]
				{
					Environment.NewLine,
					url2
				}), innerException);
			}
			string text = Convert.ToBase64String(compressedData, 0, Math.Min(compressedData.Length, 1000));
			throw new CCCException(string.Format("Invalid Data Exception from gzip...{0}compressedData = {1}{0}url ={2}", new object[3]
			{
				Environment.NewLine,
				text,
				url2
			}), innerException);
		}
		catch (Exception ex)
		{
			if (_motorDataBundleIdentifiers == null)
			{
				throw;
			}
			Tracer.Warn(ex);
		}
		return _motorDataBundleIdentifiers;
	}

	public async Task<DataBundleIdentifierResponseWrapper> GetAftermarketDataBundleIdentifiersAsync(string stateCode)
	{
		string url = _container.Resolve<IEndpointService>().GetSettings("DataBundle").Url;
		if (_aftermarketDataBundleIdentifiers.TryGetValue(stateCode, out var dataBundleIdentifierWrapper) && DateTime.Now.Subtract(dataBundleIdentifierWrapper.RequestedDateTime).TotalHours <= 12.0)
		{
			return dataBundleIdentifierWrapper;
		}
		byte[] compressedData = null;
		string url2 = string.Empty;
		try
		{
			IHttpService httpService = _container.Resolve<IHttpService>();
			url2 = url + "/" + httpService.UrlEncode(stateCode + ".ARO.bin");
			compressedData = await httpService.GetBinaryDataAsync(url2).ConfigureAwait(continueOnCapturedContext: false);
			byte[] array = await Compressor.DecompressAsync(compressedData);
			List<AftermarketDataBundleIdentifier> list = CCC.Touch.Framework.Serialization.JsonSerializer.Deserialize<List<AftermarketDataBundleIdentifier>>(Encoding.UTF8.GetString(array, 0, array.Length), new JsonConverter[0]);
			Guard.RequireIsNotNull(list, "dataBundleIdentifiers");
			dataBundleIdentifierWrapper = new DataBundleIdentifierResponseWrapper
			{
				DataBundleIdentifiers = ((IEnumerable<AftermarketDataBundleIdentifier>)list).Select((Func<AftermarketDataBundleIdentifier, IDataBundleIdentifier>)((AftermarketDataBundleIdentifier x) => x)).ToList(),
				RequestedDateTime = DateTime.Now
			};
			_aftermarketDataBundleIdentifiers[stateCode] = dataBundleIdentifierWrapper;
		}
		catch (InvalidDataException innerException)
		{
			if (compressedData == null || compressedData.Length == 0)
			{
				throw new CCCException(string.Format("Invalid Data Exception from gzip...{0}compressedData = null{0}url ={1}{0}", new object[2]
				{
					Environment.NewLine,
					url2
				}), innerException);
			}
			string text = Convert.ToBase64String(compressedData, 0, Math.Min(compressedData.Length, 1000));
			throw new CCCException(string.Format("Invalid Data Exception from gzip...{0}compressedData = {1}{0}url ={2}", new object[3]
			{
				Environment.NewLine,
				text,
				url2
			}), innerException);
		}
		catch (Exception ex)
		{
			if (dataBundleIdentifierWrapper == null)
			{
				throw;
			}
			Tracer.Warn(ex);
		}
		return dataBundleIdentifierWrapper;
	}
}
