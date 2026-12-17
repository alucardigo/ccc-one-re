using System;
using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.DomainObjects.Workfile;

public sealed class RentalInformation
{
	private string _companyName;

	private decimal? _coverageAmount;

	public string CompanyName
	{
		get
		{
			return _companyName;
		}
		set
		{
			string companyName = value.SafeTrim();
			_companyName = companyName;
		}
	}

	public ContactAddress CompanyAddress { get; set; }

	public ContactPhoneCollection CompanyPhoneNumbers { get; set; }

	public DateTime? StartDate { get; set; }

	public decimal? CoverageAmount
	{
		get
		{
			return _coverageAmount;
		}
		set
		{
			_coverageAmount = value;
			if (_coverageAmount.HasValue)
			{
				_coverageAmount = Math.Round(_coverageAmount.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
		}
	}

	public int? CoverageDays { get; set; }

	public bool IsApprovedByInsurance { get; set; }

	public WorkfileRentalStatus RentalStatus { get; set; }

	public RentalInformation()
	{
		CompanyAddress = new ContactAddress(ContactAddressType.Street);
		CompanyPhoneNumbers = new ContactPhoneCollection();
		RentalStatus = WorkfileRentalStatus.Unknown;
	}
}
