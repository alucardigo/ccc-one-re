package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: NotesRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/NotesRestApi;", "", "createNoteAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/Note;", "note", "(Lcom/cccis/cccone/domainobjects/Note;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NotesRestApi {
    @POST("api/rfmobile/workfile/addnote")
    Object createNoteAsync(@Body Note note, Continuation<? super ApiResult<Note>> continuation);
}
