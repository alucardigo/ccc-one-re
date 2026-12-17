package sdk.pendo.io.u6;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.Pendo;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068G@BX\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068G@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR$\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\b\u0010\u0012R$\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\r\u0010\u0012R$\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068G@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u0005\u0010\u000bR$\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001b"}, d2 = {"Lsdk/pendo/io/u6/a;", "", "Lsdk/pendo/io/Pendo$PendoOptions;", "pendoOptions", "", "a", "", "<set-?>", "b", "Z", "f", "()Z", "srDiagnosticDisabled", "c", "d", "showViewBounds", "", "J", "()J", "scanDebounceMs", "e", "scanTimeoutMs", "captureSecondaryDisplays", "g", "srLocalPlayerEnable", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static boolean srDiagnosticDisabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static boolean showViewBounds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static boolean captureSecondaryDisplays;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static boolean srLocalPlayerEnable;
    public static final a a = new a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static long scanDebounceMs = 350;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static long scanTimeoutMs = 1200;

    private a() {
    }

    public final void a(Pendo.PendoOptions pendoOptions) {
        Intrinsics.checkNotNullParameter(pendoOptions, "pendoOptions");
        srDiagnosticDisabled = pendoOptions.getSRDiagnosticDisabled();
        Boolean sRShowViewBounds = pendoOptions.getSRShowViewBounds();
        Intrinsics.checkNotNullExpressionValue(sRShowViewBounds, "getSRShowViewBounds(...)");
        showViewBounds = sRShowViewBounds.booleanValue();
        Long sRScanDebounceMs = pendoOptions.getSRScanDebounceMs();
        scanDebounceMs = sRScanDebounceMs == null ? 350L : sRScanDebounceMs.longValue();
        Long sRScanTimeoutMs = pendoOptions.getSRScanTimeoutMs();
        scanTimeoutMs = sRScanTimeoutMs == null ? 1200L : sRScanTimeoutMs.longValue();
        captureSecondaryDisplays = pendoOptions.getSRCaptureSecondaryDisplays();
        Boolean sRLocalPlayerEnable = pendoOptions.getSRLocalPlayerEnable();
        Intrinsics.checkNotNullExpressionValue(sRLocalPlayerEnable, "getSRLocalPlayerEnable(...)");
        srLocalPlayerEnable = sRLocalPlayerEnable.booleanValue();
    }

    public final long b() {
        return scanDebounceMs;
    }

    public final long c() {
        return scanTimeoutMs;
    }

    public final boolean d() {
        return showViewBounds;
    }

    public final boolean e() {
        return srLocalPlayerEnable;
    }

    public final boolean f() {
        return srDiagnosticDisabled;
    }

    public final boolean a() {
        return captureSecondaryDisplays;
    }
}
