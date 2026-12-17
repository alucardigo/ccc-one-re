using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "4.0.30319.17929")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/IdM/logon")]
public class LogonResponseType
{
	private UserInfoType userInfoField;

	private CompanyInfoType companyInfoField;

	private ExtensionData extensionDataField;

	private int daysUntilPasswordExpiryField;

	private bool daysUntilPasswordExpiryFieldSpecified;

	private XElement[] anyField;

	[XmlElement(Order = 0)]
	public UserInfoType UserInfo
	{
		get
		{
			return userInfoField;
		}
		set
		{
			userInfoField = value;
		}
	}

	[XmlElement(Order = 1)]
	public CompanyInfoType CompanyInfo
	{
		get
		{
			return companyInfoField;
		}
		set
		{
			companyInfoField = value;
		}
	}

	[XmlElement(Order = 2)]
	public ExtensionData ExtensionData
	{
		get
		{
			return extensionDataField;
		}
		set
		{
			extensionDataField = value;
		}
	}

	[XmlElement(Order = 3)]
	public int DaysUntilPasswordExpiry
	{
		get
		{
			return daysUntilPasswordExpiryField;
		}
		set
		{
			daysUntilPasswordExpiryField = value;
		}
	}

	[XmlIgnore]
	public bool DaysUntilPasswordExpirySpecified
	{
		get
		{
			return daysUntilPasswordExpiryFieldSpecified;
		}
		set
		{
			daysUntilPasswordExpiryFieldSpecified = value;
		}
	}

	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v2", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v5", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v8", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v7", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v3", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v4", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v9", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v6", Order = 4)]
	[XmlAnyElement(Namespace = "http://services.mycccportal.com/IdM/logon/v10", Order = 4)]
	public XElement[] Any
	{
		get
		{
			return anyField;
		}
		set
		{
			anyField = value;
		}
	}
}
