using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Text.RegularExpressions;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Contacts;

public class ContactUtility
{
	public static string GetDisplayName(ContactSimple contact)
	{
		if (contact == null)
		{
			return string.Empty;
		}
		return GetDisplayName(contact.IsIndividual, contact.CompanyName, null, contact.FirstName, contact.LastName);
	}

	public static string GetDisplayName(Contact contact)
	{
		return GetDisplayName(contact, string.Empty);
	}

	public static string GetDisplayNameAbbreviation(Contact contact)
	{
		string result = string.Empty;
		if (contact != null)
		{
			result = ((!contact.IsIndividual) ? contact.CompanyName : GetFullNameAbbreviation(contact.ContactName));
		}
		return result;
	}

	public static string GetDisplayName(Contact contact, string nullValue)
	{
		if (contact != null)
		{
			return GetDisplayName(string.IsNullOrEmpty(contact.CompanyName), contact.CompanyName, null, contact.ContactName.FirstName, contact.ContactName.LastName);
		}
		return nullValue;
	}

	public static string GetWorkfileDisplayName(Contact contact)
	{
		if (contact == null)
		{
			return string.Empty;
		}
		if (!string.IsNullOrEmpty(contact.CompanyName))
		{
			return GetDisplayName(contact);
		}
		return GetFullName(contact);
	}

	public static string GetSingleLineFullAddress(ContactAddress contactAddress)
	{
		if (contactAddress == null)
		{
			return string.Empty;
		}
		return GetSingleLineFullAddress(contactAddress.StreetAddress, contactAddress.StreetAddress2, contactAddress.City, contactAddress.StateCode, contactAddress.Zip);
	}

	public static string GetSingleLineFullAddress(string streetAddress, string streetAddress2, string city, string stateCode, string zip)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.AppendFormat("{0}", new object[1] { GetSingleLineStreetAddress(streetAddress, streetAddress2) });
		if (!string.IsNullOrEmpty(city) && city.Trim().Length > 0)
		{
			StringUtility.AppendWithComma(stringBuilder, city);
		}
		if (!string.IsNullOrEmpty(stateCode))
		{
			if (stateCode.Trim().Length > 0)
			{
				StringUtility.AppendWithComma(stringBuilder, stateCode);
				if (!string.IsNullOrEmpty(zip) && zip.Trim().Length > 0)
				{
					stringBuilder.AppendFormat(" {0}", new object[1] { zip });
				}
			}
		}
		else if (!string.IsNullOrEmpty(zip) && zip.Trim().Length > 0)
		{
			StringUtility.AppendWithComma(stringBuilder, zip);
		}
		return stringBuilder.ToString();
	}

	public static string GetSingleLineStreetAddress(ContactAddress contactAddress)
	{
		if (contactAddress == null)
		{
			return string.Empty;
		}
		return GetSingleLineStreetAddress(contactAddress.StreetAddress, contactAddress.StreetAddress2);
	}

	public static string GetSingleLineStreetAddress(string streetAddress, string streetAddress2)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.AppendFormat("{0}", new object[1] { streetAddress });
		if (!string.IsNullOrEmpty(streetAddress2) && streetAddress2.Trim().Length > 0)
		{
			StringUtility.AppendWithComma(stringBuilder, streetAddress2);
		}
		return stringBuilder.ToString();
	}

	public static string GetMultipleLineAddress(ContactAddress contactAddress)
	{
		if (contactAddress == null)
		{
			return string.Empty;
		}
		return string.Format("{0}{1}{2}", new object[3]
		{
			GetSingleLineStreetAddress(contactAddress),
			Environment.NewLine,
			GetSingleLineCityAddress(contactAddress)
		});
	}

	public static string GetSingleLineCityAddress(ContactAddress contactAddress)
	{
		if (contactAddress == null)
		{
			return string.Empty;
		}
		return GetSingleLineCityAddress(contactAddress.City, contactAddress.StateCode, contactAddress.Zip, contactAddress.ZipExtension);
	}

	public static string GetSingleLineCityAddress(string city, string stateCode, string zip, string zipExtension)
	{
		StringBuilder stringBuilder = new StringBuilder();
		if (!string.IsNullOrEmpty(city) && city.Trim().Length > 0)
		{
			stringBuilder.AppendFormat("{0}", new object[1] { city });
		}
		if (!string.IsNullOrEmpty(stateCode))
		{
			if (stateCode.Trim().Length > 0)
			{
				StringUtility.AppendWithComma(stringBuilder, stateCode);
				if (!string.IsNullOrEmpty(zip) && zip.Trim().Length > 0)
				{
					stringBuilder.AppendFormat(" {0}", new object[1] { zip });
					if (!string.IsNullOrEmpty(zipExtension))
					{
						stringBuilder.AppendFormat("-{0}", new object[1] { zipExtension });
					}
				}
			}
		}
		else if (!string.IsNullOrEmpty(zip) && zip.Trim().Length > 0)
		{
			StringUtility.AppendWithComma(stringBuilder, zip);
			if (!string.IsNullOrEmpty(zipExtension))
			{
				stringBuilder.AppendFormat("-{0}", new object[1] { zipExtension });
			}
		}
		return stringBuilder.ToString();
	}

	public static string GetDisplayName(string companyName, string firstName, string lastName)
	{
		return GetDisplayName(string.IsNullOrEmpty(companyName), companyName, null, firstName, null, lastName);
	}

	public static string GetDisplayName(bool isIndividual, string companyName, string displayName, string firstName, string lastName)
	{
		return GetDisplayName(isIndividual, companyName, displayName, firstName, null, lastName);
	}

	public static string GetDisplayName(bool isIndividual, string companyName, string displayName, string firstName, string middleInitial, string lastName)
	{
		if (isIndividual)
		{
			if (string.IsNullOrEmpty(displayName))
			{
				return GetFullNameReverse(firstName, middleInitial, lastName);
			}
			return displayName;
		}
		return companyName;
	}

	public static string GetFullName(Contact contact)
	{
		if (contact != null)
		{
			return GetFullName(contact.ContactName);
		}
		return string.Empty;
	}

	public static string GetFullName(ContactName contactName)
	{
		if (contactName != null)
		{
			return GetFullName(contactName.FirstName, contactName.MiddleName, contactName.LastName);
		}
		return string.Empty;
	}

	public static string GetFullName(string firstName, string lastName)
	{
		return GetFullName(firstName, null, lastName);
	}

	public static string GetFullName(string firstName, string middleInitial, string lastName)
	{
		if (!string.IsNullOrEmpty(middleInitial))
		{
			return string.Format("{0} {1}. {2}", new object[3] { firstName, middleInitial, lastName }).Trim();
		}
		return string.Format("{0} {1}", new object[2] { firstName, lastName }).Trim();
	}

	public static string GetFullNameReverse(ContactName contactName)
	{
		if (contactName != null)
		{
			return GetFullNameReverse(contactName.FirstName, contactName.MiddleName, contactName.LastName);
		}
		return string.Empty;
	}

	public static string GetFullNameReverse(string firstName, string lastName)
	{
		return GetFullNameReverse(firstName, null, lastName);
	}

	public static string GetFullNameReverse(string firstName, string middleInitial, string lastName)
	{
		string text;
		if (string.IsNullOrEmpty(firstName))
		{
			text = lastName ?? string.Empty;
		}
		else
		{
			text = ((!string.IsNullOrEmpty(lastName)) ? string.Format("{0}, {1}", new object[2] { lastName, firstName }) : firstName);
		}
		if (!string.IsNullOrEmpty(middleInitial))
		{
			text = string.Format("{0} {1}.", new object[2] { text, middleInitial });
		}
		return text.Trim();
	}

	public static string GetFullNameAbbreviation(ContactName contactName)
	{
		if (contactName != null)
		{
			return GetFullNameAbbreviation(contactName.FirstName, contactName.LastName);
		}
		return string.Empty;
	}

	public static string GetFullNameAbbreviation(string firstName, string lastName)
	{
		string empty = string.Empty;
		if (string.IsNullOrEmpty(firstName))
		{
			empty = lastName ?? string.Empty;
		}
		else
		{
			empty = ((!string.IsNullOrEmpty(lastName)) ? string.Format("{0}. {1}", new object[2]
			{
				char.ToUpper(firstName[0]),
				lastName
			}) : firstName);
		}
		return empty.Trim();
	}

	public static string GetFormulatedName(string companyName, string firstName, string lastName)
	{
		if (!string.IsNullOrEmpty(companyName))
		{
			return companyName;
		}
		string fullName = GetFullName(firstName, lastName);
		if (fullName.Length > 20)
		{
			return string.Format("{0}. {1}", new object[2]
			{
				firstName.SafeSubstring(0, 1),
				lastName
			});
		}
		return fullName;
	}

	public static string GetFormattedFullNumberWithType(ContactPhone contactPhone)
	{
		if (contactPhone != null)
		{
			StringBuilder stringBuilder = new StringBuilder();
			stringBuilder.Append(contactPhone.AreaCode).Append(contactPhone.Prefix).Append(contactPhone.Number);
			return GetFormattedFullNumberWithType(stringBuilder.ToString(), contactPhone.Extension, contactPhone.Type);
		}
		return string.Empty;
	}

	public static string GetFormattedFullNumberWithType(string number, string extension, ContactPhoneType? type)
	{
		if (string.IsNullOrEmpty(number))
		{
			return string.Empty;
		}
		string text = number.Length switch
		{
			10 => string.Format("({0}) {1}-{2}", new object[3]
			{
				number.Substring(0, 3),
				number.Substring(3, 3),
				number.Substring(6, 4)
			}), 
			7 => string.Format("{0}-{1}", new object[2]
			{
				number.Substring(0, 3),
				number.Substring(3, 4)
			}), 
			_ => number, 
		};
		if (string.IsNullOrEmpty(extension))
		{
			if (!type.HasValue)
			{
				return text;
			}
			return string.Format("{0} {1}", new object[2]
			{
				text,
				type.GetDisplayName()
			});
		}
		if (!type.HasValue)
		{
			return string.Format("{0} x{1}", new object[2] { text, extension });
		}
		return string.Format("{0} x{1} {2}", new object[3]
		{
			text,
			extension,
			type.GetDisplayName()
		});
	}

	public static ContactPhone CreateContactPhone(string phoneNumber, ContactPhoneType? phoneType = null)
	{
		ContactPhone contactPhone = new ContactPhone();
		string text = stripPhoneMasking(phoneNumber);
		if (text.Length >= 10)
		{
			contactPhone.AreaCode = text.Substring(0, 3);
			contactPhone.Prefix = text.Substring(3, 3);
			contactPhone.Number = text.Substring(6, 4);
			if (text.Length >= 10)
			{
				contactPhone.Extension = text.Substring(10, text.Length - 10);
			}
		}
		if (phoneType.HasValue)
		{
			contactPhone.Type = phoneType.Value;
		}
		return contactPhone;
	}

	public static DateTime? GetDateTime(DateTime? date, DateTime? time)
	{
		if (date.HasValue)
		{
			DateTime value = date.Value.Date;
			if (time.HasValue)
			{
				value = date.Value.Date.Add(time.Value.TimeOfDay);
			}
			return value;
		}
		return null;
	}

	public static string GetPrimaryFormattedFullNumber(Contact contact)
	{
		if (contact != null)
		{
			return GetFormattedFullNumber(contact.PrimaryPhone);
		}
		return string.Empty;
	}

	public static string GetFormattedFullNumber(ContactPhone contactPhone)
	{
		if (contactPhone != null)
		{
			string text = contactPhone.Number;
			if (text == null)
			{
				return string.Empty;
			}
			if (text.Length == 4)
			{
				text = contactPhone.AreaCode + contactPhone.Prefix + contactPhone.Number;
			}
			return GetFormattedFullNumber(text, contactPhone.Extension);
		}
		return string.Empty;
	}

	public static string GetFormattedFullNumber(string number, bool trimOneStart = true)
	{
		if (string.IsNullOrEmpty(number.SafeTrim()))
		{
			return "";
		}
		number = number.Replace('_', '\0');
		number = new Regex("\\D").Replace(number, string.Empty);
		if (trimOneStart)
		{
			number = number.TrimStart('1');
		}
		if (number.Length == 7)
		{
			return Convert.ToInt64(number).ToString("###-####");
		}
		if (number.Length == 10)
		{
			return Convert.ToInt64(number).ToString("(###) ###-####");
		}
		if (number.Length > 10)
		{
			return Convert.ToInt64(number).ToString("(###) ###-#### x" + new string('#', number.Length - 10));
		}
		return number;
	}

	public static string GetFormattedFullNumber(string number, string extension)
	{
		string text = string.Empty;
		number = stripPhoneMasking(number);
		if (string.IsNullOrEmpty(number))
		{
			return string.Empty;
		}
		if (number.Length == 10)
		{
			text = string.Format("({0}) {1}-{2}", new object[3]
			{
				number.Substring(0, 3),
				number.Substring(3, 3),
				number.Substring(6, 4)
			});
		}
		else if (number.Length == 7)
		{
			text = string.Format("{0}-{1}", new object[2]
			{
				number.Substring(0, 3),
				number.Substring(3, 4)
			});
		}
		if (string.IsNullOrEmpty(extension))
		{
			return text;
		}
		return string.Format("{0} x{1}", new object[2] { text, extension });
	}

	public static string GetUnformattedFullNumber(string number)
	{
		string text = stripPhoneMasking(number);
		if (!string.IsNullOrEmpty(text))
		{
			return text;
		}
		return string.Empty;
	}

	private static string stripPhoneMasking(string maskedText)
	{
		char[] maskChars = new char[6] { '-', ' ', ')', '(', 'x', '_' };
		List<char> list = maskedText.ToCharArray().ToList();
		list.RemoveAll((char c) => maskChars.Contains(c));
		return new string(list.ToArray());
	}
}
