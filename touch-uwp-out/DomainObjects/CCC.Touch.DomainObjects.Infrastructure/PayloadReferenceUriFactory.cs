using System;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Infrastructure;

public static class PayloadReferenceUriFactory
{
	public const string PayloadReferenceBaseUri = "http://services.mycccportal.com";

	public static string Create(PayloadReferenceType? category, params object[] parameters)
	{
		string text = $"{Guid.NewGuid()}".Replace("{", "").Replace("}", "");
		if (category.HasValue)
		{
			switch (category.Value)
			{
			case PayloadReferenceType.User:
				Guard.Require(parameters.Length == 1, string.Format("Incorrect parameter length [{0}] detected for category [{1}].", new object[2] { parameters.Length, category }));
				return string.Format("{0}/User/{1}", new object[2]
				{
					"http://services.mycccportal.com",
					Uri.EscapeUriString($"{parameters[0]}")
				});
			case PayloadReferenceType.VehicleOptionsReport:
				return string.Format("{0}/VehicleOptions/{1}", new object[2] { "http://services.mycccportal.com", text });
			case PayloadReferenceType.AlternatePartService:
				return string.Format("{0}/APS", new object[1] { "http://services.mycccportal.com" });
			case PayloadReferenceType.SalvageAssignment:
				return string.Format("{0}/SalvageAssignment/{1}", new object[2] { "http://services.mycccportal.com", text });
			case PayloadReferenceType.SalvageDynamicCompare:
				return string.Format("{0}/SalvageDynamicCompare/{1}", new object[2] { "http://services.mycccportal.com", text });
			case PayloadReferenceType.Vis:
				return string.Format("{0}/VIS/{1}", new object[2] { "http://services.mycccportal.com", text });
			case PayloadReferenceType.Advisor:
				return string.Format("{0}/EstimateReviewData/{1}", new object[2] { "http://services.mycccportal.com", text });
			case PayloadReferenceType.Rps:
				return string.Format("{0}/RPS/{1}", new object[2] { "http://services.mycccportal.com", text });
			case PayloadReferenceType.Events:
				Guard.Require(parameters.Length == 1, string.Format("Incorrect parameter length [{0}] detected for category [{1}].", new object[2] { parameters.Length, category }));
				return string.Format("{0}/{1}/{2}/{3}", "http://services.mycccportal.com", category.GetShortName(), parameters[0], text);
			default:
				return string.Format("{0}/{1}/{2}", new object[3]
				{
					"http://services.mycccportal.com",
					category.GetShortName(),
					text
				});
			}
		}
		return string.Format("{0}/{1}", new object[2] { "http://services.mycccportal.com", text });
	}
}
