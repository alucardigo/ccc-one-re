using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class AfterMarketPartAttributes
{
	private string blemishCodeField;

	private PartWarranty[] warrantyTypeField;

	private string manufacturerNameField;

	private string assemblyIndicatorField;

	private string fitmentField;

	private string[] brandsField;

	private string[] industryCertificationsField;

	private string[] partSupplierDesignationsField;

	private string[] insuranceProgramsField;

	private ReconditionedMethodology reconditionedMethodologyField;

	private decimal? coreChargeField;

	private bool coreChargeFieldSpecified;

	private string conditionField;

	private string gradeField;

	private string partGUIDField;

	public string blemishCode
	{
		get
		{
			return blemishCodeField;
		}
		set
		{
			blemishCodeField = value;
		}
	}

	[XmlElement("warrantyType")]
	public PartWarranty[] warrantyType
	{
		get
		{
			return warrantyTypeField;
		}
		set
		{
			warrantyTypeField = value;
		}
	}

	public string manufacturerName
	{
		get
		{
			return manufacturerNameField;
		}
		set
		{
			manufacturerNameField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string assemblyIndicator
	{
		get
		{
			return assemblyIndicatorField;
		}
		set
		{
			assemblyIndicatorField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public string fitment
	{
		get
		{
			return fitmentField;
		}
		set
		{
			fitmentField = value;
		}
	}

	[XmlArray(IsNullable = true)]
	[XmlArrayItem("value")]
	public string[] brands
	{
		get
		{
			return brandsField;
		}
		set
		{
			brandsField = value;
		}
	}

	[XmlArray(IsNullable = true)]
	[XmlArrayItem("value")]
	public string[] industryCertifications
	{
		get
		{
			return industryCertificationsField;
		}
		set
		{
			industryCertificationsField = value;
		}
	}

	[XmlArray(IsNullable = true)]
	[XmlArrayItem("value")]
	public string[] partSupplierDesignations
	{
		get
		{
			return partSupplierDesignationsField;
		}
		set
		{
			partSupplierDesignationsField = value;
		}
	}

	[XmlArray(IsNullable = true)]
	[XmlArrayItem("value")]
	public string[] insurancePrograms
	{
		get
		{
			return insuranceProgramsField;
		}
		set
		{
			insuranceProgramsField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public ReconditionedMethodology reconditionedMethodology
	{
		get
		{
			return reconditionedMethodologyField;
		}
		set
		{
			reconditionedMethodologyField = value;
		}
	}

	[XmlElement(IsNullable = true)]
	public decimal? coreCharge
	{
		get
		{
			return coreChargeField;
		}
		set
		{
			coreChargeField = value;
		}
	}

	[XmlIgnore]
	public bool coreChargeSpecified
	{
		get
		{
			return coreChargeFieldSpecified;
		}
		set
		{
			coreChargeFieldSpecified = value;
		}
	}

	public string condition
	{
		get
		{
			return conditionField;
		}
		set
		{
			conditionField = value;
		}
	}

	public string grade
	{
		get
		{
			return gradeField;
		}
		set
		{
			gradeField = value;
		}
	}

	public string partGUID
	{
		get
		{
			return partGUIDField;
		}
		set
		{
			partGUIDField = value;
		}
	}
}
