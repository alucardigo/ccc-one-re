using System.Collections.Generic;
using System.Linq;
using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects;

[DataContract]
public class OecVehicleMap
{
	[DataContract]
	public class OecMakeModel
	{
		private string _oecMakeName;

		private string _oecModelName;

		[DataMember(Name = "id")]
		public int Id { get; set; }

		[DataMember(Name = "oma")]
		public string OecMakeName
		{
			get
			{
				return _oecMakeName;
			}
			set
			{
				Guard.AssertIsValidString("OecVehicleMap.OecMakeModel.OecMakeName", value, 1, 50);
				_oecMakeName = value;
			}
		}

		[DataMember(Name = "omo")]
		public string OecModelName
		{
			get
			{
				return _oecModelName;
			}
			set
			{
				Guard.AssertIsValidString("OecVehicleMap.OecMakeModel.OecModelName", value, 1, 100);
				_oecModelName = value;
			}
		}
	}

	[DataContract]
	public class CccMakeModel
	{
		private string _cccMakeName;

		private string _cccModelName;

		[DataMember(Name = "oid")]
		public int OecId { get; set; }

		[DataMember(Name = "cma")]
		public string CCCMakeName
		{
			get
			{
				return _cccMakeName;
			}
			set
			{
				Guard.AssertIsValidString("OecVehicleMap.OecMakeModel.CCCMakeName", value, 1, 50);
				_cccMakeName = value;
			}
		}

		[DataMember(Name = "cmo")]
		public string CCCModelName
		{
			get
			{
				return _cccModelName;
			}
			set
			{
				Guard.AssertIsValidString("OecVehicleMap.OecMakeModel.CCCModelName", value, 1, 100);
				_cccModelName = value;
			}
		}
	}

	[DataMember(Name = "ov")]
	public List<OecMakeModel> OecVehicles { get; set; }

	[DataMember(Name = "cv")]
	public List<CccMakeModel> CccVehicles { get; set; }

	public OecVehicleMap()
	{
		OecVehicles = new List<OecMakeModel>();
		CccVehicles = new List<CccMakeModel>();
	}

	public bool TryGetOecMakeModel(string cccMake, string cccModel, out OecMakeModel oecMakeModel)
	{
		Guard.RequireIsNotNullOrEmpty(cccMake, "cccMake is required!");
		Guard.RequireIsNotNullOrEmpty(cccModel, "cccModel is required!");
		oecMakeModel = null;
		CccMakeModel cccItem = CccVehicles.FirstOrDefault((CccMakeModel i) => i.CCCMakeName.ToUpper().StartsWith(cccMake.ToUpper()) && i.CCCModelName.ToUpper() == cccModel.ToUpper());
		if (cccItem == null)
		{
			return false;
		}
		oecMakeModel = OecVehicles.First((OecMakeModel i) => i.Id == cccItem.OecId);
		return true;
	}
}
