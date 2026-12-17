namespace CCC.Touch.DomainObjects;

public interface IDataBundleIdentifier
{
	string Key { get; }

	string HashCode { get; }
}
