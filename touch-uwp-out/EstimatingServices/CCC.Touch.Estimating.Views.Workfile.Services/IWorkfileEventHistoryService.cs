using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using CCC.Touch.DomainObjects.EventLog;
using CCC.Touch.Estimating.Factories.Events.EventFactories;
using CCC.Touch.Estimating.Views.Workfile.Services.EventsService.DomainObjects;

namespace CCC.Touch.Estimating.Views.Workfile.Services;

public interface IWorkfileEventHistoryService
{
	bool IsChanged { get; }

	void CommunicationComplete();

	Task LogAsync<TEventConstructionParameters>(string eventCode, TEventConstructionParameters parameters) where TEventConstructionParameters : EventConstructionParameters;

	Task<EventActionResult> UpsertClaimEventAsync<TEventConstructionParameters>(string eventCode, TEventConstructionParameters parameters) where TEventConstructionParameters : EventConstructionParameters;

	[Obsolete("Use LogAsync<TEventConstructionParameters>(string eventCode, TEventConstructionParameters parameters) instead.")]
	Task LogAsync(EventBase workfileEvent);

	Task UpdateClaimEventAsync(ClaimEvent workfileEvent);

	Task<T[]> GetAllAsync<T>() where T : EventBase;

	Task<T[]> GetCachedEventsAsync<T>() where T : EventBase;

	Task<List<HistoryEvent>> GetHiddenHistoryEventsAsync();

	Task LoadAsync();

	Task<EventActionResult> TryVoidEventAsync(ClaimEvent claimEvent);

	Task<EventActionResult> TryAddEventAsync(ClaimEvent claimEvent);

	Task<EventActionResult> TryUpdateEventAsync(ClaimEvent claimEvent);

	Task<bool> IsEventLoggedAsync<T>(string eventCode) where T : EventBase;

	Task VoidEventsAsync(EventOriginType eventOriginType);

	ClaimEvent CreateWorkFileEvent(PredefinedEvent predefinedEvent, DateTime? manualDateTime);

	Task<string> GetMplQuoteIdAsync();
}
