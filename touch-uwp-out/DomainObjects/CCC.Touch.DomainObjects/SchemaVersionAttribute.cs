using System;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects;

[AttributeUsage(AttributeTargets.Class, Inherited = false, AllowMultiple = true)]
public class SchemaVersionAttribute : Attribute
{
	public static readonly SchemaVersionAttribute Undefined = new SchemaVersionAttribute(0, 0.0);

	public readonly int SchemaVersion;

	public readonly double ReleaseVersion;

	public SchemaVersionAttribute(int schemaVersion, double releaseVersion)
	{
		SchemaVersion = schemaVersion;
		ReleaseVersion = releaseVersion;
	}

	public static double GetSchemaVersion(int schemaVersion, Type type)
	{
		SchemaVersionAttribute schemaVersionAttribute = null;
		Attribute[] customAttributes = type.GetCustomAttributes();
		for (int i = 0; i < customAttributes.Length; i++)
		{
			if (customAttributes[i] is SchemaVersionAttribute schemaVersionAttribute2 && schemaVersionAttribute2.SchemaVersion <= schemaVersion && (schemaVersionAttribute == null || schemaVersionAttribute.ReleaseVersion < schemaVersionAttribute2.ReleaseVersion))
			{
				schemaVersionAttribute = schemaVersionAttribute2;
			}
		}
		return schemaVersionAttribute?.ReleaseVersion ?? 1.0;
	}
}
