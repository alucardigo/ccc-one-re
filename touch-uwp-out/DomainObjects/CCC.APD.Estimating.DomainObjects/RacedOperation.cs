using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class RacedOperation : IRacedGroupAddOperation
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

	private int _operationPrimaryID;

	private short? _operationRelatedID;

	private short? _operationBeginYear;

	private short? _operationEndYear;

	private string _displayDescription;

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

	public short RacedSubGroupID => 0;

	public short RacedSubGroupOrder => 0;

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

	public short? OperationBeginYear
	{
		get
		{
			return _operationBeginYear;
		}
		set
		{
			_operationBeginYear = value;
		}
	}

	public short? OperationEndYear
	{
		get
		{
			return _operationEndYear;
		}
		set
		{
			_operationEndYear = value;
		}
	}

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 1, 200);
			_description = value;
		}
	}

	public string DisplayDescription
	{
		get
		{
			return _displayDescription;
		}
		set
		{
			_displayDescription = value;
		}
	}

	public override string ToString()
	{
		return $"{{ RacedOperation: {new
		{
			RacedGroupID, RacedGroupOrder, RacedSubGroupID, RacedSubGroupOrder, OperationType, OperationPrimaryID, OperationRelatedID, OperationHours, RefinishHours, LocationID,
			PositionID, RacedNoteID, LaborType, RearBumperRI, EquivalentOperationId, Description, DisplayDescription
		}}}}";
	}
}
