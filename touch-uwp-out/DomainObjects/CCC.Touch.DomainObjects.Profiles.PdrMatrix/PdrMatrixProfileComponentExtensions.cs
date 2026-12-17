using System.Linq;
using CCC.Touch.DomainObjects.Rates;

namespace CCC.Touch.DomainObjects.Profiles.PdrMatrix;

public static class PdrMatrixProfileComponentExtensions
{
	public static MatrixStruct GetDefaultPdrMatrix(this PdrMatrixProfileComponent pdrMatrixProfileComponent)
	{
		return pdrMatrixProfileComponent.Matrixes.Single((MatrixStruct r) => r.Code == pdrMatrixProfileComponent.DefaultVehicleCode);
	}

	public static MatrixStruct GetCurrentPdrMatrix(this PdrMatrixProfileComponent pdrMatrixProfileComponent)
	{
		return pdrMatrixProfileComponent.Matrixes.Single((MatrixStruct r) => r.Code == pdrMatrixProfileComponent.CurrentVehicleCode);
	}
}
