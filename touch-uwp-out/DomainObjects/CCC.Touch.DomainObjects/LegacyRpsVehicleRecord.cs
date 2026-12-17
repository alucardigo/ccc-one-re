using CCC.Touch.Framework.Data;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public class LegacyRpsVehicleRecord : RpsVehicleRecord
{
	private string _model;

	[FixedLengthField(Order = 5, Length = 30)]
	public string Model
	{
		get
		{
			return _model;
		}
		set
		{
			Guard.AssertIsValidString("Model", value, 30, 30);
			_model = value.SafeTrim();
		}
	}
}
