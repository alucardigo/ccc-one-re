using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.TotalLoss;

public class TotalLossComp : ITrackable
{
	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public VehicleValuationRequest VehicleValuationRequest { get; set; }

	public VehicleValuationResponse VehicleValuationResponse { get; set; }

	public TotalLossStatus? TotalLossStatus { get; set; }

	public TotalLossStatus? TotalLossStatusSaved { get; set; }

	public bool COInfoSaved { get; set; }

	public RequestSaved RequestSaved { get; set; }

	public ResponseSaved ResponseSaved { get; set; }

	public TotalLossComp()
	{
		ClientID = Guid.NewGuid();
	}
}
