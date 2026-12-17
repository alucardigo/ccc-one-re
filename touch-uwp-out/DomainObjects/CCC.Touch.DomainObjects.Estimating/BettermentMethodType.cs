using System;

namespace CCC.Touch.DomainObjects.Estimating;

[Flags]
public enum BettermentMethodType
{
	None = 0,
	PartPrice = 1,
	PaintLabor = 2,
	NoPaintLabor = 4
}
