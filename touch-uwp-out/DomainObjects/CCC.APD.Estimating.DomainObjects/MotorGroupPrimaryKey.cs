namespace CCC.APD.Estimating.DomainObjects;

public sealed class MotorGroupPrimaryKey
{
	public string Key => string.Format("{0}-{1}", new object[2] { GroupID, GroupOrder });

	public short GroupID { get; set; }

	public short GroupOrder { get; set; }
}
