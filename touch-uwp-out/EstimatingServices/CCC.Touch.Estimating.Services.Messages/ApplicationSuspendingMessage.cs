using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class ApplicationSuspendingMessage(object sender) : AsyncMessageBase(sender)
{
	private readonly List<Task> _tasks = new List<Task>();

	public void AddTask(Task task)
	{
		_tasks.Add(task);
	}

	public Task[] GetTasks()
	{
		return _tasks.ToArray();
	}
}
