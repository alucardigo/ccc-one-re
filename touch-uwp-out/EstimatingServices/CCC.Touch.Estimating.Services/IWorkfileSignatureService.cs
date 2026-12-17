using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Messaging.Interface;
using CCC.Touch.DomainObjects.RepairFacility;

namespace CCC.Touch.Estimating.Services;

public interface IWorkfileSignatureService
{
	Task<RepairFacilitySignatureTemplate[]> GetTemplatesAsync();

	Task UploadSignaturesAsync(List<CustomerVisitAttachment> attachments, long p1, long p2);
}
