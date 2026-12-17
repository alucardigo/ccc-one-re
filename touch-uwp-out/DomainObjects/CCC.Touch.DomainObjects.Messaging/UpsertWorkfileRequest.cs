using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.Attachments;
using CCC.Touch.DomainObjects.Contacts;
using CCC.Touch.DomainObjects.Insurance;
using CCC.Touch.DomainObjects.Quote;
using CCC.Touch.DomainObjects.User;
using CCC.Touch.DomainObjects.Worker;
using CCC.Touch.DomainObjects.WorkerTask;
using CCC.Touch.DomainObjects.Workfile;

namespace CCC.Touch.DomainObjects.Messaging;

public class UpsertWorkfileRequest
{
	[Obsolete]
	public short? Version { get; set; }

	public bool IsVehicleChanged { get; set; }

	public long? WorkfileId { get; set; }

	public long? LobbyFormId { get; set; }

	public long? CustomerVisitId { get; set; }

	public int RepairFacilityId { get; set; }

	public Guid OfflineTrackingId { get; set; }

	public WorkfileStage WorkfileStage { get; set; }

	public UserLockStamp UserLockStamp { get; set; }

	public bool IsLockRetained { get; set; }

	public string PathwaysXml { get; set; }

	public List<Contact> Contacts { get; set; }

	public List<WorkfileAttachment> Attachments { get; set; }

	public List<WorkfileAttachment> AttachmentsRemoved { get; set; }

	public short? VinDecodeMessageId { get; set; }

	public RentalInformation RentalInformation { get; set; }

	public WorkerSimple ServiceWriter { get; set; }

	public MarketingInformation MarketingInformation { get; set; }

	public int? CallPlanID { get; set; }

	public byte ClaimTypeID { get; set; }

	public List<InsuranceContactData> InsuranceContacts { get; set; }

	public List<WorkerTaskData> WorkerTasks { get; set; }

	public List<VendorQuote> Quotes { get; set; }

	public bool? CreateTextMessageConsentEvent { get; set; }

	public UpsertWorkfileRequest()
	{
		Contacts = new List<Contact>();
		AttachmentsRemoved = new List<WorkfileAttachment>();
	}
}
