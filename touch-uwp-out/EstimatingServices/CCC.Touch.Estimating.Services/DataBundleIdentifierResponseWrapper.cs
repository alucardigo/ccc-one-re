using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects;

namespace CCC.Touch.Estimating.Services;

public sealed class DataBundleIdentifierResponseWrapper
{
	public DateTime RequestedDateTime { get; set; }

	public List<IDataBundleIdentifier> DataBundleIdentifiers { get; set; }
}
