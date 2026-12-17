using System;

namespace CCC.Touch.Framework.Threading;

public class ExecutingCallerDetail
{
	public string MemberName { get; private set; }

	public string SourceFilePath { get; private set; }

	public int LineNumber { get; private set; }

	public DateTime CreatedDateTime { get; private set; }

	public ExecutingCallerDetail(string memberName, string sourceFilePath, int lineNumber)
	{
		MemberName = memberName;
		SourceFilePath = sourceFilePath;
		LineNumber = lineNumber;
		CreatedDateTime = DateTime.Now;
	}
}
