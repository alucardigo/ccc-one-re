using System;

namespace CCC.Touch.DomainObjects.Attachments;

[Flags]
public enum QueueJobState
{
	Undefined = 0,
	New = 1,
	Retry = 2,
	Dead = 4,
	Retry1 = 8,
	Retry2 = 0x10,
	Retry3 = 0x20,
	Retry4 = 0x40,
	Retry5 = 0x80
}
