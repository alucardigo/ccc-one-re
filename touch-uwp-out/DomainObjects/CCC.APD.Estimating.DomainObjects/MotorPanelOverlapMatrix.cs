using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.APD.Estimating.DomainObjects;

[DataContract]
public sealed class MotorPanelOverlapMatrix
{
	private short _indexX;

	private string _indexYCommaSeparated;

	private HashSet<short> _indexYSet;

	[DataMember(Name = "x")]
	public short IndexX
	{
		get
		{
			return _indexX;
		}
		set
		{
			_indexX = value;
		}
	}

	[DataMember(Name = "yl")]
	public string IndexYCommaSeparated
	{
		get
		{
			return _indexYCommaSeparated;
		}
		set
		{
			Guard.AssertIsValidString("IndexYCommaSeparated", value, 0, null, isNullValid: true);
			_indexYCommaSeparated = value;
		}
	}

	public bool IndexYExists(short indexY)
	{
		if (_indexYSet == null)
		{
			List<short> collection = (_indexYCommaSeparated ?? string.Empty).Split(new string[1] { "," }, StringSplitOptions.RemoveEmptyEntries).Select(short.Parse).ToList();
			_indexYSet = new HashSet<short>(collection);
		}
		return _indexYSet.Contains(indexY);
	}
}
