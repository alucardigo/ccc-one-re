package com.cccis.cccone.services.workfile;

import com.cccis.cccone.services.referenceData.ReferenceDataService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/services/workfile/NotesServiceFactory;", "Lcom/cccis/cccone/services/workfile/INotesServiceFactory;", "notesRestApi", "Lcom/cccis/cccone/services/workfile/NotesRestApi;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "(Lcom/cccis/cccone/services/workfile/NotesRestApi;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "create", "Lcom/cccis/cccone/services/workfile/INotesService;", "workfileId", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotesServiceFactory implements INotesServiceFactory {
    public static final int $stable = 0;
    private final NotesRestApi notesRestApi;
    private final ReferenceDataService referenceDataService;

    @Inject
    public NotesServiceFactory(NotesRestApi notesRestApi, ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(notesRestApi, "notesRestApi");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.notesRestApi = notesRestApi;
        this.referenceDataService = referenceDataService;
    }

    @Override // com.cccis.cccone.services.workfile.INotesServiceFactory
    public INotesService create(long workfileId) {
        return new NotesService(workfileId, this.notesRestApi, this.referenceDataService);
    }
}
