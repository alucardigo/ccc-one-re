using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class RacedGroupAsaOperation
{
	private short _asaOperationId;

	private string _description;

	[DataMember(Name = "i")]
	public short AsaOperationId
	{
		get
		{
			return _asaOperationId;
		}
		set
		{
			Guard.AssertRange("AsaOperationId", value, 0, short.MaxValue);
			_asaOperationId = value;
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
