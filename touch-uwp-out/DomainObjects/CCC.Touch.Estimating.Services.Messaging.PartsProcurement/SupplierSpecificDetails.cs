using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public class SupplierSpecificDetails
{
	private long averageDeliveryDaysField;

	private bool averageDeliveryDaysFieldSpecified;

	private decimal restockChargePercentField;

	private bool restockChargePercentFieldSpecified;

	private int paymentTermDaysField;

	private bool paymentTermDaysFieldSpecified;

	private decimal rebatePercentField;

	private bool rebatePercentFieldSpecified;

	private string[] notificationEmailField;

	private bool isNotifyByEmailField;

	private bool isNotifyByFaxField;

	private Phone notificationFaxField;

	public long averageDeliveryDays
	{
		get
		{
			return averageDeliveryDaysField;
		}
		set
		{
			averageDeliveryDaysField = value;
		}
	}

	[XmlIgnore]
	public bool averageDeliveryDaysSpecified
	{
		get
		{
			return averageDeliveryDaysFieldSpecified;
		}
		set
		{
			averageDeliveryDaysFieldSpecified = value;
		}
	}

	public decimal restockChargePercent
	{
		get
		{
			return restockChargePercentField;
		}
		set
		{
			restockChargePercentField = value;
		}
	}

	[XmlIgnore]
	public bool restockChargePercentSpecified
	{
		get
		{
			return restockChargePercentFieldSpecified;
		}
		set
		{
			restockChargePercentFieldSpecified = value;
		}
	}

	public int paymentTermDays
	{
		get
		{
			return paymentTermDaysField;
		}
		set
		{
			paymentTermDaysField = value;
		}
	}

	[XmlIgnore]
	public bool paymentTermDaysSpecified
	{
		get
		{
			return paymentTermDaysFieldSpecified;
		}
		set
		{
			paymentTermDaysFieldSpecified = value;
		}
	}

	public decimal rebatePercent
	{
		get
		{
			return rebatePercentField;
		}
		set
		{
			rebatePercentField = value;
		}
	}

	[XmlIgnore]
	public bool rebatePercentSpecified
	{
		get
		{
			return rebatePercentFieldSpecified;
		}
		set
		{
			rebatePercentFieldSpecified = value;
		}
	}

	[XmlElement("notificationEmail")]
	public string[] notificationEmail
	{
		get
		{
			return notificationEmailField;
		}
		set
		{
			notificationEmailField = value;
		}
	}

	public bool isNotifyByEmail
	{
		get
		{
			return isNotifyByEmailField;
		}
		set
		{
			isNotifyByEmailField = value;
		}
	}

	public bool isNotifyByFax
	{
		get
		{
			return isNotifyByFaxField;
		}
		set
		{
			isNotifyByFaxField = value;
		}
	}

	public Phone notificationFax
	{
		get
		{
			return notificationFaxField;
		}
		set
		{
			notificationFaxField = value;
		}
	}

	public SupplierSpecificDetails()
	{
		isNotifyByEmailField = false;
		isNotifyByFaxField = false;
	}
}
