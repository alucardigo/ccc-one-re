using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Profiles;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IProfileComponentFactory<TComponent> where TComponent : class
{
	Task<TComponent> CreateAsync(TComponent defaultValue = null, ProfileType? profileType = null);

	Task<TComponent> CreateAsync(ProfileComponentParameters getProfileComponentParameters, TComponent defaultValue = null);
}
