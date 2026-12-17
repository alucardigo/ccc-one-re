using System.Collections;
using System.Collections.Generic;

namespace CCC.Touch.DomainObjects.Engine;

public interface IEstimateLines : IList<IEstimateLine>, ICollection<IEstimateLine>, IEnumerable<IEstimateLine>, IEnumerable
{
}
