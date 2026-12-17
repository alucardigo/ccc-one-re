using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class GetVehicleDataResponse
{
	public List<RecallNotice> RecallNotices { get; set; }
}
