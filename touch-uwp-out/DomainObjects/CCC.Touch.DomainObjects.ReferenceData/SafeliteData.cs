using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.ReferenceData;

public sealed class SafeliteData
{
	public List<SafeliteVendor> Vendors { get; set; }

	public List<SafeliteAgreement> Agreements { get; set; }

	public List<SafeliteCounty> Counties { get; set; }

	public List<SafeliteMsa> Msas { get; set; }

	public List<SafeliteNags> Nags { get; set; }

	public List<SafelitePartMap> PartMappingList { get; set; }

	public SafeliteData()
	{
		Vendors = new List<SafeliteVendor>();
		Agreements = new List<SafeliteAgreement>();
		Counties = new List<SafeliteCounty>();
		Msas = new List<SafeliteMsa>();
		Nags = new List<SafeliteNags>();
		PartMappingList = new List<SafelitePartMap>();
	}
}
