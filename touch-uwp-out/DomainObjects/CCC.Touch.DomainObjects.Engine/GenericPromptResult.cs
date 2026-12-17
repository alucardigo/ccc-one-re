namespace CCC.Touch.DomainObjects.Engine;

public sealed class GenericPromptResult<T> : PromptResult
{
	public T Value { get; set; }

	public GenericPromptResult(T defaultValue)
	{
		Value = defaultValue;
	}
}
public sealed class GenericPromptResult<T1, T2> : PromptResult
{
	public T1 Value1 { get; set; }

	public T2 Value2 { get; set; }

	public GenericPromptResult(T1 defaultValue1, T2 defaultValue2)
	{
		Value1 = defaultValue1;
		Value2 = defaultValue2;
	}
}
public sealed class GenericPromptResult<T1, T2, T3> : PromptResult
{
	public T1 Value1 { get; set; }

	public T2 Value2 { get; set; }

	public T3 Value3 { get; set; }

	public GenericPromptResult(T1 defaultValue1, T2 defaultValue2, T3 defaultValue3)
	{
		Value1 = defaultValue1;
		Value2 = defaultValue2;
		Value3 = defaultValue3;
	}
}
