package co.touchlab.crashkios.crashlytics;

import co.touchlab.crashkios.core.ThreadSafeVar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: CrashlyticsKotlin.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0001J\u000e\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000fR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lco/touchlab/crashkios/crashlytics/CrashlyticsKotlin;", "", "()V", "<set-?>", "Lco/touchlab/crashkios/crashlytics/CrashlyticsCalls;", "implementation", "getImplementation", "()Lco/touchlab/crashkios/crashlytics/CrashlyticsCalls;", "setImplementation", "(Lco/touchlab/crashkios/crashlytics/CrashlyticsCalls;)V", "implementation$delegate", "Lco/touchlab/crashkios/core/ThreadSafeVar;", "logMessage", "", "message", "", "sendFatalException", "throwable", "", "sendHandledException", "setCustomValue", "key", "value", "setUserId", "identifier", "crashlytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CrashlyticsKotlin {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrashlyticsKotlin.class, "implementation", "getImplementation()Lco/touchlab/crashkios/crashlytics/CrashlyticsCalls;", 0))};
    public static final CrashlyticsKotlin INSTANCE = new CrashlyticsKotlin();

    /* JADX INFO: renamed from: implementation$delegate, reason: from kotlin metadata */
    private static final ThreadSafeVar implementation = new ThreadSafeVar(EmptyCalls.INSTANCE);

    private CrashlyticsKotlin() {
    }

    public final CrashlyticsCalls getImplementation() {
        return (CrashlyticsCalls) implementation.getValue(this, $$delegatedProperties[0]);
    }

    public final void setImplementation(CrashlyticsCalls crashlyticsCalls) {
        Intrinsics.checkNotNullParameter(crashlyticsCalls, "<set-?>");
        implementation.setValue(this, $$delegatedProperties[0], crashlyticsCalls);
    }

    public final void logMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        getImplementation().logMessage(message);
    }

    public final void sendHandledException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        getImplementation().sendHandledException(throwable);
    }

    public final void sendFatalException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        getImplementation().sendFatalException(throwable);
    }

    public final void setCustomValue(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        getImplementation().setCustomValue(key, value);
    }

    public final void setUserId(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        getImplementation().setUserId(identifier);
    }
}
