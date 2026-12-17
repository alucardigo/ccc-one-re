using System;
using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.VehicleOptions;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorDataBundle
{
	[DataMember(Name = "d")]
	public DateTime BundleDate { get; set; }

	[DataMember(Name = "mc")]
	public MotorChapterData MotorChapterData { get; set; }

	[DataMember(Name = "rn")]
	public Dictionary<string, List<RecallNotice>> RecallNotices { get; set; }

	[DataMember(Name = "og")]
	public Dictionary<string, StandardVehicleOptions> OptionGroups { get; set; }

	[DataMember(Name = "op")]
	public Dictionary<string, List<VehicleOptionPackage>> OptionPackages { get; set; }

	public MotorDataBundle()
	{
		RecallNotices = new Dictionary<string, List<RecallNotice>>(StringComparer.OrdinalIgnoreCase);
		OptionGroups = new Dictionary<string, StandardVehicleOptions>(StringComparer.OrdinalIgnoreCase);
		OptionPackages = new Dictionary<string, List<VehicleOptionPackage>>(StringComparer.OrdinalIgnoreCase);
	}
}
