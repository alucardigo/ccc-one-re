using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.ReferenceData;

namespace CCC.Touch.DomainObjects;

public class ClientFeatureDeploymentCollection : ReferenceDataComponentListBase<ClientFeatureDeployment>
{
	public ClientFeatureDeploymentCollection()
	{
	}

	public ClientFeatureDeploymentCollection(IEnumerable<ClientFeatureDeployment> list, DateTime modifiedDateTime)
		: base(list, modifiedDateTime)
	{
	}
}
