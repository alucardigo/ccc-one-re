namespace CCC.Touch.DomainObjects;

public enum VINDecodeState
{
	NotDecoded,
	Decoding,
	Valid,
	PotentialError,
	Failed,
	NetworkError,
	GeneralError
}
