using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class RacedGroupOperationMap
{
	private short _racedGroupId;

	private string _standardOperationIdCommaSeparated;

	private List<short> _standardOperationIdList;

	private string _asaOperationIdCommaSeparated;

	private List<short> _asaOperationIdList;

	[DataMember(Name = "r")]
	public short RacedGroupId
	{
		get
		{
			return _racedGroupId;
		}
		set
		{
			Guard.AssertRange("RaceGroupId", value, 0, short.MaxValue);
			_racedGroupId = value;
		}
	}

	[DataMember(Name = "o")]
	public string StandardOperationIdCommaSeparated
	{
		get
		{
			return _standardOperationIdCommaSeparated;
		}
		set
		{
			Guard.AssertIsValidString("StandardOperationIdCommaSeparated", value, 0, null, isNullValid: true);
			_standardOperationIdCommaSeparated = value;
		}
	}

	public IEnumerable<short> StandardOperationIdList
	{
		get
		{
			if (_standardOperationIdList == null)
			{
				string text = _standardOperationIdCommaSeparated ?? string.Empty;
				_standardOperationIdList = text.Split(new string[1] { "," }, StringSplitOptions.RemoveEmptyEntries).Select(short.Parse).ToList();
			}
			return _standardOperationIdList;
		}
	}

	[DataMember(Name = "a")]
	public string AsaOperationIdCommaSeparated
	{
		get
		{
			return _asaOperationIdCommaSeparated;
		}
		set
		{
			Guard.AssertIsValidString("AsaIdCommaSeparated", value, 0, null, isNullValid: true);
			_asaOperationIdCommaSeparated = value;
		}
	}

	public IEnumerable<short> AsaOperationIdList
	{
		get
		{
			if (_asaOperationIdList == null)
			{
				string text = _asaOperationIdCommaSeparated ?? string.Empty;
				_asaOperationIdList = text.Split(new string[1] { "," }, StringSplitOptions.RemoveEmptyEntries).Select(short.Parse).ToList();
			}
			return _asaOperationIdList;
		}
	}
}
