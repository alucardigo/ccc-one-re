using System.Runtime.Serialization;
using CCC.Touch.Framework.Xml;

namespace CCC.Touch.DomainObjects.Engine;

[DataContract(Name = "LINESTATUS")]
public enum LineStatus
{
	[DataMember(Name = "VALIDLINE")]
	[XmlEnumSerialization("VALIDLINE")]
	ValidLine,
	[DataMember(Name = "BETWEENADDONANDPARTLINES")]
	[XmlEnumSerialization("BETWEENADDONANDPARTLINES")]
	BetweenAddOnAndPartLines,
	[DataMember(Name = "GROUPEXISTS")]
	[XmlEnumSerialization("GROUPEXISTS")]
	GroupExists,
	[DataMember(Name = "GROUPDOESNTEXIST")]
	[XmlEnumSerialization("GROUPDOESNTEXIST")]
	GroupDoesNotExist,
	[DataMember(Name = "CANNOTDELETEHEADER")]
	[XmlEnumSerialization("CANNOTDELETEHEADER")]
	CannotDeleteHeader,
	[DataMember(Name = "CANNOTDELETEADDONLINE")]
	[XmlEnumSerialization("CANNOTDELETEADDONLINE")]
	CannotDeleteAddOnLine,
	[DataMember(Name = "WOULDBEHANDLEDBYLOGIC")]
	[XmlEnumSerialization("WOULDBEHANDLEDBYLOGIC")]
	WouldBeHandledByLogic,
	[DataMember(Name = "INVALIDINSERTPOSITION")]
	[XmlEnumSerialization("INVALIDINSERTPOSITION")]
	InvalidInsertPosition,
	[DataMember(Name = "INVALIDGROUP")]
	[XmlEnumSerialization("INVALIDGROUP")]
	InvalidGroup
}
