using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.DomainObjects.Options;

public class StandardVehicleOptionDetailCollection : List<SelectedVehicleOption>
{
	public StandardVehicleOptionDetailCollection ShallowClone()
	{
		StandardVehicleOptionDetailCollection standardVehicleOptionDetailCollection = new StandardVehicleOptionDetailCollection();
		foreach (SelectedVehicleOption item in this.ToList())
		{
			standardVehicleOptionDetailCollection.Add(item);
		}
		return standardVehicleOptionDetailCollection;
	}
}
