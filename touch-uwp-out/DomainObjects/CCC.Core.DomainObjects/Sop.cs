using System;
using System.Collections.Generic;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Core.DomainObjects;

public sealed class Sop
{
	private string _notes;

	public int Id { get; set; }

	public int RepairerId { get; set; }

	public short Version { get; set; }

	public short SopTemplateId { get; set; }

	public SopStatus Status { get; set; }

	public int ModifiedUserId { get; set; }

	public string ModifiedUserName { get; set; }

	public string Notes
	{
		get
		{
			return _notes;
		}
		set
		{
			Guard.AssertIsValidString("Notes", value, 0, 300, isNullValid: true);
			_notes = value;
		}
	}

	public DateTime CreatedDateTime { get; set; }

	public DateTime? PublishedDateTime { get; set; }

	public int TotalItems { get; set; }

	public List<SopItem> Items { get; set; }

	public List<SopPhase> Phases { get; set; }

	public Sop()
	{
		Items = new List<SopItem>();
		Phases = new List<SopPhase>();
	}
}
