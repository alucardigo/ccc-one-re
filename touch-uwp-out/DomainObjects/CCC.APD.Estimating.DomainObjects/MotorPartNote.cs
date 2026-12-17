using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorPartNote
{
	private string _type;

	private short _id;

	private string _note;

	[DataMember(Name = "t")]
	public string Type
	{
		get
		{
			return _type;
		}
		set
		{
			Guard.AssertIsValidString("Type", value, 1, 1);
			_type = value;
		}
	}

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
