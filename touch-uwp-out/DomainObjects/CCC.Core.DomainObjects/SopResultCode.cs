using System.ComponentModel.DataAnnotations;

namespace CCC.Core.DomainObjects;

public enum SopResultCode
{
	Success,
	[Display(Name = "Draft Already Exists", Description = "A draft version already exists. Please delete the existing draft and try again.")]
	DraftAlreadyExists
}
