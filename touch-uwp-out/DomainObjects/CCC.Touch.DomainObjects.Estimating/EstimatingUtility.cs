using System.Collections.Generic;
using System.Globalization;
using System.Linq;
using CCC.Touch.Framework;
using CCC.Touch.Framework.Extensions;

namespace CCC.Touch.DomainObjects.Estimating;

public static class EstimatingUtility
{
	private static readonly EstimateType[] _initialEstimateTypes;

	public static EstimateType GetEstimateTypeFromEstimateId(short estimateId)
	{
		EstimateType result = EstimateType.Default;
		switch (estimateId)
		{
		case 10:
			result = EstimateType.UnrelatedPriorDamage;
			break;
		case 30:
			result = EstimateType.RelatedPriorDamage;
			break;
		case 40:
			result = EstimateType.TotalLoss;
			break;
		case 51:
			result = EstimateType.Estimate;
			break;
		case 100:
		case 101:
		case 102:
		case 103:
		case 104:
		case 105:
		case 106:
		case 107:
		case 108:
		case 109:
		case 110:
		case 111:
		case 112:
		case 113:
		case 114:
		case 115:
		case 116:
		case 117:
		case 118:
		case 119:
		case 120:
		case 121:
		case 122:
		case 123:
		case 124:
		case 125:
		case 126:
		case 127:
		case 128:
		case 129:
		case 130:
		case 131:
		case 132:
		case 133:
		case 134:
		case 135:
		case 136:
		case 137:
		case 138:
		case 139:
		case 140:
		case 141:
		case 142:
		case 143:
		case 144:
		case 145:
		case 146:
		case 147:
		case 148:
		case 149:
		case 150:
		case 151:
		case 152:
		case 153:
		case 154:
		case 155:
		case 156:
		case 157:
		case 158:
		case 159:
		case 160:
		case 161:
		case 162:
		case 163:
		case 164:
		case 165:
		case 166:
		case 167:
		case 168:
		case 169:
		case 170:
		case 171:
		case 172:
		case 173:
		case 174:
		case 175:
		case 176:
		case 177:
		case 178:
		case 179:
		case 180:
		case 181:
		case 182:
		case 183:
		case 184:
		case 185:
		case 186:
		case 187:
		case 188:
		case 189:
		case 190:
		case 191:
		case 192:
		case 193:
		case 194:
		case 195:
		case 196:
		case 197:
		case 198:
		case 199:
			result = EstimateType.Supplement;
			break;
		}
		return result;
	}

	public static short GetEstimateNumberFromEstimateId(short estimateId)
	{
		short result = 0;
		switch (GetEstimateTypeFromEstimateId(estimateId))
		{
		case EstimateType.Default:
		case EstimateType.Estimate:
			if (estimateId > 50)
			{
				result = (short)(estimateId - 50);
			}
			break;
		case EstimateType.Supplement:
			if (estimateId > 100)
			{
				result = (short)(estimateId - 100);
			}
			break;
		default:
			result = 0;
			break;
		}
		return result;
	}

	public static string GetEstimateShortDescription(short estimateId)
	{
		EstimateType estimateTypeFromEstimateId = GetEstimateTypeFromEstimateId(estimateId);
		short estimateNumberFromEstimateId = GetEstimateNumberFromEstimateId(estimateId);
		switch (estimateTypeFromEstimateId)
		{
		case EstimateType.Default:
		{
			string text = ((estimateNumberFromEstimateId > 1) ? "S" : "E");
			if (estimateNumberFromEstimateId <= 9)
			{
				text += "0";
			}
			return text + estimateNumberFromEstimateId;
		}
		case EstimateType.Estimate:
		{
			string text = "E";
			if (estimateNumberFromEstimateId <= 9)
			{
				text += "0";
			}
			return text + estimateNumberFromEstimateId;
		}
		case EstimateType.Supplement:
		{
			string text = "S";
			if (estimateNumberFromEstimateId <= 9)
			{
				text += "0";
			}
			return text + estimateNumberFromEstimateId;
		}
		case EstimateType.RelatedPriorDamage:
			return "RPD";
		case EstimateType.UnrelatedPriorDamage:
			return "UPD";
		case EstimateType.TotalLoss:
			return "TTL";
		default:
			throw new CCCEnumSwitchException(estimateTypeFromEstimateId);
		}
	}

	static EstimatingUtility()
	{
		_initialEstimateTypes = new List<EstimateType>
		{
			EstimateType.UnrelatedPriorDamage,
			EstimateType.RelatedPriorDamage,
			EstimateType.Estimate
		}.OrderBy((EstimateType type) => (int)type).ToArray();
	}

	public static string GetEstimateDescription(short estimateId, EstimateState estimateState)
	{
		if (estimateId > 50 && estimateId < 100)
		{
			if (estimateState >= EstimateState.COMPLETED)
			{
				short num = (short)(estimateId - 50 - 1);
				return string.Format(CultureInfo.InvariantCulture, "Estimate{0} of Record", new object[1] { (num == 0) ? "" : num.ToString(CultureInfo.InvariantCulture) });
			}
			return "Preliminary Estimate";
		}
		if (estimateId > 100)
		{
			string format = ((estimateState >= EstimateState.COMPLETED) ? "Supplement of Record {0:00}" : "Preliminary Supplement {0:00}");
			return string.Format(CultureInfo.InvariantCulture, format, new object[1] { estimateId - 100 });
		}
		if (estimateId == 40)
		{
			return "Total Loss";
		}
		return _initialEstimateTypes.FirstOrDefault((EstimateType t) => (int)t == estimateId).GetDisplayDescription();
	}
}
