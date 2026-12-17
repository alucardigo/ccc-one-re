using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns;

public interface IVisitable
{
	Task AcceptAsync(IVisitor visitor);
}
