package org.hildan.krossbow.stomp.charsets;

import java.nio.charset.Charset;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Charsets.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"extractCharset", "Ljava/nio/charset/Charset;", "Lorg/hildan/krossbow/stomp/charsets/Charset;", "mimeTypeText", "", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CharsetsKt {
    public static final Charset extractCharset(String mimeTypeText) {
        Object next;
        Intrinsics.checkNotNullParameter(mimeTypeText, "mimeTypeText");
        Iterator it = SequencesKt.map(SequencesKt.drop(StringsKt.splitToSequence$default((CharSequence) mimeTypeText, new char[]{';'}, false, 0, 6, (Object) null), 1), new Function1() { // from class: org.hildan.krossbow.stomp.charsets.CharsetsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CharsetsKt.extractCharset$lambda$0((String) obj);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((String) next).length() <= 0);
        String str = (String) next;
        if (str != null) {
            return CharsetsJvmKt.toCharset(str);
        }
        return null;
    }

    static final String extractCharset$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.substringAfter(it, "charset=", "");
    }
}
