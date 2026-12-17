using System.Collections.Generic;
using CCC.Touch.DomainObjects.Parts;
using CCC.Touch.Framework.Patterns.Messaging;

namespace CCC.Touch.Estimating.Services.Messages;

public class SupplementalMotorPartsUpdatedMessage : AsyncMessageBase
{
	public List<SupplementalMotorPart> SupplementalMotorParts { get; set; }

	public SupplementalMotorPartsUpdatedMessage(object sender, List<SupplementalMotorPart> supplementalMotorParts)
		: base(sender)
	{
		SupplementalMotorParts = supplementalMotorParts;
	}
}
