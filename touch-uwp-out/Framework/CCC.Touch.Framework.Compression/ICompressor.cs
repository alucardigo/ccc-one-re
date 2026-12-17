using System.IO;
using System.Threading.Tasks;

namespace CCC.Touch.Framework.Compression;

internal interface ICompressor
{
	Task<byte[]> CompressAsync(byte[] uncompressedData);

	Task<byte[]> DecompressAsync(byte[] compressedData);

	Task<byte[]> DecompressAsync(MemoryStream compressedMemoryStream);
}
