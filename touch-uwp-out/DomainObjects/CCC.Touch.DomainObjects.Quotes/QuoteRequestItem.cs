using CCC.APD.Estimating.DomainObjects;
using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Quotes;

public class QuoteRequestItem
{
	public IEstimateLine EstimateLine { get; private set; }

	public IEstimateLineProperty EstimateLineProperties { get; private set; }

	public MotorPart MotorPart { get; private set; }

	public int Quantity { get; private set; }

	public decimal OemPartPrice
	{
		get
		{
			if (MotorPart != null)
			{
				return MotorPart.PartPrice.FromEstimatingPrice();
			}
			if (EstimateLine.MotorData != null)
			{
				return EstimateLine.MotorData.MotorPartPrice.FromEstimatingPrice();
			}
			if (EstimateLine.OriginalPartPrice <= 0)
			{
				return EstimateLine.PartPrice.FromEstimatingPrice();
			}
			return EstimateLine.OriginalPartPrice.FromEstimatingPrice();
		}
	}

	public string PartNumber
	{
		get
		{
			if (MotorPart == null)
			{
				if (!EstimateLine.OemPartNumber.IsNullOrEmpty())
				{
					return EstimateLine.OemPartNumber;
				}
				return "NOOEM";
			}
			if (!MotorPart.PartNumber.IsNullOrEmpty())
			{
				return MotorPart.PartNumber;
			}
			return "NOOEM";
		}
	}

	public string Description
	{
		get
		{
			if (MotorPart == null)
			{
				return EstimateLine.Description;
			}
			return MotorPart.Description;
		}
	}

	public decimal PartPrice
	{
		get
		{
			if (MotorPart == null)
			{
				return EstimateLine.PartPrice.FromEstimatingPrice();
			}
			return MotorPart.PartPrice.FromEstimatingPrice();
		}
	}

	public string GroupID
	{
		get
		{
			if (MotorPart == null)
			{
				if (EstimateLine.MotorData == null)
				{
					return string.Empty;
				}
				return EstimateLine.MotorData.GroupID.ToString();
			}
			return MotorPart.GroupID.ToString();
		}
	}

	public string SubGroupID
	{
		get
		{
			if (MotorPart == null)
			{
				if (EstimateLine.MotorData == null)
				{
					return string.Empty;
				}
				return EstimateLine.MotorData.SubGroupID.ToString();
			}
			return MotorPart.SubGroupID.ToString();
		}
	}

	public string PositionID
	{
		get
		{
			if (MotorPart == null)
			{
				if (EstimateLine.MotorData == null)
				{
					return string.Empty;
				}
				return EstimateLine.MotorData.PositionID.ToString();
			}
			return MotorPart.PositionID;
		}
	}

	public string LocationID
	{
		get
		{
			if (MotorPart == null)
			{
				if (EstimateLine.MotorData == null)
				{
					return string.Empty;
				}
				return EstimateLine.MotorData.LocationID.ToString();
			}
			return MotorPart.LocationID;
		}
	}

	public string AttachmentID
	{
		get
		{
			if (MotorPart == null)
			{
				if (EstimateLine.MotorData == null)
				{
					return string.Empty;
				}
				if (!EstimateLine.MotorData.AttachmentID.HasValue)
				{
					return string.Empty;
				}
				return EstimateLine.MotorData.AttachmentID.ToString();
			}
			if (!MotorPart.AttachmentID.HasValue)
			{
				return string.Empty;
			}
			return MotorPart.AttachmentID.ToString();
		}
	}

	public long ComponentID => (MotorPart != null) ? MotorPart.ComponentID : ((EstimateLine.MotorData != null) ? (EstimateLine.MotorData.ComponentID ?? 0) : 0);

	public int CCCPartNumber
	{
		get
		{
			if (MotorPart == null)
			{
				if (EstimateLine.MotorData == null)
				{
					return 0;
				}
				return EstimateLine.MotorData.PncNumber ?? 0;
			}
			return MotorPart.PNC ?? 0;
		}
	}

	public QuoteRequestItem(IEstimateLine estimateLine, int quantity)
	{
		Guard.RequireIsNotNull(estimateLine, "estimateLine");
		Guard.RequireIsNotNull(estimateLine.OemPartNumber, "estimateLine.OemPartNumber");
		EstimateLine = estimateLine;
		Quantity = quantity;
	}

	public QuoteRequestItem(IEstimateLine estimateLine, MotorPart motorPart, int quantity)
		: this(estimateLine, quantity)
	{
		Guard.RequireIsNotNull(motorPart, "motorPart");
		MotorPart = motorPart;
	}
}
