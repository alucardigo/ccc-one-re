using System;
using System.Collections.Generic;
using System.Xml.Linq;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects;

public sealed class ClientUrl : ConfigurableListBase, IKeyable<short>
{
	private static class ParamXmlTag
	{
		public const string Root = "parameters";

		public const string Parameter = "parameter";

		public const string Name = "name";

		public const string Value = "value";
	}

	public ClientUrlType UrlType { get; set; }

	public string Url { get; set; }

	public DateTime CreatedDateTime { get; set; }

	public DateTime ModifiedDateTime { get; set; }

	public string OptionalParamXml { get; set; }

	public short Key
	{
		get
		{
			Guard.Require(Id.HasValue, "id");
			return (short)Id.Value;
		}
	}

	public Dictionary<string, string> GetParameters()
	{
		if (string.IsNullOrEmpty(OptionalParamXml))
		{
			return null;
		}
		Dictionary<string, string> dictionary = new Dictionary<string, string>();
		foreach (XElement item in XElement.Parse(OptionalParamXml).SafeElements("parameter"))
		{
			XElement xElement = item.SafeElement("name");
			XElement xElement2 = item.SafeElement("value");
			if (xElement != null && xElement2 != null)
			{
				dictionary.Add(xElement.Value, xElement2.Value);
			}
		}
		return dictionary;
	}
}
