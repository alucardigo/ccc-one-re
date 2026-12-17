using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IWorkfileRootService
{
	Task<PwayWorkfile> GetPwayWorkfileAsync();
}
