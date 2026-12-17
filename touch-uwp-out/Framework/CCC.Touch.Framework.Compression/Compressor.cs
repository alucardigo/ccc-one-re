using System.IO;
using System.Text;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Compression;

public static class Compressor
{
	public static Task<byte[]> CompressAsync(string uncompressedText, CompressionType compressionType = CompressionType.GZip)
	{
		byte[] bytes = Encoding.UTF8.GetBytes(uncompressedText);
		return CompressionStrategyFactory.Create(compressionType).CompressAsync(bytes);
	}

	public static Task<byte[]> CompressAsync(byte[] uncompressedByteData, CompressionType compressionType = CompressionType.GZip)
	{
		return CompressionStrategyFactory.Create(compressionType).CompressAsync(uncompressedByteData);
	}

	public static Task<byte[]> DecompressAsync(byte[] compressedBytes, CompressionType compressionType = CompressionType.GZip)
	{
		return CompressionStrategyFactory.Create(compressionType).DecompressAsync(compressedBytes);
	}

	public static Task<byte[]> DecompressAsync(MemoryStream compressedBytes, CompressionType compressionType = CompressionType.GZip)
	{
		return CompressionStrategyFactory.Create(compressionType).DecompressAsync(compressedBytes);
	}
}
