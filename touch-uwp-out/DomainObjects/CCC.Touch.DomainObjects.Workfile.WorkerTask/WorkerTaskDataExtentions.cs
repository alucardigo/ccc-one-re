using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects.WorkerTask;

namespace CCC.Touch.DomainObjects.Workfile.WorkerTask;

public static class WorkerTaskDataExtentions
{
	public static WorkerTaskData GetVehicleInWorkerTask(this IEnumerable<WorkerTaskData> list)
	{
		return list.FirstOrDefault((WorkerTaskData workerTask) => workerTask.Type.DefinitionId == 1);
	}

	public static WorkerTaskData GetVehicleOutWorkerTask(this IEnumerable<WorkerTaskData> list)
	{
		return list.FirstOrDefault((WorkerTaskData workerTask) => workerTask.Type.DefinitionId == 4);
	}

	public static WorkerTaskData GetRepairStartedWorkerTask(this IEnumerable<WorkerTaskData> list)
	{
		return list.FirstOrDefault((WorkerTaskData workerTask) => workerTask.Type.DefinitionId == 2);
	}

	public static WorkerTaskData GetRepairCompletedWorkerTask(this IEnumerable<WorkerTaskData> list)
	{
		return list.FirstOrDefault((WorkerTaskData workerTask) => workerTask.Type.DefinitionId == 3);
	}

	public static bool IsVehicleIn(this IEnumerable<WorkerTaskData> list)
	{
		return list.GetVehicleInWorkerTask()?.IsClosed ?? false;
	}

	public static bool IsRepairStarted(this IEnumerable<WorkerTaskData> list)
	{
		return list.GetRepairStartedWorkerTask()?.IsClosed ?? false;
	}

	public static bool IsRepairCompleted(this IEnumerable<WorkerTaskData> list)
	{
		return list.GetRepairCompletedWorkerTask()?.IsClosed ?? false;
	}

	public static bool IsVehicleOut(this IEnumerable<WorkerTaskData> list)
	{
		return list.GetVehicleOutWorkerTask()?.IsClosed ?? false;
	}
}
