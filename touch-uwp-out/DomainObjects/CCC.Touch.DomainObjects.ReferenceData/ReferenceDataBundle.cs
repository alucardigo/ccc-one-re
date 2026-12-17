using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.OecPricing;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.DomainObjects.ReferenceData.Bundle;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class ReferenceDataBundle
{
	[DataMember(Name = "sg")]
	public List<StandardGroup> StandardGroups { get; set; }

	[DataMember(Name = "rs")]
	public List<RpsSupplier> RecycledSuppliers { get; set; }

	[DataMember(Name = "rgn")]
	public string RacedGuideNote { get; set; }

	[DataMember(Name = "rg")]
	public List<RacedGroup> RacedGroups { get; set; }

	[DataMember(Name = "rom")]
	public List<RacedGroupOperationMap> RacedOperationMap { get; set; }

	[DataMember(Name = "rso")]
	public List<RacedGroupStandardOperation> RacedStandardOperations { get; set; }

	[DataMember(Name = "rao")]
	public List<RacedGroupAsaOperation> RacedAsaOperations { get; set; }

	[DataMember(Name = "sgs")]
	public List<StandardGroupSequence> StandardGroupSequenceList { get; set; }

	[DataMember(Name = "pod")]
	public PaintOverlapDeduction PaintOverlapDeduction { get; set; }

	[DataMember(Name = "rsd")]
	public RefinishStagesData RefinishStagesData { get; set; }

	[DataMember(Name = "rpd")]
	public RecycledPartDescriptionItemMap RecycledPartDescriptions { get; set; }

	[DataMember(Name = "pgm")]
	public Dictionary<string, List<PoiGroupList>> PoiGroupMap { get; set; }

	[DataMember(Name = "oim")]
	public List<OecInsuranceMap> OecInsuranceMap { get; set; }

	[DataMember(Name = "ism")]
	public List<OecInsuranceSettingsMap> OecInsuranceSettingsMap { get; set; }

	[DataMember(Name = "oem")]
	public List<OecEnabledMakeMap> OecEnabledMakesMap { get; set; }

	[DataMember(Name = "rmu")]
	public List<RmUnabridgedMake> RmUnabridgedMakes { get; set; }

	[DataMember(Name = "ovm")]
	public OecVehicleMap OecVehicleMap { get; set; }

	public ReferenceDataBundle()
	{
		StandardGroups = new List<StandardGroup>();
		RecycledPartDescriptions = new RecycledPartDescriptionItemMap();
		PoiGroupMap = new Dictionary<string, List<PoiGroupList>>();
		OecInsuranceMap = new List<OecInsuranceMap>();
		OecVehicleMap = new OecVehicleMap();
		OecInsuranceSettingsMap = new List<OecInsuranceSettingsMap>();
	}
}
