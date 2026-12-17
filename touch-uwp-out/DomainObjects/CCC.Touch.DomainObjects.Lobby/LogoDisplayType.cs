using System;

namespace CCC.Touch.DomainObjects.Lobby;

[Flags]
public enum LogoDisplayType
{
	Text = 1,
	Logo = 2,
	LogoAndText = Text | Logo
}
