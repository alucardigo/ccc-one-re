using System;
using System.Collections.Generic;
using System.Linq;
using CCC.Touch.DomainObjects.Estimating;

namespace CCC.Touch.DomainObjects.Profiles;

public static class DisclaimerPrintingRulesProfileComponentExtensions
{
	public static bool IsPrintingRuleEnabled(this DisclaimerPrintingRulesProfileComponent component, DisclaimerType disclaimerType, EstimateType estimateType, EstimateState estimateState)
	{
		bool value;
		bool value2;
		bool value3;
		bool value4;
		switch (disclaimerType)
		{
		case DisclaimerType.General:
			value = component.GeneralDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.PreliminaryEstimate).Value;
			value2 = component.GeneralDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.EstimateOfRecord).Value;
			value3 = component.GeneralDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.UnrelatedPriorDamage).Value;
			value4 = component.GeneralDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.RelatedPriorDamage).Value;
			break;
		case DisclaimerType.AlternateParts:
			value = component.AlternatePartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.PreliminaryEstimate).Value;
			value2 = component.AlternatePartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.EstimateOfRecord).Value;
			value3 = component.AlternatePartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.UnrelatedPriorDamage).Value;
			value4 = component.AlternatePartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.RelatedPriorDamage).Value;
			break;
		case DisclaimerType.StateAftermarket:
			value = component.StateAftermarketDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.PreliminaryEstimate).Value;
			value2 = component.StateAftermarketDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.EstimateOfRecord).Value;
			value3 = component.StateAftermarketDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.UnrelatedPriorDamage).Value;
			value4 = component.StateAftermarketDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.RelatedPriorDamage).Value;
			break;
		case DisclaimerType.RecycledParts:
			value = component.RecycledPartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.PreliminaryEstimate).Value;
			value2 = component.RecycledPartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.EstimateOfRecord).Value;
			value3 = component.RecycledPartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.UnrelatedPriorDamage).Value;
			value4 = component.RecycledPartDisclaimerRules.FirstOrDefault((KeyValuePair<EstimateReportType, bool> r) => r.Key == EstimateReportType.RelatedPriorDamage).Value;
			break;
		default:
			throw new ArgumentOutOfRangeException("disclaimerType");
		}
		switch (estimateType)
		{
		case EstimateType.UnrelatedPriorDamage:
			return value3;
		case EstimateType.RelatedPriorDamage:
			return value4;
		case EstimateType.TotalLoss:
			return false;
		default:
			switch (estimateState)
			{
			case EstimateState.PRELIMINARY:
				return value;
			case EstimateState.COMPLETED:
			case EstimateState.SUPPLEMENTED:
				return value2;
			default:
				return false;
			}
		}
	}
}
