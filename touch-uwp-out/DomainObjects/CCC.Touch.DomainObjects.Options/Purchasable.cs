using System;
using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[XmlInclude(typeof(AFOption))]
[XmlInclude(typeof(AInterior))]
[XmlInclude(typeof(APaint))]
[XmlInclude(typeof(ATires))]
[XmlInclude(typeof(AEngine))]
[XmlInclude(typeof(ATransmission))]
[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot(Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class Purchasable : Refurb
{
	private string purchasePriceDescField;

	private long purchasePriceField;

	private DateTime purchaseDateField;

	private bool purchaseDateFieldSpecified;

	private bool dateSetField;

	private bool dateSetFieldSpecified;

	public string PurchasePriceDesc
	{
		get
		{
			return purchasePriceDescField;
		}
		set
		{
			purchasePriceDescField = value;
		}
	}

	[DefaultValue(typeof(long), "0")]
	public long PurchasePrice
	{
		get
		{
			return purchasePriceField;
		}
		set
		{
			purchasePriceField = value;
		}
	}

	[XmlElement(DataType = "date")]
	public DateTime PurchaseDate
	{
		get
		{
			return purchaseDateField;
		}
		set
		{
			purchaseDateField = value;
		}
	}

	[XmlIgnore]
	public bool PurchaseDateSpecified
	{
		get
		{
			return purchaseDateFieldSpecified;
		}
		set
		{
			purchaseDateFieldSpecified = value;
		}
	}

	public bool DateSet
	{
		get
		{
			return dateSetField;
		}
		set
		{
			dateSetField = value;
		}
	}

	[XmlIgnore]
	public bool DateSetSpecified
	{
		get
		{
			return dateSetFieldSpecified;
		}
		set
		{
			dateSetFieldSpecified = value;
		}
	}

	public Purchasable()
	{
		purchasePriceField = 0L;
	}
}
