using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Estimating.Advisor;

public class AdvisorReportPartsInfo
{
	public string ActualPrice { get; set; }

	public AdvisorReportAverageInfo AverageInfo { get; set; }

	public List<AdvisorReportPart> Parts { get; set; }

	public AdvisorReportPartsInfo()
	{
		AverageInfo = new AdvisorReportAverageInfo();
		Parts = new List<AdvisorReportPart>();
	}
}
