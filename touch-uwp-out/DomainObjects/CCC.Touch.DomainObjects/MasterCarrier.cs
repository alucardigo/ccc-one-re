using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

public sealed class MasterCarrier : ConfigurableListBase, IKeyable<int>
{
	private string _code;

	private string _name;

	private string _primaryCode;

	public string Code
	{
		get
		{
			return _code;
		}
		set
		{
			Guard.AssertIsValidString("code", value, 1, 4);
			_code = value;
		}
	}

	public override string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("name", value, 1, 100);
			_name = value;
		}
	}

	public string NicbCode { get; set; }

	public string PrimaryCode
	{
		get
		{
			return _primaryCode;
		}
		set
		{
			Guard.AssertIsValidString("PrimaryCode", value, 1, 4);
			_primaryCode = value;
		}
	}

	public int Key
	{
		get
		{
			Guard.RequireIsNotNull(Id, "ID");
			return Id.Value;
		}
	}

	public override bool Equals(object obj)
	{
		MasterCarrier masterCarrier = (MasterCarrier)obj;
		if (string.Compare(Code, masterCarrier.Code, StringComparison.CurrentCultureIgnoreCase) == 0)
		{
			return string.Compare(Name, masterCarrier.Name, StringComparison.CurrentCultureIgnoreCase) == 0;
		}
		return false;
	}

	public override int GetHashCode()
	{
		return (17 * 31 + Code.GetHashCode()) * 31 + Name.GetHashCode();
	}
}
