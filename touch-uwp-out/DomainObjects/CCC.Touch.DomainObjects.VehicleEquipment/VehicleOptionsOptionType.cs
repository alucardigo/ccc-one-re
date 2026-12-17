using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.VehicleEquipment;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType("OptionsType", Namespace = "com.cccis.oem.dataobject")]
public class VehicleOptionsOptionType
{
	private string optionCodeField;

	private int oemOptionCodeField;

	private bool oemOptionCodeFieldSpecified;

	private string optionGroupNameField;

	private bool selectedField;

	private bool standardField;

	private bool fromPackageField;

	private bool availableField;

	private bool installedField;

	public string OptionCode
	{
		get
		{
			return optionCodeField;
		}
		set
		{
			optionCodeField = value;
		}
	}

	public int OemOptionCode
	{
		get
		{
			return oemOptionCodeField;
		}
		set
		{
			oemOptionCodeField = value;
		}
	}

	[XmlIgnore]
	public bool OemOptionCodeSpecified
	{
		get
		{
			return oemOptionCodeFieldSpecified;
		}
		set
		{
			oemOptionCodeFieldSpecified = value;
		}
	}

	public string OptionGroupName
	{
		get
		{
			return optionGroupNameField;
		}
		set
		{
			optionGroupNameField = value;
		}
	}

	public bool Selected
	{
		get
		{
			return selectedField;
		}
		set
		{
			selectedField = value;
		}
	}

	public bool Standard
	{
		get
		{
			return standardField;
		}
		set
		{
			standardField = value;
		}
	}

	public bool FromPackage
	{
		get
		{
			return fromPackageField;
		}
		set
		{
			fromPackageField = value;
		}
	}

	public bool Available
	{
		get
		{
			return availableField;
		}
		set
		{
			availableField = value;
		}
	}

	public bool Installed
	{
		get
		{
			return installedField;
		}
		set
		{
			installedField = value;
		}
	}

	public void OptionType()
	{
		selectedField = false;
		standardField = false;
		fromPackageField = false;
		availableField = false;
		installedField = false;
	}
}
