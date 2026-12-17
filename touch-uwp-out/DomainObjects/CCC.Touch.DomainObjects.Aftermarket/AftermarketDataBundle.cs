using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Aftermarket;

public sealed class AftermarketDataBundle
{
	[DataMember(Name = "c")]
	public string StateCode { get; set; }

	[DataMember(Name = "ps")]
	public List<AftermarketPartStatus> PartStatus { get; set; }

	[DataMember(Name = "p")]
	public List<AftermarketPart> Parts { get; set; }

	[DataMember(Name = "s")]
	public List<AftermarketSupplier> Suppliers { get; set; }

	[DataMember(Name = "es")]
	public Dictionary<string, AftermarketCarrierSupplierList> CarrierExclusiveSuppliers { get; set; }

	[DataMember(Name = "ms")]
	public Dictionary<string, AftermarketCarrierSupplierList> CarrierMandatedSuppliers { get; set; }

	public AftermarketDataBundle()
	{
		PartStatus = new List<AftermarketPartStatus>();
		Parts = new List<AftermarketPart>();
		Suppliers = new List<AftermarketSupplier>();
	}
}
