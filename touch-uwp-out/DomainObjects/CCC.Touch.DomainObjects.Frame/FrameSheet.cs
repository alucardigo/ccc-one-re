using System;

namespace CCC.Touch.DomainObjects.Frame;

public sealed class FrameSheet
{
	private decimal _amountApplied;

	private decimal? _cosmeticHours;

	private decimal? _alignOpeningHours;

	private decimal? _riHours;

	private decimal? _setupHours;

	public decimal? AlignOpeningHours
	{
		get
		{
			return _alignOpeningHours;
		}
		set
		{
			_alignOpeningHours = value;
			if (_alignOpeningHours.HasValue)
			{
				_alignOpeningHours = Math.Round(_alignOpeningHours.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public decimal AmountApplied
	{
		get
		{
			return _amountApplied;
		}
		set
		{
			_amountApplied = Math.Round(value * 1.00m, 2, MidpointRounding.AwayFromZero);
		}
	}

	public decimal? CosmeticHours
	{
		get
		{
			return _cosmeticHours;
		}
		set
		{
			_cosmeticHours = value;
			if (_cosmeticHours.HasValue)
			{
				_cosmeticHours = Math.Round(_cosmeticHours.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public FrameSheetDimensionalCorrectionCollection DimensionalCorrections { get; set; }

	public bool DoNotUpdateAmtApplied { get; set; }

	public string FootNote { get; set; }

	public int? FootNoteId { get; set; }

	public int? FrameLineEntryNumber { get; set; }

	public string FrameNote { get; set; }

	public decimal? RiHours
	{
		get
		{
			return _riHours;
		}
		set
		{
			_riHours = value;
			if (_riHours.HasValue)
			{
				_riHours = Math.Round(_riHours.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public decimal? SetupHours
	{
		get
		{
			return _setupHours;
		}
		set
		{
			_setupHours = value;
			if (_setupHours.HasValue)
			{
				_setupHours = Math.Round(_setupHours.Value * 1.0m, 1, MidpointRounding.AwayFromZero);
			}
		}
	}

	public FrameSheet()
	{
		DimensionalCorrections = new FrameSheetDimensionalCorrectionCollection();
	}
}
