using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Rules;

public sealed class PartDatabaseSelectRules
{
	public Dictionary<short, string> LkqList { get; set; }

	public PartSelectionMethod AftermarketSelectionMethod { get; set; }

	public PartSelectionMethod OptionalOEMSelectionMethod { get; set; }

	public PartSelectionMethod ReconditionedSelectionMethod { get; set; }

	public string AftermarketZipCodeBegin { get; set; }

	public string AftermarketZipCodeEnd { get; set; }

	public bool AftermarketPriceSelection { get; set; }

	public bool TaxRecondRecore { get; set; }

	public Dictionary<EstimatePartType, int> PartSelectionPrecedence { get; set; }

	public AftermarketPartTerminology AftermarketPartTerminology { get; set; }

	public RecycledPartsTerminology RecycledPartsTerminology { get; set; }

	public OptionalOEMTerminology OptionalOEMTerminology { get; set; }

	public short RecycledPartsVehicleAgeThreshold { get; set; }

	public short RecycledPartsMarkup { get; set; }

	public string MotorDatabaseFilterMethod { get; set; }

	public AftermarketPartSelectionCriteriaCollection AftermarketPartSelectionCriteriaCollection { get; set; }

	public PartDatabaseSelectRules()
	{
		LkqList = new Dictionary<short, string>(110);
		AftermarketSelectionMethod = PartSelectionMethod.ManualList;
		OptionalOEMSelectionMethod = PartSelectionMethod.ManualList;
		ReconditionedSelectionMethod = PartSelectionMethod.ManualList;
		AftermarketZipCodeBegin = "01001";
		AftermarketZipCodeEnd = "99999";
		AftermarketPriceSelection = true;
		TaxRecondRecore = true;
		PartSelectionPrecedence = new Dictionary<EstimatePartType, int>
		{
			{
				EstimatePartType.Recycled,
				1
			},
			{
				EstimatePartType.Aftermarket,
				2
			},
			{
				EstimatePartType.OptionalOem,
				3
			},
			{
				EstimatePartType.Reconditioned,
				4
			}
		};
		AftermarketPartTerminology = AftermarketPartTerminology.Aftermarket;
		RecycledPartsTerminology = RecycledPartsTerminology.Lkq;
		OptionalOEMTerminology = OptionalOEMTerminology.OptOEM;
		RecycledPartsVehicleAgeThreshold = 1;
		RecycledPartsMarkup = 0;
		MotorDatabaseFilterMethod = "WITHOPTION";
		AftermarketPartSelectionCriteriaCollection = new AftermarketPartSelectionCriteriaCollection();
	}

	public Task<PartDatabaseSelectRules> CloneAsync()
	{
		return SerializedClone.CreateAsync(this);
	}
}
