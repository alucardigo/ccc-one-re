using System;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects;

public sealed class ReferenceDataComponent
{
	public static readonly DateTime MinModifiedDateTime = new DateTime(2000, 1, 1);

	[IgnoreDataMember]
	public string ShortName
	{
		get
		{
			int num = TypeName.LastIndexOf('.');
			if (num == -1)
			{
				return TypeName;
			}
			num++;
			int length = TypeName.Length - num;
			return TypeName.Substring(num, length);
		}
	}

	public string TypeName { get; set; }

	public double SchemaVersion { get; set; }

	public DateTime ModifiedDateTime { get; set; }

	public string SerializedObject { get; set; }

	public ReferenceDataComponent()
	{
	}

	public ReferenceDataComponent(string typeName, double schemaVersion, DateTime modifiedDateTime, string serializedObject)
	{
		TypeName = typeName;
		SchemaVersion = schemaVersion;
		ModifiedDateTime = modifiedDateTime;
		SerializedObject = serializedObject;
	}
}
