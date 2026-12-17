using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateProperties
{
	private decimal _appliedRpdAmount;

	public string EstimateRemarks { get; set; }

	public decimal AppearanceAllowance { get; set; }

	public decimal AppliedRpdAmount
	{
		get
		{
			return _appliedRpdAmount;
		}
		set
		{
			_appliedRpdAmount = value;
		}
	}

	public decimal AgreedPrice { get; set; }

	public bool AgreedConfirmed { get; set; }

	public string AgreedBy { get; set; }

	public DateTime AgreedDate { get; set; }

	public void Set(EstimateProperties estimateProperties)
	{
		Guard.RequireIsNotNull(estimateProperties, "estimateProperties");
		Copier<EstimateProperties>.CopyTo(estimateProperties, this);
	}
}
