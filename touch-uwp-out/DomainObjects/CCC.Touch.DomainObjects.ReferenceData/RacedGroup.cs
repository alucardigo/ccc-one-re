using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class RacedGroup
{
	private short _id;

	private short _groupId;

	private short _subGroupId;

	private short _componentId;

	private short? _attachmentId;

	private string _locationId;

	private short? _pnc;

	[DataMember(Name = "r")]
	public short RacedGroupId
	{
		get
		{
			return _id;
		}
		set
		{
			Guard.AssertRange("Id", value, 0, short.MaxValue);
			_id = value;
		}
	}

	[DataMember(Name = "g")]
	public short GroupId
	{
		get
		{
			return _groupId;
		}
		set
		{
			Guard.AssertRange("GroupId", value, 0, short.MaxValue);
			_groupId = value;
		}
	}

	[DataMember(Name = "s")]
	public short SubGroupId
	{
		get
		{
			return _subGroupId;
		}
		set
		{
			Guard.AssertRange("SubGroupId", value, 0, short.MaxValue);
			_subGroupId = value;
		}
	}

	[DataMember(Name = "c")]
	public short ComponentId
	{
		get
		{
			return _componentId;
		}
		set
		{
			Guard.AssertRange("ComponentId", value, 0, short.MaxValue);
			_componentId = value;
		}
	}

	[DataMember(Name = "a")]
	public short? AttachmentId
	{
		get
		{
			return _attachmentId;
		}
		set
		{
			Guard.AssertRange("AttachmentId", value, 0, short.MaxValue);
			_attachmentId = value;
		}
	}

	[DataMember(Name = "l")]
	public string LocationId
	{
		get
		{
			return _locationId;
		}
		set
		{
			Guard.AssertIsValidString("LocationId", value, 1, 1, isNullValid: true);
			_locationId = value;
		}
	}

	[DataMember(Name = "p")]
	public short? Pnc
	{
		get
		{
			return _pnc;
		}
		set
		{
			Guard.AssertRange("Pnc", value, 0, short.MaxValue);
			_pnc = value;
		}
	}
}
