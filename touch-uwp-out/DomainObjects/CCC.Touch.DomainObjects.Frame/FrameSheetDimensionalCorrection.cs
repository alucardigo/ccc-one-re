using System;

namespace CCC.Touch.DomainObjects.Frame;

public sealed class FrameSheetDimensionalCorrection
{
	private decimal _hours;

	public string Description { get; set; }

	public decimal Hours
	{
		get
		{
			return _hours;
		}
		set
		{
			_hours = Math.Round(value * 1.0m, 1, MidpointRounding.AwayFromZero);
		}
	}

	public int HoursEstimating => (int)(Hours * 10m);
}
