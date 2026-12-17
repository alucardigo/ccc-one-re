package co.touchlab.crashkios.crashlytics;

import kotlin.Metadata;

/* JADX INFO: compiled from: CrashlyticsCalls.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0001H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000f"}, d2 = {"Lco/touchlab/crashkios/crashlytics/CrashlyticsCalls;", "", "logMessage", "", "message", "", "sendFatalException", "throwable", "", "sendHandledException", "setCustomValue", "key", "value", "setUserId", "identifier", "crashlytics_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface CrashlyticsCalls {
    void logMessage(String message);

    void sendFatalException(Throwable throwable);

    void sendHandledException(Throwable throwable);

    void setCustomValue(String key, Object value);

    void setUserId(String identifier);
}
