using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class VehOptionOptionType
{
	private bool nONEField;

	private bool sTANDARDField;

	private bool aVAILABLEField;

	private bool pREDOMINANTField;

	private bool uSERCHANGEField;

	private bool pACKAGE1Field;

	private bool pACKAGE2Field;

	[XmlAttribute]
	[DefaultValue(false)]
	public bool NONE
	{
		get
		{
			return nONEField;
		}
		set
		{
			nONEField = value;
		}
	}

	[XmlAttribute]
	[DefaultValue(false)]
	public bool STANDARD
	{
		get
		{
			return sTANDARDField;
		}
		set
		{
			sTANDARDField = value;
		}
	}

	[XmlAttribute]
	[DefaultValue(false)]
	public bool AVAILABLE
	{
		get
		{
			return aVAILABLEField;
		}
		set
		{
			aVAILABLEField = value;
		}
	}

	[XmlAttribute]
	[DefaultValue(false)]
	public bool PREDOMINANT
	{
		get
		{
			return pREDOMINANTField;
		}
		set
		{
			pREDOMINANTField = value;
		}
	}

	[XmlAttribute]
	[DefaultValue(false)]
	public bool USERCHANGE
	{
		get
		{
			return uSERCHANGEField;
		}
		set
		{
			uSERCHANGEField = value;
		}
	}

	[XmlAttribute]
	[DefaultValue(false)]
	public bool PACKAGE1
	{
		get
		{
			return pACKAGE1Field;
		}
		set
		{
			pACKAGE1Field = value;
		}
	}

	[XmlAttribute]
	[DefaultValue(false)]
	public bool PACKAGE2
	{
		get
		{
			return pACKAGE2Field;
		}
		set
		{
			pACKAGE2Field = value;
		}
	}

	public VehOptionOptionType()
	{
		nONEField = false;
		sTANDARDField = false;
		aVAILABLEField = false;
		pREDOMINANTField = false;
		uSERCHANGEField = false;
		pACKAGE1Field = false;
		pACKAGE2Field = false;
	}
}
