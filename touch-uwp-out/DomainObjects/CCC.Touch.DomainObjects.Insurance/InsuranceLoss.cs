using System;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Insurance;

public class InsuranceLoss
{
	private string _stateCode;

	public string Notes { get; set; }

	public DateTime? ReportedDate { get; set; }

	public string TypeOfLoss { get; set; }

	public string AssignmentTypeOfLoss { get; set; }

	public DateTime? LossDateTime { get; set; }

	public string StateCode
	{
		get
		{
			return _stateCode;
		}
		set
		{
			value = value.SafeTrim();
			Guard.Require(value != null && value.Length < 3, "StateCode");
			_stateCode = value;
		}
	}

	public bool? InjuriesExist { get; set; }

	public string CatastropheCode { get; set; }

	public string CatastropheDescription { get; set; }
}
