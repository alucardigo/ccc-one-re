namespace CCC.Touch.DomainObjects.Vehicles;

public class Ecas
{
	public int? NumberOfTiresRefurbed { get; set; }

	public string EcaRatingSystemIndex { get; set; }

	public string EcaCategoryGroupIndex { get; set; }

	public EcaCollection EcaList { get; set; }
}
