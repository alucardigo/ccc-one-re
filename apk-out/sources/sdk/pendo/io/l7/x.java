package sdk.pendo.io.l7;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.Pendo;
import sdk.pendo.io.sdk.react.PlatformStateManager;
import sdk.pendo.io.w7.w0;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016¨\u0006\u0014"}, d2 = {"Lsdk/pendo/io/l7/x;", "Lsdk/pendo/io/l7/h;", "Lsdk/pendo/io/Pendo$PendoOptions$Framework;", "c", "Lsdk/pendo/io/Pendo$PendoOptions$FrameworkType;", "d", "", "e", "g", "a", "", "f", "", "h", "i", "j", "b", "k", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class x implements h {
    public static final x a = new x();

    private x() {
    }

    @Override // sdk.pendo.io.l7.h
    public String a() {
        String strA = w0.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getSDKVersion(...)");
        return strA;
    }

    public boolean b() {
        return sdk.pendo.io.u6.a.a.a();
    }

    public Pendo.PendoOptions.Framework c() {
        return PlatformStateManager.INSTANCE.getFramework();
    }

    public Pendo.PendoOptions.FrameworkType d() {
        return PlatformStateManager.INSTANCE.getFrameworkType();
    }

    public String e() {
        return PlatformStateManager.INSTANCE.getFrameworkVersion();
    }

    public boolean f() {
        return sdk.pendo.io.o6.a.d().h();
    }

    public String g() {
        return PlatformStateManager.INSTANCE.getPluginVersion();
    }

    public long h() {
        return sdk.pendo.io.u6.a.a.b();
    }

    public long i() {
        return sdk.pendo.io.u6.a.a.c();
    }

    public boolean j() {
        return sdk.pendo.io.u6.a.a.d();
    }

    public boolean k() {
        return sdk.pendo.io.u6.a.a.e();
    }
}
