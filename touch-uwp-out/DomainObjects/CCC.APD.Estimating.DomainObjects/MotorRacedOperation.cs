using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorRacedOperation
{
	private short _racedGroupID;

	private short _racedGroupOrder;

	private string _operationType;

	private short _operationHours;

	private short _refinishHours;

	private string _locationID;

	private string _positionID;

	private short? _racedNoteID;

	private string _laborType;

	private short? _rearBumperRI;

	private short? _equivalentOperationId;

	private string _description;

	private string _description1;

	private string _description2;

	private string _description3;

	private string _description4;

	private short _beginYear;

	private short _endYear;

	private int _operationPrimaryID;

	private short? _operationRelatedID;

	[DataMember(Name = "gid")]
	public short RacedGroupID
	{
		get
		{
			return _racedGroupID;
		}
		set
		{
			_racedGroupID = value;
		}
	}

	[DataMember(Name = "go")]
	public short RacedGroupOrder
	{
		get
		{
			return _racedGroupOrder;
		}
		set
		{
			_racedGroupOrder = value;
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
	public short? RacedNoteID
	{
		get
		{
			return _racedNoteID;
		}
		set
		{
			_racedNoteID = value;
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
			Guard.AssertIsValidString("Description", value, 1, 50);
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
			Guard.AssertIsValidString("Description", value, 0, 50, isNullValid: true);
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
			Guard.AssertIsValidString("Description", value, 0, 50, isNullValid: true);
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
			Guard.AssertIsValidString("Description", value, 0, 50, isNullValid: true);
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
}
