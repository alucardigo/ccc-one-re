using System.Threading.Tasks;

namespace CCC.Touch.Framework.Threading;

public static class TaskResult
{
	public static readonly Task Complete;

	public static readonly Task<bool> True;

	public static readonly Task<bool> False;

	static TaskResult()
	{
		True = Task.FromResult(result: true);
		False = Task.FromResult(result: false);
		Complete = True;
	}
}
