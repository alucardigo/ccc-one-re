package com.cccis.framework.core.common.tools;

import android.content.Context;
import com.cccis.framework.core.common.domainObjects.USState;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: LookupUtility.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Lcom/cccis/framework/core/common/tools/LookupUtility;", "", "<init>", "()V", "getUSStateList", "", "Lcom/cccis/framework/core/common/domainObjects/USState;", "context", "Landroid/content/Context;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LookupUtility {
    public static final LookupUtility INSTANCE = new LookupUtility();

    private LookupUtility() {
    }

    @JvmStatic
    public static final List<USState> getUSStateList(Context context) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        InputStream inputStreamOpen = context.getAssets().open("USStates.json");
        try {
            InputStream inputStream = inputStreamOpen;
            byte[] bArr = new byte[inputStream.available()];
            if (inputStream.read(bArr) <= 0) {
                throw new IOException("0 bytes read from USStates.json");
            }
            Object objFromJson = new Gson().fromJson(new String(bArr, Charsets.UTF_8), (Class<Object>) USState[].class);
            USState[] uSStateArr = (USState[]) objFromJson;
            Intrinsics.checkNotNull(uSStateArr);
            final Function2 function2 = new Function2() { // from class: com.cccis.framework.core.common.tools.LookupUtility$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(LookupUtility.getUSStateList$lambda$0$0$0((USState) obj, (USState) obj2));
                }
            };
            ArraysKt.sortWith(uSStateArr, new Comparator() { // from class: com.cccis.framework.core.common.tools.LookupUtility$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return LookupUtility.getUSStateList$lambda$0$0$1(function2, obj, obj2);
                }
            });
            USState[] uSStateArr2 = (USState[]) objFromJson;
            List<USState> listListOf = CollectionsKt.listOf(Arrays.copyOf(uSStateArr2, uSStateArr2.length));
            CloseableKt.closeFinally(inputStreamOpen, null);
            return listListOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getUSStateList$lambda$0$0$1(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getUSStateList$lambda$0$0$0(USState lhs, USState rhs) {
        Intrinsics.checkNotNullParameter(lhs, "lhs");
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        String str = lhs.abbrev;
        String abbrev = rhs.abbrev;
        Intrinsics.checkNotNullExpressionValue(abbrev, "abbrev");
        return str.compareTo(abbrev);
    }
}
