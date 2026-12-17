package sdk.pendo.io.p7;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import sdk.pendo.io.l7.p;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.SessionData;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0007J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lsdk/pendo/io/p7/b;", "Lsdk/pendo/io/p7/a;", "", "json", "", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lsdk/pendo/io/models/SessionData;", "sessionData", "Lsdk/pendo/io/l7/p;", "(Lsdk/pendo/io/models/SessionData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lsdk/pendo/io/p7/a;", "delegate", "mirror", "c", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final a delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a mirror;

    /* JADX INFO: renamed from: sdk.pendo.io.p7.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.datasource.remote.MirroringSRRemoteDataSource", f = "MirroringSRRemoteDataSource.kt", i = {}, l = {37}, m = "sendRecordingDataToMirror", n = {}, s = {})
    static final class C0326b extends ContinuationImpl {
        /* synthetic */ Object a;
        int c;

        C0326b(Continuation<? super C0326b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return b.this.b(null, this);
        }
    }

    @Override // sdk.pendo.io.p7.a
    public Object a(SessionData sessionData, Continuation<? super p> continuation) {
        return this.delegate.a(sessionData, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(String str, Continuation<? super Unit> continuation) {
        C0326b c0326b;
        if (continuation instanceof C0326b) {
            c0326b = (C0326b) continuation;
            int i = c0326b.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0326b.c = i - Integer.MIN_VALUE;
            } else {
                c0326b = new C0326b(continuation);
            }
        } else {
            c0326b = new C0326b(continuation);
        }
        Object obj = c0326b.a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0326b.c;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                PendoLogger.d("MirroringSRRemoteDataSource", "Mirroring " + str.length() + " bytes to local SR player");
                a aVar = this.mirror;
                c0326b.c = 1;
                if (aVar.a(str, c0326b) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            PendoLogger.d("MirroringSRRemoteDataSource", "SR mirror send failed: " + e2.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // sdk.pendo.io.p7.a
    public Object a(String str, Continuation<? super Unit> continuation) {
        Object objA = this.delegate.a(str, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
