using System;

namespace CCC.Touch.Framework;

public class CCCException : Exception
{
	private readonly Guid _guid = Guid.NewGuid();

	public Guid Guid => _guid;

	public CCCException(string message)
		: base(message)
	{
	}

	public CCCException(string message, Exception innerException)
		: base(message, innerException)
	{
		if (innerException is CCCException ex)
		{
			_guid = ex.Guid;
		}
	}
}
