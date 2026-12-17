package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.Note;
import com.cccis.cccone.p002domainobjects.NoteType;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: NotesService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/services/workfile/NotesService;", "Lcom/cccis/cccone/services/workfile/INotesService;", "workfileId", "", "notesRestApi", "Lcom/cccis/cccone/services/workfile/NotesRestApi;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "(JLcom/cccis/cccone/services/workfile/NotesRestApi;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "getWorkfileId", "()J", "createNoteAsync", "Lcom/cccis/cccone/services/workfile/NotesResult;", "note", "Lcom/cccis/cccone/domainobjects/Note;", "(Lcom/cccis/cccone/domainobjects/Note;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noteTypes", "", "Lcom/cccis/cccone/domainobjects/NoteType;", "getNoteTypes", "()Ljava/util/List;", "interpretException", "Lcom/cccis/cccone/services/workfile/NotesError;", "throwable", "", "getNoteType", "id", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NotesService implements INotesService {
    public static final int $stable = 0;
    private final NotesRestApi notesRestApi;
    private final ReferenceDataService referenceDataService;
    private final long workfileId;

    public NotesService(long j, NotesRestApi notesRestApi, ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(notesRestApi, "notesRestApi");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.workfileId = j;
        this.notesRestApi = notesRestApi;
        this.referenceDataService = referenceDataService;
    }

    @Override // com.cccis.cccone.services.workfile.INotesService
    public long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.NotesService$createNoteAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: NotesService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/NotesResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.NotesService$createNoteAsync$2", f = "NotesService.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, nl = {37}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NotesResult>, Object> {
        final /* synthetic */ Note $note;
        int label;
        final /* synthetic */ NotesService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Note note, NotesService notesService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$note = note;
            this.this$0 = notesService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$note, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NotesResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$note.setRepairOrderID(this.this$0.getWorkfileId());
                    this.$note.setCreateDateTime(new Date());
                    this.label = 1;
                    obj = this.this$0.notesRestApi.createNoteAsync(this.$note, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ApiResult apiResult = (ApiResult) obj;
                Note note = (Note) apiResult.response;
                if (!apiResult.hasError() && note != null) {
                    return new NotesResult(note, null, 2, null);
                }
                return new NotesResult(null, new NotesError(NotesErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "notes-create-API fails to provide a domain object of type Note. Object type is " + note), 1, null);
            } catch (Throwable th) {
                return new NotesResult(null, this.this$0.interpretException(th), 1, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.workfile.INotesService
    public Object createNoteAsync(Note note, Continuation<? super NotesResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(note, this, null), continuation);
    }

    @Override // com.cccis.cccone.services.workfile.INotesService
    public List<NoteType> getNoteTypes() {
        return this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_NOTE_TYPES, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotesError interpretException(Throwable throwable) {
        if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(throwable)) {
            return new NotesError(GlobalErrors.NetworkError, throwable, null, 4, null);
        }
        return ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(throwable) ? new NotesError(GlobalErrors.Unauthed, throwable, null, 4, null) : new NotesError(NotesErrorType.Generic, throwable, null, 4, null);
    }

    @Override // com.cccis.cccone.services.workfile.INotesService
    public NoteType getNoteType(long id) {
        for (NoteType noteType : getNoteTypes()) {
            if (noteType.getNoteTypeID() == id) {
                return noteType;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
