using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Worker;

[DataContract(Name = "ws")]
public sealed class WorkerSimple
{
	[DataMember(Name = "id")]
	public int ID { get; set; }

	[DataMember(Name = "d")]
	public string DisplayName { get; set; }

	[DataMember(Name = "u")]
	public string UserName { get; set; }

	[DataMember(Name = "n")]
	public string LicenseNumber { get; set; }

	[DataMember(Name = "f")]
	public string FirstName { get; set; }

	[DataMember(Name = "l")]
	public string LastName { get; set; }

	public override bool Equals(object obj)
	{
		WorkerSimple workerSimple = obj as WorkerSimple;
		return ID == workerSimple.ID;
	}

	public override int GetHashCode()
	{
		return string.Format("{0}-{1}", new object[2] { ID, DisplayName }).GetHashCode();
	}

	public static bool operator ==(WorkerSimple x, WorkerSimple y)
	{
		if ((object)x == null && (object)y == null)
		{
			return true;
		}
		if ((object)x == null)
		{
			return false;
		}
		if ((object)y == null)
		{
			return false;
		}
		return x.Equals(y);
	}

	public static bool operator !=(WorkerSimple x, WorkerSimple y)
	{
		return !(x == y);
	}
}
