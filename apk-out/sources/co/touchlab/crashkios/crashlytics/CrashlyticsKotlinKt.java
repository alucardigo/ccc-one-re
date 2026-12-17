package co.touchlab.crashkios.crashlytics;

import kotlin.Metadata;

/* JADX INFO: compiled from: CrashlyticsKotlin.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"enableCrashlytics", "", "crashlytics_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CrashlyticsKotlinKt {
    public static final void enableCrashlytics() {
        CrashlyticsKotlin.INSTANCE.setImplementation(new CrashlyticsCallsActual());
    }
}
