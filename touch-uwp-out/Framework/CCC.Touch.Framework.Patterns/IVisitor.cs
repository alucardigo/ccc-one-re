using System.Threading.Tasks;

namespace CCC.Touch.Framework.Patterns;

public interface IVisitor
{
	bool IsDone { get; set; }

	Task VisitAsync(IVisitable invitee);
}
