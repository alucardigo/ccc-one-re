using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Workfile;

public enum DealerManagementType : byte
{
	[Display(Description = "ADP Dealer Services")]
	AdpDealerServices = 1
}
