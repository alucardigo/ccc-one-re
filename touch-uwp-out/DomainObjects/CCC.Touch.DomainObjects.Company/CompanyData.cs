using System.Collections.Generic;
using CCC.Touch.DomainObjects.Authentication;

namespace CCC.Touch.DomainObjects.Company;

public sealed class CompanyData
{
	public int Id { get; set; }

	public long ExternalId { get; set; }

	public string Name { get; set; }

	public string DataStorageKey { get; set; }

	public IEnumerable<Location> Locations { get; set; }

	public IEnumerable<int> LocationsWithIncompleteFirstUseSections { get; set; }

	public CompanyData()
	{
		Locations = new List<Location>();
		LocationsWithIncompleteFirstUseSections = new List<int>();
	}
}
