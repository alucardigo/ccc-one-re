using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Estimating.Services.EstimatingService;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

internal sealed class InsertShoppingLineMotorEvents : InsertLineMotorEvents
{
	internal IUpdateEstimateLineProperties Updater { get; private set; }

	internal InsertShoppingLineMotorEvents(IContainer container, IUpdateEstimateLineProperties updater, IMotorEventPrompts motorEventPrompts, Estimate estimate)
		: base(container, EstimateOperationType.Replace, null, null, motorEventPrompts, estimate)
	{
		Guard.RequireIsNotNull(updater, "updater");
		Updater = updater;
	}

	public override bool OnCheckLaborAdds(List<PromptInfo> entries, out List<int> selectedIndexes)
	{
		if (Updater.GetPartType() == EstimatePartType.Recycled)
		{
			selectedIndexes = new List<int>();
			return false;
		}
		return base.OnCheckLaborAdds(entries, out selectedIndexes);
	}

	public override bool OnCheckPartPrice(IEstimateLineProperty property)
	{
		if (Updater.GetPartType() == EstimatePartType.Recycled)
		{
			return false;
		}
		return base.OnCheckPartPrice(property);
	}

	public override bool OnCheckAltDatabase(MotorPart motorPart, ref IEstimateLineProperty property, ref EstimatePartType partType, out List<IStdDBProperty> standardPropertyList, out List<IEstimateLineProperty> racegAddsList)
	{
		if (base.OnCheckAltDatabase(motorPart, ref property, ref partType, out standardPropertyList, out racegAddsList))
		{
			return true;
		}
		Updater.UpdateEstimateLineProperties(property);
		partType = property.PartType;
		if (property.GetIDBPropData<RacegAssembly>() != null)
		{
			GenericPromptResult<IEnumerable<IEstimateLineProperty>> genericPromptResult = new GenericPromptResult<IEnumerable<IEstimateLineProperty>>(new List<IEstimateLineProperty>());
			MotorEventPrompts.CheckRecycledLaborAdds(genericPromptResult);
			if (genericPromptResult.IsCancelled)
			{
				return true;
			}
			racegAddsList = new List<IEstimateLineProperty>(genericPromptResult.Value);
		}
		return false;
	}

	public override bool OnPostCheck(IStdDBPart part, ref IEstimateLineProperty property, ref List<IEstimateLineProperty> adds)
	{
		Updater.UpdateOriginalValues(property);
		if (base.OnPostCheck(part, ref property, ref adds))
		{
			return true;
		}
		Updater.UpdateDescription(property);
		return false;
	}
}
