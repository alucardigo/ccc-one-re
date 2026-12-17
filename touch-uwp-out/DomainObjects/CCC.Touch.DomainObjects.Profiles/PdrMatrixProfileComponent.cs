namespace CCC.Touch.DomainObjects.Profiles;

public sealed class PdrMatrixProfileComponent
{
	public string CurrentVehicleCode;

	public string DefaultVehicleCode;

	public MatrixStructCollection Matrixes { get; set; }
}
