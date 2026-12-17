package com.cccis.cccone.services.workfile;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IMruSearchTermService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/IMruSearchTermService;", "Lcom/cccis/cccone/services/workfile/IMruService;", "Lcom/cccis/cccone/services/workfile/SearchTerm;", "saveAsync", "", "searchTerm", "(Lcom/cccis/cccone/services/workfile/SearchTerm;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fireMruWorkfilesUpdatedEvent", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMruSearchTermService extends IMruService<SearchTerm> {
    void fireMruWorkfilesUpdatedEvent();

    Object saveAsync(SearchTerm searchTerm, Continuation<? super Boolean> continuation);
}
