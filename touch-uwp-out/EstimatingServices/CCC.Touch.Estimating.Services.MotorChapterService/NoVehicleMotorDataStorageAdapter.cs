using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.ReferenceData.Bundle;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Services.MotorChapterService;

public sealed class NoVehicleMotorDataStorageAdapter : IMotorDataStorageProxy
{
	private readonly PaintOverlapDeduction _paintOverlapDeduction;

	private readonly RefinishStagesData _refinishStagesData;

	private readonly List<StandardGroupSequence> _standardGroupSequence;

	private readonly IWorkfileVehicleOptionService _vehicleOptionsService;

	public bool HasRepairMethods => false;

	public bool IsMotorChapterLoaded => false;

	public IEnumerable<MotorGroup> Groups => new List<MotorGroup>();

	public IEnumerable<MotorSubGroup> SubGroups => new List<MotorSubGroup>();

	public IEnumerable<MotorPart> Parts => new List<MotorPart>();

	public IEnumerable<MotorCva> CvaList => new List<MotorCva>();

	public NoVehicleMotorDataStorageAdapter(IContainer container)
	{
		Guard.RequireIsNotNull(container, "container");
		IReferenceDataService referenceDataService = container.Resolve<IReferenceDataService>();
		_vehicleOptionsService = container.Resolve<IWorkfileVehicleOptionService>();
		Task<RefinishStagesData> refinishStagesDataAsync = referenceDataService.GetRefinishStagesDataAsync();
		refinishStagesDataAsync.Wait();
		_refinishStagesData = refinishStagesDataAsync.Result;
		Task<PaintOverlapDeduction> paintOverlapDeductionAsync = referenceDataService.GetPaintOverlapDeductionAsync();
		paintOverlapDeductionAsync.Wait();
		_paintOverlapDeduction = paintOverlapDeductionAsync.Result;
		Task<List<StandardGroupSequence>> standardGroupSequenceListAsync = referenceDataService.GetStandardGroupSequenceListAsync();
		standardGroupSequenceListAsync.Wait();
		_standardGroupSequence = standardGroupSequenceListAsync.Result;
	}

	public List<MotorPart> GetPartsByGroup(short[] groupIds)
	{
		return Parts.Where((MotorPart p) => groupIds.Contains(p.GroupID)).ToList();
	}

	public List<MotorPart> GetParts(short groupID, short subGroupID, short componentId, short? attachmentId, string locationId, string positionId)
	{
		return Parts.Where((MotorPart p) =>
		{
			if (p.GroupID == groupID && p.SubGroupID == subGroupID && p.ComponentID == componentId)
			{
				int? num = p.AttachmentID;
				int? num2 = attachmentId;
				if (num.GetValueOrDefault() == num2.GetValueOrDefault() && num.HasValue == num2.HasValue && string.IsNullOrEmpty(p.LocationID) == string.IsNullOrEmpty(locationId))
				{
					return string.IsNullOrEmpty(p.PositionID) == string.IsNullOrEmpty(positionId);
				}
			}
			return false;
		}).ToList();
	}

	public List<MotorPart> GetPartsByAssembly(HashSet<int> assemblyIds)
	{
		return new List<MotorPart>();
	}

	public DateTime GetChapterDate()
	{
		return DateTime.MinValue;
	}

	public byte GetChapterVersion()
	{
		return 0;
	}

	public List<MotorOperation> GetOperationsForOperationID(string operationType, short operationPrimaryID, short groupID, short subGroupID, string leftRight, short operationHours)
	{
		return new List<MotorOperation>();
	}

	public List<MotorOperation> GetOperations(string operationType, int operationPrimaryID, short? operationRelatedId = null)
	{
		return new List<MotorOperation>();
	}

	public List<MotorOperation> GetOperations(string operationType, short groupId, int operationPrimaryID, short? operationRelatedId = null)
	{
		return new List<MotorOperation>();
	}

	public List<MotorOperation> GetOperations(short groupId, int operationPrimaryId, short? operationRelatedId = null)
	{
		return new List<MotorOperation>();
	}

	public List<MotorPPage> GetPpages(int operationPrimaryID, short? operationRelatedID, short groupID, short subGroupID, string operationType, string leftRight, string postionID)
	{
		return new List<MotorPPage>();
	}

	public List<MotorPPage> GetPpagesForID(int ppageID)
	{
		return new List<MotorPPage>();
	}

	public List<MotorCva> GetCVAs(string operationType, int primaryID, short? relatedID, short groupID, short subGroupID, string leftRight, string postionID)
	{
		return new List<MotorCva>();
	}

	public List<MotorOverlap> GetBodyOverlaps()
	{
		return new List<MotorOverlap>();
	}

	public bool ArePanelsAdjancent(short overlapIndex1, short overlapIndex2)
	{
		return false;
	}

	public string GetVehicleOptions()
	{
		return _vehicleOptionsService.SelectedVehicleOptions;
	}

	public bool IsOptionSelected(string optionCode)
	{
		return _vehicleOptionsService.SelectedVehicleOptions.Contains(optionCode);
	}

	public bool IsValidYear(short modelYearBegin, short modelYearEnd)
	{
		return true;
	}

	public bool IsValidModelCode(int compressedCode)
	{
		return true;
	}

	public bool IsValidEngineCode(int compressedCode)
	{
		return true;
	}

	public bool IsValidMakeCode(short compressedCode)
	{
		return true;
	}

	public short GetClearCoatCap()
	{
		return GetRefinishStagesInfo().ClearCoatCap;
	}

	public RefinishStagesData GetRefinishStagesInfo()
	{
		return _refinishStagesData;
	}

	public PaintOverlapDeduction GetPOLDeductionInfo()
	{
		return _paintOverlapDeduction;
	}

	public List<StandardGroupSequence> GetStandardGroupSequence()
	{
		return _standardGroupSequence.ToList();
	}
}
