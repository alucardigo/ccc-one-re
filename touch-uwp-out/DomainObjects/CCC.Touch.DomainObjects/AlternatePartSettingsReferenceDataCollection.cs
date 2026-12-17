using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects;

public sealed class AlternatePartSettingsReferenceDataCollection : ReferenceDataComponentDictionaryBase<string, AlternatePartSettingsReferenceData>
{
	public AlternatePartSettingsReferenceDataCollection()
	{
	}

	public AlternatePartSettingsReferenceDataCollection(IEnumerable<AlternatePartSettingsReferenceData> list, DateTime modifiedDateTime)
		: base(list, modifiedDateTime)
	{
	}
}
