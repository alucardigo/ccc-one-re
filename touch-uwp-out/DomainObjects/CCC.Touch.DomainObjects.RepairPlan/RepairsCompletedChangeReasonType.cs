using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.RepairPlan;

public enum RepairsCompletedChangeReasonType
{
	[Display(Name = "Authorization - Waiting on Insurance", Description = "Authorization - Waiting on Insurance")]
	AuthorizationInsurance = 1,
	[Display(Name = "Authorization - Waiting on Customer", Description = "Authorization - Waiting on Customer")]
	AuthorizationCustomer,
	[Display(Name = "Vehicle - Additional Damage Found", Description = "Vehicle - Additional Damage Found")]
	VehicleAdditionalDamageFound,
	[Display(Name = "Customer – Unable to Contact", Description = "Customer – Unable to Contact")]
	CustomerUnableToContact,
	[Display(Name = "Parts - Searching for LKQ", Description = "Parts - Searching for LKQ")]
	PartsSearchLkq,
	[Display(Name = "Parts - Waiting on Delivery", Description = "Parts - Waiting on Delivery")]
	PartsWaitingDelivery,
	[Display(Name = "Parts - On Backorder", Description = "Parts - On Backorder")]
	PartsBackorder,
	[Display(Name = "Parts - Returned OEM (Wrong, Damaged, or Rejected)", Description = "Parts - Returned OEM (Wrong, Damaged, or Rejected)")]
	PartsReturnedOem,
	[Display(Name = "Parts - Returned LKQ (Wrong, Damaged, or Rejected)", Description = "Parts - Returned LKQ (Wrong, Damaged, or Rejected)")]
	PartsReturnedLkq,
	[Display(Name = "Vehicle - Rework Required", Description = "Vehicle - Rework Required")]
	VehicleReworkRequired,
	[Display(Name = "Other", Description = "Other")]
	Other,
	[Display(Name = "Paint - Weather Delayed", Description = "Paint - Weather Delayed")]
	PaintWeatherDelayed,
	[Display(Name = "Sublet - Waiting on Vendor", Description = "Sublet - Waiting on Vendor")]
	SubletWaitingVendor,
	[Display(Name = "", Description = "")]
	RevisedTargetDateNoReason
}
