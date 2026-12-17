package com.cccis.cccone.views.workFile.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: IWorkfileStateController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/IWorkfileStateController;", "Lcom/cccis/cccone/views/workFile/common/IWorkfileStateSaver;", "Lcom/cccis/cccone/views/workFile/common/IWorkfileStateRestorer;", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "getWorkfileId", "()J", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkfileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkfileRepository", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "getWorkfileIdFromIntent", "intent", "Landroid/content/Intent;", "(Landroid/content/Intent;)Ljava/lang/Long;", "loadWorkfileFromRepository", "saveWorkfileToRepository", "", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "traceMissingParamErrorAndFinish", "paramName", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileStateController extends IWorkfileStateSaver, IWorkfileStateRestorer {

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.IWorkfileStateController$saveWorkfileToRepository$1, reason: invalid class name */
    /* JADX INFO: compiled from: IWorkfileStateController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.IWorkfileStateController", f = "IWorkfileStateController.kt", i = {0, 0, 0}, l = {36}, m = "saveWorkfileToRepository$suspendImpl", n = {"$this", "workfile", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE}, nl = {37}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IWorkfileStateController.saveWorkfileToRepository$suspendImpl(IWorkfileStateController.this, null, this);
        }
    }

    Activity getActivity();

    WorkFile getWorkfile();

    long getWorkfileId();

    IWorkfileRepository getWorkfileRepository();

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateSaver
    default Object saveWorkfileToRepository(WorkFile workFile, Continuation<? super Unit> continuation) {
        return saveWorkfileToRepository$suspendImpl(this, workFile, continuation);
    }

    void setWorkfileRepository(IWorkfileRepository iWorkfileRepository);

    /* JADX INFO: compiled from: IWorkfileStateController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Long getWorkfileIdFromIntent(IWorkfileStateController iWorkfileStateController, Intent intent) {
            return IWorkfileStateController.super.getWorkfileIdFromIntent(intent);
        }

        @Deprecated
        public static WorkFile loadWorkfileFromRepository(IWorkfileStateController iWorkfileStateController, long j) {
            return IWorkfileStateController.super.loadWorkfileFromRepository(j);
        }

        @Deprecated
        public static Object saveWorkfileToRepository(IWorkfileStateController iWorkfileStateController, WorkFile workFile, Continuation<? super Unit> continuation) {
            return IWorkfileStateController.super.saveWorkfileToRepository(workFile, continuation);
        }

        @Deprecated
        public static void traceMissingParamErrorAndFinish(IWorkfileStateController iWorkfileStateController, String paramName) {
            Intrinsics.checkNotNullParameter(paramName, "paramName");
            IWorkfileStateController.super.traceMissingParamErrorAndFinish(paramName);
        }
    }

    default Long getWorkfileIdFromIntent(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return null;
        }
        return Long.valueOf(extras.getLong(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID));
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateRestorer
    default WorkFile loadWorkfileFromRepository(long workfileId) {
        return getWorkfileRepository().getWorkfile(workfileId, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    static /* synthetic */ Object saveWorkfileToRepository$suspendImpl(IWorkfileStateController iWorkfileStateController, WorkFile workFile, Continuation<? super Unit> continuation) throws CCCException {
        AnonymousClass1 anonymousClass1;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = iWorkfileStateController.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = iWorkfileStateController.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = "Failed to save workfile to cache while saving " + iWorkfileStateController.getClass().getSimpleName() + " InstanceState";
            try {
                IWorkfileRepository workfileRepository = iWorkfileStateController.getWorkfileRepository();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(iWorkfileStateController);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(workFile);
                anonymousClass1.L$2 = str2;
                anonymousClass1.label = 1;
                if (workfileRepository.addWorkfileToBothCaches(workFile, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (CancellationException unused) {
                str = str2;
                Tracer.traceWarning(str + ".  Coroutine has been cancelled.", new Object[0]);
            } catch (Throwable th) {
                th = th;
                str = str2;
                throw new CCCException(str, th);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$2;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException unused2) {
                Tracer.traceWarning(str + ".  Coroutine has been cancelled.", new Object[0]);
            } catch (Throwable th2) {
                th = th2;
                throw new CCCException(str, th);
            }
        }
        return Unit.INSTANCE;
    }

    default void traceMissingParamErrorAndFinish(String paramName) {
        Intrinsics.checkNotNullParameter(paramName, "paramName");
        Tracer.traceError(new IllegalArgumentException(paramName + " is not present in the Activity Intent extended data.  Activity was cancelled."), paramName + " is missing", new Object[0]);
        getActivity().setResult(0);
        getActivity().finish();
    }
}
