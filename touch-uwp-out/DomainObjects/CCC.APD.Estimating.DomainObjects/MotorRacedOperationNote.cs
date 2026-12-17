using System.Runtime.Serialization;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorRacedOperationNote
{
	private short _id;

	private string _note;

	[DataMember(Name = "i")]
	public short ID
	{
		get
		{
			return _id;
		}
		set
		{
			_id = value;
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
