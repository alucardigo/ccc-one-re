package com.cccis.cccone.views.workFile.photoCapture.API;

import android.graphics.Bitmap;
import com.cccis.framework.core.android.net.UriPair;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001f¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoRequest;", "", "guid", "", "uris", "Lcom/cccis/framework/core/android/net/UriPair;", "thumbnail", "Landroid/graphics/Bitmap;", "fullSizeImage", "timeStampSeconds", "", "cacheBitmaps", "", "shouldTimeStampPhoto", "shouldPostProcess", "shouldSaveToGallery", "<init>", "(Ljava/lang/String;Lcom/cccis/framework/core/android/net/UriPair;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Ljava/lang/Long;ZLjava/lang/Boolean;ZLjava/lang/Boolean;)V", "getGuid", "()Ljava/lang/String;", "getUris", "()Lcom/cccis/framework/core/android/net/UriPair;", "getThumbnail", "()Landroid/graphics/Bitmap;", "getFullSizeImage", "getTimeStampSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCacheBitmaps", "()Z", "getShouldTimeStampPhoto", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShouldPostProcess", "getShouldSaveToGallery", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProcessPhotoRequest {
    public static final int $stable = 8;
    private final boolean cacheBitmaps;
    private final Bitmap fullSizeImage;
    private final String guid;
    private final boolean shouldPostProcess;
    private final Boolean shouldSaveToGallery;
    private final Boolean shouldTimeStampPhoto;
    private final Bitmap thumbnail;
    private final Long timeStampSeconds;
    private final UriPair uris;

    public ProcessPhotoRequest(String guid, UriPair uriPair, Bitmap bitmap, Bitmap bitmap2, Long l, boolean z, Boolean bool, boolean z2, Boolean bool2) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.guid = guid;
        this.uris = uriPair;
        this.thumbnail = bitmap;
        this.fullSizeImage = bitmap2;
        this.timeStampSeconds = l;
        this.cacheBitmaps = z;
        this.shouldTimeStampPhoto = bool;
        this.shouldPostProcess = z2;
        this.shouldSaveToGallery = bool2;
    }

    public /* synthetic */ ProcessPhotoRequest(String str, UriPair uriPair, Bitmap bitmap, Bitmap bitmap2, Long l, boolean z, Boolean bool, boolean z2, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, uriPair, (i & 4) != 0 ? null : bitmap, (i & 8) != 0 ? null : bitmap2, (i & 16) != 0 ? null : l, z, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? null : bool2);
    }

    public final String getGuid() {
        return this.guid;
    }

    public final UriPair getUris() {
        return this.uris;
    }

    public final Bitmap getThumbnail() {
        return this.thumbnail;
    }

    public final Bitmap getFullSizeImage() {
        return this.fullSizeImage;
    }

    public final Long getTimeStampSeconds() {
        return this.timeStampSeconds;
    }

    public final boolean getCacheBitmaps() {
        return this.cacheBitmaps;
    }

    public final Boolean getShouldTimeStampPhoto() {
        return this.shouldTimeStampPhoto;
    }

    public final boolean getShouldPostProcess() {
        return this.shouldPostProcess;
    }

    public final Boolean getShouldSaveToGallery() {
        return this.shouldSaveToGallery;
    }
}
