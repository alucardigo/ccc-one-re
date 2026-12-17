namespace CCC.Touch.Framework.Compression;

internal static class CompressionStrategyFactory
{
	internal static ICompressor Create(CompressionType compressionType)
	{
		if (compressionType == CompressionType.GZip)
		{
			return new GZipCompressor();
		}
		throw new CCCEnumSwitchException(compressionType);
	}
}
