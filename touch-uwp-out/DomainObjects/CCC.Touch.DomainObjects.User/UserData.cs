using System.Diagnostics;

namespace CCC.Touch.DomainObjects.User;

[DebuggerDisplay("User:{ID} {DisplayName}")]
public sealed class UserData
{
	private class XmlTag
	{
		public const string Root = "user";

		public const string ID = "id";

		public const string Name = "name";

		public const string WorkerDisplayName = "workerDisplayName";
	}

	public static readonly int SystemUserID;

	private int _id;

	private string _workerDisplayName;

	private string _name;

	public int ID
	{
		[DebuggerStepThrough]
		get
		{
			return _id;
		}
		private set
		{
			_id = value;
		}
	}

	public string Name
	{
		[DebuggerStepThrough]
		get
		{
			return _name;
		}
		private set
		{
			_name = value;
		}
	}

	public string WorkerDisplayName
	{
		[DebuggerStepThrough]
		get
		{
			return _workerDisplayName;
		}
		private set
		{
			_workerDisplayName = value;
		}
	}

	public string DisplayName
	{
		get
		{
			if (string.IsNullOrEmpty(_workerDisplayName))
			{
				return _name;
			}
			return _workerDisplayName;
		}
	}

	public UserData()
	{
	}

	public UserData(int id, string name)
		: this(id, name, null)
	{
	}

	public UserData(int id, string name, string workerDisplayName)
	{
		ID = id;
		Name = name;
		WorkerDisplayName = workerDisplayName;
	}

	public UserData(WorkerIdentity identity)
	{
		ID = int.Parse(identity.Name);
		Name = "????";
		WorkerDisplayName = identity.DisplayName;
	}
}
