using System;
using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Aftermarket;

[DataContract]
public sealed class AftermarketCarrierSupplierList
{
	private List<int> _suppliers;

	[DataMember(Name = "l")]
	public string CommaSeparatedList { get; set; }

	[IgnoreDataMember]
	public List<int> Suppliers
	{
		get
		{
			if (_suppliers == null)
			{
				_suppliers = (CommaSeparatedList ?? string.Empty).Split(new string[1] { "," }, StringSplitOptions.None).Select(int.Parse).ToList();
			}
			return _suppliers;
		}
		set
		{
			_suppliers = new List<int>();
			CommaSeparatedList = string.Empty;
			if (value != null)
			{
				_suppliers = value;
				CommaSeparatedList = string.Join(",", _suppliers);
			}
		}
	}
}
