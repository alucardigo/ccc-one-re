namespace CCC.Touch.DomainObjects.Engine;

public interface IStdDBLine
{
	void CheckPropertyData(IEstimateLineProperty lineProperty, bool createOne);

	bool Exists(IEstimateLineProperty lineProperty);

	bool IsPriceIncluded();

	bool IsPaintIncluded();

	bool IsLaborIncluded();

	void ResetDirtyFlag();

	bool IsDataDirty();

	object Clone();
}
