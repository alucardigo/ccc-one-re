namespace CCC.Touch.DomainObjects.Authentication;

public class CabModuleDescription
{
	public string Name { get; set; }

	public string AssemblyName { get; set; }

	public CabDependencyModuleDescriptionCollection Dependencies { get; set; }
}
