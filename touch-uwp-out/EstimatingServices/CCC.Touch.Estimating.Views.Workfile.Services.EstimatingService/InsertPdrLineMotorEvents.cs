using System;
using System.Collections.Generic;
using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Estimating.Utility;
using CCC.Touch.Estimating.Services.EstimatingService;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Views.Workfile.Services.EstimatingService;

internal sealed class InsertPdrLineMotorEvents : InsertLineMotorEvents
{
	internal EstimateLinePdr EstimateLinePdr { get; private set; }

	internal InsertPdrLineMotorEvents(IContainer container, EstimateLinePdr estimateLinePdr, IMotorEventPrompts motorEventPrompts, Estimate estimate)
		: base(container, EstimateOperationType.Pdr, null, null, motorEventPrompts, estimate)
	{
		Guard.RequireIsNotNull(estimateLinePdr, "estimateLinePdr");
		EstimateLinePdr = estimateLinePdr;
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

	public override bool OnPostCheck(MotorPart part, ref IEstimateLineProperty property, ref List<IEstimateLineProperty> adds)
	{
		bool flag = base.OnPostCheck(part, ref property, ref adds);
		if (flag)
		{
			return flag;
		}
		property.LineData.Pdr = EstimateLinePdr;
		property.ComputePdrTotal(Estimate, MatrixStruct);
		return flag;
	}
}
