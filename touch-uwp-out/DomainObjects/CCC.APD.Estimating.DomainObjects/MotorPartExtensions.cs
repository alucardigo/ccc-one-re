using System;
using System.Collections.Generic;

namespace CCC.APD.Estimating.DomainObjects;

public static class MotorPartExtensions
{
	public static bool RequiredOption1Exists(this MotorPart motorPart, HashSet<string> optionsSet)
	{
		if (motorPart.Option1Required.HasValue)
		{
			if (motorPart.Option1Required.Value || optionsSet.Contains(motorPart.Option1ID))
			{
				if (motorPart.Option1Required.Value)
				{
					return optionsSet.Contains(motorPart.Option1ID);
				}
				return false;
			}
			return true;
		}
		return true;
	}

	public static bool RequiredOption2Exists(this MotorPart motorPart, HashSet<string> optionsSet)
	{
		if (motorPart.Option2Required.HasValue)
		{
			if (motorPart.Option2Required.Value || optionsSet.Contains(motorPart.Option2ID))
			{
				if (motorPart.Option2Required.Value)
				{
					return optionsSet.Contains(motorPart.Option2ID);
				}
				return false;
			}
			return true;
		}
		return true;
	}

	public static bool RequiredOption3Exists(this MotorPart motorPart, HashSet<string> optionsSet)
	{
		if (motorPart.Option3Required.HasValue)
		{
			if (motorPart.Option3Required.Value || optionsSet.Contains(motorPart.Option3ID))
			{
				if (motorPart.Option3Required.Value)
				{
					return optionsSet.Contains(motorPart.Option3ID);
				}
				return false;
			}
			return true;
		}
		return true;
	}

	public static bool RequiredOption4Exists(this MotorPart motorPart, HashSet<string> optionsSet)
	{
		if (motorPart.Option4Required.HasValue)
		{
			if (motorPart.Option4Required.Value || optionsSet.Contains(motorPart.Option4ID))
			{
				if (motorPart.Option4Required.Value)
				{
					return optionsSet.Contains(motorPart.Option4ID);
				}
				return false;
			}
			return true;
		}
		return true;
	}

	public static bool IsRecorable(this MotorPart motorPart)
	{
		return $"{motorPart.Classification}".ToUpper() == "C";
	}

	public static bool IsNags(this MotorPart motorPart)
	{
		string searchString = "NAGS";
		if (motorPart.Description3.SafeIndexOf(searchString, StringComparison.Ordinal) != -1)
		{
			return true;
		}
		if (motorPart.Description4.SafeIndexOf(searchString, StringComparison.Ordinal) != -1)
		{
			return true;
		}
		return false;
	}

	public static bool IsDiagnosticsOperation(this MotorPart motorPart)
	{
		if (motorPart.GroupID == 9004)
		{
			return motorPart.SubGroupID == 9104;
		}
		return false;
	}
}
