using CCC.Touch.DomainObjects.Labor;

namespace CCC.Touch.DomainObjects.Account;

public sealed class LaborAccount : AccountData
{
	public LaborType? LaborType { get; set; }

	public override string GetTypeName => "Labor";

	public LaborAccount()
		: base(AccountType.LaborAccount)
	{
	}
}
