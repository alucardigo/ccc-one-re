using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("svcutil", "3.0.4506.648")]
[DebuggerStepThrough]
[XmlType("EstimateDescriptor", Namespace = "http://services.mycccportal.com/SOA/normalizedmessage/v1")]
public class EstimateDescriptorType
{
	private string appraiserSSNField;

	private bool fromEMSField;

	private bool fromEMSFieldSpecified;

	private string transformationHeaderField;

	[XmlElement(Order = 0)]
	public string AppraiserSSN
	{
		get
		{
			return appraiserSSNField;
		}
		set
		{
			appraiserSSNField = value;
		}
	}

	[XmlElement(Order = 1)]
	public bool FromEMS
	{
		get
		{
			return fromEMSField;
		}
		set
		{
			fromEMSField = value;
		}
	}

	[XmlIgnore]
	public bool FromEMSSpecified
	{
		get
		{
			return fromEMSFieldSpecified;
		}
		set
		{
			fromEMSFieldSpecified = value;
		}
	}

	[XmlElement(Order = 2)]
	public string TransformationHeader
	{
		get
		{
			return transformationHeaderField;
		}
		set
		{
			transformationHeaderField = value;
		}
	}
}
