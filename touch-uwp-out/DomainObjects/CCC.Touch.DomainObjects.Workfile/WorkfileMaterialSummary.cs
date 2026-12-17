using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract(Name = "ms")]
public sealed class WorkfileMaterialSummary
{
	[DataMember(Name = "mt")]
	public MaterialType MaterialType { get; set; }

	[DataMember(Name = "ma")]
	public AccountData MaterialAccount { get; set; }

	[DataMember(Name = "it")]
	public bool IsTaxable { get; set; }

	[DataMember(Name = "tr")]
	public decimal? TaxRate { get; set; }

	[DataMember(Name = "ta")]
	public decimal TaxAmount { get; set; }

	[DataMember(Name = "ba")]
	public decimal TaxableAmount { get; set; }

	[DataMember(Name = "n")]
	public decimal NonTaxableAmount { get; set; }

	[DataMember(Name = "ap")]
	public decimal AdjustmentPercent { get; set; }

	[DataMember(Name = "aa")]
	public decimal AdjustmentAmount { get; set; }

	[DataMember(Name = "t")]
	public decimal TotalAmount { get; set; }

	[DataMember(Name = "r")]
	public decimal Rate { get; set; }

	[DataMember(Name = "c")]
	public decimal Cap { get; set; }
}
