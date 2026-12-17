package sdk.pendo.io.w7;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¨\u0006\u0005"}, d2 = {"", ImagesContract.URL, "", "a", "b", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class v {
    public static final boolean a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return !StringsKt.startsWith(StringsKt.trim((CharSequence) url).toString(), "https://", true);
    }

    public static final boolean b(String str) {
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        return (string == null || string.length() == 0 || a(string)) ? false : true;
    }
}
