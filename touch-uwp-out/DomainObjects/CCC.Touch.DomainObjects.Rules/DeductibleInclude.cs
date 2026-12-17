using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Rules;

public enum DeductibleInclude
{
	[Display(Name = "Include in estimate totals")]
	EstimateTotals,
	[Display(Name = "Include in settlements totals")]
	SettlementTotals
}
