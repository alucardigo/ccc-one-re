using System.Threading.Tasks;

namespace CCC.Touch.Estimating.Services;

public interface IDataBundleService
{
	Task<DataBundleIdentifierResponseWrapper> GetMotorDataBundleIdentifiersAsync();

	Task<DataBundleIdentifierResponseWrapper> GetAftermarketDataBundleIdentifiersAsync(string stateCode);
}
