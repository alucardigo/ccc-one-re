using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class StandardGroup
{
	private short _id;

	private string _description;

	[DataMember(Name = "i")]
	public short Id
	{
		get
		{
			return _id;
		}
		set
		{
			Guard.AssertRange("Id", value, (short)1000, short.MaxValue);
			_id = value;
		}
	}

	[DataMember(Name = "d")]
	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 1, 150);
			_description = value;
		}
	}
}
