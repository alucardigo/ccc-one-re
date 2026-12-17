using System;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating;

public class AftermarketAssembly : IStdDBLine, IStdDBProperty, IVendorDataProvider
{
	private bool _dirty;

	private decimal _price;

	public int DealerId { get; set; }

	public string DealerCode { get; set; }

	public string BusinessSupplierId { get; set; }

	public string InventoryLocationId { get; set; }

	public string DealerDisplayName { get; set; }

	public bool? IsPreferred { get; set; }

	public string PartStatusSerializationDescription { get; set; }

	public string PartNumber { get; set; }

	public decimal Price
	{
		get
		{
			return _price;
		}
		set
		{
			_price = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public int PriceEstimating => (int)(Price * 100m);

	public string Brands { get; set; }

	public string IndustryCertifications { get; set; }

	public string InsurerPrograms { get; set; }

	public string SupplierDesignations { get; set; }

	public string DealerContactFirstName { get; set; }

	public string DealerContactLastName { get; set; }

	public string DealerAddress1 { get; set; }

	public string DealerAddress2 { get; set; }

	public string DealerCity { get; set; }

	public string DealerStateCode { get; set; }

	public string DealerZipCode { get; set; }

	public string DealerPhoneNumberPrimary { get; set; }

	public string DealerPhoneNumberSecondary { get; set; }

	public string DealerFaxNumber { get; set; }

	public string QuoteNumber { get; set; }

	public DateTime? QuoteExpiration { get; set; }

	public string CompanyName => DealerDisplayName;

	public string ContactFirstName => DealerContactFirstName;

	public string ContactLastName => DealerContactLastName;

	public string Address1 => DealerAddress1;

	public string Address2 => DealerAddress2;

	public string City => DealerCity;

	public string State => DealerStateCode;

	public string Zip => DealerZipCode;

	public string PrimaryPhone => DealerPhoneNumberPrimary;

	public string SecondaryPhone => DealerPhoneNumberSecondary;

	public string Fax => DealerFaxNumber;

	public AftermarketAssembly()
	{
		_dirty = false;
	}

	public void CheckPropertyData(IEstimateLineProperty lineProperty, bool createOne)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		if (lineProperty.GetIDBPropData<AftermarketAssembly>() == null && createOne)
		{
			IStdDBProperty iDBPropData = new AftermarketAssembly();
			lineProperty.SetIDBPropData(iDBPropData);
		}
	}

	public bool Exists(IEstimateLineProperty lineProperty)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		return lineProperty.GetIDBPropData<AftermarketAssembly>() != null;
	}

	public bool IsPriceIncluded()
	{
		return false;
	}

	public bool IsPaintIncluded()
	{
		return false;
	}

	public bool IsLaborIncluded()
	{
		return false;
	}

	public void ResetDirtyFlag()
	{
		_dirty = false;
	}

	public bool IsDataDirty()
	{
		return _dirty;
	}

	public object Clone()
	{
		AftermarketAssembly aftermarketAssembly = new AftermarketAssembly();
		if (aftermarketAssembly != null)
		{
			aftermarketAssembly.DealerId = DealerId;
			aftermarketAssembly.DealerCode = DealerCode;
			aftermarketAssembly.BusinessSupplierId = BusinessSupplierId;
			aftermarketAssembly.InventoryLocationId = InventoryLocationId;
			aftermarketAssembly.DealerDisplayName = DealerDisplayName;
			aftermarketAssembly.IsPreferred = IsPreferred;
			aftermarketAssembly.PartStatusSerializationDescription = PartStatusSerializationDescription;
			aftermarketAssembly.PartNumber = PartNumber;
			aftermarketAssembly.Price = Price;
			aftermarketAssembly.Brands = Brands;
			aftermarketAssembly.IndustryCertifications = IndustryCertifications;
			aftermarketAssembly.InsurerPrograms = InsurerPrograms;
			aftermarketAssembly.SupplierDesignations = SupplierDesignations;
			aftermarketAssembly.DealerContactFirstName = DealerContactFirstName;
			aftermarketAssembly.DealerContactLastName = DealerContactLastName;
			aftermarketAssembly.DealerAddress1 = DealerAddress1;
			aftermarketAssembly.DealerAddress2 = DealerAddress2;
			aftermarketAssembly.DealerCity = DealerCity;
			aftermarketAssembly.DealerStateCode = DealerStateCode;
			aftermarketAssembly.DealerZipCode = DealerZipCode;
			aftermarketAssembly.DealerPhoneNumberPrimary = DealerPhoneNumberPrimary;
			aftermarketAssembly.DealerPhoneNumberSecondary = DealerPhoneNumberSecondary;
			aftermarketAssembly.DealerFaxNumber = DealerFaxNumber;
			aftermarketAssembly.QuoteNumber = QuoteNumber;
			aftermarketAssembly.QuoteExpiration = QuoteExpiration;
		}
		return aftermarketAssembly;
	}

	public void CheckLineData(IEstimateLine line, bool createOne)
	{
		Guard.RequireIsNotNull(line, "line");
		IStdDBLine iDBData = line.GetIDBData<AftermarketAssembly>();
		if (createOne && iDBData == null)
		{
			line.SetIDBData(new AftermarketAssembly());
		}
	}

	public void SetPropertyDataToLineData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		AftermarketAssembly iDBData = line.GetIDBData<AftermarketAssembly>();
		if (iDBData != null)
		{
			iDBData.DealerId = DealerId;
			iDBData.DealerCode = DealerCode;
			iDBData.BusinessSupplierId = BusinessSupplierId;
			iDBData.InventoryLocationId = InventoryLocationId;
			iDBData.DealerDisplayName = DealerDisplayName;
			iDBData.IsPreferred = IsPreferred;
			iDBData.PartStatusSerializationDescription = PartStatusSerializationDescription;
			iDBData.PartNumber = PartNumber;
			iDBData.Price = Price;
			iDBData.Brands = Brands;
			iDBData.IndustryCertifications = IndustryCertifications;
			iDBData.InsurerPrograms = InsurerPrograms;
			iDBData.SupplierDesignations = SupplierDesignations;
			iDBData.DealerContactFirstName = DealerContactFirstName;
			iDBData.DealerContactLastName = DealerContactLastName;
			iDBData.DealerAddress1 = DealerAddress1;
			iDBData.DealerAddress2 = DealerAddress2;
			iDBData.DealerCity = DealerCity;
			iDBData.DealerStateCode = DealerStateCode;
			iDBData.DealerZipCode = DealerZipCode;
			iDBData.DealerPhoneNumberPrimary = DealerPhoneNumberPrimary;
			iDBData.DealerPhoneNumberSecondary = DealerPhoneNumberSecondary;
			iDBData.DealerFaxNumber = DealerFaxNumber;
			iDBData.QuoteNumber = QuoteNumber;
			iDBData.QuoteExpiration = QuoteExpiration;
		}
	}

	public void SetLineDataToPropertyData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		AftermarketAssembly iDBData = line.GetIDBData<AftermarketAssembly>();
		if (iDBData != null)
		{
			DealerId = iDBData.DealerId;
			DealerCode = iDBData.DealerCode;
			BusinessSupplierId = iDBData.BusinessSupplierId;
			InventoryLocationId = iDBData.InventoryLocationId;
			DealerDisplayName = iDBData.DealerDisplayName;
			IsPreferred = iDBData.IsPreferred;
			PartStatusSerializationDescription = iDBData.PartStatusSerializationDescription;
			PartNumber = iDBData.PartNumber;
			Price = iDBData.Price;
			Brands = iDBData.Brands;
			IndustryCertifications = iDBData.IndustryCertifications;
			InsurerPrograms = iDBData.InsurerPrograms;
			SupplierDesignations = iDBData.SupplierDesignations;
			DealerContactFirstName = iDBData.DealerContactFirstName;
			DealerContactLastName = iDBData.DealerContactLastName;
			DealerAddress1 = iDBData.DealerAddress1;
			DealerAddress2 = iDBData.DealerAddress2;
			DealerCity = iDBData.DealerCity;
			DealerStateCode = iDBData.DealerStateCode;
			DealerZipCode = iDBData.DealerZipCode;
			DealerPhoneNumberPrimary = iDBData.DealerPhoneNumberPrimary;
			DealerPhoneNumberSecondary = iDBData.DealerPhoneNumberSecondary;
			DealerFaxNumber = iDBData.DealerFaxNumber;
			QuoteNumber = iDBData.QuoteNumber;
			QuoteExpiration = iDBData.QuoteExpiration;
		}
	}

	public void SetModifyFlagsToFalse()
	{
	}
}
