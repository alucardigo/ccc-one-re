using System;
using System.Collections.Generic;
using System.Runtime.Serialization;
using CCC.Touch.DomainObjects.Worker;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Labor;

[DataContract(Name = "la")]
public sealed class LaborAssignment
{
	private string _comments;

	[DataMember(Name = "id")]
	public long? Id { get; set; }

	[DataMember(Name = "wi")]
	public long WorkfileId { get; set; }

	[DataMember(Name = "w")]
	public AbstractWorker AbstractWorker { get; set; }

	[DataMember(Name = "d")]
	public DateTime CreatedDateTime { get; set; }

	[DataMember(Name = "c")]
	public string Comments
	{
		get
		{
			return _comments;
		}
		set
		{
			Guard.AssertIsValidString("Comments", value, 0, 500, isNullValid: true);
			_comments = value;
		}
	}

	[DataMember(Name = "i")]
	public List<LaborAssignmentItem> Items { get; set; }

	public LaborAssignment()
	{
		Items = new List<LaborAssignmentItem>();
	}
}
