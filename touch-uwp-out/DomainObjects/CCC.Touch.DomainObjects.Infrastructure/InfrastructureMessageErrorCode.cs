using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Infrastructure;

public enum InfrastructureMessageErrorCode
{
	[Display(ShortName = "OAM_ERR 100", Description = "General Error")]
	OamGeneralError,
	[Display(ShortName = "OAM_ERR 101", Description = "Invalid username or password.")]
	OamInvalidUser,
	[Display(ShortName = "OAM_ERR 102", Description = "Access Denied.")]
	OamDeactivatedUser,
	[Display(ShortName = "OAM_ERR 103", Description = "Invalid username or password.")]
	OamIncorrectPassword,
	[Display(ShortName = "OAM_ERR 115", Description = "Access Denied.")]
	OamUnauthorizedAccess,
	[Display(ShortName = "OAM_ERR 113", Description = "Account has been locked out.")]
	OamAccountLockedOut,
	[Display(ShortName = "OAM_ERR 111", Description = "Password has expired.")]
	OamPasswordExpired,
	[Display(ShortName = "OAM_ERR 112", Description = "Password has expired.")]
	OamPasswordReset,
	[Display(ShortName = "OAM_ERR 200", Description = "General Error.")]
	OamUnknownError,
	[Display(ShortName = "IDM-001", Description = "Invalid username or password.")]
	UserNotFound,
	[Display(ShortName = "IDM-002", Description = "General Error.")]
	EnrichmentError,
	[Display(ShortName = "IDM-003", Description = "Max User Limit Reached.")]
	UserLimitReached,
	[Display(ShortName = "IDM-004", Description = "Access Denied.")]
	MissingContract,
	[Display(ShortName = "IDM-005", Description = "Password does not meet format requirements.")]
	InvalidPasswordLength,
	[Display(ShortName = "IDM-006", Description = "Access Denied.")]
	CannotAdministerOtherCompanyUsers,
	[Display(ShortName = "IDM-007", Description = "Invalid invitation. Please verify the invitation key and access code were entered correctly.")]
	InvalidInvitationKeyCodeCombination,
	[Display(ShortName = "IDM-008", Description = "The invitation code used has expired.")]
	InvitationCodeExpired,
	[Display(ShortName = "IDM-009", Description = "Username is already in use, please choose another.")]
	DuplicateUser,
	[Display(ShortName = "IDM-010", Description = "Password does not meet format requirements.")]
	InvalidPasswordFormat,
	[Display(ShortName = "IDM-011", Description = "New password must be different than the last 2 passwords used.")]
	PasswordMatchesHistory,
	[Display(ShortName = "IDM-012", Description = "Invalid username or password.")]
	InvalidPasswordMatch,
	[Display(ShortName = "IDM-013", Description = "Username is already in use, please choose another.")]
	UserUnavailable,
	[Display(ShortName = "IDM-014", Description = "General Error.")]
	IdMappingError,
	[Display(ShortName = "IDM-015", Description = "Access Denied.")]
	UserInactivatedError,
	[Display(ShortName = "IDM-016", Description = "Max User Limit Reached.")]
	MaxUserCountZero,
	[Display(ShortName = "IDM-018", Description = "User agreement is incomplete.")]
	IncompleteUserAgreement,
	[Display(ShortName = "IDM-099", Description = "General Error.")]
	SystemError
}
