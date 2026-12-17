using System.Runtime.Serialization;

namespace CCC.Touch.DomainObjects.Motor;

[DataContract]
public sealed class GlassData
{
	private decimal _glassPartPrice;

	private decimal _kitPartPrice;

	private decimal _laborRate;

	private string _disclaimer;

	[DataMember(Name = "p")]
	public decimal GlassPartPrice
	{
		get
		{
			return _glassPartPrice;
		}
		set
		{
			_glassPartPrice = value;
		}
	}

	[DataMember(Name = "k")]
	public decimal KitPartPrice
	{
		get
		{
			return _kitPartPrice;
		}
		set
		{
			_kitPartPrice = value;
		}
	}

	[DataMember(Name = "l")]
	public decimal LaborRate
	{
		get
		{
			return _laborRate;
		}
		set
		{
			_laborRate = value;
		}
	}

	[DataMember(Name = "d")]
	public string Disclaimer
	{
		get
		{
			return _disclaimer;
		}
		set
		{
			_disclaimer = value;
		}
	}
}
