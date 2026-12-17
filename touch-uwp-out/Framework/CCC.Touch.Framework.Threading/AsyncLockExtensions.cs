using System;
using System.Text;

namespace CCC.Touch.Framework.Threading;

public static class AsyncLockExtensions
{
	public static string GetReport(this AsyncLock[] outstandingLocks)
	{
		StringBuilder stringBuilder = new StringBuilder(128);
		for (int i = 0; i < outstandingLocks.Length; i++)
		{
			AsyncLock asyncLock = outstandingLocks[i];
			ExecutingCallerDetail executingCaller = asyncLock.ExecutingCaller;
			if (executingCaller != null)
			{
				stringBuilder.AppendLine($"Executing [{(DateTime.Now - executingCaller.CreatedDateTime).TotalSeconds:F4}]\t" + string.Format("{0}({1}) {2}", new object[3] { executingCaller.SourceFilePath, executingCaller.LineNumber, executingCaller.MemberName }));
			}
			WaitCallerDetail[] waitQueue = asyncLock.WaitQueue;
			foreach (WaitCallerDetail waitCallerDetail in waitQueue)
			{
				stringBuilder.AppendLine($"Waiting   [{(DateTime.Now - waitCallerDetail.CreatedDateTime).TotalSeconds:F4}]\t" + string.Format("{0}({1}) {2}", new object[3] { waitCallerDetail.SourceFilePath, waitCallerDetail.LineNumber, waitCallerDetail.MemberName }));
			}
			if (i + 1 < outstandingLocks.Length)
			{
				stringBuilder.AppendLine();
			}
		}
		return stringBuilder.ToString();
	}
}
