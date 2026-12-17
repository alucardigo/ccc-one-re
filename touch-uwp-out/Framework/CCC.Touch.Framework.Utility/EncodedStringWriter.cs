using System.IO;
using System.Text;

namespace CCC.Touch.Framework.Utility;

public class EncodedStringWriter : StringWriter
{
	private Encoding _overridenEncoding;

	public override Encoding Encoding => _overridenEncoding;

	public EncodedStringWriter(Encoding encoding)
	{
		_overridenEncoding = encoding;
	}
}
