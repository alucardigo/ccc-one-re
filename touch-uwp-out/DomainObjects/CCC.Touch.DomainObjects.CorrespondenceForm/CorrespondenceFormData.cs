using System;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.CorrespondenceForm;

public class CorrespondenceFormData
{
	public List<CorrespondenceFormDataListItem> FieldData { get; set; }

	public DateTime? FormDataDateTime { get; set; }

	public string Identifier { get; set; }

	public bool IsComplete { get; set; }

	public string Title { get; set; }

	public CorrespondenceFormData()
	{
		FieldData = new List<CorrespondenceFormDataListItem>();
	}
}
