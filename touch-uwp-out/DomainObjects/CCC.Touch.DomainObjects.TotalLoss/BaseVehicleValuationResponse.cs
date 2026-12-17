using System;

namespace CCC.Touch.DomainObjects.TotalLoss;

public abstract class BaseVehicleValuationResponse
{
	public float CashValue { get; set; }

	public bool CashValueSpecified { get; set; }

	public float SalvageValue { get; set; }

	public bool SalvageValueSpecified { get; set; }

	public DateTime ValidationDate { get; set; }

	public string ID { get; set; }

	public string Response { get; set; }

	public object IsXMLFormat { get; set; }
}
