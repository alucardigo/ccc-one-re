using System;
using System.Linq;
using CCC.Touch.Framework.Extensions;

namespace CCC.Core.DomainObjects;

public class SopRegionSearchCriteria
{
	public const int DefaultPageSize = 10;

	public const int DefaultPageNumber = 1;

	private int _pageNumber;

	private int _pageSize;

	public int? PageNumber
	{
		get
		{
			return _pageNumber;
		}
		set
		{
			_pageNumber = ((!value.HasValue || value.Value <= 0) ? 1 : value.Value);
		}
	}

	public int? PageSize
	{
		get
		{
			return _pageSize;
		}
		set
		{
			_pageSize = ((value.HasValue && value.Value > 0) ? value.Value : 10);
		}
	}

	public int RepairerId { get; set; }

	public string SortBy { get; set; }

	public bool Descending { get; set; }

	public SopRegionSortColumn SortColumn => Enum.GetValues(typeof(SopRegionSortColumn)).Cast<SopRegionSortColumn>().SingleOrDefault((SopRegionSortColumn sopRegionSortColumn) => SortBy.ToLower() == sopRegionSortColumn.GetDisplayDescription().ToLower());

	public SopRegionSearchCriteria(int? pageNumber = 1, string sortBy = "name", bool descending = true)
	{
		PageNumber = pageNumber;
		SortBy = sortBy;
		Descending = descending;
		PageSize = 10;
	}
}
