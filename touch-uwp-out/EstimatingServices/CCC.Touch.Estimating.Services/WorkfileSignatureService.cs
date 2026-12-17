using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.Messaging;
using CCC.Touch.DomainObjects.Messaging.Interface;
using CCC.Touch.DomainObjects.RepairFacility;
using CCC.Touch.Framework.Patterns.IoC;

namespace CCC.Touch.Estimating.Services;

public sealed class WorkfileSignatureService : IWorkfileSignatureService
{
	private readonly IContainer _container;

	public WorkfileSignatureService(IContainer container)
	{
		_container = container;
	}

	public async Task<RepairFacilitySignatureTemplate[]> GetTemplatesAsync()
	{
		ICacheableDataManager cacheableDataManager = _container.Resolve<ICacheableDataManager>();
		IIdentityService identityService = _container.Resolve<IIdentityService>();
		return ((await cacheableDataManager.GetAsync<List<RepairFacilitySignatureTemplate>>($"SignatureTemplateKey-{identityService.CurrentLocationId}")) ?? new List<RepairFacilitySignatureTemplate>()).OrderBy((RepairFacilitySignatureTemplate t) => t.SortOrder).ToArray();
	}

	public async Task UploadSignaturesAsync(List<CustomerVisitAttachment> attachments, long customerVisitId, long workfileId)
	{
		CustomerVisitAttachmentUploadRequest customerVisitAttachmentUploadRequest = new CustomerVisitAttachmentUploadRequest();
		IHttpService httpService = _container.Resolve<IHttpService>();
		customerVisitAttachmentUploadRequest.CustomerVisitId = customerVisitId;
		customerVisitAttachmentUploadRequest.WorkfileId = workfileId;
		customerVisitAttachmentUploadRequest.Attachments = attachments;
		customerVisitAttachmentUploadRequest.CaptureSourceType = 4;
		await httpService.PostAsync<CustomerVisitAttachmentUploadRequest, CustomerVisitAttachmentUploadResponse>(FunctionDefinitionType.UploadCustomerVisitAttachment, customerVisitAttachmentUploadRequest);
	}
}
