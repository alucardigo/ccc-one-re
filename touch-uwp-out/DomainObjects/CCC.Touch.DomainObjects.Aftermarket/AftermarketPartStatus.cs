using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Aftermarket;

public sealed class AftermarketPartStatus
{
	public const byte AftermarketNonCertifiedId = 0;

	public const byte AftermarketCapaId = 1;

	public const byte AftermarketRecycledId = 2;

	public const byte AftermarketRemanufacturedId = 3;

	public const byte AftermarketReconditionedId = 4;

	public const byte AftermarketOptOemId = 5;

	public const byte AftermarketNwcppCertifiedId = 6;

	public const byte AftermarketMqvpCertifiedId = 7;

	public const byte AftermarketNSFPartCertifiedId = 12;

	public const byte AftermarketNSFAssemblyCertifiedId = 13;

	public const byte AftermarketKEYSIQPartId = 18;

	public const byte AftermarketKEYSIQAssemblyId = 19;

	public byte Id { get; set; }

	public AftermarketPartType AftermarketPartType { get; set; }

	public bool IsAftermarket => AftermarketPartType == AftermarketPartType.Aftermarket;

	public bool IsOptionalOEM => AftermarketPartType == AftermarketPartType.OptionalOEM;

	public bool IsReconditioned => AftermarketPartType == AftermarketPartType.Reconditioned;

	public string EstimateDescription { get; set; }

	public string SerializationDescription { get; set; }

	public AftermarketPartStatus(byte id, AftermarketPartType aftermarketPartType, string estimateDescription, string serializationDescription)
	{
		Id = id;
		AftermarketPartType = aftermarketPartType;
		Guard.AssertIsValidString("serializationDescription", serializationDescription, 1, 20, isNullValid: true);
		SerializationDescription = serializationDescription;
		Guard.AssertIsValidString("estimateDescription", estimateDescription, 1, 10, isNullValid: true);
		EstimateDescription = estimateDescription;
	}
}
