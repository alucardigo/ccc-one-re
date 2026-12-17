using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorOperation
{
	private short _groupID;

	private short _groupOrder;

	private short _subGroupID;

	private short _subGroupOrder;

	private string _operationType;

	private short _operationHours;

	private short _refinishHours;

	private string _locationID;

	private string _positionID;

	private short? _footNoteId;

	private string _laborType;

	private short? _rearBumperRI;

	private short? _paintOverlap;

	private short? _equivalentOperationId;

	private string _description;

	private string _description1;

	private string _description2;

	private string _description3;

	private string _description4;

	private short _beginYear;

	private short _endYear;

	private string _option1Id;

	private bool? _option1Required;

	private string _option2Id;

	private bool? _option2Required;

	private string _option3Id;

	private bool? _option3Required;

	private string _option4Id;

	private bool? _option4Required;

	private int _operationPrimaryID;

	private short? _operationRelatedID;

	private byte _makeFlags;

	private int _modelFlags;

	private short _engineFlags;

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

	[DataMember(Name = "so")]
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

	[DataMember(Name = "t")]
	public string OperationType
	{
		get
		{
			return _operationType;
		}
		set
		{
			Guard.AssertIsValidString("Type", value, 1, 1, isNullValid: true);
			_operationType = value;
		}
	}

	[DataMember(Name = "oid")]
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

	[DataMember(Name = "rid")]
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

	[DataMember(Name = "o")]
	public short OperationHours
	{
		get
		{
			return _operationHours;
		}
		set
		{
			_operationHours = value;
		}
	}

	[DataMember(Name = "r")]
	public short RefinishHours
	{
		get
		{
			return _refinishHours;
		}
		set
		{
			_refinishHours = value;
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

	[DataMember(Name = "nid")]
	public short? FootNoteID
	{
		get
		{
			return _footNoteId;
		}
		set
		{
			_footNoteId = value;
		}
	}

	[DataMember(Name = "lt")]
	public string LaborType
	{
		get
		{
			return _laborType;
		}
		set
		{
			Guard.AssertIsValidString("LaborType", value, 1, 1, isNullValid: true);
			_laborType = value;
		}
	}

	[DataMember(Name = "ri")]
	public short? RearBumperRI
	{
		get
		{
			return _rearBumperRI;
		}
		set
		{
			_rearBumperRI = value;
		}
	}

	[DataMember(Name = "pp")]
	public bool IsPPage { get; set; }

	[DataMember(Name = "po")]
	public short? PaintOverlap
	{
		get
		{
			return _paintOverlap;
		}
		set
		{
			_paintOverlap = value;
		}
	}

	[DataMember(Name = "eo")]
	public short? EquivalentOperationId
	{
		get
		{
			return _equivalentOperationId;
		}
		set
		{
			_equivalentOperationId = value;
		}
	}

	[DataMember(Name = "ac")]
	public short MaxAddCount { get; set; }

	[IgnoreDataMember]
	public string Description
	{
		get
		{
			if (string.IsNullOrEmpty(_description))
			{
				_description = MotorUtility.GetDescription(Description1, Description2, Description3, Description4);
			}
			return _description;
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
			Guard.AssertIsValidString("Description1", value, 1, 50);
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
			Guard.AssertIsValidString("Description2", value, 0, 50, isNullValid: true);
			_description2 = value;
		}
	}

	[DataMember(Name = "d3")]
	public string Description3
	{
		get
		{
			return _description3;
		}
		set
		{
			Guard.AssertIsValidString("Description3", value, 0, 50, isNullValid: true);
			_description3 = value;
		}
	}

	[DataMember(Name = "d4")]
	public string Description4
	{
		get
		{
			return _description4;
		}
		set
		{
			Guard.AssertIsValidString("Description4", value, 0, 50, isNullValid: true);
			_description4 = value;
		}
	}

	[DataMember(Name = "by")]
	public short BeginYear
	{
		get
		{
			return _beginYear;
		}
		set
		{
			_beginYear = value;
		}
	}

	[DataMember(Name = "ey")]
	public short EndYear
	{
		get
		{
			return _endYear;
		}
		set
		{
			_endYear = value;
		}
	}

	[DataMember(Name = "o1")]
	public string Option1ID
	{
		get
		{
			return _option1Id;
		}
		set
		{
			Guard.AssertIsValidString("Option1ID", value, 2, 2, isNullValid: true);
			_option1Id = value;
		}
	}

	[DataMember(Name = "o1r")]
	public bool? Option1Required
	{
		get
		{
			return _option1Required;
		}
		set
		{
			_option1Required = value;
		}
	}

	[DataMember(Name = "o2")]
	public string Option2ID
	{
		get
		{
			return _option2Id;
		}
		set
		{
			Guard.AssertIsValidString("Option2ID", value, 2, 2, isNullValid: true);
			_option2Id = value;
		}
	}

	[DataMember(Name = "o2r")]
	public bool? Option2Required
	{
		get
		{
			return _option2Required;
		}
		set
		{
			_option2Required = value;
		}
	}

	[DataMember(Name = "o3")]
	public string Option3ID
	{
		get
		{
			return _option3Id;
		}
		set
		{
			Guard.AssertIsValidString("Option3ID", value, 2, 2, isNullValid: true);
			_option3Id = value;
		}
	}

	[DataMember(Name = "o3r")]
	public bool? Option3Required
	{
		get
		{
			return _option3Required;
		}
		set
		{
			_option3Required = value;
		}
	}

	[DataMember(Name = "o4")]
	public string Option4ID
	{
		get
		{
			return _option4Id;
		}
		set
		{
			Guard.AssertIsValidString("Option4ID", value, 2, 2, isNullValid: true);
			_option4Id = value;
		}
	}

	[DataMember(Name = "o4r")]
	public bool? Option4Required
	{
		get
		{
			return _option4Required;
		}
		set
		{
			_option4Required = value;
		}
	}

	[DataMember(Name = "maf")]
	public byte MakeFlags
	{
		get
		{
			return _makeFlags;
		}
		set
		{
			Guard.AssertRange("MakeFlags", value, (byte)1, (byte)15);
			_makeFlags = value;
		}
	}

	[DataMember(Name = "mof")]
	public int ModelFlags
	{
		get
		{
			return _modelFlags;
		}
		set
		{
			Guard.AssertRange("ModelFlags", value, 1, 134217727);
			_modelFlags = value;
		}
	}

	[DataMember(Name = "ef")]
	public short EngineFlags
	{
		get
		{
			return _engineFlags;
		}
		set
		{
			Guard.AssertRange("EngineFlags", value, (short)1, (short)2047);
			_engineFlags = value;
		}
	}
}
