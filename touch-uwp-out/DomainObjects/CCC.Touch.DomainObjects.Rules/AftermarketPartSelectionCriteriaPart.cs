using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rules;

public enum AftermarketPartSelectionCriteriaPart
{
	[XmlEnumSerialization("FRONTFASCIA")]
	[Display(Name = "Front Cover", ShortName = "Front Cover:")]
	FrontCover,
	[XmlEnumSerialization("REARFASCIA")]
	[Display(Name = "Rear Cover", ShortName = "Rear Cover:")]
	RearCover,
	[XmlEnumSerialization("FRONTVALANCE")]
	[Display(Name = "Front Valence Panel", ShortName = "Front Valence Panel:")]
	FrontValencePanel,
	[XmlEnumSerialization("REARVALANCE")]
	[Display(Name = "Rear Valence Panel", ShortName = "Rear Valence Panel:")]
	RearValencePanel,
	[XmlEnumSerialization("HEADERPANEL")]
	[Display(Name = "Header Panel", ShortName = "Header Panel:")]
	HeaderPanel,
	[XmlEnumSerialization("HOOD")]
	[Display(Name = "Hood", ShortName = "Hood:")]
	Hood,
	[XmlEnumSerialization("FENDER")]
	[Display(Name = "Fender", ShortName = "Fender:")]
	Fender,
	[XmlEnumSerialization("FRONTDOOR")]
	[Display(Name = "Front Door", ShortName = "Front Door:")]
	FrontDoor,
	[XmlEnumSerialization("REARDOOR")]
	[Display(Name = "Rear Door", ShortName = "Rear Door:")]
	RearDoor,
	[XmlEnumSerialization("QUARTERPANEL")]
	[Display(Name = "Quarter Panel", ShortName = "Quarter Panel:")]
	QuarterPanel,
	[XmlEnumSerialization("TRUNKLID")]
	[Display(Name = "Trunk Lid", ShortName = "Trunk Lid:")]
	TrunkLid,
	[XmlEnumSerialization("LIFTGATE")]
	[Display(Name = "Lift Gate", ShortName = "Lift Gate:")]
	LiftGate,
	[XmlEnumSerialization("PICKUPREARFENDER")]
	[Display(Name = "Pickup Rear Fender", ShortName = "Pickup Rear Fender:")]
	PickupRearFender,
	[XmlEnumSerialization("PICKUPBOXSIDE")]
	[Display(Name = "Pickup Box Side Panel", ShortName = "Pickup Box Side Panel:")]
	PickupBoxSidePanel,
	[XmlEnumSerialization("PICKUPBOXFRONT")]
	[Display(Name = "Pickup Box Front Panel", ShortName = "Pickup Box Front Panel:")]
	PickupBoxFrontPanel,
	[XmlEnumSerialization("TAILGATE")]
	[Display(Name = "Pickup Box Tail Gate", ShortName = "Pickup Box Tail Gate:")]
	PickupBoxTailgate,
	[XmlEnumSerialization("LAMPS")]
	[Display(Name = "Lamps", ShortName = "Lamps:")]
	Lamps,
	[XmlEnumSerialization("RADIATOR")]
	[Display(Name = "Radiator/AC/Heating Core", ShortName = "Radiator/AC/Heating Core:")]
	RadiatorACHeatingCore,
	[XmlEnumSerialization("GLASS")]
	[Display(Name = "Glass", ShortName = "Glass:")]
	Glass,
	[XmlEnumSerialization("WHEEL")]
	[Display(Name = "Wheel/Wheel Cover", ShortName = "Wheel/Wheel Cover:")]
	WheelWheelCover,
	[XmlEnumSerialization("STEERING")]
	[Display(Name = "Steering", ShortName = "Steering:")]
	Steering,
	[XmlEnumSerialization("GASTANK")]
	[Display(Name = "Gas Tank", ShortName = "Gas Tank:")]
	GasTank
}
