package com.cccis.cccone.views.diagnostic.history.scan;

import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DiagnosticScan.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"getServiceWriterInitials", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getServiceWriterInitials(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        if (size <= 1) {
            if (size == 1) {
                String str2 = (String) listSplit$default.get(0);
                if (str2.length() > 0) {
                    return String.valueOf(str2.charAt(0));
                }
            }
            return "";
        }
        String str3 = (String) listSplit$default.get(0);
        String str4 = (String) listSplit$default.get(1);
        return (str3.length() > 0 ? String.valueOf(str3.charAt(0)) : "") + ServerSentEventKt.SPACE + (str4.length() > 0 ? String.valueOf(str4.charAt(0)) : "");
    }
}
