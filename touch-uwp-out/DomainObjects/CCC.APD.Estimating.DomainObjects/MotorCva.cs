using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorCva
{
	public static string AssemblyType = "A";

	public static string ComponentType = "C";

	private short _groupID;

	private short _subGroupID;

	private short _componentId;

	private short? _attachmentId;

	private string _locationID;

	private string _positionID;

	private int _cvaID;

	private string _cvaType;

	private int _cvaPrice;

	[DataMember(Name = "gid")]
	public short GroupID
	{
		get
		{
			return _groupID;
		}
		set
		{
			_groupID = value;
		}
	}

	[DataMember(Name = "sid")]
	public short SubGroupID
	{
		get
		{
			return _subGroupID;
		}
		set
		{
			_subGroupID = value;
		}
	}

	[DataMember(Name = "c")]
	public short ComponentID
	{
		get
		{
			return _componentId;
		}
		set
		{
			_componentId = value;
		}
	}

	[DataMember(Name = "a")]
	public short? AttachmentID
	{
		get
		{
			return _attachmentId;
		}
		set
		{
			_attachmentId = value;
		}
	}

	[DataMember(Name = "lid")]
	public string LocationID
	{
		get
		{
			return _locationID;
		}
		set
		{
			Guard.AssertIsValidString("LocationID", value, 1, 1, isNullValid: true);
			_locationID = value;
		}
	}

	[DataMember(Name = "pid")]
	public string PositionID
	{
		get
		{
			return _positionID;
		}
		set
		{
			Guard.AssertIsValidString("Type", value, 1, 1, isNullValid: true);
			_positionID = value;
		}
	}

	[DataMember(Name = "cid")]
	public int CvaID
	{
		get
		{
			return _cvaID;
		}
		set
		{
			_cvaID = value;
		}
	}

	[DataMember(Name = "ct")]
	public string CvaType
	{
		get
		{
			return _cvaType;
		}
		set
		{
			Guard.AssertIsValidString("CvaType", value, 1, 1, isNullValid: true);
			_cvaType = value;
		}
	}

	[DataMember(Name = "cp")]
	public int CvaPrice
	{
		get
		{
			return _cvaPrice;
		}
		set
		{
			_cvaPrice = value;
		}
	}
}
