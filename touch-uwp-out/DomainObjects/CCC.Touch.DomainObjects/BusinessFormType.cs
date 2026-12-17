using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects;

public enum BusinessFormType : byte
{
	Corporation = 1,
	Partnership,
	[Display(Description = "Sole Proprietorship")]
	SoleProprietorship
}
