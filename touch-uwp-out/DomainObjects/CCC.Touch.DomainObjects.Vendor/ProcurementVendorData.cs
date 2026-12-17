using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Vendor;

[DataContract]
public sealed class ProcurementVendorData : VendorData
{
	public int? SupplierId => AftermarketSupplierId ?? ReconditionedSupplierId ?? OptionalOemSupplierId ?? RecycledSupplierId ?? DefaultAftermarketSupplierId ?? DefaultReconditionedSupplierId ?? DefaultOptionalOemSupplierId ?? DefaultRecycledSupplierId;

	public int? AroSupplierId => AftermarketSupplierId ?? ReconditionedSupplierId ?? OptionalOemSupplierId ?? DefaultAftermarketSupplierId ?? DefaultReconditionedSupplierId ?? DefaultOptionalOemSupplierId;

	public int? DefaultAroSupplierId => DefaultAftermarketSupplierId ?? DefaultReconditionedSupplierId ?? DefaultOptionalOemSupplierId;

	[DataMember(Name = "as")]
	public int? AftermarketSupplierId { get; set; }

	[DataMember(Name = "rs")]
	public int? ReconditionedSupplierId { get; set; }

	[DataMember(Name = "oo")]
	public int? OptionalOemSupplierId { get; set; }

	[DataMember(Name = "rc")]
	public int? RecycledSupplierId { get; set; }

	[DataMember(Name = "da")]
	public int? DefaultAftermarketSupplierId { get; set; }

	[DataMember(Name = "dr")]
	public int? DefaultReconditionedSupplierId { get; set; }

	[DataMember(Name = "do")]
	public int? DefaultOptionalOemSupplierId { get; set; }

	[DataMember(Name = "dc")]
	public int? DefaultRecycledSupplierId { get; set; }

	public int? SupplierIdByType(EstimatePartType partType)
	{
		return partType switch
		{
			EstimatePartType.Aftermarket => AftermarketSupplierId ?? DefaultAftermarketSupplierId, 
			EstimatePartType.Reconditioned => ReconditionedSupplierId ?? DefaultReconditionedSupplierId, 
			EstimatePartType.OptionalOem => OptionalOemSupplierId ?? DefaultOptionalOemSupplierId, 
			EstimatePartType.Recycled => RecycledSupplierId ?? DefaultRecycledSupplierId, 
			_ => throw new CCCEnumSwitchException(partType), 
		};
	}

	public int? DefaultIdByType(EstimatePartType partType)
	{
		return partType switch
		{
			EstimatePartType.Aftermarket => DefaultAftermarketSupplierId, 
			EstimatePartType.Reconditioned => DefaultReconditionedSupplierId, 
			EstimatePartType.OptionalOem => DefaultOptionalOemSupplierId, 
			EstimatePartType.Recycled => DefaultRecycledSupplierId, 
			_ => throw new CCCEnumSwitchException(partType), 
		};
	}
}
