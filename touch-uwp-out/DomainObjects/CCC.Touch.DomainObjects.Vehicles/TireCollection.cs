using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.DomainObjects.Vehicles;

public class TireCollection : List<Tire>
{
	public TireCollection ShallowClone()
	{
		TireCollection tireCollection = new TireCollection();
		foreach (Tire item in this.ToList())
		{
			tireCollection.Add(item);
		}
		return tireCollection;
	}
}
