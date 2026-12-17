using System;
using CCC.Touch.Framework.Serialization;

namespace CCC.Touch.DomainObjects.Rates;

public class RatesComp
{
	public RateStruct RateStruct { get; set; }

	public MatrixStruct MatrixStruct { get; set; }

	public RateSourceType SourceType { get; set; }

	public Guid ClientID { get; set; }

	public TrackableFlag TrackingFlag { get; set; }

	public RatesComp()
	{
		ClientID = Guid.NewGuid();
	}
}
