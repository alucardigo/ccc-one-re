namespace CCC.Touch.DomainObjects.Contacts;

public class EstimateEstimatorContact
{
	public string FirstName { get; set; }

	public string LastName { get; set; }

	public string LoginID { get; set; }

	public string Title { get; set; }

	public string License { get; set; }

	public EstimateEstimatorContact Clone()
	{
		return (EstimateEstimatorContact)MemberwiseClone();
	}
}
