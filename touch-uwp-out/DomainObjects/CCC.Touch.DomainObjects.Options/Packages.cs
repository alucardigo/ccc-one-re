using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class Packages
{
	private string packageTextField;

	private short yearField;

	private string makeField;

	private string vehicleTypeField;

	public string PackageText
	{
		get
		{
			return packageTextField;
		}
		set
		{
			packageTextField = value;
		}
	}

	[DefaultValue(typeof(short), "0")]
	public short Year
	{
		get
		{
			return yearField;
		}
		set
		{
			yearField = value;
		}
	}

	public string Make
	{
		get
		{
			return makeField;
		}
		set
		{
			makeField = value;
		}
	}

	public string VehicleType
	{
		get
		{
			return vehicleTypeField;
		}
		set
		{
			vehicleTypeField = value;
		}
	}

	public Packages()
	{
		yearField = 0;
	}
}
