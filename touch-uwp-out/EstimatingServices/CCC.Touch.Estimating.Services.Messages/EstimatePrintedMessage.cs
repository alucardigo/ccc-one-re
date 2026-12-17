using CCC.Touch.DomainObjects.Reports;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public sealed class EstimatePrintedMessage : AsyncMessageBase
{
	public ReportNames ReportName { get; private set; }

	public short EstimateId { get; private set; }

	public EstimatePrintedMessage(object sender, ReportNames reportName, short estimateId)
		: base(sender)
	{
		ReportName = reportName;
		EstimateId = estimateId;
	}
}
