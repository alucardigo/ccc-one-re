package com.cccis.cccone.modules.workfile.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.modules.workfile.WorkfileCache;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsViewModelKt;
import com.cccis.framework.core.common.exceptions.CCCException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u000e\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0016H\u0016J\u0016\u0010 \u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/cccis/cccone/modules/workfile/data/WorkfileRepository;", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "Lkotlinx/coroutines/CoroutineScope;", "workfileCache", "Lcom/cccis/cccone/modules/workfile/WorkfileCache;", "<init>", "(Lcom/cccis/cccone/modules/workfile/WorkfileCache;)V", "workfileUpdated", "Landroidx/lifecycle/LiveData;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkfileUpdated", "()Landroidx/lifecycle/LiveData;", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getWorkfile", "workfileId", "", "preferCache", "", "getWorkfileAsync", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearWorkfile", "clearAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addWorkfile", "workfile", "async", "addWorkfileToBothCaches", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileRepository implements IWorkfileRepository, CoroutineScope {
    public static final int $stable = 8;
    private final CompletableJob job;
    private final WorkfileCache workfileCache;
    private final LiveData<WorkFile> workfileUpdated;

    /* JADX INFO: renamed from: com.cccis.cccone.modules.workfile.data.WorkfileRepository$addWorkfileToBothCaches$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileRepository.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.modules.workfile.data.WorkfileRepository", f = "WorkfileRepository.kt", i = {0, 1}, l = {65, 67}, m = "addWorkfileToBothCaches", n = {"workfile", "workfile"}, nl = {66, 68}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileRepository.this.addWorkfileToBothCaches(null, this);
        }
    }

    @Inject
    public WorkfileRepository(WorkfileCache workfileCache) {
        Intrinsics.checkNotNullParameter(workfileCache, "workfileCache");
        this.workfileCache = workfileCache;
        this.workfileUpdated = new MutableLiveData();
        this.job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
    }

    @Override // com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository
    public LiveData<WorkFile> getWorkfileUpdated() {
        return this.workfileUpdated;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job.plus(Dispatchers.getDefault());
    }

    @Override // com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository
    public WorkFile getWorkfile(long workfileId, boolean preferCache) {
        WorkFile workfile = this.workfileCache.getWorkfile(workfileId);
        return workfile == null ? this.workfileCache.getWorkfileFromDisk(workfileId) : workfile;
    }

    @Override // com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository
    public Object getWorkfileAsync(long j, Continuation<? super WorkFile> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        SafeContinuation safeContinuation2 = safeContinuation;
        WorkFile workfile = this.workfileCache.getWorkfile(j);
        if (workfile != null) {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation2.resumeWith(Result.m12054constructorimpl(workfile));
        } else {
            WorkFile workfileFromDisk = this.workfileCache.getWorkfileFromDisk(j);
            if (workfileFromDisk != null) {
                Result.Companion companion2 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m12054constructorimpl(workfileFromDisk));
            } else {
                Result.Companion companion3 = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(new CCCException("Failed to download workfile by ID [" + j + "]", null, 2, null))));
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository
    public boolean clearWorkfile(long workfileId) {
        WorkFile workfile = this.workfileCache.getWorkfile(workfileId);
        if (workfile == null) {
            return false;
        }
        this.workfileCache.removeWorkfile(workfile);
        return true;
    }

    @Override // com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository
    public Object clearAll(Continuation<? super Unit> continuation) {
        Object objRemoveAll = this.workfileCache.removeAll(continuation);
        return objRemoveAll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveAll : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository
    public void addWorkfile(WorkFile workfile, boolean async) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        this.workfileCache.putWorkfile(workfile);
        if (async) {
            CameraThumbnailsViewModelKt.asMutable(getWorkfileUpdated()).postValue(workfile);
        } else {
            CameraThumbnailsViewModelKt.asMutable(getWorkfileUpdated()).setValue(workfile);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r5.saveWorkfileToDisk(r6, r0) == r1) goto L21;
     */
    @Override // com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object addWorkfileToBothCaches(com.cccis.cccone.p002domainobjects.WorkFile r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.cccis.cccone.modules.workfile.data.WorkfileRepository.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.modules.workfile.data.WorkfileRepository$addWorkfileToBothCaches$1 r0 = (com.cccis.cccone.modules.workfile.data.WorkfileRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.modules.workfile.data.WorkfileRepository$addWorkfileToBothCaches$1 r0 = new com.cccis.cccone.modules.workfile.data.WorkfileRepository$addWorkfileToBothCaches$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L41
            if (r2 == r3) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r5 = r0.L$0
            com.cccis.cccone.domainobjects.WorkFile r5 = (com.cccis.cccone.p002domainobjects.WorkFile) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6a
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r6 = r0.L$0
            com.cccis.cccone.domainobjects.WorkFile r6 = (com.cccis.cccone.p002domainobjects.WorkFile) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            com.cccis.cccone.modules.workfile.WorkfileCache r7 = r5.workfileCache
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.removeAll(r0)
            if (r7 != r1) goto L51
            goto L69
        L51:
            r7 = r5
            com.cccis.cccone.domainobjects.workfile.IWorkfileRepository r7 = (com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository) r7
            r2 = 0
            r3 = 0
            com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository.addWorkfile$default(r7, r6, r2, r4, r3)
            com.cccis.cccone.modules.workfile.WorkfileCache r5 = r5.workfileCache
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r5 = r5.saveWorkfileToDisk(r6, r0)
            if (r5 != r1) goto L6a
        L69:
            return r1
        L6a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.modules.workfile.data.WorkfileRepository.addWorkfileToBothCaches(com.cccis.cccone.domainobjects.WorkFile, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
