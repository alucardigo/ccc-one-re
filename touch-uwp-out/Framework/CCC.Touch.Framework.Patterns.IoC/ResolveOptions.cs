namespace CCC.Touch.Framework.Patterns.IoC;

public sealed class ResolveOptions
{
	private static readonly ResolveOptions _default = new ResolveOptions();

	private static readonly ResolveOptions _failNameNotFoundOnly = new ResolveOptions
	{
		NamedResolutionFailureAction = NamedResolutionFailureActions.Fail,
		UnregisteredResolutionAction = UnregisteredResolutionActions.AttemptResolve
	};

	private static readonly ResolveOptions _failUnregisteredAndNameNotFound = new ResolveOptions
	{
		NamedResolutionFailureAction = NamedResolutionFailureActions.Fail,
		UnregisteredResolutionAction = UnregisteredResolutionActions.Fail
	};

	private static readonly ResolveOptions _failUnregisteredOnly = new ResolveOptions
	{
		NamedResolutionFailureAction = NamedResolutionFailureActions.AttemptUnnamedResolution,
		UnregisteredResolutionAction = UnregisteredResolutionActions.Fail
	};

	private NamedResolutionFailureActions _namedResolutionFailureAction = NamedResolutionFailureActions.Fail;

	private UnregisteredResolutionActions _unregisteredResolutionAction;

	public static ResolveOptions Default => _default;

	public static ResolveOptions FailNameNotFoundOnly => _failNameNotFoundOnly;

	public static ResolveOptions FailUnregisteredAndNameNotFound => _failUnregisteredAndNameNotFound;

	public static ResolveOptions FailUnregisteredOnly => _failUnregisteredOnly;

	public NamedResolutionFailureActions NamedResolutionFailureAction
	{
		get
		{
			return _namedResolutionFailureAction;
		}
		set
		{
			_namedResolutionFailureAction = value;
		}
	}

	public UnregisteredResolutionActions UnregisteredResolutionAction
	{
		get
		{
			return _unregisteredResolutionAction;
		}
		set
		{
			_unregisteredResolutionAction = value;
		}
	}
}
