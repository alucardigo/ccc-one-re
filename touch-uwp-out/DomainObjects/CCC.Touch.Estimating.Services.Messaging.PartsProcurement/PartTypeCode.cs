using System.CodeDom.Compiler;
using System.Xml.Serialization;

namespace CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

[GeneratedCode("xsd", "4.0.30319.18020")]
[XmlType(Namespace = "http://services.mycccportal.com/procurement/common")]
public enum PartTypeCode
{
	OEM,
	[XmlEnum("OEM Partial")]
	OEMPartial,
	Recycled,
	Aftermarket,
	[XmlEnum("Re-Manufactured")]
	ReManufactured,
	[XmlEnum("Re-Cored")]
	ReCored,
	[XmlEnum("Re-Chrome")]
	ReChrome,
	Existing,
	[XmlEnum("OEM Glass")]
	OEMGlass,
	Sublet,
	[XmlEnum("OEM discounted")]
	OEMdiscounted,
	[XmlEnum("Optional OEM - Blemished")]
	OptionalOEMBlemished,
	[XmlEnum("Optional OEM - Overrun")]
	OptionalOEMOverrun,
	Reconditioned,
	[XmlEnum("Core only")]
	Coreonly,
	Other,
	[XmlEnum("New Non-OEM Glass")]
	NewNonOEMGlass,
	[XmlEnum("New Mobile Electronics")]
	NewMobileElectronics,
	[XmlEnum("Used Mobile Electronics")]
	UsedMobileElectronics,
	[XmlEnum("Adhesive Kit")]
	AdhesiveKit,
	Gasket,
	[XmlEnum("Glass Frame")]
	GlassFrame,
	Hardware,
	[XmlEnum("Installation Materials")]
	InstallationMaterials,
	[XmlEnum("Labor Only")]
	LaborOnly,
	Mouldings,
	Glass,
	Repair,
	Tinting,
	Weatherstrip,
	Unknown,
	[XmlEnum("Paint Materials")]
	PaintMaterials,
	[XmlEnum("Shop Materials")]
	ShopMaterials
}
