namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorPartPrimaryKey
{
	public string Key => $"{GroupID}-{GroupOrder}-{SubGroupID}-{SubGroupOrder}-{PartOrder}-{ComponentID}-{AttachmentID}-{LocationID}-{PositionID}";

	public string GscalpKey => $"{GroupID}-{SubGroupID}-{ComponentID}-{AttachmentID}-{LocationID}-{PositionID}";

	public short GroupID { get; set; }

	public short GroupOrder { get; set; }

	public short SubGroupID { get; set; }

	public short SubGroupOrder { get; set; }

	public short PartOrder { get; set; }

	public short ComponentID { get; set; }

	public short? AttachmentID { get; set; }

	public char? LocationID { get; set; }

	public char? PositionID { get; set; }
}
