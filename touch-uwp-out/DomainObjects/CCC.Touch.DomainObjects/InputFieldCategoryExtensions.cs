namespace CCC.Touch.DomainObjects;

public static class InputFieldCategoryExtensions
{
	public const string DefaultAction = "Default";

	public static string Key(this InputFieldCategory inputFieldCategory)
	{
		return string.Format("{0}-{1}", new object[2]
		{
			inputFieldCategory.Name,
			string.IsNullOrEmpty(inputFieldCategory.Action) ? "Default" : inputFieldCategory.Action
		});
	}
}
