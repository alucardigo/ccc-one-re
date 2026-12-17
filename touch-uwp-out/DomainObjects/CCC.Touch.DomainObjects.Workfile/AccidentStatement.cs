using System;

namespace CCC.Touch.DomainObjects.Workfile;

public class AccidentStatement
{
	public AccidentStatementOrigin? Origin { get; set; }

	public StatementReportType? StatementReportType { get; set; }

	public Reporter Reporter { get; set; }

	public ReporterType ReporterType { get; set; }

	public Statement Statement { get; set; }

	public DateTime? StatementDate { get; set; }
}
