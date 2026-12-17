namespace CCC.Touch.Framework.Threading;

public class WaitCallerDetail : ExecutingCallerDetail
{
	public WaitCallerDetail(string memberName, string sourceFilePath, int lineNumber)
		: base(memberName, sourceFilePath, lineNumber)
	{
	}
}
