using System.Runtime.Serialization;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorHeadNote
{
	private short _groupID;

	private short _groupOrder;

	private short _subGroupID;

	private short _subGroupOrder;

	private string _note;

	[DataMember(Name = "gi")]
	public short GroupID
	{
		get
		{
			return _groupID;
		}
		set
		{
			_groupID = value;
		}
	}

	[DataMember(Name = "go")]
	public short GroupOrder
	{
		get
		{
			return _groupOrder;
		}
		set
		{
			_groupOrder = value;
		}
	}

	[DataMember(Name = "si")]
	public short SubGroupID
	{
		get
		{
			return _subGroupID;
		}
		set
		{
			_subGroupID = value;
		}
	}

	[DataMember(Name = "so")]
	public short SubGroupOrder
	{
		get
		{
			return _subGroupOrder;
		}
		set
		{
			_subGroupOrder = value;
		}
	}

	[DataMember(Name = "n")]
	public string Note
	{
		get
		{
			return _note;
		}
		set
		{
			_note = value;
		}
	}
}
