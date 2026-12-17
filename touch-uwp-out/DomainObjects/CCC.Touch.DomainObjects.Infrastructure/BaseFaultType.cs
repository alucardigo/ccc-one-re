using System.CodeDom.Compiler;
using System.ComponentModel;
using System.Diagnostics;
using System.Xml.Linq;
using System.Xml.Serialization;

namespace CCC.Touch.DomainObjects.Infrastructure;

[GeneratedCode("System.Xml", "4.0.30319.17929")]
[DebuggerStepThrough]
[XmlType(Namespace = "http://services.mycccportal.com/SOA/fault/v1")]
public class BaseFaultType : INotifyPropertyChanged
{
	private string userMessageField;

	private string logMessageField;

	private bool mustUnderstandChildField;

	private LevelType levelField;

	private XElement anyField;

	[XmlElement(Order = 0)]
	public string UserMessage
	{
		get
		{
			return userMessageField;
		}
		set
		{
			userMessageField = value;
			RaisePropertyChanged("UserMessage");
		}
	}

	[XmlElement(Order = 1)]
	public string LogMessage
	{
		get
		{
			return logMessageField;
		}
		set
		{
			logMessageField = value;
			RaisePropertyChanged("LogMessage");
		}
	}

	[XmlElement(Order = 2)]
	[DefaultValue(false)]
	public bool MustUnderstandChild
	{
		get
		{
			return mustUnderstandChildField;
		}
		set
		{
			mustUnderstandChildField = value;
			RaisePropertyChanged("MustUnderstandChild");
		}
	}

	[XmlElement(Order = 3)]
	public LevelType Level
	{
		get
		{
			return levelField;
		}
		set
		{
			levelField = value;
			RaisePropertyChanged("Level");
		}
	}

	[XmlAnyElement(Order = 4)]
	public XElement Any
	{
		get
		{
			return anyField;
		}
		set
		{
			anyField = value;
			RaisePropertyChanged("Any");
		}
	}

	public event PropertyChangedEventHandler PropertyChanged;

	public BaseFaultType()
	{
		mustUnderstandChildField = false;
	}

	protected void RaisePropertyChanged(string propertyName)
	{
		PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(propertyName));
	}
}
