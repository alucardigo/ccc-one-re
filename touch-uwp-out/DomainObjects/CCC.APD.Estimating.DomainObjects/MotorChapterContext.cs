using System;
using CCC.Touch.DomainObjects;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorChapterContext : IMotorChapterContext
{
	private string _motorChapterId;

	private string _motorSubId;

	public string MotorChapterId
	{
		get
		{
			return _motorChapterId;
		}
		private set
		{
			Guard.AssertIsValidString("MotorChapterId", value, 1, 7);
			_motorChapterId = value.ToUpper();
		}
	}

	public string MotorSubId
	{
		get
		{
			return _motorSubId;
		}
		private set
		{
			_motorSubId = value.ToUpper();
		}
	}

	public DateTime MotorDataDate { get; private set; }

	public bool IsChapterGeneric => ChapterOrigin == MotorChapterOrigin.Generic;

	public bool IsChapterDomestic => ChapterOrigin == MotorChapterOrigin.Domestic;

	public MotorChapterOrigin ChapterOrigin
	{
		get
		{
			switch (_motorChapterId[0])
			{
			case 'D':
				return MotorChapterOrigin.Domestic;
			case 'A':
			case 'E':
			case 'I':
				return MotorChapterOrigin.Import;
			case '#':
				return MotorChapterOrigin.Generic;
			default:
				return MotorChapterOrigin.None;
			}
		}
	}

	public short VehicleYear { get; private set; }

	public string MakeCode { get; private set; }

	public string ModelCode { get; private set; }

	public string BodyStyleCode { get; private set; }

	public string EngineCode { get; private set; }

	public string ModelCodeMap { get; set; }

	public string EngineCodeMap { get; set; }

	public byte? PartMakeFlags { get; private set; }

	public int? PartModelFlags { get; private set; }

	public short? PartEngineFlags { get; private set; }

	public MotorChapterContext(short vehicleYear, DateTime motorDataDate, MotorChapter motorChapter, string motorSubId, MotorVehicle motorVehicle)
	{
		VehicleYear = vehicleYear;
		Guard.Require<ArgumentNullException>(motorChapter != null, "motorChapter");
		MotorChapterId = motorChapter.ID;
		MotorSubId = motorSubId;
		MotorDataDate = motorDataDate;
		Guard.Require<ArgumentNullException>(motorVehicle != null, "motorVehicle");
		MakeCode = motorVehicle.MakeCode;
		ModelCode = motorVehicle.ModelCode;
		BodyStyleCode = motorVehicle.BodyStyleCode;
		EngineCode = motorVehicle.EngineCode;
		ModelCodeMap = motorVehicle.ModelCodeMap;
		EngineCodeMap = motorVehicle.EngineCodeMap;
		PartMakeFlags = motorVehicle.PartMakeFlags;
		PartModelFlags = motorVehicle.PartModelFlags;
		PartEngineFlags = motorVehicle.PartEngineFlags;
	}

	public MotorChapterContext(short vehicleYear, DateTime motorDataDate, MotorChapter motorChapter, string motorSubId, string makeCode, string modelCode, string bodyStyleCode, string engineCode)
	{
		VehicleYear = vehicleYear;
		Guard.Require<ArgumentNullException>(motorChapter != null, "motorChapter");
		MotorChapterId = motorChapter.ID;
		MotorSubId = motorSubId ?? string.Empty;
		MotorDataDate = motorDataDate;
		MakeCode = makeCode;
		ModelCode = modelCode;
		BodyStyleCode = bodyStyleCode;
		EngineCode = engineCode;
	}
}
