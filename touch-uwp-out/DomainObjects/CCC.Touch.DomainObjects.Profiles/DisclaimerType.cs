using System.ComponentModel.DataAnnotations;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Profiles;

public enum DisclaimerType
{
	[Display(ShortName = "GENERAL")]
	[XmlEnumSerialization("GENERAL")]
	General,
	[Display(ShortName = "ALTPART")]
	[XmlEnumSerialization("ALTPART")]
	AlternateParts,
	[Display(ShortName = "MOTOR")]
	[XmlEnumSerialization("MOTOR")]
	Motor,
	[Display(ShortName = "CCC")]
	[XmlEnumSerialization("CCC")]
	CCCGeneral,
	[Display(ShortName = "STATEAM")]
	[XmlEnumSerialization("STATEAM")]
	StateAftermarket,
	[Display(ShortName = "STATEGEN")]
	[XmlEnumSerialization("STATEGEN")]
	StateGeneral,
	[Display(ShortName = "GENERALCO")]
	[XmlEnumSerialization("GENERALCO")]
	GeneralFromCO,
	[Display(ShortName = "ALTPARTCO")]
	[XmlEnumSerialization("ALTPARTCO")]
	AlternateFromCO,
	[Display(ShortName = "GENERALRF")]
	[XmlEnumSerialization("GENERALRF")]
	GeneralFromRF,
	[Display(ShortName = "ALTPARTRF")]
	[XmlEnumSerialization("ALTPARTRF")]
	AlternateFromRF,
	[Display(ShortName = "GENERALIA")]
	[XmlEnumSerialization("GENERALIA")]
	GeneralFromIA,
	[Display(ShortName = "ALTPARTIA")]
	[XmlEnumSerialization("ALTPARTIA")]
	AlternateFromIA,
	[Display(ShortName = "PMTHRESHOLD")]
	[XmlEnumSerialization("PMTHRESHOLD")]
	PaintMaterialsThreshold,
	[Display(ShortName = "RPSDSCL")]
	[XmlEnumSerialization("RPSDSCL")]
	RecycledParts,
	[Display(ShortName = "SUBLETGLASS")]
	[XmlEnumSerialization("SUBLETGLASS")]
	SubletGlass,
	[Display(ShortName = "DEDUCTIBLECREDIT")]
	[XmlEnumSerialization("DEDUCTIBLECREDIT")]
	DeductibleCredit,
	[Display(ShortName = "BETTERMENTCREDIT")]
	[XmlEnumSerialization("BETTERMENTCREDIT")]
	BettermentCredit,
	[Display(ShortName = "ESTMOTORCYCLE")]
	[XmlEnumSerialization("ESTMOTORCYCLE")]
	Motorcycle,
	[Display(ShortName = "ESTMANDGEN")]
	[XmlEnumSerialization("ESTMANDGEN")]
	MandatedGeneral,
	[Display(ShortName = "COMPSTATEGEN")]
	[XmlEnumSerialization("COMPSTATEGEN")]
	CompanyStateGeneral,
	[Display(ShortName = "GENERALSPANISH")]
	[XmlEnumSerialization("GENERALSPANISH")]
	GeneralSpanish,
	[Display(ShortName = "ALTPARTSPANISH")]
	[XmlEnumSerialization("ALTPARTSPANISH")]
	AlternatePartsSpanish,
	[Display(ShortName = "MOTORSPANISH")]
	[XmlEnumSerialization("MOTORSPANISH")]
	MotorSpanish,
	[Display(ShortName = "CCCSPANISH")]
	[XmlEnumSerialization("CCCSPANISH")]
	CCCGeneralSpanish,
	[Display(ShortName = "STATEAMSPANISH")]
	[XmlEnumSerialization("STATEAMSPANISH")]
	StateAftermarketSpanish,
	[Display(ShortName = "STATEGENSPANISH")]
	[XmlEnumSerialization("STATEGENSPANISH")]
	StateGeneralSpanish,
	[Display(ShortName = "GENERALCOSPANISH")]
	[XmlEnumSerialization("GENERALCOSPANISH")]
	GeneralFromCOSpanish,
	[Display(ShortName = "ALTPARTCOSPANISH")]
	[XmlEnumSerialization("ALTPARTCOSPANISH")]
	AlternateFromCOSpanish,
	[Display(ShortName = "GENERALRFSPANISH")]
	[XmlEnumSerialization("GENERALRFSPANISH")]
	GeneralFromRFSpanish,
	[Display(ShortName = "ALTPARTRFSPANISH")]
	[XmlEnumSerialization("ALTPARTRFSPANISH")]
	AlternateFromRFSpanish,
	[Display(ShortName = "GENERALIASPANISH")]
	[XmlEnumSerialization("GENERALIASPANISH")]
	GeneralFromIASpanish,
	[Display(ShortName = "ALTPARTIASPANISH")]
	[XmlEnumSerialization("ALTPARTIASPANISH")]
	AlternateFromIASpanish,
	[Display(ShortName = "PMTHRESHOLDSPANISH")]
	[XmlEnumSerialization("PMTHRESHOLDSPANISH")]
	PaintMaterialsThresholdSpanish,
	[Display(ShortName = "RPSDSCLSPANISH")]
	[XmlEnumSerialization("RPSDSCLSPANISH")]
	RecycledPartsSpanish,
	[Display(ShortName = "SUBLETGLASSSPANISH")]
	[XmlEnumSerialization("SUBLETGLASSSPANISH")]
	SubletGlassSpanish,
	[Display(ShortName = "DEDUCTIBLECREDITSPANISH")]
	[XmlEnumSerialization("DEDUCTIBLECREDITSPANISH")]
	DeductibleCreditSpanish,
	[Display(ShortName = "BETTERMENTCREDITSPANISH")]
	[XmlEnumSerialization("BETTERMENTCREDITSPANISH")]
	BettermentCreditSpanish,
	[Display(ShortName = "ESTMOTORCYCLESPANISH")]
	[XmlEnumSerialization("ESTMOTORCYCLESPANISH")]
	MotorcycleSpanish,
	[Display(ShortName = "ESTMANDGENSPANISH")]
	[XmlEnumSerialization("ESTMANDGENSPANISH")]
	MandatedGeneralSpanish,
	[Display(ShortName = "COMPSTATEGENSPANISH")]
	[XmlEnumSerialization("COMPSTATEGENSPANISH")]
	CompanyStateGeneralSpanish
}
