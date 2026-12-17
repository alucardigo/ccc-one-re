using CCC.Touch.DomainObjects.Items;

namespace CCC.Touch.DomainObjects.Account;

public class AccountData : ListItemDefinitionBase<int>
{
	public AccountType AccountType { get; set; }

	public string AccountTypeDefinitionName { get; set; }

	public bool IsCustom { get; set; }

	public decimal GrossProfitGoalPercent { get; set; }

	public virtual string GetTypeName => "Account";

	public string FullName => string.Format("{0} - {1}", new object[2] { GetTypeName, Name });

	public int AccountDefinitionID { get; set; }

	public AccountData()
	{
	}

	public AccountData(AccountType accountType)
	{
		AccountType = accountType;
	}
}
