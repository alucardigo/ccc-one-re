using System.Xml.Linq;

namespace CCC.Touch.Framework.Serialization;

public interface IXmlSerializer<TInput> : ISerializer<TInput, XElement>
{
	string RootNode { get; }
}
