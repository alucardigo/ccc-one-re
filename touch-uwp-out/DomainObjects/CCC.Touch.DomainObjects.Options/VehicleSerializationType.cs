using System;
using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
[XmlRoot("Vehicle", Namespace = "http://www.cccis.com/Pathways/Workfile", IsNullable = false)]
public class VehicleSerializationType
{
	private Vin vinField;

	private Description descriptionField;

	private Damage damageField;

	private RefurbMgr refurbsField;

	private ECAsType eCAsField;

	private Packages package1Field;

	private Packages package2Field;

	private VehTireManagerVehTire[] tireListField;

	private string zipCodeField;

	private int ratingField;

	private bool ratingFieldSpecified;

	private string interiorColorField;

	private string exteriorColorField;

	private string odometerField;

	private DateTime prodDateField;

	private bool prodDateFieldSpecified;

	private bool prodDateUpdatedField;

	private string licenseStateField;

	private string licenseNumberField;

	private VehOption[] stdOptionListField;

	private VehOption[] selOptionListField;

	private DateTime licenseExpDateField;

	private bool licenseExpDateFieldSpecified;

	private bool expDateUpdatedField;

	private string optionNoteTextField;

	private double repaintField;

	private bool repaintFieldSpecified;

	private ExtendedOption[] extendedOptionsField;

	private string vISReferenceIDField;

	private sbyte fuelIndicatorField;

	private bool fuelIndicatorFieldSpecified;

	private int mileageOutField;

	private bool mileageOutFieldSpecified;

	private string paintCodeField;

	private string trimCodeField;

	public Vin Vin
	{
		get
		{
			return vinField;
		}
		set
		{
			vinField = value;
		}
	}

	public Description Description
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

	public Damage Damage
	{
		get
		{
			return damageField;
		}
		set
		{
			damageField = value;
		}
	}

	public RefurbMgr Refurbs
	{
		get
		{
			return refurbsField;
		}
		set
		{
			refurbsField = value;
		}
	}

	public ECAsType ECAs
	{
		get
		{
			return eCAsField;
		}
		set
		{
			eCAsField = value;
		}
	}

	public Packages Package1
	{
		get
		{
			return package1Field;
		}
		set
		{
			package1Field = value;
		}
	}

	public Packages Package2
	{
		get
		{
			return package2Field;
		}
		set
		{
			package2Field = value;
		}
	}

	[XmlArrayItem("VehTire", IsNullable = false)]
	public VehTireManagerVehTire[] TireList
	{
		get
		{
			return tireListField;
		}
		set
		{
			tireListField = value;
		}
	}

	public string ZipCode
	{
		get
		{
			return zipCodeField;
		}
		set
		{
			zipCodeField = value;
		}
	}

	public int Rating
	{
		get
		{
			return ratingField;
		}
		set
		{
			ratingField = value;
		}
	}

	[XmlIgnore]
	public bool RatingSpecified
	{
		get
		{
			return ratingFieldSpecified;
		}
		set
		{
			ratingFieldSpecified = value;
		}
	}

	public string InteriorColor
	{
		get
		{
			return interiorColorField;
		}
		set
		{
			interiorColorField = value;
		}
	}

	public string ExteriorColor
	{
		get
		{
			return exteriorColorField;
		}
		set
		{
			exteriorColorField = value;
		}
	}

	public string Odometer
	{
		get
		{
			return odometerField;
		}
		set
		{
			odometerField = value;
		}
	}

	[XmlElement(DataType = "date")]
	public DateTime ProdDate
	{
		get
		{
			return prodDateField;
		}
		set
		{
			prodDateField = value;
		}
	}

	[XmlIgnore]
	public bool ProdDateSpecified
	{
		get
		{
			return prodDateFieldSpecified;
		}
		set
		{
			prodDateFieldSpecified = value;
		}
	}

	[DefaultValue(false)]
	public bool ProdDateUpdated
	{
		get
		{
			return prodDateUpdatedField;
		}
		set
		{
			prodDateUpdatedField = value;
		}
	}

	public string LicenseState
	{
		get
		{
			return licenseStateField;
		}
		set
		{
			licenseStateField = value;
		}
	}

	public string LicenseNumber
	{
		get
		{
			return licenseNumberField;
		}
		set
		{
			licenseNumberField = value;
		}
	}

	[XmlArrayItem("Option", IsNullable = false)]
	public VehOption[] StdOptionList
	{
		get
		{
			return stdOptionListField;
		}
		set
		{
			stdOptionListField = value;
		}
	}

	[XmlArrayItem("Option", IsNullable = false)]
	public VehOption[] SelOptionList
	{
		get
		{
			return selOptionListField;
		}
		set
		{
			selOptionListField = value;
		}
	}

	[XmlElement(DataType = "date")]
	public DateTime LicenseExpDate
	{
		get
		{
			return licenseExpDateField;
		}
		set
		{
			licenseExpDateField = value;
		}
	}

	[XmlIgnore]
	public bool LicenseExpDateSpecified
	{
		get
		{
			return licenseExpDateFieldSpecified;
		}
		set
		{
			licenseExpDateFieldSpecified = value;
		}
	}

	[DefaultValue(false)]
	public bool ExpDateUpdated
	{
		get
		{
			return expDateUpdatedField;
		}
		set
		{
			expDateUpdatedField = value;
		}
	}

	public string OptionNoteText
	{
		get
		{
			return optionNoteTextField;
		}
		set
		{
			optionNoteTextField = value;
		}
	}

	public double Repaint
	{
		get
		{
			return repaintField;
		}
		set
		{
			repaintField = value;
		}
	}

	[XmlIgnore]
	public bool RepaintSpecified
	{
		get
		{
			return repaintFieldSpecified;
		}
		set
		{
			repaintFieldSpecified = value;
		}
	}

	[XmlArrayItem(IsNullable = false)]
	public ExtendedOption[] ExtendedOptions
	{
		get
		{
			return extendedOptionsField;
		}
		set
		{
			extendedOptionsField = value;
		}
	}

	[XmlElement(DataType = "anyURI")]
	public string VISReferenceID
	{
		get
		{
			return vISReferenceIDField;
		}
		set
		{
			vISReferenceIDField = value;
		}
	}

	public sbyte FuelIndicator
	{
		get
		{
			return fuelIndicatorField;
		}
		set
		{
			fuelIndicatorField = value;
		}
	}

	[XmlIgnore]
	public bool FuelIndicatorSpecified
	{
		get
		{
			return fuelIndicatorFieldSpecified;
		}
		set
		{
			fuelIndicatorFieldSpecified = value;
		}
	}

	public int MileageOut
	{
		get
		{
			return mileageOutField;
		}
		set
		{
			mileageOutField = value;
		}
	}

	[XmlIgnore]
	public bool MileageOutSpecified
	{
		get
		{
			return mileageOutFieldSpecified;
		}
		set
		{
			mileageOutFieldSpecified = value;
		}
	}

	public string PaintCode
	{
		get
		{
			return paintCodeField;
		}
		set
		{
			paintCodeField = value;
		}
	}

	public string TrimCode
	{
		get
		{
			return trimCodeField;
		}
		set
		{
			trimCodeField = value;
		}
	}

	public VehicleSerializationType()
	{
		prodDateUpdatedField = false;
		expDateUpdatedField = false;
	}
}
