using System.CodeDom.Compiler;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class ECAsType
{
	private object numberOfTiresRefurbedField;

	private object eCARatingSystemIdxField;

	private object eCACategoryGroupIdxField;

	private ECAs[] eCAListField;

	private ECAs[] eCASavedListField;

	public object NumberOfTiresRefurbed
	{
		get
		{
			return numberOfTiresRefurbedField;
		}
		set
		{
			numberOfTiresRefurbedField = value;
		}
	}

	public object ECARatingSystemIdx
	{
		get
		{
			return eCARatingSystemIdxField;
		}
		set
		{
			eCARatingSystemIdxField = value;
		}
	}

	public object ECACategoryGroupIdx
	{
		get
		{
			return eCACategoryGroupIdxField;
		}
		set
		{
			eCACategoryGroupIdxField = value;
		}
	}

	[XmlArrayItem("ECAs", IsNullable = false)]
	public ECAs[] ECAList
	{
		get
		{
			return eCAListField;
		}
		set
		{
			eCAListField = value;
		}
	}

	[XmlArrayItem("ECAs", IsNullable = false)]
	public ECAs[] ECASavedList
	{
		get
		{
			return eCASavedListField;
		}
		set
		{
			eCASavedListField = value;
		}
	}
}
