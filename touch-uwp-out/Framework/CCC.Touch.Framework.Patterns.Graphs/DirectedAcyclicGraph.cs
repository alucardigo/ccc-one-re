using System;
using System.Collections.Generic;
using System.Linq;

namespace CCC.Touch.Framework.Patterns.Graphs;

public sealed class DirectedAcyclicGraph<T> where T : class
{
	private sealed class DefaultVertexComparer : IComparer<Vertex>
	{
		public static readonly DefaultVertexComparer Instance = new DefaultVertexComparer();

		public int Compare(Vertex x, Vertex y)
		{
			if (x.Order < y.Order)
			{
				return -1;
			}
			if (x.Order > y.Order)
			{
				return 1;
			}
			if (x.Order > 0)
			{
				return 0;
			}
			try
			{
				return x.Underlying.CompareTo(y.Underlying);
			}
			catch
			{
				return 0;
			}
		}
	}

	private sealed class Vertex
	{
		internal readonly GraphNode<T> Underlying;

		internal int Order;

		public string Identifier => Underlying.Identifier;

		internal Vertex(GraphNode<T> payload)
		{
			Underlying = payload;
			Order = 0;
		}

		internal void DecrementParentsChildCount(IDictionary<GraphNode<T>, Vertex> otherVertices)
		{
			foreach (Vertex item in Underlying.DependsOn.Select((GraphNode<T> idv) => otherVertices[idv]))
			{
				item.Order--;
			}
		}

		internal void EstablishChildRelationships(IDictionary<GraphNode<T>, Vertex> otherVertices)
		{
			foreach (Vertex item in Underlying.DependsOn.Select((GraphNode<T> idv) => otherVertices[idv]))
			{
				item.Order++;
			}
		}
	}

	private readonly Dictionary<string, GraphNode<T>> _nodes = new Dictionary<string, GraphNode<T>>();

	public void AddNode(GraphNode<T> dependencyGraphNode)
	{
		_nodes.Add(dependencyGraphNode.Identifier, dependencyGraphNode);
	}

	public List<GraphNode<T>> ComputeDependencyOrderedList()
	{
		List<GraphNode<T>> list = new List<GraphNode<T>>();
		List<Vertex> list2 = new List<Vertex>();
		Dictionary<GraphNode<T>, Vertex> dictionary = new Dictionary<GraphNode<T>, Vertex>();
		foreach (GraphNode<T> value in _nodes.Values)
		{
			Vertex vertex = new Vertex(value);
			list2.Add(vertex);
			dictionary.Add(value, vertex);
		}
		foreach (Vertex item in list2)
		{
			item.EstablishChildRelationships(dictionary);
		}
		bool flag = true;
		while (list2.Count > 0)
		{
			if (flag)
			{
				list2.Sort(DefaultVertexComparer.Instance);
			}
			Vertex vertex2 = list2[0];
			list2.RemoveAt(0);
			list.Add(vertex2.Underlying);
			flag = vertex2.Underlying.DependsOn.Count > 0;
			if (vertex2.Order != 0)
			{
				throw new Exception(string.Format("Node '{0}' cannot directly or indirectly depend on node '{0}' because that would result in a cyclic relationship", new object[1] { vertex2.Identifier }));
			}
			vertex2.DecrementParentsChildCount(dictionary);
		}
		return list;
	}

	public GraphNode<T> GetNode(string identity)
	{
		if (_nodes.ContainsKey(identity))
		{
			return _nodes[identity];
		}
		throw new Exception($"Cannot find node '{identity}'");
	}
}
