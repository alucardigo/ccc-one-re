using System.Collections.Generic;

namespace CCC.Touch.Framework.Serialization;

public static class SerializationVersions
{
	public const short Version_1_0 = 1;

	public const short Version_1_1 = 2;

	public const short Version_3_8 = 38;

	public const short Version_3_9_5 = 46;

	public const short Version_4_1_0 = 57;

	public const short Version_4_3_0 = 60;

	public const short Version_5_0_0 = 63;

	public const short CurrentVersion = 63;

	public static readonly Dictionary<short, TouchContractResolver> ContractResolvers;

	static SerializationVersions()
	{
		ContractResolvers = new Dictionary<short, TouchContractResolver>();
		ContractResolvers.Add(1, new TouchContractResolver(1));
		ContractResolvers.Add(2, new TouchContractResolver(2));
		ContractResolvers.Add(38, new TouchContractResolver(38));
		ContractResolvers.Add(46, new TouchContractResolver(46));
		ContractResolvers.Add(57, new TouchContractResolver(57));
		ContractResolvers.Add(60, new TouchContractResolver(60));
		ContractResolvers.Add(60, new TouchContractResolver(63));
	}
}
