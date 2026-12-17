using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class ARestorePrice : Refurb
{
	private long restorePriceField;

	[DefaultValue(typeof(long), "0")]
	public long RestorePrice
	{
		get
		{
			return restorePriceField;
		}
		set
		{
			restorePriceField = value;
		}
	}

	public ARestorePrice()
	{
		restorePriceField = 0L;
	}
}
