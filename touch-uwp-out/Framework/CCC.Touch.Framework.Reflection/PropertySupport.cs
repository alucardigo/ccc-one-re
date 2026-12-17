using System;
using System.Linq.Expressions;
using System.Reflection;

namespace CCC.Touch.Framework.Reflection;

public static class PropertySupport
{
	public static PropertyInfo GetPropertyInfo<TSource, TValue>(this Expression<Func<TSource, TValue>> property)
	{
		if (property == null)
		{
			throw new ArgumentNullException("property");
		}
		return (((property.Body as MemberExpression) ?? throw new ArgumentException("Expression is not a property", "property")).Member as PropertyInfo) ?? throw new ArgumentException("Expression is not a property", "property");
	}

	public static string ExtractPropertyName<T>(Expression<Func<T>> propertyExpression)
	{
		if (propertyExpression == null)
		{
			throw new ArgumentNullException("propertyExpression");
		}
		MemberExpression memberExpression = propertyExpression.Body as MemberExpression;
		if (memberExpression == null && propertyExpression.Body is UnaryExpression unaryExpression)
		{
			memberExpression = unaryExpression.Operand as MemberExpression;
			if (memberExpression == null)
			{
				throw new ArgumentException("The expression is not a member access expression.", "propertyExpression");
			}
		}
		if (((memberExpression.Member as PropertyInfo) ?? throw new ArgumentException("The member access expression does not access a property.", "propertyExpression")).GetMethod.IsStatic)
		{
			throw new ArgumentException("The referenced property is a static property.", "propertyExpression");
		}
		return memberExpression.Member.Name;
	}
}
