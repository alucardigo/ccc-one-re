using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorSubGroup
{
	private short _groupID;

	private short _groupOrder;

	private short _subGroupID;

	private short _subGroupOrder;

	private string _description;

	private string _description1;

	private string _description2;

	private int _vehicleModelFlags;

	private short _vehicleEngineFlags;

	private short _vehicleBeginYear;

	private short _vehicleEndYear;

	private string _artID;

	private long? _UID;

	private string _headNoteDescription;

	[IgnoreDataMember]
	public MotorSubGroupPrimaryKey PrimaryKey => new MotorSubGroupPrimaryKey
	{
		GroupID = GroupID,
		SubGroupID = SubGroupID,
		GroupOrder = GroupOrder,
		SubGroupOrder = SubGroupOrder
	};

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

	[DataMember(Name = "go")]
	public short GroupOrder
	{
		get
		{
			return _groupOrder;
		}
		set
		{
			_groupOrder = value;
		}
	}

	[DataMember(Name = "sgid")]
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

	[DataMember(Name = "sgo")]
	public short SubGroupOrder
	{
		get
		{
			return _subGroupOrder;
		}
		set
		{
			_subGroupOrder = value;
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

	[DataMember(Name = "d1")]
	public string Description1
	{
		get
		{
			return _description1;
		}
		set
		{
			Guard.AssertIsValidString("Description1", value, 1, 40);
			_description1 = value;
		}
	}

	[DataMember(Name = "d2")]
	public string Description2
	{
		get
		{
			return _description2;
		}
		set
		{
			Guard.AssertIsValidString("Description2", value, 1, 60, isNullValid: true);
			_description2 = value;
		}
	}

	[DataMember(Name = "mf")]
	public int VehicleModelFlags
	{
		get
		{
			return _vehicleModelFlags;
		}
		set
		{
			Guard.AssertRange("ModelFlags", value, 1, 134217727);
			_vehicleModelFlags = value;
		}
	}

	[DataMember(Name = "ef")]
	public short VehicleEngineFlags
	{
		get
		{
			return _vehicleEngineFlags;
		}
		set
		{
			Guard.AssertRange("EngineFlags", value, (short)1, (short)2047);
			_vehicleEngineFlags = value;
		}
	}

	[DataMember(Name = "by")]
	public short VehicleBeginYear
	{
		get
		{
			return _vehicleBeginYear;
		}
		set
		{
			Guard.AssertRange("VehicleBeginYear", value, (short)1950, (short)2050);
			_vehicleBeginYear = value;
		}
	}

	[DataMember(Name = "ey")]
	public short VehicleEndYear
	{
		get
		{
			return _vehicleEndYear;
		}
		set
		{
			Guard.AssertRange("VehicleBeginEnd", value, (short)1950, (short)2050);
			_vehicleEndYear = value;
		}
	}

	[DataMember(Name = "il")]
	public string ArtID
	{
		get
		{
			return _artID;
		}
		set
		{
			Guard.AssertIsValidString("value", value, 1, 8, isNullValid: true);
			_artID = value;
		}
	}

	[DataMember(Name = "uid")]
	public long? UID
	{
		get
		{
			return _UID;
		}
		set
		{
			_UID = value;
		}
	}

	[DataMember(Name = "hn")]
	public string HeadNoteDescription
	{
		get
		{
			return _headNoteDescription;
		}
		set
		{
			Guard.AssertIsValidString("value", value, 1, int.MaxValue, isNullValid: true);
			_headNoteDescription = value;
		}
	}
}
