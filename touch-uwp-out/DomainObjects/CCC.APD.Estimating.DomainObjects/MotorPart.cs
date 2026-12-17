using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorPart : IStdDBPart
{
	private short _groupID;

	private short _groupOrder;

	private short _subGroupID;

	private short _subGroupOrder;

	private short _partOrder;

	private short _linkNumber;

	private short? _cccNumber;

	private string _vehilceMakeID;

	private string _option1Id;

	private bool? _option1Required;

	private string _option2Id;

	private bool? _option2Required;

	private string _option3Id;

	private bool? _option3Required;

	private string _option4Id;

	private bool? _option4Required;

	private short _vehicleModelBeginYear;

	private short _vehicleModelEndYear;

	private short _componentID;

	private short? _attachmentID;

	private string _description;

	private string _description1;

	private string _description2;

	private string _description3;

	private string _description4;

	private short? _illustrationCalloutID;

	private short _quantityRequired;

	private string _materialID;

	private string _componentClass;

	private string _locationID;

	private string _positionID;

	private string _partNumber;

	private string _pnInterchange;

	private string _status;

	private int _partPrice;

	private short? _footNoteId;

	private short? _rrTime;

	private bool _riSameAsRR;

	private short? _riTime;

	private int? _riInitial;

	private int? _riAdditional;

	private int? _overhaulInitial;

	private int? _overhaulAdditional;

	private int? _adCode;

	private short? _drillTime;

	private int? _sectionCode;

	private bool _paintRequired;

	private short? _paintTime;

	private short? _edgeTime;

	private short? _lockPilarTime;

	private short? _undersideComplete;

	private short? _undersidePerimeter;

	private short? _exteriorSurfaceTime;

	private bool _stoneGuardRequired;

	private short? _paintOverlap;

	private string _classification;

	private string _duplicatePart;

	private short? _bodyOverlap;

	private short? _pnc;

	private short? _rearBumperRI;

	private short? _backGlassStd;

	private short? _backGlassHeated;

	private int? _assemblyNo;

	private short? _mechanicalOverlap;

	private int? _paintOverhaul;

	private bool _isCva;

	private bool _isPPage;

	private bool? _isLeftRight;

	private short? _overhaulInitialRID;

	private short? _overhaulAdditionalRID;

	private short? _paintOverhaulRID;

	private int? _refinishID;

	private bool _isClearCoatDisabled;

	private short? _operEqID;

	private short? _mutExUI;

	private short? _operOperAdd;

	private byte _makeFlags;

	private int _modelFlags;

	private short _engineFlags;

	private short? _refinishSelectFlags;

	private short? _insideTime;

	private long? _repairMethodsUid;

	private short? _pdrPanelType;

	private string _ciecaCode;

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

	[DataMember(Name = "o")]
	public short Order
	{
		get
		{
			return _partOrder;
		}
		set
		{
			_partOrder = value;
		}
	}

	[DataMember(Name = "l")]
	public short LinkNumber
	{
		get
		{
			return _linkNumber;
		}
		set
		{
			_linkNumber = value;
		}
	}

	[DataMember(Name = "cn")]
	public short? CccNumber
	{
		get
		{
			return _cccNumber;
		}
		set
		{
			_cccNumber = value;
		}
	}

	[DataMember(Name = "vmi")]
	public string VehicleMakeCode
	{
		get
		{
			return _vehilceMakeID;
		}
		set
		{
			Guard.AssertIsValidString("VehicleMakeID", value, 1, 4);
			_vehilceMakeID = value;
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

	[DataMember(Name = "by")]
	public short VehicleModelBeginYear
	{
		get
		{
			return _vehicleModelBeginYear;
		}
		set
		{
			_vehicleModelBeginYear = value;
		}
	}

	[DataMember(Name = "ey")]
	public short VehicleModelEndYear
	{
		get
		{
			return _vehicleModelEndYear;
		}
		set
		{
			_vehicleModelEndYear = value;
		}
	}

	[DataMember(Name = "c1")]
	public short ComponentID
	{
		get
		{
			return _componentID;
		}
		set
		{
			_componentID = value;
		}
	}

	[DataMember(Name = "ai")]
	public short? AttachmentID
	{
		get
		{
			return _attachmentID;
		}
		set
		{
			_attachmentID = value;
		}
	}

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

	[DataMember(Name = "ii")]
	public short? IllustrationCalloutID
	{
		get
		{
			return _illustrationCalloutID;
		}
		set
		{
			_illustrationCalloutID = value;
		}
	}

	[DataMember(Name = "q")]
	public short QuantityRequired
	{
		get
		{
			return _quantityRequired;
		}
		set
		{
			_quantityRequired = value;
		}
	}

	[DataMember(Name = "mi")]
	public string MaterialID
	{
		get
		{
			return _materialID;
		}
		set
		{
			Guard.AssertIsValidString("MaterialID", value, 1, 3, isNullValid: true);
			_materialID = value;
		}
	}

	[DataMember(Name = "cc")]
	public string ComponentClass
	{
		get
		{
			return _componentClass;
		}
		set
		{
			Guard.AssertIsValidString("ComponentClass", value, 1, 1, isNullValid: true);
			_componentClass = value;
		}
	}

	[DataMember(Name = "li")]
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

	[DataMember(Name = "pi")]
	public string PositionID
	{
		get
		{
			return _positionID;
		}
		set
		{
			Guard.AssertIsValidString("PositionID", value, 1, 1, isNullValid: true);
			_positionID = value;
		}
	}

	[DataMember(Name = "pn")]
	public string PartNumber
	{
		get
		{
			return _partNumber;
		}
		set
		{
			Guard.AssertIsValidString("PartNumber", value, 0, 25);
			_partNumber = value;
		}
	}

	[DataMember(Name = "pni")]
	public string PNInterchange
	{
		get
		{
			return _pnInterchange;
		}
		set
		{
			Guard.AssertIsValidString("PNInterchange", value, 1, 1, isNullValid: true);
			_pnInterchange = value;
		}
	}

	[DataMember(Name = "s")]
	public string Status
	{
		get
		{
			return _status;
		}
		set
		{
			Guard.AssertIsValidString("Status", value, 1, 1, isNullValid: true);
			_status = value;
		}
	}

	[DataMember(Name = "pp")]
	public int PartPrice
	{
		get
		{
			return _partPrice;
		}
		set
		{
			_partPrice = value;
		}
	}

	[DataMember(Name = "ni")]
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

	[DataMember(Name = "rrt")]
	public short? RRTime
	{
		get
		{
			return _rrTime;
		}
		set
		{
			_rrTime = value;
		}
	}

	[DataMember(Name = "ris")]
	public bool RISameAsRR
	{
		get
		{
			return _riSameAsRR;
		}
		set
		{
			_riSameAsRR = value;
		}
	}

	[DataMember(Name = "rit")]
	public short? RITime
	{
		get
		{
			return _riTime;
		}
		set
		{
			_riTime = value;
		}
	}

	[DataMember(Name = "rii")]
	public int? RIInitial
	{
		get
		{
			return _riInitial;
		}
		set
		{
			_riInitial = value;
		}
	}

	[DataMember(Name = "ria")]
	public int? RIAdditional
	{
		get
		{
			return _riAdditional;
		}
		set
		{
			_riAdditional = value;
		}
	}

	[DataMember(Name = "oi")]
	public int? OverhaulInitial
	{
		get
		{
			return _overhaulInitial;
		}
		set
		{
			_overhaulInitial = value;
		}
	}

	[DataMember(Name = "oa")]
	public int? OverhaulAdditional
	{
		get
		{
			return _overhaulAdditional;
		}
		set
		{
			_overhaulAdditional = value;
		}
	}

	[DataMember(Name = "ac")]
	public int? Adcode
	{
		get
		{
			return _adCode;
		}
		set
		{
			_adCode = value;
		}
	}

	[DataMember(Name = "dt")]
	public short? DrillTime
	{
		get
		{
			return _drillTime;
		}
		set
		{
			_drillTime = value;
		}
	}

	[DataMember(Name = "sc")]
	public int? SectionCode
	{
		get
		{
			return _sectionCode;
		}
		set
		{
			_sectionCode = value;
		}
	}

	[DataMember(Name = "pr")]
	public bool PaintRequired
	{
		get
		{
			return _paintRequired;
		}
		set
		{
			_paintRequired = value;
		}
	}

	[DataMember(Name = "pt")]
	public short? PaintTime
	{
		get
		{
			return _paintTime;
		}
		set
		{
			_paintTime = value;
		}
	}

	[DataMember(Name = "et")]
	public short? EdgeTime
	{
		get
		{
			return _edgeTime;
		}
		set
		{
			_edgeTime = value;
		}
	}

	[DataMember(Name = "lpt")]
	public short? LockPilarTime
	{
		get
		{
			return _lockPilarTime;
		}
		set
		{
			_lockPilarTime = value;
		}
	}

	[DataMember(Name = "uc")]
	public short? UndersideComplete
	{
		get
		{
			return _undersideComplete;
		}
		set
		{
			_undersideComplete = value;
		}
	}

	[DataMember(Name = "up")]
	public short? UndersidePerimeter
	{
		get
		{
			return _undersidePerimeter;
		}
		set
		{
			_undersidePerimeter = value;
		}
	}

	[DataMember(Name = "ext")]
	public short? ExteriorSurfaceTime
	{
		get
		{
			return _exteriorSurfaceTime;
		}
		set
		{
			_exteriorSurfaceTime = value;
		}
	}

	[DataMember(Name = "sr")]
	public bool StoneGuardRequired
	{
		get
		{
			return _stoneGuardRequired;
		}
		set
		{
			_stoneGuardRequired = value;
		}
	}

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

	[DataMember(Name = "c")]
	public string Classification
	{
		get
		{
			return _classification;
		}
		set
		{
			Guard.AssertIsValidString("Classification", value, 1, 1, isNullValid: true);
			_classification = value;
		}
	}

	[DataMember(Name = "dp")]
	public string DuplicatePart
	{
		get
		{
			return _duplicatePart;
		}
		set
		{
			Guard.AssertIsValidString("DuplicatePart", value, 1, 1, isNullValid: true);
			_duplicatePart = value;
		}
	}

	[DataMember(Name = "bo")]
	public short? BodyOverlap
	{
		get
		{
			return _bodyOverlap;
		}
		set
		{
			_bodyOverlap = value;
		}
	}

	[DataMember(Name = "pnc")]
	public short? PNC
	{
		get
		{
			return _pnc;
		}
		set
		{
			_pnc = value;
		}
	}

	[DataMember(Name = "rb")]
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

	[DataMember(Name = "bg")]
	public short? BackGlassStd
	{
		get
		{
			return _backGlassStd;
		}
		set
		{
			_backGlassStd = value;
		}
	}

	[DataMember(Name = "bgh")]
	public short? BackGlassHeated
	{
		get
		{
			return _backGlassHeated;
		}
		set
		{
			_backGlassHeated = value;
		}
	}

	[DataMember(Name = "an")]
	public int? AssemblyNo
	{
		get
		{
			return _assemblyNo;
		}
		set
		{
			_assemblyNo = value;
		}
	}

	[DataMember(Name = "mo")]
	public short? MechanicalOverlap
	{
		get
		{
			return _mechanicalOverlap;
		}
		set
		{
			_mechanicalOverlap = value;
		}
	}

	[DataMember(Name = "poh")]
	public int? PaintOverhaul
	{
		get
		{
			return _paintOverhaul;
		}
		set
		{
			_paintOverhaul = value;
		}
	}

	[DataMember(Name = "cva")]
	public bool IsCva
	{
		get
		{
			return _isCva;
		}
		set
		{
			_isCva = value;
		}
	}

	[DataMember(Name = "ppf")]
	public bool IsPPage
	{
		get
		{
			return _isPPage;
		}
		set
		{
			_isPPage = value;
		}
	}

	[DataMember(Name = "lr")]
	public bool? IsLeftRightPart
	{
		get
		{
			return _isLeftRight;
		}
		set
		{
			_isLeftRight = value;
		}
	}

	[DataMember(Name = "oir")]
	public short? OverhaulInitialRID
	{
		get
		{
			return _overhaulInitialRID;
		}
		set
		{
			_overhaulInitialRID = value;
		}
	}

	[DataMember(Name = "oar")]
	public short? OverhaulAdditionalRID
	{
		get
		{
			return _overhaulAdditionalRID;
		}
		set
		{
			_overhaulAdditionalRID = value;
		}
	}

	[DataMember(Name = "por")]
	public short? PaintOverhaulRID
	{
		get
		{
			return _paintOverhaulRID;
		}
		set
		{
			_paintOverhaulRID = value;
		}
	}

	[DataMember(Name = "ri")]
	public int? RefinishID
	{
		get
		{
			return _refinishID;
		}
		set
		{
			_refinishID = value;
		}
	}

	[DataMember(Name = "ccd")]
	public bool IsClearCoatDisabled
	{
		get
		{
			return _isClearCoatDisabled;
		}
		set
		{
			_isClearCoatDisabled = value;
		}
	}

	[DataMember(Name = "oei")]
	public short? OperEqID
	{
		get
		{
			return _operEqID;
		}
		set
		{
			_operEqID = value;
		}
	}

	[DataMember(Name = "mui")]
	public short? MutExUI
	{
		get
		{
			return _mutExUI;
		}
		set
		{
			_mutExUI = value;
		}
	}

	[DataMember(Name = "ooa")]
	public short? OperOperAdd
	{
		get
		{
			return _operOperAdd;
		}
		set
		{
			_operOperAdd = value;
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

	[DataMember(Name = "r")]
	public short? RefinishSelectFlags
	{
		get
		{
			return _refinishSelectFlags;
		}
		set
		{
			_refinishSelectFlags = value;
		}
	}

	[DataMember(Name = "it")]
	public short? InsideTime
	{
		get
		{
			return _insideTime;
		}
		set
		{
			_insideTime = value;
		}
	}

	[DataMember(Name = "uid")]
	public long? RepairMethodsUid
	{
		get
		{
			return _repairMethodsUid;
		}
		set
		{
			_repairMethodsUid = value;
		}
	}

	[DataMember(Name = "ppt")]
	public short? PdrPanelType
	{
		get
		{
			return _pdrPanelType;
		}
		set
		{
			_pdrPanelType = value;
		}
	}

	[DataMember(Name = "cd")]
	public string CiecaCode
	{
		get
		{
			return _ciecaCode;
		}
		set
		{
			Guard.AssertIsValidString("CiecaCode", value, 1, 20, isNullValid: true);
			_ciecaCode = value;
		}
	}
}
