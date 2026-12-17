using System;
using System.Collections.Generic;
using System.Linq.Expressions;
using System.Reflection;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Estimating;

public static class Copier<T>
{
	private static readonly Action<T, T> _copier;

	static Copier()
	{
		ParameterExpression parameterExpression = Expression.Parameter(typeof(T), "x");
		ParameterExpression parameterExpression2 = Expression.Parameter(typeof(T), "y");
		List<Expression> list = new List<Expression>();
		foreach (PropertyInfo property in TypeExtensions.GetProperties(typeof(T)))
		{
			if (property.CanWrite)
			{
				MemberExpression right = Expression.Property(parameterExpression, property);
				MemberExpression left = Expression.Property(parameterExpression2, property);
				list.Add(Expression.Assign(left, right));
			}
		}
		_copier = Expression.Lambda<Action<T, T>>(Expression.Block(list), new ParameterExpression[2] { parameterExpression, parameterExpression2 }).Compile();
	}

	public static void CopyTo(T from, T to)
	{
		_copier(from, to);
	}
}
