using System;
using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

internal sealed class NoPromptsMotorEvents : ApplicationMotorEventsBase
{
	protected override bool SectionTimePromptEnabled => false;

	internal NoPromptsMotorEvents(IContainer container, EstimateOperationType operationType, Estimate estimate)
		: base(operationType, null, null, container, estimate)
	{
	}

	public override bool OnCheckLineStatus(int position, LineStatus reason, ref int newPosition)
	{
		throw new NotImplementedException();
	}

	public override void OnAssemblyPartExist()
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckCVA(CvaCheckType type, int reconditionRecoreType, out bool result)
	{
		throw new NotImplementedException();
	}

	public override bool OnDuplicatePartFound(MotorPart part, DuplicatePartCheckType duplicate)
	{
		throw new NotImplementedException();
	}

	public override bool OnMisMatchVehicle(bool yearMismatch, bool makeMismatch, bool modelMismatch, bool engineMismatch, bool optionsMismatch)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckPartLocation(EstimateLocationType locationType, out EstimateLocationIndicator locationID, ref IEstimateLineProperty property)
	{
		throw new NotImplementedException();
	}

	public override bool OnSelectNewAssemblyPart(List<PromptInfo> entries, decimal totalCost, out int indexNumber)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckAltDatabase(MotorPart motorPart, ref IEstimateLineProperty property, ref EstimatePartType partType, out List<IStdDBProperty> stdDbProperties, out List<IEstimateLineProperty> estLineProperties)
	{
		throw new NotImplementedException();
	}

	public override bool OnNoRITime(int defaultHours, out bool defaultRRTime)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckRI(List<PromptInfo> entries, out int indexNumber)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckMultipleSections(List<PromptInfo> entries, out int indexNumber)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckDrillTime(out bool forNewPanel)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckRearBumperRI(decimal curRiTime, List<PromptInfo> entries, out int indexNumber)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckBackGlassRI(decimal curRiTime, List<PromptInfo> entries, out int selectedIndex)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckLaborAdds(List<PromptInfo> entries, out List<int> selectedIndexes)
	{
		throw new NotImplementedException();
	}

	public override bool OnNoSectionTime()
	{
		throw new NotImplementedException();
	}

	public override bool OnAddForEdging(IEstimateLineProperty property, out bool addForEdging, out bool withClearCoat)
	{
		throw new NotImplementedException();
	}

	public override bool OnAddForLockPillar(IEstimateLineProperty property, out bool add, out bool withClearCoat)
	{
		throw new NotImplementedException();
	}

	public override bool OnAddForInside(IEstimateLineProperty property, out bool add, out bool withClearCoat)
	{
		throw new NotImplementedException();
	}

	public override bool OnAddforUnderside(IEstimateLineProperty property, bool onlyComplete, out bool add, out bool withClearCoat, out bool usePerimeter)
	{
		throw new NotImplementedException();
	}

	public override bool OnAddTwoTone(out bool add)
	{
		throw new NotImplementedException();
	}

	public override bool OnBumperRefOffCar(out bool refinishOffCar)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckReconditioned(string description, out bool apply, ref IEstimateLineProperty property)
	{
		throw new NotImplementedException();
	}

	public override bool OnOptionalRefinish(IEstimateLineProperty property, out bool refinish)
	{
		throw new NotImplementedException();
	}

	public override bool OnReplaceAssemblyPart(decimal cost, out bool result)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckDiscontinuedPart(IEstimateLineProperty property, out bool result)
	{
		throw new NotImplementedException();
	}

	public override bool OnCheckPartPrice(IEstimateLineProperty property)
	{
		throw new NotImplementedException();
	}

	internal override bool OnCheckSubletGlassPrice(IEstimateLineProperty property)
	{
		throw new NotImplementedException();
	}
}
