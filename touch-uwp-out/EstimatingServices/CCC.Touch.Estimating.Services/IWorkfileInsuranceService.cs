using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Contacts;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileInsuranceService
{
	Task<InsuranceContact> GetInsuranceContactDataAsync();

	Task<string> GenerateUniqueClaimNumber(string claimNumber);
}
