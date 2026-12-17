using CCC.Touch.DomainObjects.VehicleOptions;

namespace CCC.Touch.DomainObjects.Options;

public sealed class SelectedVehicleOption : VehicleOptionSetGroupOption
{
	public bool IsOem
	{
		get
		{
			if (string.IsNullOrEmpty(NonOemBrand))
			{
				return string.IsNullOrEmpty(NonOemModel);
			}
			return false;
		}
	}

	public byte Group { get; set; }

	public byte SubGroup { get; set; }

	public string NonOemBrand { get; set; }

	public string NonOemModel { get; set; }

	public VehicleClassOptionType OptionType { get; set; }

	public bool IsSelected { get; set; }

	public bool IsStandard { get; set; }

	public bool IsUserChanged { get; set; }

	public bool? IsOptionOn { get; set; }
}
