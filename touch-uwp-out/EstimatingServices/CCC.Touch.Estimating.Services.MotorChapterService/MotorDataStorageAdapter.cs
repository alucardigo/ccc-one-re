using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.ReferenceData.Bundle;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Services.MotorChapterService;

public sealed class MotorDataStorageAdapter : IMotorDataStorageProxy
{
	private static class Constants
	{
		internal const short MaxPanelOverlapIndex = 696;
	}

	private readonly IMotorChapterContext _motorChapterContext;

	private readonly MotorChapterData _motorChapterData;

	private readonly MotorChapterSearchOptions _searchOptions;

	private List<MotorGroup> _cachedGroups = new List<MotorGroup>();

	private List<MotorSubGroup> _cachedSubGroups = new List<MotorSubGroup>();

	private List<MotorPart> _cachedParts = new List<MotorPart>();

	private readonly PaintOverlapDeduction _paintOverlapDeduction;

	private readonly RefinishStagesData _refinishStagesData;

	private readonly List<StandardGroupSequence> _standardGroupSequence;

	private readonly IWorkfileVehicleOptionService _vehicleOptionsService;

	private readonly int? _repairMethodsCount;

	public bool HasRepairMethods => _repairMethodsCount > 0;

	public bool IsMotorChapterLoaded => true;

	public IEnumerable<MotorGroup> Groups => _cachedGroups;

	public IEnumerable<MotorSubGroup> SubGroups => _cachedSubGroups;

	public IEnumerable<MotorPart> Parts => _cachedParts;

	public IEnumerable<MotorCva> CvaList => _motorChapterData.CvaList;

	public MotorDataStorageAdapter(IContainer container, IMotorChapterContext motorChapterContext, MotorChapterData motorChapterData, MotorChapterSearchOptions searchOptions)
	{
		_repairMethodsCount = motorChapterData.RepairMethodCount;
		Guard.RequireIsNotNull(container, "container");
		IReferenceDataService referenceDataService = container.Resolve<IReferenceDataService>();
		_vehicleOptionsService = container.Resolve<IWorkfileVehicleOptionService>();
		Guard.RequireIsNotNull(motorChapterContext, "motorChapterContext");
		_motorChapterContext = motorChapterContext;
		Guard.RequireIsNotNull(motorChapterData, "motorChapterData");
		_motorChapterData = motorChapterData;
		Guard.RequireIsNotNull(searchOptions, "searchOptions");
		_searchOptions = searchOptions;
		Task<RefinishStagesData> refinishStagesDataAsync = referenceDataService.GetRefinishStagesDataAsync();
		refinishStagesDataAsync.Wait();
		_refinishStagesData = refinishStagesDataAsync.Result;
		Task<PaintOverlapDeduction> paintOverlapDeductionAsync = referenceDataService.GetPaintOverlapDeductionAsync();
		paintOverlapDeductionAsync.Wait();
		_paintOverlapDeduction = paintOverlapDeductionAsync.Result;
		Task<List<StandardGroupSequence>> standardGroupSequenceListAsync = referenceDataService.GetStandardGroupSequenceListAsync();
		standardGroupSequenceListAsync.Wait();
		_standardGroupSequence = standardGroupSequenceListAsync.Result;
		cacheDataAsync().Wait();
	}

	public List<MotorPart> GetPartsByGroup(short[] groupIds)
	{
		return _motorChapterData.Parts.Where((MotorPart p) => groupIds.Contains(p.GroupID)).ToList();
	}

	public List<MotorPart> GetParts(short groupID, short subGroupID, short componentId, short? attachmentId, string locationId, string positionId)
	{
		return _motorChapterData.Parts.Where((MotorPart p) =>
		{
			if (p.GroupID == groupID && p.SubGroupID == subGroupID && p.ComponentID == componentId)
			{
				int? num = p.AttachmentID;
				int? num2 = attachmentId;
				if (num.GetValueOrDefault() == num2.GetValueOrDefault() && num.HasValue == num2.HasValue && sanitizeDash(p.LocationID) == sanitizeDash(locationId))
				{
					return sanitizeDash(p.PositionID) == sanitizeDash(positionId);
				}
			}
			return false;
		}).ToList();
	}

	private string sanitizeDash(string value)
	{
		if (value == "-" || value == string.Empty)
		{
			value = null;
		}
		return value;
	}

	public List<MotorPart> GetPartsByAssembly(HashSet<int> assemblyIds)
	{
		IEnumerable<MotorPart> cachedParts = _cachedParts;
		cachedParts = ((!_motorChapterContext.PartMakeFlags.HasValue || !_motorChapterContext.PartModelFlags.HasValue || !_motorChapterContext.PartEngineFlags.HasValue) ? cachedParts.Where((MotorPart p) => p.VehicleModelBeginYear <= _motorChapterContext.VehicleYear && p.VehicleModelEndYear >= _motorChapterContext.VehicleYear) : cachedParts.Where((MotorPart p) =>
		{
			int? num = p.MakeFlags & _motorChapterContext.PartMakeFlags;
			int num2 = 0;
			if (num.GetValueOrDefault() > num2 && num.HasValue && (p.ModelFlags & _motorChapterContext.PartModelFlags) > 0)
			{
				num = p.EngineFlags & _motorChapterContext.PartEngineFlags;
				num2 = 0;
				if (num.GetValueOrDefault() > num2 && num.HasValue && p.VehicleModelBeginYear <= _motorChapterContext.VehicleYear)
				{
					return p.VehicleModelEndYear >= _motorChapterContext.VehicleYear;
				}
			}
			return false;
		}));
		return (from p in cachedParts
			where p.AssemblyNo.HasValue && assemblyIds.Contains(p.AssemblyNo.Value)
			orderby p.PartPrice
			select p).ToList();
	}

	public DateTime GetChapterDate()
	{
		return _motorChapterData.ProductionDate;
	}

	public byte GetChapterVersion()
	{
		return _motorChapterData.Version;
	}

	public List<MotorOperation> GetOperationsForOperationID(string operationType, short operationPrimaryID, short groupID, short subGroupID, string leftRight, short operationHours)
	{
		return _motorChapterData.Operations.Where((MotorOperation o) => o.OperationPrimaryID == operationPrimaryID && o.OperationType == operationType && o.GroupID == groupID && o.SubGroupID == subGroupID && o.LocationID == leftRight && o.OperationHours == operationHours).ToList();
	}

	public List<MotorOperation> GetOperations(string operationType, int operationPrimaryID, short? operationRelatedId = null)
	{
		IEnumerable<MotorOperation> source = _motorChapterData.Operations.Where((MotorOperation o) => o.OperationPrimaryID == operationPrimaryID && o.OperationType == operationType);
		if (operationRelatedId.HasValue)
		{
			source = source.Where((MotorOperation o) => o.OperationRelatedID == operationRelatedId.Value);
		}
		return source.ToList();
	}

	public List<MotorOperation> GetOperations(string operationType, short groupId, int operationPrimaryID, short? operationRelatedId = null)
	{
		IEnumerable<MotorOperation> source = _motorChapterData.Operations.Where((MotorOperation o) => o.OperationPrimaryID == operationPrimaryID && o.GroupID == groupId && o.OperationType == operationType);
		if (operationRelatedId.HasValue)
		{
			source = source.Where((MotorOperation o) => o.OperationRelatedID == operationRelatedId.Value);
		}
		return source.ToList();
	}

	public List<MotorOperation> GetOperations(short groupId, int operationPrimaryId, short? operationRelatedId = null)
	{
		IEnumerable<MotorOperation> source = _motorChapterData.Operations.Where((MotorOperation o) => o.OperationPrimaryID == operationPrimaryId && o.GroupID == groupId);
		if (operationRelatedId.HasValue)
		{
			source = source.Where((MotorOperation o) => o.OperationRelatedID == operationRelatedId.Value);
		}
		return source.ToList();
	}

	public List<MotorPPage> GetPpages(int operationPrimaryID, short? operationRelatedID, short groupID, short subGroupID, string operationType, string leftRight, string postionID)
	{
		if (string.IsNullOrEmpty(operationType))
		{
			subGroupID = 0;
		}
		return _motorChapterData.PPages.Where((MotorPPage x) =>
		{
			if (x.Type == operationType && x.OperationPrimaryID == operationPrimaryID)
			{
				int? num = x.OperationRelatedID;
				int? num2 = operationRelatedID;
				if (num.GetValueOrDefault() == num2.GetValueOrDefault() && num.HasValue == num2.HasValue && x.GroupID == groupID && x.SubGroupID == subGroupID && x.LocationID == leftRight)
				{
					return x.PositionID == postionID;
				}
			}
			return false;
		}).ToList();
	}

	public List<MotorPPage> GetPpagesForID(int ppageID)
	{
		return _motorChapterData.PPages.Where((MotorPPage p) => (p.Type == "R" || p.Type == null) && p.PPageID == ppageID && p.PPageType == "I").ToList();
	}

	public List<MotorCva> GetCVAs(string operationType, int primaryID, short? relatedID, short groupID, short subGroupID, string leftRight, string postionID)
	{
		return _motorChapterData.CvaList.Where((MotorCva c) =>
		{
			if (c.ComponentID == primaryID)
			{
				int? num = c.AttachmentID;
				int? num2 = relatedID;
				if (num.GetValueOrDefault() == num2.GetValueOrDefault() && num.HasValue == num2.HasValue && c.GroupID == groupID && c.SubGroupID == subGroupID && c.LocationID == leftRight)
				{
					return c.PositionID == postionID;
				}
			}
			return false;
		}).ToList();
	}

	public List<MotorOverlap> GetBodyOverlaps()
	{
		return _motorChapterData.OverlapList.OrderBy((MotorOverlap o) => o.BodyGroupID).ToList();
	}

	public bool ArePanelsAdjancent(short overlapIndex1, short overlapIndex2)
	{
		try
		{
			if (overlapIndex1 < overlapIndex2)
			{
				short num = overlapIndex1;
				overlapIndex1 = overlapIndex2;
				overlapIndex2 = num;
			}
			return _motorChapterData.PanelOverlapMatrix.Exists((MotorPanelOverlapMatrix m) => m.IndexX == overlapIndex1 && m.IndexYExists(overlapIndex2));
		}
		catch (Exception ex)
		{
			Tracer.Critical(ex, "Error ArePanelsAdjancent for overlap [{0}] [{1}]", overlapIndex1, overlapIndex2);
			return false;
		}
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
		if (_motorChapterContext.VehicleYear >= modelYearBegin)
		{
			return _motorChapterContext.VehicleYear <= modelYearEnd;
		}
		return false;
	}

	public bool IsValidModelCode(int compressedCode)
	{
		if (compressedCode == 0)
		{
			return true;
		}
		if (_motorChapterContext.IsChapterGeneric || !_motorChapterContext.PartModelFlags.HasValue)
		{
			return true;
		}
		return (_motorChapterContext.PartModelFlags & compressedCode) > 0;
	}

	public bool IsValidEngineCode(int compressedCode)
	{
		if (compressedCode == 0)
		{
			return true;
		}
		if (_motorChapterContext.IsChapterGeneric || !_motorChapterContext.PartEngineFlags.HasValue)
		{
			return true;
		}
		return (_motorChapterContext.PartEngineFlags & compressedCode) > 0;
	}

	public bool IsValidMakeCode(short compressedCode)
	{
		if (compressedCode == 0)
		{
			return true;
		}
		if (_motorChapterContext.IsChapterGeneric || !_motorChapterContext.PartMakeFlags.HasValue)
		{
			return true;
		}
		return (_motorChapterContext.PartMakeFlags & compressedCode) > 0;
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

	private Task cacheDataAsync()
	{
		return Task.WhenAll(new List<Task>
		{
			Task.Run(() =>
			{
				_cachedGroups.Clear();
				if (_motorChapterData != null)
				{
					_cachedGroups.AddRange(_motorChapterData.Groups);
					_cachedGroups = _cachedGroups.OrderBy((MotorGroup x) => x.Order).ToList();
				}
			}),
			Task.Run(() =>
			{
				_cachedSubGroups.Clear();
				if (_motorChapterData != null)
				{
					_cachedSubGroups.AddRange(_motorChapterData.SubGroups);
					_cachedSubGroups = _cachedSubGroups.OrderBy((MotorSubGroup x) => x.GroupOrder).ThenBy((MotorSubGroup y) => y.SubGroupOrder).ToList();
				}
			}),
			Task.Run(() =>
			{
				_cachedParts.Clear();
				if (_motorChapterData != null)
				{
					_cachedParts.AddRange(_motorChapterData.Parts);
					_cachedParts = _cachedParts.OrderBy((MotorPart x) => x.Order).ToList();
				}
			})
		}.ToArray());
	}
}
