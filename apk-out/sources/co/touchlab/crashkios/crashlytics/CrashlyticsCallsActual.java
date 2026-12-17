package co.touchlab.crashkios.crashlytics;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrashlyticsCallsActual.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¨\u0006\u0011"}, d2 = {"Lco/touchlab/crashkios/crashlytics/CrashlyticsCallsActual;", "Lco/touchlab/crashkios/crashlytics/CrashlyticsCalls;", "()V", "logMessage", "", "message", "", "sendFatalException", "throwable", "", "sendHandledException", "setCustomValue", "key", "value", "", "setUserId", "identifier", "crashlytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CrashlyticsCallsActual implements CrashlyticsCalls {
    @Override // co.touchlab.crashkios.crashlytics.CrashlyticsCalls
    public void logMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        FirebaseCrashlytics.getInstance().log(message);
    }

    @Override // co.touchlab.crashkios.crashlytics.CrashlyticsCalls
    public void sendHandledException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        FirebaseCrashlytics.getInstance().recordException(throwable);
    }

    @Override // co.touchlab.crashkios.crashlytics.CrashlyticsCalls
    public void sendFatalException(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        FirebaseCrashlytics.getInstance().recordException(throwable);
    }

    @Override // co.touchlab.crashkios.crashlytics.CrashlyticsCalls
    public void setCustomValue(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof Boolean) {
            FirebaseCrashlytics.getInstance().setCustomKey(key, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof Double) {
            FirebaseCrashlytics.getInstance().setCustomKey(key, ((Number) value).doubleValue());
            return;
        }
        if (value instanceof Float) {
            FirebaseCrashlytics.getInstance().setCustomKey(key, ((Number) value).floatValue());
            return;
        }
        if (value instanceof Integer) {
            FirebaseCrashlytics.getInstance().setCustomKey(key, ((Number) value).intValue());
        } else if (value instanceof Long) {
            FirebaseCrashlytics.getInstance().setCustomKey(key, ((Number) value).longValue());
        } else {
            if (!(value instanceof String)) {
                throw new IllegalArgumentException("Custom value must be of type [Boolean, Double, Float, Int, Long, String]");
            }
            FirebaseCrashlytics.getInstance().setCustomKey(key, (String) value);
        }
    }

    @Override // co.touchlab.crashkios.crashlytics.CrashlyticsCalls
    public void setUserId(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        FirebaseCrashlytics.getInstance().setUserId(identifier);
    }
}
