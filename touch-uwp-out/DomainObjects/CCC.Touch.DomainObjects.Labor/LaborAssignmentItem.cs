using System;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Account;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Worker;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Labor;

[DataContract(Name = "lai")]
public sealed class LaborAssignmentItem
{
	private string _partDescription;

	private decimal _assignedHours;

	private decimal? _totalCost;

	[DataMember(Name = "id")]
	public long? Id { get; set; }

	[DataMember(Name = "wid")]
	public long? WorkfileItemId { get; set; }

	[DataMember(Name = "o")]
	public OperationType OperationType { get; set; }

	[DataMember(Name = "r")]
	public decimal? LaborRateAmount { get; set; }

	[DataMember(Name = "w")]
	public WagePayType WagePayType { get; set; }

	[DataMember(Name = "f")]
	public decimal? FlatRateAmount { get; set; }

	[DataMember(Name = "c")]
	public decimal? CommissionPercent { get; set; }

	[DataMember(Name = "p")]
	public decimal? CompositePayRateAmount { get; set; }

	[DataMember(Name = "cid")]
	public long? CreditMemoId { get; set; }

	[DataMember(Name = "a")]
	public LaborAccount LaborAccount { get; set; }

	[DataMember(Name = "d")]
	public string PartDescription
	{
		get
		{
			return _partDescription;
		}
		set
		{
			string trimmedString = StringUtility.GetTrimmedString(value);
			Guard.AssertIsValidString("PartDescription", trimmedString, 0, 255, isNullValid: true);
			_partDescription = trimmedString;
		}
	}

	[DataMember(Name = "h")]
	public decimal AssignedHours
	{
		get
		{
			return _assignedHours;
		}
		set
		{
			_assignedHours = Math.Round(value * 1.0m, 1, MidpointRounding.AwayFromZero);
		}
	}

	[DataMember(Name = "t")]
	public decimal? TotalCost
	{
		get
		{
			return _totalCost;
		}
		set
		{
			if (value.HasValue)
			{
				_totalCost = Math.Round(value.Value * 1.00m, 2, MidpointRounding.AwayFromZero);
			}
			else
			{
				_totalCost = null;
			}
		}
	}
}
