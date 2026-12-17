using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Rates;

public enum ChargeCategorySubType : byte
{
	[XmlEnumSerialization("NOCHRG")]
	[Display(Name = "No Charge", GroupName = "None", Order = int.MaxValue)]
	NoChrg,
	[XmlEnumSerialization("LBRBODY")]
	[Display(Name = "Body", GroupName = "Labor", Order = int.MaxValue)]
	LbrBody,
	[XmlEnumSerialization("LBRPAINT")]
	[Display(Name = "Paint", GroupName = "Labor", Order = int.MaxValue)]
	LbrPaint,
	[XmlEnumSerialization("LBRMECHANICAL")]
	[Display(Name = "Mechanical", GroupName = "Labor", Order = int.MaxValue)]
	LbrMechanical,
	[XmlEnumSerialization("LBRFRAME")]
	[Display(Name = "Frame", GroupName = "Labor", Order = int.MaxValue)]
	LbrFrame,
	[XmlEnumSerialization("LBRSTRUCTURAL")]
	[Display(Name = "Structural", GroupName = "Labor", Order = int.MaxValue)]
	LbrStructural,
	[XmlEnumSerialization("LBRDIAGNOSTIC")]
	[Display(Name = "Diagnostic", GroupName = "Labor", Order = int.MaxValue)]
	LbrDiagnostic,
	[XmlEnumSerialization("LBRELECTRICAL")]
	[Display(Name = "Electrical", GroupName = "Labor", Order = int.MaxValue)]
	LbrElectrical,
	[XmlEnumSerialization("LBRGLASS")]
	[Display(Name = "Glass", GroupName = "Labor", Order = int.MaxValue)]
	LbrGlass,
	[XmlEnumSerialization("LBRPDR")]
	[Display(Name = "PDR", GroupName = "Labor", Order = int.MaxValue)]
	LbrPdr,
	[XmlEnumSerialization("LBRUSER1")]
	[Display(Name = "User 1", GroupName = "Labor", Order = int.MaxValue)]
	LbrUser1,
	[XmlEnumSerialization("LBRUSER2")]
	[Display(Name = "User 2", GroupName = "Labor", Order = int.MaxValue)]
	LbrUser2,
	[XmlEnumSerialization("LBRUSER3")]
	[Display(Name = "User 3", GroupName = "Labor", Order = int.MaxValue)]
	LbrUser3,
	[XmlEnumSerialization("LBRUSER4")]
	[Display(Name = "User 4", GroupName = "Labor", Order = int.MaxValue)]
	LbrUser4,
	[XmlEnumSerialization("MATBODYSUPPLIES")]
	[Display(Name = "Body Supplies", GroupName = "Material", Order = int.MaxValue)]
	MatBodySupplies,
	[XmlEnumSerialization("MATPAINT")]
	[Display(Name = "Paint", GroupName = "Material", Order = int.MaxValue)]
	MatPaint,
	[XmlEnumSerialization("MATCLEARCOAT")]
	[Display(Name = "Clear Coat", GroupName = "Material", Order = int.MaxValue)]
	MatClearCoat,
	[XmlEnumSerialization("PARTSTD")]
	[Display(Name = "Standard", ShortName = "Std.", GroupName = "Part", Order = int.MaxValue)]
	PartStd,
	[XmlEnumSerialization("PARTMISCTAXED")]
	[Display(Name = "Miscellaneous Taxed", ShortName = "Misc. Taxed", GroupName = "Part", Order = int.MaxValue)]
	PartMiscTaxed,
	[XmlEnumSerialization("PARTMISCUNTAXED")]
	[Display(Name = "Miscellaneous Non-Taxed", ShortName = "Misc. Untaxed", GroupName = "Part", Order = int.MaxValue)]
	PartMiscUntaxed,
	[XmlEnumSerialization("MISCEPC")]
	[Display(Name = "E.P.C.", GroupName = "Misc.", Order = 2)]
	MiscEpc,
	[XmlEnumSerialization("MISCSTORAGE")]
	[Display(Name = "Storage", GroupName = "Misc.", Order = 1)]
	MiscStorage,
	[XmlEnumSerialization("MISCTLOSS")]
	[Display(Name = "Total Loss", GroupName = "Misc.", Order = int.MaxValue)]
	MiscTLoss,
	[XmlEnumSerialization("MISCTOWING")]
	[Display(Name = "Towing", GroupName = "Misc.", Order = 0)]
	MiscTowing,
	[XmlEnumSerialization("MISCUSER1")]
	[Display(Name = "User 1", GroupName = "Misc.", Order = int.MaxValue)]
	MiscUser1,
	[XmlEnumSerialization("MISCUSER2")]
	[Display(Name = "User 2", GroupName = "Misc.", Order = int.MaxValue)]
	MiscUser2,
	[XmlEnumSerialization("MISCUSER3")]
	[Display(Name = "User 3", GroupName = "Misc.", Order = int.MaxValue)]
	MiscUser3,
	[XmlEnumSerialization("MISCUSER4")]
	[Display(Name = "User 4", GroupName = "Misc.", Order = int.MaxValue)]
	MiscUser4,
	[XmlEnumSerialization("MAX")]
	[Display(Name = "Max")]
	Max
}
