using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Workfile;

[DataContract]
public sealed class MarketingInformation
{
	private char? _gender;

	private ContactAgeRange _ageRange;

	private Referrer _primaryReferrer;

	private Referrer _secondaryReferrer;

	[DataMember(Name = "g")]
	public char? Gender
	{
		get
		{
			return _gender;
		}
		set
		{
			Guard.Require(!value.HasValue || value == 'M' || value == 'F', "invalid gender");
			_gender = value;
		}
	}

	[DataMember(Name = "a")]
	public ContactAgeRange AgeRange
	{
		get
		{
			return _ageRange;
		}
		set
		{
			_ageRange = value;
		}
	}

	[DataMember(Name = "p")]
	public Referrer PrimaryReferrer
	{
		get
		{
			return _primaryReferrer;
		}
		set
		{
			_primaryReferrer = value;
		}
	}

	[DataMember(Name = "s")]
	public Referrer SecondaryReferrer
	{
		get
		{
			return _secondaryReferrer;
		}
		set
		{
			_secondaryReferrer = value;
		}
	}

	[DataMember(Name = "pn")]
	public string PrimaryReferralNote { get; set; }

	[DataMember(Name = "sn")]
	public string SecondaryReferralNote { get; set; }
}
