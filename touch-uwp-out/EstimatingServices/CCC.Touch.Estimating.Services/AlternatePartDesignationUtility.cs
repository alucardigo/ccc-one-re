using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Parts;

namespace CCC.Touch.Estimating.Services;

public static class AlternatePartDesignationUtility
{
	public static List<string> GetTags(IPartDesignation partDesignations)
	{
		List<string> list = new List<string>();
		if (!string.IsNullOrEmpty(partDesignations.InsurancePrograms))
		{
			list.AddRange(partDesignations.InsurancePrograms.Replace(" ", string.Empty).Split(','));
		}
		if (!string.IsNullOrEmpty(partDesignations.Brands))
		{
			list.AddRange(partDesignations.Brands.Replace(" ", string.Empty).Split(','));
		}
		if (!string.IsNullOrEmpty(partDesignations.IndustryCertifications))
		{
			list.AddRange(partDesignations.IndustryCertifications.Replace(" ", string.Empty).Split(','));
		}
		if (!string.IsNullOrEmpty(partDesignations.SupplierDesignations))
		{
			list.AddRange(partDesignations.SupplierDesignations.Replace(" ", string.Empty).Split(','));
		}
		return list.Distinct().ToList();
	}

	public static string GetFinalTag(AlternatePartSettingsReferenceData settings, IPartDesignation partDesignations)
	{
		string text = string.Empty;
		List<string> filteredTags = getFilteredTags(settings, partDesignations);
		if (string.IsNullOrEmpty(text) && !string.IsNullOrEmpty(settings.PromoteTag1))
		{
			text = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag1);
		}
		if (string.IsNullOrEmpty(text) && !string.IsNullOrEmpty(settings.PromoteTag2))
		{
			text = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag2);
		}
		if (string.IsNullOrEmpty(text) && !string.IsNullOrEmpty(settings.PromoteTag3))
		{
			text = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag3);
		}
		if (string.IsNullOrEmpty(text) && !string.IsNullOrEmpty(settings.PromoteTag4))
		{
			text = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag4);
		}
		if (string.IsNullOrEmpty(text) && !string.IsNullOrEmpty(settings.PromoteTag5))
		{
			text = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag5);
		}
		if (string.IsNullOrEmpty(text) && filteredTags.Count > 0)
		{
			text = filteredTags[0];
		}
		return text;
	}

	public static string GetLineTag(AlternatePartSettingsReferenceData settings, IPartDesignation partDesignations)
	{
		string result = string.Empty;
		List<string> orderedTags = getOrderedTags(settings, partDesignations);
		if (orderedTags.Count > 0)
		{
			result = orderedTags[0];
		}
		foreach (string item in orderedTags)
		{
			if (isPrintable(item))
			{
				result = item;
				break;
			}
		}
		return result;
	}

	public static List<string> GetPromotedTags(AlternatePartSettingsReferenceData settings, IPartDesignation partDesignations)
	{
		return (from x in getOrderedTags(settings, partDesignations)
			where x == settings.PromoteTag1 || x == settings.PromoteTag2 || x == settings.PromoteTag3 || x == settings.PromoteTag4 || x == settings.PromoteTag5
			select x).Distinct().ToList();
	}

	public static List<string> GetDisplayTags(AlternatePartSettingsReferenceData settings, IPartDesignation partDesignations)
	{
		return getOrderedTags(settings, partDesignations);
	}

	public static List<string> getOrderedTags(AlternatePartSettingsReferenceData settings, IPartDesignation partDesignations)
	{
		List<string> list = new List<string>();
		List<string> filteredTags = getFilteredTags(settings, partDesignations);
		if (!string.IsNullOrEmpty(settings.PromoteTag1))
		{
			string text = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag1);
			if (!string.IsNullOrEmpty(text))
			{
				filteredTags.Remove(text);
				list.Add(text);
			}
		}
		if (!string.IsNullOrEmpty(settings.PromoteTag2))
		{
			string text2 = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag2);
			if (!string.IsNullOrEmpty(text2))
			{
				filteredTags.Remove(text2);
				list.Add(text2);
			}
		}
		if (!string.IsNullOrEmpty(settings.PromoteTag3))
		{
			string text3 = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag3);
			if (!string.IsNullOrEmpty(text3))
			{
				filteredTags.Remove(text3);
				list.Add(text3);
			}
		}
		if (!string.IsNullOrEmpty(settings.PromoteTag4))
		{
			string text4 = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag4);
			if (!string.IsNullOrEmpty(text4))
			{
				filteredTags.Remove(text4);
				list.Add(text4);
			}
		}
		if (!string.IsNullOrEmpty(settings.PromoteTag5))
		{
			string text5 = filteredTags.FirstOrDefault((string x) => x == settings.PromoteTag5);
			if (!string.IsNullOrEmpty(text5))
			{
				filteredTags.Remove(text5);
				list.Add(text5);
			}
		}
		list.AddRange(filteredTags);
		return list;
	}

	public static List<string> getFilteredTags(AlternatePartSettingsReferenceData settings, IPartDesignation partDesignations)
	{
		return (from x in GetTags(partDesignations)
			where x != settings.HideTag1 && x != settings.HideTag2 && x != settings.HideTag3 && x != settings.HideTag4 && x != settings.HideTag5
			select x).Distinct().ToList();
	}

	private static bool isPrintable(string tag)
	{
		switch (tag)
		{
		case "CAPA":
		case "NWCPP":
		case "NSF":
		case "DS":
		case "KEYSIQ":
			return true;
		default:
			return false;
		}
	}
}
