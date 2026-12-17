using System.Collections.Generic;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

public sealed class PartCompareDataList
{
	public readonly PartCompareData Oem = new PartCompareData();

	public readonly PartCompareData Aftermarket = new PartCompareData();

	public readonly PartCompareData OptionalOem = new PartCompareData();

	public readonly PartCompareData Reconditioned = new PartCompareData();

	public readonly PartCompareData Recycled = new PartCompareData();

	public readonly PartCompareData Repair = new PartCompareData();

	public readonly PartCompareData Pdr = new PartCompareData();

	public IEnumerable<PartCompareData> ToEnumerable()
	{
		return new List<PartCompareData> { Oem, Aftermarket, OptionalOem, Reconditioned, Recycled, Repair, Pdr };
	}
}
