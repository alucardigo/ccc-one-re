using CCC.Touch.DomainObjects.Estimating.AdditionalInfo;
using CCC.Touch.DomainObjects.Estimating.Advisor;
using CCC.Touch.DomainObjects.Estimating.Towing;
using CCC.Touch.DomainObjects.Frame;
using CCC.Touch.DomainObjects.Rules;

namespace CCC.Touch.DomainObjects.Estimating;

public class EstimateComp
{
	public string EstMgrId { get; set; }

	public short LastEstimateId { get; set; }

	public EstimateState LastEstimateState { get; set; }

	public bool DatabaseWasOpened { get; set; }

	public decimal UpdTotal { get; set; }

	public bool UpdExist { get; set; }

	public short CurrentEstimateId { get; set; }

	public short LastOutboxEstId { get; set; }

	public bool OptionChangedAfterEstimateLocked { get; set; }

	public bool PrintHoursDollars { get; set; }

	public short LastLockedEstId { get; set; }

	public short FirstRpdEstimateId { get; set; }

	public FrameSheet FrameSheet { get; set; }

	public TowingWorksheet TowingWorksheet { get; set; }

	public EstimateCollection Estimates { get; set; }

	public EstimateRules EstimateRules { get; set; }

	public bool IsOverTlThreshold { get; set; }

	public EstimateRuleSourceType EstimateRuleSourceType { get; set; }

	public EstimateSequenceType EstimateSequenceType { get; set; }

	public AdvisorReport AdvisorReport { get; set; }

	public string AdvisorXml { get; set; }

	public string AdvisorSettings { get; set; }

	public EstimateRpsSupplierData EstimateRpsSupplierData { get; set; }

	public bool? IsAdvisorRequestedOnceOnLock { get; set; }

	public string AdvisorSequenceNumber { get; set; }

	public RepairMethodBookmarkCollection RepairMethodBookmarkCollection { get; set; }

	public string EstimateReview { get; set; }

	public string CrashMessage { get; set; }

	public string Authoring { get; set; }

	public AdditionalInfoCollection AdditionalInfoCollection { get; set; }
}
