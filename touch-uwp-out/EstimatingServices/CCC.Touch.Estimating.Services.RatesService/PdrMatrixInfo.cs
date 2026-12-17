using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.Estimating.Services.RatesService;

public class PdrMatrixInfo
{
	public string CurrentMatrixCode { get; set; }

	public string DefaultMatrixCode { get; set; }

	public string DisplayName { get; set; }

	public RateSourceType MatrixSourceType { get; set; }

	public MatrixStructCollection Matrices { get; set; }

	public PdrMatrixInfo(string displayName, MatrixStructCollection matrixStructCollection)
	{
		DisplayName = displayName;
		Matrices = matrixStructCollection;
	}
}
