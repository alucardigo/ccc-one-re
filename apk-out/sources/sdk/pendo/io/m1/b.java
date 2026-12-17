package sdk.pendo.io.m1;

import com.google.logging.type.LogSeverity;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private static a a;

    public static a a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = b();
                }
            }
        }
        return a;
    }

    private static a b() {
        return new c(LogSeverity.WARNING_VALUE);
    }
}
