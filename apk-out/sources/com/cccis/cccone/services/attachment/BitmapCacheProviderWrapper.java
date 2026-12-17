package com.cccis.cccone.services.attachment;

import android.graphics.Bitmap;
import com.cccis.cccone.app.camera.CameraOverlayUtilKt;
import com.cccis.cccone.xrfmobile.common.services.ISharedBitmapCacheProvider;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import com.google.firebase.messaging.Constants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BitmapCacheProviderWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002J \u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u000fJ&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/services/attachment/BitmapCacheProviderWrapper;", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedBitmapCacheProvider;", "bitmapCache", "Lcom/cccis/framework/core/common/caching/BitmapCache;", "secureBitmapCache", "Lcom/cccis/framework/core/common/caching/SecureBitmapCache;", "<init>", "(Lcom/cccis/framework/core/common/caching/BitmapCache;Lcom/cccis/framework/core/common/caching/SecureBitmapCache;)V", "getCacheKey", "", "guid", "isThumbnail", "", "downloadBitmap", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeToCache", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "(Ljava/lang/String;[BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BitmapCacheProviderWrapper implements ISharedBitmapCacheProvider {
    public static final int $stable = 8;
    private final BitmapCache bitmapCache;
    private final SecureBitmapCache secureBitmapCache;

    public BitmapCacheProviderWrapper(BitmapCache bitmapCache, SecureBitmapCache secureBitmapCache) {
        Intrinsics.checkNotNullParameter(bitmapCache, "bitmapCache");
        Intrinsics.checkNotNullParameter(secureBitmapCache, "secureBitmapCache");
        this.bitmapCache = bitmapCache;
        this.secureBitmapCache = secureBitmapCache;
    }

    private final String getCacheKey(String guid, boolean isThumbnail) {
        StringBuilder sb;
        String str;
        if (isThumbnail) {
            String upperCase = guid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb = new StringBuilder("%");
            sb.append(upperCase);
            str = "tn";
        } else {
            String upperCase2 = guid.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            sb = new StringBuilder();
            sb.append(upperCase2);
            str = "s";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // com.cccis.cccone.xrfmobile.common.services.ISharedBitmapCacheProvider
    public Object downloadBitmap(String str, boolean z, Continuation<? super byte[]> continuation) {
        String cacheKey = getCacheKey(str, z);
        String strReplace$default = StringsKt.replace$default(cacheKey, "%", "%%", false, 4, (Object) null);
        try {
            Bitmap bitmap = this.secureBitmapCache.get(byte[].class, cacheKey, z, null);
            if (bitmap != null) {
                Tracer.traceInfo("Secure bitmap was found in cache by key %s", strReplace$default);
                return CameraOverlayUtilKt.convertToJpegByteArray(bitmap);
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to get secure cached bitmap for key: " + strReplace$default, new Object[0]);
        }
        try {
            Bitmap bitmap2 = this.bitmapCache.get(byte[].class, cacheKey, z, null);
            if (bitmap2 != null) {
                Tracer.traceInfo("Bitmap was found in cache by key %s", strReplace$default);
                return CameraOverlayUtilKt.convertToJpegByteArray(bitmap2);
            }
        } catch (Exception e2) {
            Tracer.traceError(e2, "Failed to get cached bitmap for key: " + strReplace$default, new Object[0]);
        }
        return null;
    }

    @Override // com.cccis.cccone.xrfmobile.common.services.ISharedBitmapCacheProvider
    public Object writeToCache(String str, byte[] bArr, boolean z, Continuation<? super Unit> continuation) {
        this.secureBitmapCache.putByteArray(getCacheKey(str, z), bArr);
        return Unit.INSTANCE;
    }
}
