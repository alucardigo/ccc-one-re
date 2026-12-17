using System;
using System.Runtime.Serialization;
using System.Text;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public sealed class StandardVehicleOptions
{
	private string _optionGroupCode;

	private string _options;

	[DataMember(Name = "c")]
	public string OptionGroupCode
	{
		get
		{
			return _optionGroupCode;
		}
		set
		{
			Guard.AssertIsValidString("OptionGroupCode", value, 4, 4);
			_optionGroupCode = value;
		}
	}

	public short TotalOptions => (short)(_options.Length / 3);

	[DataMember(Name = "o")]
	public string StandardOptions
	{
		get
		{
			return _options;
		}
		set
		{
			Guard.AssertIsValidString("StandardOptions", value, 0);
			Guard.Require<ArgumentException>(value.Length % 3 == 0, $"Invalid length detected [{value.Length}]");
			_options = value;
		}
	}

	public string StandardOptionsCommaSeparated
	{
		get
		{
			string text = StandardOptions ?? string.Empty;
			StringBuilder stringBuilder = new StringBuilder(256);
			for (int i = 0; i < text.Length; i++)
			{
				char value = text[i];
				if (i % 3 == 0)
				{
					stringBuilder.Append(value);
				}
				else if (i % 3 == 1)
				{
					stringBuilder.Append(value);
					if (i + 3 < text.Length)
					{
						stringBuilder.Append(",");
					}
				}
			}
			return stringBuilder.ToString();
		}
	}
}
