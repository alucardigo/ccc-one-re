using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class VehOption
{
	private string codeField;

	private string descriptionField;

	private bool optionIsOnField;

	private bool userSelectedField;

	private bool stdOptionField;

	private bool nonOEMExistsField;

	private bool nonOEMExistsFieldSpecified;

	private string nonOEMBrandField;

	private string nonOEMModelField;

	private int sortKey1Field;

	private int sortKey2Field;

	private VehOptionOptionType optionTypeField;

	public string Code
	{
		get
		{
			return codeField;
		}
		set
		{
			codeField = value;
		}
	}

	public string Description
	{
		get
		{
			return descriptionField;
		}
		set
		{
			descriptionField = value;
		}
	}

	[DefaultValue(false)]
	public bool OptionIsOn
	{
		get
		{
			return optionIsOnField;
		}
		set
		{
			optionIsOnField = value;
		}
	}

	[DefaultValue(false)]
	public bool UserSelected
	{
		get
		{
			return userSelectedField;
		}
		set
		{
			userSelectedField = value;
		}
	}

	[DefaultValue(false)]
	public bool StdOption
	{
		get
		{
			return stdOptionField;
		}
		set
		{
			stdOptionField = value;
		}
	}

	public bool NonOEMExists
	{
		get
		{
			return nonOEMExistsField;
		}
		set
		{
			nonOEMExistsField = value;
		}
	}

	[XmlIgnore]
	public bool NonOEMExistsSpecified
	{
		get
		{
			return nonOEMExistsFieldSpecified;
		}
		set
		{
			nonOEMExistsFieldSpecified = value;
		}
	}

	public string NonOEMBrand
	{
		get
		{
			return nonOEMBrandField;
		}
		set
		{
			nonOEMBrandField = value;
		}
	}

	public string NonOEMModel
	{
		get
		{
			return nonOEMModelField;
		}
		set
		{
			nonOEMModelField = value;
		}
	}

	[DefaultValue(0)]
	public int SortKey1
	{
		get
		{
			return sortKey1Field;
		}
		set
		{
			sortKey1Field = value;
		}
	}

	[DefaultValue(0)]
	public int SortKey2
	{
		get
		{
			return sortKey2Field;
		}
		set
		{
			sortKey2Field = value;
		}
	}

	public VehOptionOptionType OptionType
	{
		get
		{
			return optionTypeField;
		}
		set
		{
			optionTypeField = value;
		}
	}

	public VehOption()
	{
		optionIsOnField = false;
		userSelectedField = false;
		stdOptionField = false;
		sortKey1Field = 0;
		sortKey2Field = 0;
	}
}
