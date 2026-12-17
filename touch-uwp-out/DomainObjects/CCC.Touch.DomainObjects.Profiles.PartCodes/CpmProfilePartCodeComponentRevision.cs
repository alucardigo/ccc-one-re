using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Profiles.PartCodes;

public class CpmProfilePartCodeComponentRevision
{
	public int ProfileId { get; set; }

	public DateTime ClientLastUpdate { get; set; }

	public string ReferenceId { get; set; }

	public List<CpmProfilePartCode> CpmProfilePartCodeList { get; set; }
}
