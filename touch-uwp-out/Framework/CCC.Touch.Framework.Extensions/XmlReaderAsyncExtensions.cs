using System;
using System.Threading.Tasks;
using System.Xml;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Extensions;

public static class XmlReaderAsyncExtensions
{
	public static async Task SkipOptionalNodeAsync(this XmlReader reader, string name)
	{
		Guard.Require<ArgumentNullException>(reader != null, "reader");
		if (reader.Name == name)
		{
			await reader.ReadOuterXmlAsync();
		}
	}

	public static async Task SkipToNodeAsync(this XmlReader reader, string name)
	{
		Guard.Require<ArgumentNullException>(reader != null, "reader");
		if (!(name == reader.LocalName) || reader.NodeType != XmlNodeType.Element)
		{
			int parentDepth = reader.Depth - 1;
			while (reader.NodeType != XmlNodeType.Element || reader.LocalName != name || reader.Depth != parentDepth)
			{
				await reader.SkipAsync();
				Guard.Require(reader.Depth >= parentDepth, "SkipToEndElement move outside the depth of the parent node.");
				Guard.Require(!reader.EOF, "SkipToEndElement hit the end of the data.");
			}
		}
	}

	public static async Task SkipToEndElementAsync(this XmlReader reader, string name)
	{
		if (!(name == reader.LocalName) || reader.NodeType != XmlNodeType.EndElement)
		{
			int parentDepth = reader.Depth - 1;
			while (reader.NodeType != XmlNodeType.EndElement || reader.LocalName != name || reader.Depth != parentDepth)
			{
				await reader.SkipAsync();
				Guard.Require(reader.Depth >= parentDepth, "SkipToEndElement move outside the depth of the parent node.");
				Guard.Require(!reader.EOF, "SkipToEndElement hit the end of the data.");
			}
		}
	}

	public static async Task SkipToAndReadEndElementAsync(this XmlReader reader, string name)
	{
		if (name == reader.LocalName && reader.NodeType == XmlNodeType.EndElement)
		{
			reader.ReadEndElement();
			return;
		}
		int parentDepth = reader.Depth - 1;
		while (reader.NodeType != XmlNodeType.EndElement || reader.LocalName != name || reader.Depth != parentDepth)
		{
			await reader.SkipAsync();
			Guard.Require(reader.Depth >= parentDepth, "SkipToEndElement move outside the depth of the parent node.");
			Guard.Require(!reader.EOF, "SkipToEndElement hit the end of the data.");
		}
		reader.ReadEndElement();
	}
}
