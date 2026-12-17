namespace CCC.Touch.Estimating.Services.EstimatingService;

public sealed class AddOnLineResult
{
	public bool AddLine { get; set; }

	public bool WithClearCoat { get; set; }

	public bool UsePerimeter { get; set; }

	public bool VehicleHasClearCoatOption { get; set; }

	public AddOnLineResult(bool hasClearCoatOption)
	{
		VehicleHasClearCoatOption = hasClearCoatOption;
	}
}
