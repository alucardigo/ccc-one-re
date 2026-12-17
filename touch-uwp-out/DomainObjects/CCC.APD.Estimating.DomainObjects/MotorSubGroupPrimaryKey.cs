namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorSubGroupPrimaryKey
{
	public string Key => $"{GroupID}-{GroupOrder}-{SubGroupID}-{SubGroupOrder}";

	public short GroupID { get; set; }

	public short GroupOrder { get; set; }

	public short SubGroupID { get; set; }

	public short SubGroupOrder { get; set; }
}
