using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class RacedGroupStandardOperation
{
	private short _racedStandardOperationId;

	private string _description;

	[DataMember(Name = "i")]
	public short RacedStandardOperationId
	{
		get
		{
			return _racedStandardOperationId;
		}
		set
		{
			Guard.AssertRange("RacedStandardOperationId", value, 0, short.MaxValue);
			_racedStandardOperationId = value;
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
			Guard.AssertIsValidString("Description", value, 1, 255);
			_description = value;
		}
	}
}
