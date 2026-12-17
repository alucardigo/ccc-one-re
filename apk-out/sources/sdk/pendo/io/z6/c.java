package sdk.pendo.io.z6;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0005B\u0011\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0005\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lsdk/pendo/io/z6/c;", "", "", "b", "Lsdk/pendo/io/w6/b;", "a", "Lsdk/pendo/io/w6/b;", "applicationFlowManager", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_isForeground", "Lkotlinx/coroutines/flow/StateFlow;", "c", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "isForeground", "Lsdk/pendo/io/o3/b;", "d", "Lsdk/pendo/io/o3/b;", "disposable", "<init>", "(Lsdk/pendo/io/w6/b;)V", "e", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final sdk.pendo.io.w6.b applicationFlowManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableStateFlow<Boolean> _isForeground;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StateFlow<Boolean> isForeground;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile sdk.pendo.io.o3.b disposable;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final StateFlow<Boolean> a() {
        return this.isForeground;
    }

    public final void b() {
        if (this.disposable != null) {
            return;
        }
        this.disposable = (sdk.pendo.io.o3.b) this.applicationFlowManager.a(true).c(sdk.pendo.io.t6.d.a(new sdk.pendo.io.q3.e() { // from class: sdk.pendo.io.z6.c$$ExternalSyntheticLambda0
            @Override // sdk.pendo.io.q3.e
            public final void accept(Object obj) {
                c.a(this.f$0, (sdk.pendo.io.w6.b.c) obj);
            }
        }, "PendoForegroundMonitor app flow state observer"));
    }

    public c(sdk.pendo.io.w6.b applicationFlowManager) {
        Intrinsics.checkNotNullParameter(applicationFlowManager, "applicationFlowManager");
        this.applicationFlowManager = applicationFlowManager;
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(!applicationFlowManager.f()));
        this._isForeground = MutableStateFlow;
        this.isForeground = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(c this$0, sdk.pendo.io.w6.b.c cVar) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0._isForeground.setValue(Boolean.valueOf(cVar == sdk.pendo.io.w6.b.c.IN_FOREGROUND));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(sdk.pendo.io.w6.b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            bVar = sdk.pendo.io.w6.b.e();
            Intrinsics.checkNotNullExpressionValue(bVar, "getInstance(...)");
        }
        this(bVar);
    }
}
