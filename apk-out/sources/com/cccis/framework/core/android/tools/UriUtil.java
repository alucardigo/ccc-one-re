package com.cccis.framework.core.android.tools;

import android.net.Uri;
import com.cccis.framework.core.android.net.UriPair;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UriUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/android/tools/UriUtil;", "", "<init>", "()V", "uriLogString", "", "uri", "Landroid/net/Uri;", "uriPairLogString", "uriPair", "Lcom/cccis/framework/core/android/net/UriPair;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UriUtil {
    public static final UriUtil INSTANCE = new UriUtil();

    private UriUtil() {
    }

    private final String uriLogString(Uri uri) {
        if (uri == null) {
            return "{null-Uri}";
        }
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "{path=" + path + " uri=" + string + "}";
    }

    @JvmStatic
    public static final String uriPairLogString(UriPair uriPair) {
        if (uriPair == null) {
            return "{null-UriPair}";
        }
        UriUtil uriUtil = INSTANCE;
        return "UriPair[internal=" + uriUtil.uriLogString(uriPair.getInternalUri()) + ", external=" + uriUtil.uriLogString(uriPair.getExternalUri()) + "]";
    }
}
