using System;
using System.Threading.Tasks;
using Windows.Storage.Streams;
using Windows.Web.Http;

namespace CCC.Touch.Estimating.Services.Messaging;

public static class IHttpContentExtensions
{
	public static async Task<byte[]> ReadAsByteArrayAsync(this IHttpContent content)
	{
		IBuffer val = await content.ReadAsBufferAsync();
		DataReader val2 = DataReader.FromBuffer(val);
		try
		{
			byte[] array = new byte[val.Length];
			val2.ReadBytes(array);
			return array;
		}
		finally
		{
			((IDisposable)val2)?.Dispose();
		}
	}
}
