package sdk.pendo.io.w7;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lsdk/pendo/io/w7/u;", "", "", "value", "a", "", "applyBase64", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class u {
    public static final u a = new u();

    private u() {
    }

    private final String a(String value) {
        String strA;
        String string = value != null ? StringsKt.trim((CharSequence) value).toString() : null;
        if (string == null || StringsKt.isBlank(string) || (strA = a1.a(string)) == null || StringsKt.isBlank(strA)) {
            return null;
        }
        return strA;
    }

    public final String a(String value, boolean applyBase64) {
        try {
            if (applyBase64) {
                value = a(value);
            } else if (value == null || StringsKt.isBlank(value)) {
                value = null;
            }
            if (value == null) {
                return null;
            }
            String strA = sdk.pendo.io.z7.a.a.a(value);
            if (StringsKt.isBlank(strA)) {
                return null;
            }
            return a1.a(strA, 8);
        } catch (Exception e) {
            PendoLogger.d("IdentifierHasher", "Failed to hash identifier: " + e.getMessage());
            return null;
        }
    }

    public static /* synthetic */ String a(u uVar, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return uVar.a(str, z);
    }
}
