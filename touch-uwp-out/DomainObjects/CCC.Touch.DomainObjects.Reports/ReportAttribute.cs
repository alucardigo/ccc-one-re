using System;

namespace CCC.Touch.DomainObjects.Reports;

public sealed class ReportAttribute : Attribute
{
	public DocumentType Type { get; private set; }

	public ReportAttribute(DocumentType type)
	{
		Type = type;
	}
}
