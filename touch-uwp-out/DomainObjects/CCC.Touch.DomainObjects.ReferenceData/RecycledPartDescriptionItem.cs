using System.Runtime.Serialization;
using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.ReferenceData;

[DataContract]
public sealed class RecycledPartDescriptionItem
{
	private string _description;

	[DataMember(Name = "p")]
	public short Pnc { get; set; }

	[DataMember(Name = "d")]
	public string Description
	{
		get
		{
			return _description;
		}
		set
		{
			Guard.AssertIsValidString("Description", value, 1, 44, isNullValid: true);
			_description = value;
		}
	}
}
