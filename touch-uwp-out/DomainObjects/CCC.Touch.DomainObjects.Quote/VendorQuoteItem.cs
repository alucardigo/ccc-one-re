using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Quote;

public sealed class VendorQuoteItem : IVendorQuoteItemAroAttributes, IPartDesignation, IVendorQuoteItemRecycledAttributes, IVendorQuoteItemRebateAttributes
{
	private decimal? _primaryDamageUnits;

	private decimal? _secondaryDamageUnits;

	public long? Id { get; set; }

	public bool IsAroPart
	{
		get
		{
			if (!string.IsNullOrWhiteSpace(ApsPartType))
			{
				string text = ApsPartType.ToUpper();
				switch (text)
				{
				default:
					return text == "OB";
				case "AM":
				case "RM":
				case "RC":
				case "OD":
				case "OO":
					return true;
				}
			}
			return false;
		}
	}

	public bool IsPriceUnknown
	{
		get
		{
			if (SipPartTypeId == 0)
			{
				return string.Equals(PartAvailability, "SS", StringComparison.CurrentCultureIgnoreCase);
			}
			return false;
		}
	}

	public long? SipQuoteId { get; set; }

	public long? SipQuoteItemId { get; set; }

	public long? SipSupplierId { get; set; }

	public string SupplierQuoteNumber { get; set; }

	public DateTime? ExpirationDate { get; set; }

	public int LineNumber { get; set; }

	public string PartNumber { get; set; }

	public string PartDescription { get; set; }

	public string StockDescription { get; set; }

	public int PartTypeId { get; set; }

	public string ApsPartType { get; set; }

	public string StockNumber { get; set; }

	public string ImageUrl { get; set; }

	public string ThumbnailImageUrl { get; set; }

	public List<QuoteImage> ThumbnailImageUrls { get; set; }

	public List<QuoteImage> ImageUrls { get; set; }

	public int? QuoteQuantity { get; set; }

	public DateTime? ExpectedDeliveryDate { get; set; }

	public string Comments { get; set; }

	public decimal? ListPrice { get; set; }

	public decimal? NetPrice { get; set; }

	public string PartAvailability { get; set; }

	public string Shippable { get; set; }

	public int? SipPartTypeId { get; set; }

	public long? PurchaseOrderItemId { get; set; }

	public bool QuoteExists => SupplierQuoteNumber != null;

	public bool QuoteExpired
	{
		get
		{
			bool result = false;
			if (ExpirationDate.HasValue)
			{
				result = DateTime.UtcNow.CompareTo(ExpirationDate.Value) >= 0;
			}
			return result;
		}
	}

	public string WarrantyType { get; set; }

	public string AssemblyIndicator { get; set; }

	public string Brands { get; set; }

	public string IndustryCertifications { get; set; }

	public string SupplierDesignations { get; set; }

	public string InsurancePrograms { get; set; }

	public int? ReconditionedMethodology { get; set; }

	public decimal? CoreCharge { get; set; }

	public string PartId { get; set; }

	public string InterchangeCode { get; set; }

	public string InterchangeDescription { get; set; }

	public string VehicleVin { get; set; }

	public int? VehicleYear { get; set; }

	public string VehicleMakeCode { get; set; }

	public string VehicleMakeName { get; set; }

	public string VehicleModelCode { get; set; }

	public string VehicleModelDescription { get; set; }

	public string VehicleEngineTypeName { get; set; }

	public string VehicleBodyStyleName { get; set; }

	public long? VehicleMileage { get; set; }

	public string VehiclePaintCode { get; set; }

	public string VehicleTrimCode { get; set; }

	public string PartGrade { get; set; }

	public string PartCondition { get; set; }

	public string PrimaryDamageCode
	{
		get
		{
			if (!PrimaryDamageUnits.HasValue)
			{
				return null;
			}
			if (PrimaryDamageUnits == (decimal?)0m)
			{
				return string.Format("{0}{1}{2:0}", new object[3] { PrimaryDamageLocation, PrimaryDamageType, PrimaryDamageUnits });
			}
			return string.Format("{0}{1}{2:0.0}", new object[3] { PrimaryDamageLocation, PrimaryDamageType, PrimaryDamageUnits });
		}
	}

	public string PrimaryDamageLocation { get; set; }

	public string PrimaryDamageType { get; set; }

	public decimal? PrimaryDamageUnits
	{
		get
		{
			return _primaryDamageUnits;
		}
		set
		{
			_primaryDamageUnits = (value.HasValue ? new decimal?(Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero)) : ((decimal?)null));
		}
	}

	public string SecondaryDamageCode
	{
		get
		{
			if (!SecondaryDamageUnits.HasValue)
			{
				return null;
			}
			if (SecondaryDamageUnits == (decimal?)0m)
			{
				return string.Format("{0}{1}{2:0}", new object[3] { SecondaryDamageLocation, SecondaryDamageType, SecondaryDamageUnits });
			}
			return string.Format("{0}{1}{2:0.0}", new object[3] { SecondaryDamageLocation, SecondaryDamageType, SecondaryDamageUnits });
		}
	}

	public string SecondaryDamageLocation { get; set; }

	public string SecondaryDamageType { get; set; }

	public decimal? SecondaryDamageUnits
	{
		get
		{
			return _secondaryDamageUnits;
		}
		set
		{
			_secondaryDamageUnits = (value.HasValue ? new decimal?(Math.Round(value.Value * 1.0m, 1, MidpointRounding.AwayFromZero)) : ((decimal?)null));
		}
	}

	public string Fitment { get; set; }

	public long? PartMileage { get; set; }

	public string PartYear { get; set; }

	public short PartCode { get; set; }

	public decimal DamageHours { get; set; }

	public string PriceMethod { get; set; }

	public string UnitOfMeasure { get; set; }

	public int? PNC { get; set; }

	public bool HasPromotionalPrice
	{
		get
		{
			if (SipPartTypeId == 0 || SipPartTypeId == 10)
			{
				return Rebate.HasValue;
			}
			return false;
		}
	}

	public string RebateProgramName { get; set; }

	public string RebateVehicleMakeCodes { get; set; }

	public int? RebateVehicleStartYear { get; set; }

	public int? RebateVehicleEndYear { get; set; }

	public string RebateProgramDescription { get; set; }

	public DateTime? RebateStartDate { get; set; }

	public DateTime? RebateEndDate { get; set; }

	public VendorQuoteItemRebateType? RebateType { get; set; }

	public decimal? Rebate { get; set; }

	public VendorQuoteItem()
	{
		ImageUrls = new List<QuoteImage>();
		ThumbnailImageUrls = new List<QuoteImage>();
	}
}
