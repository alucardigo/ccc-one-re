package sdk.pendo.io.t7;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.PendoInternal;
import sdk.pendo.io.e2.d0;
import sdk.pendo.io.e2.w;
import sdk.pendo.io.network.interfaces.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, d2 = {"Lsdk/pendo/io/t7/h;", "Lsdk/pendo/io/e2/w;", "Lsdk/pendo/io/e2/w$a;", "chain", "Lsdk/pendo/io/e2/d0;", "a", "Lsdk/pendo/io/network/interfaces/HttpLoggingInterceptor;", "Lsdk/pendo/io/network/interfaces/HttpLoggingInterceptor;", "delegate", "<init>", "(Lsdk/pendo/io/network/interfaces/HttpLoggingInterceptor;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class h implements w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final HttpLoggingInterceptor delegate;

    /* JADX WARN: Multi-variable type inference failed */
    public h() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // sdk.pendo.io.e2.w
    public d0 a(w.a chain) throws Exception {
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.delegate.a(HttpLoggingInterceptor.a(PendoInternal.N()));
        d0 d0VarA = this.delegate.a(chain);
        Intrinsics.checkNotNullExpressionValue(d0VarA, "intercept(...)");
        return d0VarA;
    }

    public h(HttpLoggingInterceptor delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    public /* synthetic */ h(HttpLoggingInterceptor httpLoggingInterceptor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HttpLoggingInterceptor() : httpLoggingInterceptor);
    }
}
