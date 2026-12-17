using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorPPage
{
	private short _groupID;

	private short _subGroupID;

	private string _type;

	private int _operationPrimaryID;

	private short? _operationRelatedID;

	private string _locationID;

	private string _positionID;

	private int _ppageID;

	private string _ppageType;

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

	[DataMember(Name = "t")]
	public string Type
	{
		get
		{
			return _type;
		}
		set
		{
			Guard.AssertIsValidString("Type", value, 1, 1, isNullValid: true);
			_type = value;
		}
	}

	[DataMember(Name = "c")]
	public int OperationPrimaryID
	{
		get
		{
			return _operationPrimaryID;
		}
		set
		{
			_operationPrimaryID = value;
		}
	}

	[DataMember(Name = "a")]
	public short? OperationRelatedID
	{
		get
		{
			return _operationRelatedID;
		}
		set
		{
			_operationRelatedID = value;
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

	[DataMember(Name = "id")]
	public int PPageID
	{
		get
		{
			return _ppageID;
		}
		set
		{
			_ppageID = value;
		}
	}

	[DataMember(Name = "pt")]
	public string PPageType
	{
		get
		{
			return _ppageType;
		}
		set
		{
			Guard.AssertIsValidString("PPageType", value, 1, 1);
			_ppageType = value;
		}
	}
}
