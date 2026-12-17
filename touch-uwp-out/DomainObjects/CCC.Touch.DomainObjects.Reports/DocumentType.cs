using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Reports;

public enum DocumentType
{
	[Display(Name = "Estimate", GroupName = "Estimate")]
	Estimate,
	[Display(Name = "Audit", GroupName = "Audit")]
	Audit,
	[Display(Name = "Form Letter", GroupName = "FormLetter")]
	FormLetter,
	[Display(Name = "Other", GroupName = "Other")]
	Other
}
