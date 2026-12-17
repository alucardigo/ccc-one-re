namespace CCC.Touch.DomainObjects.CommonType;

public class Employee : Person
{
	public string LoginID { get; set; }

	public string CompanyID { get; set; }

	public string Title { get; set; }

	public string OfficeID { get; set; }

	public EmployeeDoneFlags? EmployeeDoneFlag { get; set; }

	public string License { get; set; }
}
