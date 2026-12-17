using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class GetPreferredVendorsByVehicleResponse
{
	public List<long> PerferredVendorIds { get; set; }

	public GetPreferredVendorsByVehicleResponse()
	{
		PerferredVendorIds = new List<long>();
	}
}
