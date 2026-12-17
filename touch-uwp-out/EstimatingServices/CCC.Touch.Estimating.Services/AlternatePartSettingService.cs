using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects;
using CCC.Touch.DomainObjects.Aftermarket;
using CCC.Touch.DomainObjects.Estimating;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Estimating.Services.Messaging.PartsProcurement;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Diagnostics.Tracing;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Services;

public sealed class AlternatePartSettingService : IAlternatePartSettingService
{
	public static readonly AftermarketPartStatus NonCertified = new AftermarketPartStatus(0, AftermarketPartType.Aftermarket, null, "NONCERTIFIED");

	public static readonly AftermarketPartStatus CapaCertified = new AftermarketPartStatus(1, AftermarketPartType.Aftermarket, null, "CAPA");

	public static readonly AftermarketPartStatus Recycled = new AftermarketPartStatus(2, AftermarketPartType.Reconditioned, null, "RECYCLED");

	public static readonly AftermarketPartStatus Remanufactured = new AftermarketPartStatus(3, AftermarketPartType.Reconditioned, null, "REMANUFACTURED");

	public static readonly AftermarketPartStatus Reconditioned = new AftermarketPartStatus(4, AftermarketPartType.Reconditioned, null, "RECONDITIONED");

	public static readonly AftermarketPartStatus OptOem = new AftermarketPartStatus(5, AftermarketPartType.OptionalOEM, null, "OEM");

	public static readonly AftermarketPartStatus NwcppCertified = new AftermarketPartStatus(6, AftermarketPartType.Aftermarket, "NWCPP", "NWCPP");

	public static readonly AftermarketPartStatus MqvpCertified = new AftermarketPartStatus(7, AftermarketPartType.Aftermarket, null, "MQVP");

	public static readonly AftermarketPartStatus GcppCertified = new AftermarketPartStatus(8, AftermarketPartType.Aftermarket, null, "GCPP");

	public static readonly AftermarketPartStatus DsPart = new AftermarketPartStatus(9, AftermarketPartType.Aftermarket, "DS PART", "DS PART");

	public static readonly AftermarketPartStatus DsAssembly = new AftermarketPartStatus(10, AftermarketPartType.Aftermarket, "DS ASSY", "DS ASSY");

	public static readonly AftermarketPartStatus AqrpCertified = new AftermarketPartStatus(11, AftermarketPartType.Aftermarket, null, "AQRP-U");

	public static readonly AftermarketPartStatus NsfPart = new AftermarketPartStatus(12, AftermarketPartType.Aftermarket, "NSF", "NSF PART");

	public static readonly AftermarketPartStatus NsfAssembly = new AftermarketPartStatus(13, AftermarketPartType.Aftermarket, "NSF", "NSF ASSY");

	public static readonly AftermarketPartStatus AqrpPart = new AftermarketPartStatus(14, AftermarketPartType.Aftermarket, "AQRP", "AQRP PART");

	public static readonly AftermarketPartStatus AqrpAssembly = new AftermarketPartStatus(15, AftermarketPartType.Aftermarket, "AQRP", "AQRP ASSY");

	public static readonly AftermarketPartStatus DiamondStandardPart = new AftermarketPartStatus(16, AftermarketPartType.Aftermarket, null, "DS-PART");

	public static readonly AftermarketPartStatus DiamondStandardAssy = new AftermarketPartStatus(17, AftermarketPartType.Aftermarket, null, "DS-ASSY");

	public static readonly AftermarketPartStatus KeystoneIqPart = new AftermarketPartStatus(18, AftermarketPartType.Aftermarket, "KEYSIQ", "KEYSIQ PART");

	public static readonly AftermarketPartStatus KeystoneIqAssy = new AftermarketPartStatus(19, AftermarketPartType.Aftermarket, "KEYSIQ", "KEYSIQ ASSY");

	private static readonly AlternatePartSettingsReferenceData DefaultAlternatePartSetting = new AlternatePartSettingsReferenceData
	{
		PromoteTag1 = "NSF",
		PromoteTag2 = "DS",
		PromoteTag3 = "AQRP",
		PromoteTag4 = "CAPA",
		PromoteTag5 = "KEYSIQ"
	};

	private AlternatePartSettingsReferenceDataCollection _alternatePartSettings;

	private IContainer _container;

	public AlternatePartSettingService(IContainer container)
	{
		_container = container;
	}

	public async Task<List<string>> GetDisplayDesignations(string carrierCode, IPartDesignation designations)
	{
		await initializeAsync();
		AlternatePartSettingsReferenceData alternatePartSettingsReferenceData = null;
		if (!string.IsNullOrEmpty(carrierCode) && _alternatePartSettings != null)
		{
			KeyValuePair<string, AlternatePartSettingsReferenceData> keyValuePair = _alternatePartSettings.Dictionary.FirstOrDefault((KeyValuePair<string, AlternatePartSettingsReferenceData> keyValue) => string.Compare(keyValue.Key, carrierCode, StringComparison.CurrentCultureIgnoreCase) == 0);
			if (keyValuePair.Key != null)
			{
				alternatePartSettingsReferenceData = keyValuePair.Value;
			}
		}
		alternatePartSettingsReferenceData = alternatePartSettingsReferenceData ?? DefaultAlternatePartSetting;
		return AlternatePartDesignationUtility.GetDisplayTags(alternatePartSettingsReferenceData, designations);
	}

	public Task<EstimatePartType> GetPartType(string apsPartType, PartTypeCode partTypeCode)
	{
		if (partTypeCode == PartTypeCode.OEM)
		{
			return Task.FromResult(EstimatePartType.Oem);
		}
		return (apsPartType ?? string.Empty).ToUpper() switch
		{
			"AM" => Task.FromResult(EstimatePartType.Aftermarket), 
			"RM" => Task.FromResult(EstimatePartType.Reconditioned), 
			"RC" => Task.FromResult(EstimatePartType.Reconditioned), 
			"OD" => Task.FromResult(EstimatePartType.OptionalOem), 
			"OO" => Task.FromResult(EstimatePartType.OptionalOem), 
			"OB" => Task.FromResult(EstimatePartType.OptionalOem), 
			"RP" => Task.FromResult(EstimatePartType.Recycled), 
			_ => throw new CCCEnumSwitchException(apsPartType ?? string.Empty), 
		};
	}

	public async Task<AftermarketPartStatus> GetPartStatus(string carrierCode, string apsPartType, IPartDesignation designations)
	{
		await initializeAsync();
		AlternatePartSettingsReferenceData alternatePartSettingsReferenceData = null;
		if (!string.IsNullOrEmpty(carrierCode) && _alternatePartSettings != null)
		{
			KeyValuePair<string, AlternatePartSettingsReferenceData> keyValuePair = _alternatePartSettings.Dictionary.FirstOrDefault((KeyValuePair<string, AlternatePartSettingsReferenceData> keyValue) => string.Compare(keyValue.Key, carrierCode, StringComparison.CurrentCultureIgnoreCase) == 0);
			if (keyValuePair.Key != null)
			{
				alternatePartSettingsReferenceData = keyValuePair.Value;
			}
		}
		alternatePartSettingsReferenceData = alternatePartSettingsReferenceData ?? DefaultAlternatePartSetting;
		string lineTag = AlternatePartDesignationUtility.GetLineTag(alternatePartSettingsReferenceData, designations);
		if (!string.IsNullOrEmpty(lineTag))
		{
			switch (lineTag.ToUpper())
			{
			case "CAPA":
				return CapaCertified;
			case "NWCPP":
				return NwcppCertified;
			case "NWPP":
				return (apsPartType ?? string.Empty).ToUpper() switch
				{
					"AM" => NonCertified, 
					"RM" => Remanufactured, 
					"RC" => Reconditioned, 
					"OD" => OptOem, 
					"OO" => OptOem, 
					"OB" => OptOem, 
					_ => NonCertified, 
				};
			case "NSF":
				return NsfPart;
			case "AQRP":
				return AqrpPart;
			case "DS":
				return DiamondStandardPart;
			case "KEYSIQ":
				return KeystoneIqPart;
			}
		}
		return NonCertified;
	}

	private async Task initializeAsync()
	{
		if (_alternatePartSettings != null)
		{
			return;
		}
		await Task.Run(async () =>
		{
			try
			{
				_alternatePartSettings = await _container.Resolve<IReferenceDataService>().GetSingleOrDefaultAsync(new AlternatePartSettingsReferenceDataCollection());
			}
			catch (Exception ex)
			{
				Tracer.Error(ex);
			}
		});
	}
}
