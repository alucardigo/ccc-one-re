namespace CCC.APD.Estimating.DomainObjects;

public static class MotorPartConstants
{
	public sealed class PartClassification
	{
		public const string CoreCharge = "C";
	}

	public sealed class ComponentClassification
	{
		public const string Mechanical = "M";

		public const string Structural = "S";
	}

	public sealed class Group
	{
		public const short InformationLabels = 1069;

		public const short PaintIdentification = 1078;

		public const short MiscellaneousOperations = 9001;

		public const short RecycledAssemblies = 9002;

		public const short VehicleDiagnostics = 9004;
	}

	public sealed class SubGroup
	{
		public const short DiagnosticOperations = 9104;
	}

	public const string DefaultEmptyValue = "-";
}
