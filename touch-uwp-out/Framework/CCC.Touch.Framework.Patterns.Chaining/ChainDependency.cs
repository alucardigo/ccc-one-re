namespace CCC.Touch.Framework.Patterns.Chaining;

public class ChainDependency
{
	public string Name { get; set; }

	public bool MustExist { get; set; }

	public ChainDependency(string name, bool mustExist)
	{
		Name = name;
		MustExist = mustExist;
	}
}
