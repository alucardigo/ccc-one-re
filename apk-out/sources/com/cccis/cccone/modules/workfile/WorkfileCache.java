package com.cccis.cccone.modules.workfile;

import android.content.Context;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkfileCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/modules/workfile/WorkfileCache;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "workfiles", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "getWorkfile", "key", "", "putWorkfile", "", "workfile", "removeWorkfile", "removeAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAllFromDisk", "saveWorkfileToDisk", "", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWorkfileFromDisk", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileCache {
    public static final int $stable = 8;
    private final Context context;
    private final SecureFileSystemCache<WorkFile> fsCache;
    private final List<WorkFile> workfiles;

    public WorkfileCache(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.workfiles = new ArrayList();
        this.fsCache = new SecureFileSystemCache<>(context, "workfile_cache");
    }

    public final Context getContext() {
        return this.context;
    }

    public final WorkFile getWorkfile(long key) {
        Object next;
        Iterator<T> it = this.workfiles.iterator();
        while (it.hasNext()) {
            next = it.next();
            Long l = ((WorkFile) next).id;
            if (l != null && l.longValue() == key) {
                return (WorkFile) next;
            }
        }
        next = null;
        return (WorkFile) next;
    }

    public final void putWorkfile(WorkFile workfile) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        if (this.workfiles.contains(workfile)) {
            return;
        }
        this.workfiles.add(workfile);
    }

    public final void removeWorkfile(WorkFile workfile) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        this.workfiles.remove(workfile);
    }

    public final Object removeAll(Continuation<? super Unit> continuation) {
        this.workfiles.clear();
        Object objRemoveAllFromDisk = removeAllFromDisk(continuation);
        return objRemoveAllFromDisk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveAllFromDisk : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.modules.workfile.WorkfileCache$removeAllFromDisk$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.modules.workfile.WorkfileCache$removeAllFromDisk$2", f = "WorkfileCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileCache.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WorkfileCache.this.fsCache.clear();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeAllFromDisk(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.modules.workfile.WorkfileCache$saveWorkfileToDisk$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.modules.workfile.WorkfileCache$saveWorkfileToDisk$2", f = "WorkfileCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C08532 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WorkFile $workfile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08532(WorkFile workFile, Continuation<? super C08532> continuation) {
            super(2, continuation);
            this.$workfile = workFile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileCache.this.new C08532(this.$workfile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08532) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(WorkfileCache.this.fsCache.put(String.valueOf(this.$workfile.id), this.$workfile));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object saveWorkfileToDisk(WorkFile workFile, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08532(workFile, null), continuation);
    }

    public final WorkFile getWorkfileFromDisk(long key) {
        WorkFile workFile = this.fsCache.get(WorkFile.class, String.valueOf(key));
        if (workFile == null) {
            return null;
        }
        putWorkfile(workFile);
        return workFile;
    }
}
