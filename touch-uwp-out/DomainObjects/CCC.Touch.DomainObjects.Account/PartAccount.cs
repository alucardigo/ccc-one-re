using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.DomainObjects.Account;

public sealed class PartAccount : AccountData
{
	public PartType? PartType { get; set; }

	public override string GetTypeName => "Part";

	public PartAccount()
		: base(AccountType.PartAccount)
	{
	}
}
