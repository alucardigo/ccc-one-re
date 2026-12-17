using System;

namespace CCC.Touch.DomainObjects;

public abstract class ConfigurableListBase : IComparable<ConfigurableListBase>
{
	private bool _isActive = true;

	public virtual int? Id { get; set; }

	public virtual string Name { get; set; }

	public virtual bool IsActive
	{
		get
		{
			return _isActive;
		}
		set
		{
			_isActive = value;
		}
	}

	public virtual int? Sequence { get; set; }

	public int CompareTo(ConfigurableListBase other)
	{
		if (other != null)
		{
			if (Sequence.HasValue && other.Sequence.HasValue)
			{
				return Sequence.Value.CompareTo(other.Sequence.Value);
			}
			return Name.CompareTo(other.Name);
		}
		return 1;
	}

	public override int GetHashCode()
	{
		return (Id ?? 0).ToString().GetHashCode();
	}
}
