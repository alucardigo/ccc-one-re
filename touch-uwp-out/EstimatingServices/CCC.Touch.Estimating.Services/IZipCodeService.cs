using CCC.APD.Estimating.DomainObjects;

namespace CCC.Touch.Estimating.Services;

public interface IZipCodeService
{
	ZipCodeStateRegion GetStateCodeRegion(string zipCode);
}
