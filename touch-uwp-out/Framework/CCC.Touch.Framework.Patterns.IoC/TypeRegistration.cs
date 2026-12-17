using System;

namespace CCC.Touch.Framework.Patterns.IoC;

public sealed class TypeRegistration
{
	private readonly int _hashCode;

	public string Name { get; private set; }

	public Type Type { get; private set; }

	public TypeRegistration(Type type)
		: this(type, string.Empty)
	{
	}

	public TypeRegistration(Type type, string name)
	{
		Type = type;
		Name = name;
		_hashCode = (Type.FullName + "|" + Name).GetHashCode();
	}

	public override bool Equals(object obj)
	{
		if (!(obj is TypeRegistration typeRegistration))
		{
			return false;
		}
		if ((object)Type != typeRegistration.Type)
		{
			return false;
		}
		if (string.Compare(Name, typeRegistration.Name, StringComparison.Ordinal) != 0)
		{
			return false;
		}
		return true;
	}

	public override int GetHashCode()
	{
		return _hashCode;
	}
}
