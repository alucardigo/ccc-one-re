using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Contacts;

[DataContract(Name = "cs")]
public sealed class ContactSimple
{
	private string _companyName;

	public string DisplayName => ContactUtility.GetDisplayName(this);

	[IgnoreDataMember]
	public bool IsIndividual { get; private set; }

	[DataMember(Name = "c")]
	public string CompanyName
	{
		get
		{
			return _companyName;
		}
		set
		{
			_companyName = value;
			IsIndividual = string.IsNullOrEmpty(_companyName);
		}
	}

	[DataMember(Name = "f")]
	public string FirstName { get; set; }

	[DataMember(Name = "l")]
	public string LastName { get; set; }
}
