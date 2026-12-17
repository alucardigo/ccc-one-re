using System;
using System.Text;
using CCC.Touch.Framework;

namespace CCC.Touch.DomainObjects.Infrastructure;

public class ServiceReferenceBuilder
{
	private readonly UriBuilder _internalBuilder;

	private readonly string _serviceName;

	private readonly UniqueReferenceForm _uniqueForm;

	private readonly string[] _componentNames;

	private const string DefaultServiceHost = "services.mycccportal.com";

	private const string UriSchemeHttp = "http";

	public Uri Uri => _internalBuilder.Uri;

	public static string GetMessageType(Uri reference)
	{
		if (!(reference != null))
		{
			return string.Empty;
		}
		return reference.Segments[1].TrimEnd('/');
	}

	public static string GetReferencePath(Uri reference)
	{
		if (!(reference != null))
		{
			return string.Empty;
		}
		return reference.PathAndQuery.Substring(reference.Segments[1].Length);
	}

	protected static string GetFieldValue(string url, int posFieldFromLast)
	{
		if (string.IsNullOrEmpty(url))
		{
			return string.Empty;
		}
		int num = url.Length;
		int num2 = 0;
		while (num2 < posFieldFromLast)
		{
			num--;
			if (url[num] == '/')
			{
				num2++;
			}
		}
		int num3 = num - 1;
		StringBuilder stringBuilder = new StringBuilder();
		while (true)
		{
			char c = url[num3];
			if (c == '/')
			{
				break;
			}
			stringBuilder.Append(c);
			num3--;
		}
		string text = stringBuilder.ToString();
		StringBuilder stringBuilder2 = new StringBuilder();
		for (num = text.Length - 1; num >= 0; num--)
		{
			stringBuilder2.Append(text[num]);
		}
		return stringBuilder2.ToString();
	}

	public ServiceReferenceBuilder(string serviceName, UniqueReferenceForm uniqueForm, params string[] componentNames)
	{
		_internalBuilder = new UriBuilder("http", "services.mycccportal.com");
		_serviceName = serviceName;
		_uniqueForm = uniqueForm;
		_componentNames = componentNames;
	}

	public Uri BindByPosition(params object[] values)
	{
		if (values.Length != _componentNames.Length)
		{
			throw new ArgumentNullException(string.Join(",", _componentNames, values.Length, _componentNames.Length - values.Length), "Missing parameters: ");
		}
		StringBuilder stringBuilder = new StringBuilder(_serviceName);
		foreach (object value in values)
		{
			stringBuilder.Append('/');
			stringBuilder.Append(value);
		}
		switch (_uniqueForm)
		{
		case UniqueReferenceForm.Guid:
			stringBuilder.Append('/');
			stringBuilder.Append(Guid.NewGuid());
			break;
		case UniqueReferenceForm.Timestamp:
			stringBuilder.Append('/');
			stringBuilder.Append(DateTime.Now.Ticks);
			break;
		default:
			throw new CCCEnumSwitchException(_uniqueForm);
		case UniqueReferenceForm.AlreadyUnique:
			break;
		}
		_internalBuilder.Path = stringBuilder.ToString();
		return _internalBuilder.Uri;
	}
}
