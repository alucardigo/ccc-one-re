using System;
using System.Collections.Generic;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Authentication;

public sealed class EnrichmentCompany
{
	private string _name;

	public int Id { get; set; }

	public long ExternalId { get; set; }

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("CompanyName", value, 1, 100);
			_name = value;
		}
	}

	public Guid DataStorageKey { get; set; }

	public List<string> FeatureCodes { get; set; }

	public List<EnrichmentLocation> Locations { get; set; }

	public List<int> LocationsWithIncompleteFirstUseSections { get; set; }

	public EnrichmentCompany()
	{
		FeatureCodes = new List<string>();
		Locations = new List<EnrichmentLocation>();
		LocationsWithIncompleteFirstUseSections = new List<int>();
	}
}
