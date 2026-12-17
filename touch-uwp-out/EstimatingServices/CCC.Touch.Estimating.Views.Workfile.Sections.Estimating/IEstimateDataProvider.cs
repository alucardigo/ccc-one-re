namespace CCC.Touch.Estimating.Views.Workfile.Sections.Estimating;

public interface IEstimateDataProvider
{
	bool AdvisorExist { get; }

	decimal? EstimateGrossAmount { get; }

	string EstimateVersion { get; }

	bool FrameSheetExist { get; }

	bool IsEstimateLocked { get; }

	short? AdvisorSequenceNumber { get; }

	bool IsChanged { get; }
}
