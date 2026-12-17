using System.ComponentModel.DataAnnotations;

namespace CCC.Touch.DomainObjects.Authentication;

public enum AuthenticationResultCode
{
	[Display(Description = "Success")]
	Success,
	[Display(Description = "Invalid user name or password.")]
	InvalidUsernameOrPassword,
	[Display(Description = "Invalid user name or password.")]
	InvalidPassword,
	[Display(Description = "User access has been disabled.")]
	UserIsDisabled,
	[Display(Description = "User access has been disabled.")]
	UserIsDisabledBySystem,
	[Display(Description = "Account is locked out.")]
	AccountLockedOut,
	[Display(Description = "Access denied.")]
	NoPermissions,
	[Display(Description = "Login not configured to use this app.")]
	UnsupportedApplication,
	[Display(Description = "Credentials missing.")]
	CachedCredentialsMissing,
	[Display(Description = "Credentials expired.")]
	CachedCredentialsExpired,
	[Display(Description = "User must be an estimator to login.")]
	UserIsNotAnEstimator,
	[Display(Description = "Unknown error.")]
	UnknownError,
	[Display(Description = "Invalid repair facility definition.")]
	NoLocationsProperlySetup,
	[Display(Description = "App version unsupported, please update.")]
	ApplicationOutdated,
	[Display(Description = "Comp-Est login not supported.")]
	CompEstLogin
}
