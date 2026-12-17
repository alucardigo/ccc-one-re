package com.cccis.cccone.views.repairMethods;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsUrlBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¨\u0006\u0005"}, d2 = {"appendOptionalQueryParameter", "Landroid/net/Uri$Builder;", "key", "", "value", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsUrlBuilderKt {
    public static final Uri.Builder appendOptionalQueryParameter(Uri.Builder builder, String key, String str) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            builder.appendQueryParameter(key, str);
        }
        return builder;
    }
}
