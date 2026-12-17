using System;
using System.Threading.Tasks;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileOptionsService
{
	Task<byte[]> CreateVerReportAsync(Guid verReferenceId, string vehicleXml);
}
