using CCC.Touch.Framework.Diagnostics;

namespace CCC.Core.DomainObjects;

public class SopPhase
{
	private string _name;

	public int? Id { get; set; }

	public int SopId { get; set; }

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("SopPhaseName", value, 1, 20);
			_name = value;
		}
	}

	public SopPhaseType Type { get; set; }

	public int Sequence { get; set; }
}
