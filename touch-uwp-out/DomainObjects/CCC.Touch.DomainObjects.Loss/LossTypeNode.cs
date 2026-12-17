using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Loss;

public class LossTypeNode
{
	public LossType LossType { get; set; }

	public string Code { get; private set; }

	public string Description { get; set; }

	public string Category { get; set; }

	public LossTypeNode(string code)
	{
		Code = code;
	}

	public LossTypeNode()
	{
		LossType = LossType.Unknown;
	}

	public LossTypeNode(string code, string description, string category)
	{
		Code = code;
		Description = description;
		Category = category;
	}

	public LossTypeNode(LossType lossType)
	{
		LossType = lossType;
		if (lossType != LossType.Unknown)
		{
			Code = lossType.GetXmlSerializationAttributeValue();
			Description = lossType.GetDisplayName();
			Category = lossType.GetDisplayName();
		}
	}

	public override bool Equals(object obj)
	{
		if (!(obj is LossTypeNode lossTypeNode))
		{
			return false;
		}
		if (LossType == lossTypeNode.LossType && Code == lossTypeNode.Code && Description == lossTypeNode.Description)
		{
			return Category == lossTypeNode.Category;
		}
		return false;
	}

	public override int GetHashCode()
	{
		return (((17 * 31 + LossType.GetHashCode()) * 31 + (Code ?? string.Empty).GetHashCode()) * 31 + (Description ?? string.Empty).GetHashCode()) * 31 + (Category ?? string.Empty).GetHashCode();
	}
}
