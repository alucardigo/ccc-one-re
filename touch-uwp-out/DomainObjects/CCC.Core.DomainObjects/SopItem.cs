using System.Collections.Generic;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Core.DomainObjects;

public sealed class SopItem
{
	private string _name;

	private string _description;

	private string _trainingUrl;

	private readonly HashSet<int> _payerTypeIds = new HashSet<int>();

	private readonly List<SopItemCarrier> _carriers = new List<SopItemCarrier>();

	public int? Id { get; set; }

	public int SopId { get; set; }

	public int Sequence { get; set; }

	public string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.AssertIsValidString("SopItemName", value, 1, 50);
			_name = value;
		}
	}

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("SopItemDescription", value, 0, 300, isNullValid: true);
			_description = value;
		}
	}

	public int SopPhaseId { get; set; }

	public int? SopRegionId { get; set; }

	public SopItemType Type { get; set; }

	public SopItemTriggerType TriggerType { get; set; }

	public int? RequiredRoleId { get; set; }

	public bool IsMandatory { get; set; }

	public int CreatedByUserId { get; set; }

	public string TrainingUrl
	{
		get
		{
			return _trainingUrl;
		}
		set
		{
			Guard.AssertIsValidString("TrainingUrl", value, 0, 300, isNullValid: true);
			_trainingUrl = value;
		}
	}

	public HashSet<int> PayerTypeIds
	{
		get
		{
			return _payerTypeIds;
		}
		set
		{
			_payerTypeIds.Clear();
			value?.ForEach((int payerTypeId) =>
			{
				_payerTypeIds.Add(payerTypeId);
			});
		}
	}

	public List<SopItemCarrier> Carriers
	{
		get
		{
			return _carriers;
		}
		set
		{
			_carriers.Clear();
			if (value != null)
			{
				IEnumerableExtensions.ForEach(value, (SopItemCarrier masterCarrier) =>
				{
					_carriers.Add(masterCarrier);
				});
			}
		}
	}
}
