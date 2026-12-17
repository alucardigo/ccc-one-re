using System.Collections.Generic;
using System.Text.RegularExpressions;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.Framework.Text;

public class TemplateStringBuilder
{
	private static readonly Regex _rexex = new Regex("{{([^}]+)}}");

	private readonly Dictionary<string, string> _tokenLookup;

	private readonly string _template;

	public TemplateStringBuilder(string template)
	{
		Guard.RequireIsNotNull(template, "template");
		_template = template;
		_tokenLookup = new Dictionary<string, string>();
	}

	public void SetTokenValue(string token, string value)
	{
		_tokenLookup[token] = value;
	}

	public string Compile()
	{
		return _rexex.Replace(_template, (Match match) =>
		{
			string value = match.Groups[1].Value;
			return (!_tokenLookup.ContainsKey(value)) ? match.Value : _tokenLookup[value];
		});
	}
}
