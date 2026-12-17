using CCC.Touch.Estimating.Views.Workfile.Sections.Contacts;
using CCC.Touch.Framework.Diagnostics;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Messages;

public sealed class InsuranceDataLoadedMessage : AsyncMessageBase
{
	public IInsuranceDataProvider InsuranceData { get; private set; }

	public InsuranceDataLoadedMessage(object sender, IInsuranceDataProvider insuranceData)
		: base(sender)
	{
		Guard.RequireIsNotNull(insuranceData, "insuranceData");
		InsuranceData = insuranceData;
	}
}
