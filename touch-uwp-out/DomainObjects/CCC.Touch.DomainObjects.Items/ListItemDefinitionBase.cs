using CCC.Touch.Framework.Diagnostics;

namespace CCC.Touch.DomainObjects.Items;

public abstract class ListItemDefinitionBase<T> where T : struct
{
	private string _name;

	public virtual T? Id { get; set; }

	public virtual string Name
	{
		get
		{
			return _name;
		}
		set
		{
			Guard.RequireIsNotNull("Name", value);
			_name = value.SafeTrim();
		}
	}

	public virtual int? Sequence { get; set; }

	public virtual bool IsActive { get; set; }
}
