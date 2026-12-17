using System;

namespace CCC.Touch.DomainObjects;

public interface IKeyable<T> where T : IComparable
{
	T Key { get; }
}
