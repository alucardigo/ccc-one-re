using System.Collections.Generic;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.RepairMethods;

[DataContract]
public class RepairMethodDataBundle
{
	[DataMember(Name = "mcid")]
	public string MotorChapterId = string.Empty;

	[DataMember(Name = "y")]
	public int Year;

	[DataMember(Name = "mac")]
	public string MakeCode = string.Empty;

	[DataMember(Name = "rm")]
	public readonly List<RepairMethodData> RepairMethods = new List<RepairMethodData>();
}
