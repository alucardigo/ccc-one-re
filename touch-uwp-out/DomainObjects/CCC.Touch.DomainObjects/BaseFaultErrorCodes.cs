namespace CCC.Touch.DomainObjects;

public static class BaseFaultErrorCodes
{
	public sealed class IdMErrorCodes
	{
		public const string UserNotFound = "IDM-001";

		public const string EnrichmentError = "IDM-002";

		public const string UserLimitReached = "IDM-003";

		public const string MissingContract = "IDM-004";

		public const string InvalidPasswordLength = "IDM-005";

		public const string CannotAdministerOtherCompanyUsers = "IDM-006";

		public const string InvalidInvitationKeyCodeCombination = "IDM-007";

		public const string InvitationCodeExpired = "IDM-008";

		public const string DuplicateUser = "IDM-009";

		public const string InvalidPasswordFormat = "IDM-010";

		public const string PasswordMatchesHistory = "IDM-011";

		public const string InvalidPasswordMatch = "IDM-012";

		public const string UserUnavailable = "IDM-013";

		public const string IDMappingError = "IDM-014";

		public const string UserInactivatedError = "IDM-015";

		public const string MaxUserCountZero = "IDM-016";

		public const string IncompleteUserAgreement = "IDM-018";

		public const string SystemError = "IDM-099";
	}

	public sealed class OamErrorCodes
	{
		public const string GeneralError = "OAM_ERR 100";

		public const string InvalidUser = "OAM_ERR 101";

		public const string DeactivatedUser = "OAM_ERR 102";

		public const string IncorrectPassword = "OAM_ERR 103";

		public const string UnauthorizedAccess = "OAM_ERR 115";

		public const string AccountLockedOut = "OAM_ERR 113";

		public const string PasswordExpired = "OAM_ERR 111";

		public const string PasswordReset = "OAM_ERR 112";

		public const string UnknownError = "OAM_ERR 200";
	}

	public const string ErrorCodeRegexPattern = "[A-Z]{3,4}(_[A-Z]{1,4})?_ERR{1}( |_)[0-9]{3,4}";
}
