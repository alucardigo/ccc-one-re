using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorOverlap
{
	private short _bodyGroupID;

	private string _overlap1;

	private bool _overlap1Flag;

	private string _overlap2;

	private bool _overlap2Flag;

	private string _overlap3;

	private bool _overlap3Flag;

	private string _overlap4;

	private bool _overlap4Flag;

	private short _hours;

	[DataMember(Name = "id")]
	public short BodyGroupID
	{
		get
		{
			return _bodyGroupID;
		}
		set
		{
			_bodyGroupID = value;
		}
	}

	[DataMember(Name = "o1")]
	public string Overlap1
	{
		get
		{
			return _overlap1;
		}
		set
		{
			Guard.AssertIsValidString("Overlap1", value, 3, 3);
			_overlap1 = value;
		}
	}

	[DataMember(Name = "o1f")]
	public bool Overlap1Flag
	{
		get
		{
			return _overlap1Flag;
		}
		set
		{
			_overlap1Flag = value;
		}
	}

	[DataMember(Name = "o2")]
	public string Overlap2
	{
		get
		{
			return _overlap2;
		}
		set
		{
			Guard.AssertIsValidString("Overlap2", value, 3, 3);
			_overlap2 = value;
		}
	}

	[DataMember(Name = "o2f")]
	public bool Overlap2Flag
	{
		get
		{
			return _overlap2Flag;
		}
		set
		{
			_overlap2Flag = value;
		}
	}

	[DataMember(Name = "o3")]
	public string Overlap3
	{
		get
		{
			return _overlap3;
		}
		set
		{
			Guard.AssertIsValidString("Overlap3", value, 3, 3);
			_overlap3 = value;
		}
	}

	[DataMember(Name = "o3f")]
	public bool Overlap3Flag
	{
		get
		{
			return _overlap3Flag;
		}
		set
		{
			_overlap3Flag = value;
		}
	}

	[DataMember(Name = "o4")]
	public string Overlap4
	{
		get
		{
			return _overlap4;
		}
		set
		{
			Guard.AssertIsValidString("Overlap4", value, 3, 3);
			_overlap4 = value;
		}
	}

	[DataMember(Name = "o4f")]
	public bool Overlap4Flag
	{
		get
		{
			return _overlap4Flag;
		}
		set
		{
			_overlap4Flag = value;
		}
	}

	[DataMember(Name = "h")]
	public short Hours
	{
		get
		{
			return _hours;
		}
		set
		{
			_hours = value;
		}
	}
}
