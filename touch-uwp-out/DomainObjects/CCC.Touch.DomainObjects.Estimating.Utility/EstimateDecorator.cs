using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating.Utility;

public sealed class EstimateDecorator
{
	private IEstimate Estimate { get; set; }

	public EstimateDecorator(IEstimate estimate)
	{
		Guard.RequireIsNotNull(estimate, "estimate");
		Estimate = estimate;
	}

	public IEstimateLine FindParentLineOrDefault(IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		EstimateLineSourceType estimateLineSourceType = EstimateLineSourceType.Nothing;
		if (estimateLine.MotorData != null)
		{
			estimateLineSourceType = estimateLine.MotorData.LineSource;
		}
		if (estimateLine.GenericLineSource == GenericLineSourceType.Manual)
		{
			return estimateLine;
		}
		if (estimateLine.GenericLineSource == GenericLineSourceType.Database && (estimateLineSourceType == EstimateLineSourceType.DatabasePart || estimateLineSourceType == EstimateLineSourceType.DatabaseOperation || estimateLineSourceType == EstimateLineSourceType.DatabaseAdd))
		{
			return estimateLine;
		}
		return Estimate.EstimateLines.ToList().FirstOrDefault((IEstimateLine x) => x.LineBlockID == estimateLine.LineBlockID && (x.GenericLineSource == GenericLineSourceType.ManualAdd || (x.GenericLineSource == GenericLineSourceType.Database && x.MotorData != null && x.MotorData.LineSource == EstimateLineSourceType.DatabasePart)));
	}

	public IEnumerable<IEstimateLine> FindAssociatedLines(IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		return from x in Estimate.EstimateLines.ToList()
			where x.LineBlockID == estimateLine.LineBlockID && x.EntryNumber != estimateLine.EntryNumber && (x.GenericLineSource == GenericLineSourceType.ManualAdd || (x.GenericLineSource == GenericLineSourceType.Database && x.MotorData != null && x.MotorData.LineSource == EstimateLineSourceType.DatabasePart))
			select x;
	}

	public IEnumerable<IEstimateLine> FindGroupedLines(IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		return from x in Estimate.EstimateLines.ToList()
			where x.LineBlockID == estimateLine.LineBlockID && (x.GenericLineSource == GenericLineSourceType.ManualAdd || (x.GenericLineSource == GenericLineSourceType.Database && x.MotorData != null && x.MotorData.LineSource == EstimateLineSourceType.DatabasePart))
			select x;
	}

	public IEnumerable<IEstimateLine> FindRelatedLines(IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		List<IEstimateLine> list = new List<IEstimateLine>();
		int num = estimateLine.LineNumber;
		int num2 = Estimate.Entries();
		if (estimateLine.GenericLineSource == GenericLineSourceType.Header && estimateLine.GroupNumber != 0)
		{
			List<IEstimateLine> estimateLines = Estimate.GetEstimateLines();
			while (num < num2)
			{
				if (estimateLines[num].GroupNumber == estimateLine.GroupNumber)
				{
					list.Add(estimateLines[num]);
					num++;
					continue;
				}
				if (estimateLines[num].GroupNumber != 0)
				{
					break;
				}
				num++;
			}
		}
		return list;
	}

	public int FindPosition(IEstimateLine estimateLine)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		if (!TryFindPosition(estimateLine, out var lineIndex))
		{
			throw new CCCException($"Invalid estimate line [{estimateLine.EntryNumber}]");
		}
		return lineIndex;
	}

	public bool TryFindPosition(IEstimateLine estimateLine, out int lineIndex)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		return Estimate.FindPosition(estimateLine, out lineIndex);
	}
}
