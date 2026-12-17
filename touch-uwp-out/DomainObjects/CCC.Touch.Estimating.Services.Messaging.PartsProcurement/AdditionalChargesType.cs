using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class AdditionalChargesType
{
	private ChargeTypeCode chargeTypeField;

	private bool chargeTypeFieldSpecified;

	private decimal chargeAmountField;

	private bool chargeAmountFieldSpecified;

	public ChargeTypeCode chargeType
	{
		get
		{
			return chargeTypeField;
		}
		set
		{
			chargeTypeField = value;
		}
	}

	[XmlIgnore]
	public bool chargeTypeSpecified
	{
		get
		{
			return chargeTypeFieldSpecified;
		}
		set
		{
			chargeTypeFieldSpecified = value;
		}
	}

	public decimal chargeAmount
	{
		get
		{
			return chargeAmountField;
		}
		set
		{
			chargeAmountField = value;
		}
	}

	[XmlIgnore]
	public bool chargeAmountSpecified
	{
		get
		{
			return chargeAmountFieldSpecified;
		}
		set
		{
			chargeAmountFieldSpecified = value;
		}
	}
}
