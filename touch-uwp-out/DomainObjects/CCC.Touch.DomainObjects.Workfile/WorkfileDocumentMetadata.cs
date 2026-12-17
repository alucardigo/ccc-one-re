using System;
using System.Collections.Generic;
using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.DomainObjects.Lobby;
using CCC.Touch.DomainObjects.Quote;

namespace CCC.Touch.DomainObjects.Workfile;

public class WorkfileDocumentMetadata
{
	public string CustomerName { get; set; }

	public DateTime CreatedDateTime { get; set; }

	public string VehicleDescription { get; set; }

	public string InsuranceCompanyName { get; set; }

	public string ClaimNumber { get; set; }

	public bool IsEstimateLocked { get; set; }

	public string EstimateVersion { get; set; }

	public Guid? PrimaryAttachmentId { get; set; }

	public List<EventBase> CachedEvents { get; set; }

	public List<VendorQuote> CachedQuotes { get; set; }

	public bool? SaveTextMessageConsent { get; set; }

	public bool IsLobbyFormMerged { get; set; }

	public LobbyFormData LobbyForm { get; set; }

	public LobbyRepairerSettings LobbyRepairerSettings { get; set; }

	public bool IsRecallNoticePromptRequired { get; set; }
}
