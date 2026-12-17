using System;
using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects;

public interface IMotorChapterContext
{
	string MotorChapterId { get; }

	string MotorSubId { get; }

	DateTime MotorDataDate { get; }

	bool IsChapterGeneric { get; }

	bool IsChapterDomestic { get; }

	MotorChapterOrigin ChapterOrigin { get; }

	short VehicleYear { get; }

	string MakeCode { get; }

	string ModelCode { get; }

	string BodyStyleCode { get; }

	string EngineCode { get; }

	string ModelCodeMap { get; }

	string EngineCodeMap { get; }

	byte? PartMakeFlags { get; }

	int? PartModelFlags { get; }

	short? PartEngineFlags { get; }
}
