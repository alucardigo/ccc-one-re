using System;
using System.Linq;
using CCC.Touch.Framework.Extensions;

namespace CCC.Core.DomainObjects;

public class SopSearchCriteria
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

	public string SortBy { get; set; }

	public bool Descending { get; set; }

	public int RepairerId { get; set; }

	public SopSortColumn SortColumn
	{
		get
		{
			if (string.IsNullOrEmpty(SortBy))
			{
				return SopSortColumn.SopStatusId;
			}
			return Enum.GetValues(typeof(SopSortColumn)).Cast<SopSortColumn>().SingleOrDefault((SopSortColumn sopSortColumn) => SortBy.ToLower() == sopSortColumn.GetDisplayDescription().ToLower());
		}
	}
}
