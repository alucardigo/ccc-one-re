using CCC.Touch.DomainObjects.Engine;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Estimating;

public sealed class RacegAssembly : IStdDBLine, IStdDBProperty
{
	private bool _dirty;

	private int _laborHours;

	private int _refinishHours;

	private string _description;

	private RacegLaborType? _laborType;

	public int LaborHours
	{
		get
		{
			return _laborHours;
		}
		set
		{
			if (_laborHours != value)
			{
				_laborHours = value;
				_dirty = true;
			}
		}
	}

	public int RefinishHours
	{
		get
		{
			return _refinishHours;
		}
		set
		{
			if (_refinishHours != value)
			{
				_refinishHours = value;
				_dirty = true;
			}
		}
	}

	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			if (_description != value)
			{
				_description = value;
				_dirty = true;
			}
		}
	}

	public RacegLaborType? LaborType
	{
		get
		{
			return _laborType;
		}
		set
		{
			_laborType = value;
			_dirty = true;
		}
	}

	public RacegAssembly()
	{
		_dirty = false;
	}

	public void CheckPropertyData(IEstimateLineProperty lineProperty, bool createOne)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		if (lineProperty.GetIDBPropData<RacegAssembly>() == null && createOne)
		{
			IStdDBProperty iDBPropData = new RacegAssembly();
			lineProperty.SetIDBPropData(iDBPropData);
		}
	}

	public bool Exists(IEstimateLineProperty lineProperty)
	{
		Guard.RequireIsNotNull(lineProperty, "lineProperty");
		return lineProperty.GetIDBPropData<RacegAssembly>() != null;
	}

	public bool IsPriceIncluded()
	{
		return false;
	}

	public bool IsPaintIncluded()
	{
		return false;
	}

	public bool IsLaborIncluded()
	{
		return false;
	}

	public void ResetDirtyFlag()
	{
		_dirty = false;
	}

	public bool IsDataDirty()
	{
		return _dirty;
	}

	public object Clone()
	{
		return new RacegAssembly
		{
			LaborHours = LaborHours,
			RefinishHours = RefinishHours,
			Description = Description,
			LaborType = LaborType
		};
	}

	public void CheckLineData(IEstimateLine line, bool createOne)
	{
		Guard.RequireIsNotNull(line, "line");
		if (line.GetIDBData<RacegAssembly>() == null && createOne)
		{
			IStdDBLine iDBData = new RacegAssembly();
			line.SetIDBData(iDBData);
		}
	}

	public void SetPropertyDataToLineData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		RacegAssembly iDBData = line.GetIDBData<RacegAssembly>();
		if (iDBData != null)
		{
			iDBData.LaborHours = LaborHours;
			iDBData.RefinishHours = RefinishHours;
			iDBData.Description = Description;
			iDBData.LaborType = LaborType;
		}
	}

	public void SetLineDataToPropertyData(IEstimateLine line)
	{
		Guard.RequireIsNotNull(line, "line");
		RacegAssembly iDBData = line.GetIDBData<RacegAssembly>();
		if (iDBData != null)
		{
			RefinishHours = iDBData.RefinishHours;
			LaborHours = iDBData.LaborHours;
			Description = iDBData.Description;
			LaborType = iDBData.LaborType;
		}
	}

	public void SetModifyFlagsToFalse()
	{
	}
}
