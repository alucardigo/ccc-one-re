package com.cccis.framework.core.common.caching;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureBitmapCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/framework/core/common/caching/SecureBitmapCache;", "Lcom/cccis/framework/core/common/caching/BitmapCache;", "context", "Landroid/content/Context;", "maxCacheSizeKB", "", "<init>", "(Landroid/content/Context;I)V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureBitmapCache extends BitmapCache {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureBitmapCache(Context context, int i) {
        super(Integer.valueOf(i), new SecureFileSystemCache(context, "bitmap", true));
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
