using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.DomainObjects.Options;

public class SelectedPackagesCollection : List<string>
{
	public SelectedPackagesCollection ShallowClone()
	{
		SelectedPackagesCollection selectedPackagesCollection = new SelectedPackagesCollection();
		foreach (string item in this.ToList())
		{
			selectedPackagesCollection.Add(item);
		}
		return selectedPackagesCollection;
	}
}
