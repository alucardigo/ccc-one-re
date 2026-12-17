using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects;

public class VinDecodeResponse
{
	public bool Success { get; set; }

	public int ErrorCode { get; set; }

	public string ErrorDescription { get; set; }

	public IList<StandardVehicle> StandardVehicles { get; set; }

	public Dictionary<string, string> StandardVehicleMotorChapterMapping { get; set; }

	public IList<VinDecodeWorkfile> Workfiles { get; set; }

	public IList<MotorChapterVehicleSearchResult> MotorChapterVehicles { get; set; }

	public VinDecodeResponse()
	{
	}

	public VinDecodeResponse(IList<StandardVehicle> standardVehicles, Dictionary<string, string> standardVehicleMotorChapters, IList<VinDecodeWorkfile> workfiles)
	{
		Success = true;
		ErrorCode = 0;
		ErrorDescription = string.Empty;
		StandardVehicles = standardVehicles;
		StandardVehicleMotorChapterMapping = standardVehicleMotorChapters;
		MotorChapterVehicles = new List<MotorChapterVehicleSearchResult>();
		Workfiles = workfiles;
	}

	public VinDecodeResponse(int errorCode, string errorDescription)
	{
		Success = false;
		ErrorCode = errorCode;
		ErrorDescription = errorDescription;
		StandardVehicles = new List<StandardVehicle>();
		StandardVehicleMotorChapterMapping = new Dictionary<string, string>();
		MotorChapterVehicles = new List<MotorChapterVehicleSearchResult>();
		Workfiles = new List<VinDecodeWorkfile>();
	}
}
