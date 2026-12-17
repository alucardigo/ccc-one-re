using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.DomainObjects.Options;

public class SelectedVehicleOptionCollection : List<SelectedVehicleOption>
{
	public SelectedVehicleOptionCollection ShallowClone()
	{
		SelectedVehicleOptionCollection selectedVehicleOptionCollection = new SelectedVehicleOptionCollection();
		foreach (SelectedVehicleOption item in this.ToList())
		{
			selectedVehicleOptionCollection.Add(item);
		}
		return selectedVehicleOptionCollection;
	}
}
