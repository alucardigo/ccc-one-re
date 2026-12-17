using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Worker;

public sealed class AbstractWorker
{
	private string _workerName;

	public int Id { get; set; }

	public AbstractWorkerType AbstractWorkerType { get; set; }

	public string WorkerName
	{
		get
		{
			return _workerName;
		}
		set
		{
			Guard.AssertIsValidString("WorkerName", value, 0, 50);
			_workerName = value;
		}
	}

	public AbstractWorker()
	{
		WorkerName = string.Empty;
	}
}
