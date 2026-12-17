using System.ComponentModel.DataAnnotations;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Estimating;

[DataContract(Name = "OPERATIONTYPE")]
public enum EstimateOperationType
{
	[Display(Name = "None", ShortName = "")]
	[DataMember(Name = "NONE")]
	[XmlEnumSerialization("NONE")]
	None,
	[Display(Name = "Replace", ShortName = "Repl")]
	[DataMember(Name = "REPLACE")]
	[XmlEnumSerialization("REPLACE")]
	Replace,
	[Display(Name = "Repair", ShortName = "Rpr")]
	[DataMember(Name = "REPAIR")]
	[XmlEnumSerialization("REPAIR")]
	Repair,
	[Display(Name = "Refinish", ShortName = "Refn")]
	[DataMember(Name = "REFINISH")]
	[XmlEnumSerialization("REFINISH")]
	Refinish,
	[Display(Name = "Blend", ShortName = "Blnd")]
	[DataMember(Name = "REFINISHBLEND")]
	[XmlEnumSerialization("REFINISHBLEND")]
	RefinishBlend,
	[Display(Name = "R&I", ShortName = "R&I")]
	[DataMember(Name = "RI")]
	[XmlEnumSerialization("RI")]
	RI,
	[Display(Name = "Section", ShortName = "Sect")]
	[DataMember(Name = "SECTION")]
	[XmlEnumSerialization("SECTION")]
	Section,
	[Display(Name = "Align", ShortName = "Algn")]
	[DataMember(Name = "ALIGN")]
	[XmlEnumSerialization("ALIGN")]
	Align,
	[Display(Name = "None", ShortName = "")]
	[DataMember(Name = "BLANKOPER")]
	[XmlEnumSerialization("BLANKOPER")]
	Blank,
	[Display(Name = "Sublet", ShortName = "Subl")]
	[DataMember(Name = "SUBLET")]
	[XmlEnumSerialization("SUBLET")]
	Sublet,
	[Display(Name = "", ShortName = "")]
	[DataMember(Name = "HEADEROPER")]
	[XmlEnumSerialization("HEADEROPER")]
	Header,
	[Display(Name = "", ShortName = "")]
	[DataMember(Name = "GRPHEADER")]
	[XmlEnumSerialization("GRPHEADER")]
	GroupHeader,
	[Display(Name = "Recond", ShortName = "Repl")]
	[DataMember(Name = "RECONDREPLACE")]
	[XmlEnumSerialization("RECONDREPLACE")]
	RecondReplace,
	[Display(Name = "Recore", ShortName = "Recore")]
	[DataMember(Name = "RECOREREPLACE")]
	[XmlEnumSerialization("RECOREREPLACE")]
	RecoreReplace,
	[Display(Name = "Overhaul", ShortName = "")]
	[DataMember(Name = "BLANKOVERHAULOPER")]
	[XmlEnumSerialization("BLANKOVERHAULOPER")]
	BlankOverhaul,
	[Display(Name = "PDR", ShortName = "PDR")]
	[DataMember(Name = "PDR")]
	[XmlEnumSerialization("PDR")]
	Pdr
}
