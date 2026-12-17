using System;

namespace CCC.Touch.DomainObjects.Messaging;

public sealed class ErrorReport
{
	public string MachineName { get; set; }

	public string UserIdentifier { get; set; }

	public string Message { get; set; }

	public string IpAddress { get; set; }

	public string OsVersion { get; set; }

	public string ApplicationVersion { get; set; }

	public DateTime? ApplicationStartTime { get; set; }
}
