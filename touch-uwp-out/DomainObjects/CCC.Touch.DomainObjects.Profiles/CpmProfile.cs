using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Profiles.PartCodes;
using CCC.Touch.DomainObjects.Profiles.Rates;

namespace CCC.Touch.DomainObjects.Profiles;

public class CpmProfile
{
	public int ProfileId { get; set; }

	public string CompanyId { get; set; }

	public string CompanyName { get; set; }

	public CpmProfileType? ProfileTypeId { get; set; }

	public string LocationId { get; set; }

	public string LocationName { get; set; }

	public string LocationCity { get; set; }

	public string OwnerId { get; set; }

	public string ReferenceId { get; set; }

	public int RepairFacilityId { get; set; }

	public DateTime ClientProfileLastUpdatedDatetime { get; set; }

	public DateTime ModifiedDatetime { get; set; }

	public DateTime? CurrentRatesRevisionDatetime { get; set; }

	public DateTime? CurrentPartCodesRevisionDatetime { get; set; }

	public CpmProfileRateComponentRevision NewRatesRevision { get; set; }

	public CpmProfilePartCodeComponentRevision NewPartCodesComponentRevision { get; set; }

	public List<CpmProfileComponent> Components { get; set; }

	public bool IsDeleted { get; set; }

	public bool HasWebTax { get; set; }
}
