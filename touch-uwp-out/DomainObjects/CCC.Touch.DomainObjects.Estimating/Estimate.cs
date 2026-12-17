using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.DomainObjects.Estimating.Totals;
using CCC.Touch.DomainObjects.Profiles;
using CCC.Touch.Framework.Extensions;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class Estimate
{
	public EstimateProperties Properties = new EstimateProperties();

	public string VehicleOptions { get; set; }

	public DatabaseInfo DatabaseInfo { get; set; }

	public short EstimateId { get; set; }

	public EstimateType EstimateType => (EstimateType)EstimateId;

	public EstimateState EstimateState { get; set; }

	public string SoftwareSerialNumber { get; set; }

	public UnitType UnitType { get; set; }

	public int NoOfAftermarketPart { get; set; }

	public int NoOfRecycledPart { get; set; }

	public decimal ClearCoatTotal { get; set; }

	public bool EstimateWritten { get; set; }

	public bool UseLockEstimator { get; set; }

	public bool EstimateChanged { get; set; }

	public bool TotalNeedRecalculate { get; set; }

	public bool NewCopyOfEstimate { get; set; }

	public bool OverClearCoatCap { get; set; }

	public bool ClearCoatReachedBefore { get; set; }

	public int NoOfOptionalOEMPart { get; set; }

	public int NoOfReconditionedPart { get; set; }

	public bool ApplyBettermentCredit { get; set; }

	public bool ApplyDeductibleCredit { get; set; }

	public bool HasNewFormatId { get; set; }

	public long? PartRequestId { get; set; }

	public string PartRequestZipCode { get; set; }

	public List<IEstimateLine> Lines { get; set; }

	public List<EstimateOtherCharge> OtherCharges { get; set; }

	public EstimateTotals Totals { get; set; }

	public EstimateCalculation Calculations { get; set; }

	public DateTime? CreateDateTime { get; set; }

	public DateTime? CreateDateTimeUtc { get; set; }

	public EstimateLaborChargeByOperationCollection OperationLaborCharges { get; set; }

	public List<EstimateManagementReportInfo> ManagementReportInfoCollection { get; set; }

	public EstimateEstimatorContact Estimator { get; set; }

	public DisclaimerTextProfileElementCollection DisclaimerCollection { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public Estimate()
	{
		HasNewFormatId = true;
		ClientID = Guid.NewGuid();
		EstimateState = EstimateState.NONE;
		Lines = new List<IEstimateLine>();
		OtherCharges = new List<EstimateOtherCharge>();
		Totals = new EstimateTotals();
		Calculations = new EstimateCalculation();
		OperationLaborCharges = new EstimateLaborChargeByOperationCollection();
		ManagementReportInfoCollection = new List<EstimateManagementReportInfo>();
		DatabaseInfo = new DatabaseInfo();
		DisclaimerCollection = new DisclaimerTextProfileElementCollection();
	}

	public Estimate ShallowClone()
	{
		Estimate newEstimate = (Estimate)MemberwiseClone();
		newEstimate.HasNewFormatId = true;
		newEstimate.ClientID = Guid.NewGuid();
		newEstimate.EstimateState = EstimateState.NONE;
		newEstimate.Calculations = Calculations.Clone();
		newEstimate.DatabaseInfo = DatabaseInfo.Clone();
		newEstimate.Properties = new EstimateProperties();
		newEstimate.Properties.Set(Properties);
		if (Estimator != null)
		{
			newEstimate.Estimator = Estimator.Clone();
		}
		newEstimate.Totals = new EstimateTotals();
		newEstimate.Lines = new List<IEstimateLine>();
		newEstimate.OperationLaborCharges = new EstimateLaborChargeByOperationCollection();
		newEstimate.ManagementReportInfoCollection = new List<EstimateManagementReportInfo>();
		newEstimate.DisclaimerCollection = new DisclaimerTextProfileElementCollection();
		newEstimate.OtherCharges = new List<EstimateOtherCharge>();
		IEnumerableExtensions.ForEach(OtherCharges, (EstimateOtherCharge x) =>
		{
			newEstimate.OtherCharges.Add(x.Clone());
		});
		return newEstimate;
	}
}
