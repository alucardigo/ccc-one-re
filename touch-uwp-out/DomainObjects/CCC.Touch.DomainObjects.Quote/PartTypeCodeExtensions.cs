using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Estimating.Services.Messaging.PartsProcurement;

namespace CCC.Touch.DomainObjects.Quote;

public static class PartTypeCodeExtensions
{
	public static CCC.Touch.DomainObjects.Parts.PartType ToPartType(this PartTypeCode partTypeCode)
	{
		switch (partTypeCode)
		{
		case PartTypeCode.OEM:
			return CCC.Touch.DomainObjects.Parts.PartType.PAN;
		case PartTypeCode.OEMPartial:
		case PartTypeCode.OEMdiscounted:
		case PartTypeCode.OptionalOEMBlemished:
		case PartTypeCode.OptionalOEMOverrun:
			return CCC.Touch.DomainObjects.Parts.PartType.PAP;
		case PartTypeCode.Recycled:
			return CCC.Touch.DomainObjects.Parts.PartType.PAL;
		case PartTypeCode.Aftermarket:
			return CCC.Touch.DomainObjects.Parts.PartType.PAA;
		case PartTypeCode.ReManufactured:
		case PartTypeCode.Reconditioned:
			return CCC.Touch.DomainObjects.Parts.PartType.PAM;
		case PartTypeCode.ReCored:
			return CCC.Touch.DomainObjects.Parts.PartType.PAR;
		case PartTypeCode.ReChrome:
			return CCC.Touch.DomainObjects.Parts.PartType.PAC;
		case PartTypeCode.Existing:
			return CCC.Touch.DomainObjects.Parts.PartType.PAE;
		case PartTypeCode.OEMGlass:
		case PartTypeCode.NewNonOEMGlass:
		case PartTypeCode.Glass:
			return CCC.Touch.DomainObjects.Parts.PartType.PAG;
		case PartTypeCode.Sublet:
			return CCC.Touch.DomainObjects.Parts.PartType.PASL;
		case PartTypeCode.Other:
			return CCC.Touch.DomainObjects.Parts.PartType.PAO;
		default:
			return CCC.Touch.DomainObjects.Parts.PartType.PAO;
		}
	}
}
