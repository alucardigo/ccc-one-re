using System;
using System.Collections.Generic;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Patterns.Graphs;

public sealed class GraphNode<T> : IComparable<GraphNode<T>> where T : class
{
	private readonly List<GraphNode<T>> _dependents;

	private readonly string _identifier;

	private readonly T _item;

	public ICollection<GraphNode<T>> DependsOn => _dependents;

	public string Identifier => _identifier;

	public T Item => _item;

	public int CompareTo(GraphNode<T> other)
	{
		if (other == null)
		{
			return -1;
		}
		return string.Compare(_identifier, other._identifier, StringComparison.Ordinal);
	}

	public GraphNode(string identifier, T item)
	{
		Guard.Require<ArgumentNullException>(identifier != null, "identifier");
		Guard.Require<ArgumentNullException>(item != null, "item");
		_dependents = new List<GraphNode<T>>();
		_identifier = identifier;
		_item = item;
	}

	public void AddDependent(GraphNode<T> dependency)
	{
		if (!_dependents.Contains(dependency))
		{
			if (Equals(dependency))
			{
				throw new Exception($"Node named '{_identifier}' cannot have a self-referencing dependency.");
			}
			_dependents.Add(dependency);
		}
	}
}
