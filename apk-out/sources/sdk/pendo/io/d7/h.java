package sdk.pendo.io.d7;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0002J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lsdk/pendo/io/d7/h;", "", "", "input", "", "startIndex", "stopTag", "Lkotlin/Pair;", "", "Lsdk/pendo/io/d7/k;", "a", "Lkotlin/text/Regex;", "b", "Lkotlin/text/Regex;", "OPEN_TAG_REGEX", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class h {
    public static final h a = new h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Regex OPEN_TAG_REGEX = new Regex("<pendo_(\\w+)>");

    private h() {
    }

    public final List<k> a(String input) {
        return (input == null || input.length() == 0) ? CollectionsKt.emptyList() : (List) a(this, input, 0, null, 4, null).getFirst();
    }

    private final Pair<List<k>, Integer> a(String input, int startIndex, String stopTag) {
        String str;
        MatchResult matchResultFind;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int iIntValue = startIndex;
        while (iIntValue < input.length()) {
            if (stopTag != null) {
                str = input;
                if (StringsKt.startsWith$default(str, "</pendo_" + stopTag + ">", iIntValue, false, 4, (Object) null)) {
                    if (sb.length() > 0) {
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        arrayList.add(new k.a(string));
                        StringsKt.clear(sb);
                    }
                    iIntValue += ("</pendo_" + stopTag + ">").length();
                    return TuplesKt.to(arrayList, Integer.valueOf(iIntValue));
                }
            } else {
                str = input;
            }
            if (str.charAt(iIntValue) == '<' && (matchResultFind = OPEN_TAG_REGEX.find(str, iIntValue)) != null && matchResultFind.getRange().getFirst() == iIntValue) {
                if (sb.length() > 0) {
                    String string2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    arrayList.add(new k.a(string2));
                    StringsKt.clear(sb);
                }
                String str2 = matchResultFind.getGroupValues().get(1);
                Pair<List<k>, Integer> pairA = a(str, matchResultFind.getRange().getLast() + 1, str2);
                List<k> listComponent1 = pairA.component1();
                iIntValue = pairA.component2().intValue();
                arrayList.add(new k.b(str2, listComponent1));
            } else {
                sb.append(str.charAt(iIntValue));
                iIntValue++;
            }
            input = str;
        }
        if (sb.length() > 0) {
            String string3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            arrayList.add(new k.a(string3));
        }
        return TuplesKt.to(arrayList, Integer.valueOf(iIntValue));
    }

    static /* synthetic */ Pair a(h hVar, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return hVar.a(str, i, str2);
    }
}
