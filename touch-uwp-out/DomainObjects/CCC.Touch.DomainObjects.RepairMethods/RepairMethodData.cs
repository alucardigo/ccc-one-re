using System.Runtime.Serialization;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.Framework.Patterns;

namespace CCC.Touch.DomainObjects.RepairMethods;

[DataContract]
public class RepairMethodData : ICloneable<RepairMethodData>
{
	[DataMember(Name = "y")]
	public int? Year { get; set; }

	[DataMember(Name = "mc")]
	public string MakeCode { get; set; }

	[DataMember(Name = "md")]
	public string Model { get; set; }

	[DataMember(Name = "e")]
	public string Engine { get; set; }

	[DataMember(Name = "uid")]
	public long Uid { get; set; }

	[DataMember(Name = "rmc")]
	public string Content { get; set; }

	[IgnoreDataMember]
	public MotorPart AssociatedMotorPart { get; set; }

	public RepairMethodData Clone()
	{
		return new RepairMethodData
		{
			Year = Year,
			AssociatedMotorPart = AssociatedMotorPart,
			Content = Content,
			Engine = Engine,
			MakeCode = MakeCode,
			Model = Model,
			Uid = Uid
		};
	}
}
