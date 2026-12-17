using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Options;

[GeneratedCode("xsd", "2.0.50727.3038")]
[DebuggerStepThrough]
[XmlType(AnonymousType = true, Namespace = "http://www.cccis.com/Pathways/Workfile")]
public class VehAdDamageManagerVehAdDamage
{
	private string nameField;

	private bool damageIsOnField;

	public string Name
	{
		get
		{
			return nameField;
		}
		set
		{
			nameField = value;
		}
	}

	[DefaultValue(false)]
	public bool DamageIsOn
	{
		get
		{
			return damageIsOnField;
		}
		set
		{
			damageIsOnField = value;
		}
	}

	public VehAdDamageManagerVehAdDamage()
	{
		damageIsOnField = false;
	}
}
