package com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoProcessorRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003JD\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010 J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/PhotoProcessorRequest;", "", "guid", "", "imageBuffer", "", "shouldTimeStamp", "", "shouldSaveToGallery", "shouldGenerateThumbnail", "<init>", "(Ljava/lang/String;[BLjava/lang/Boolean;Ljava/lang/Boolean;Z)V", "getGuid", "()Ljava/lang/String;", "getImageBuffer", "()[B", "getShouldTimeStamp", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getShouldSaveToGallery", "getShouldGenerateThumbnail", "()Z", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;[BLjava/lang/Boolean;Ljava/lang/Boolean;Z)Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/PhotoProcessorRequest;", "toString", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoProcessorRequest {
    private final String guid;
    private final byte[] imageBuffer;
    private final boolean shouldGenerateThumbnail;
    private final Boolean shouldSaveToGallery;
    private final Boolean shouldTimeStamp;

    public static /* synthetic */ PhotoProcessorRequest copy$default(PhotoProcessorRequest photoProcessorRequest, String str, byte[] bArr, Boolean bool, Boolean bool2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = photoProcessorRequest.guid;
        }
        if ((i & 2) != 0) {
            bArr = photoProcessorRequest.imageBuffer;
        }
        if ((i & 4) != 0) {
            bool = photoProcessorRequest.shouldTimeStamp;
        }
        if ((i & 8) != 0) {
            bool2 = photoProcessorRequest.shouldSaveToGallery;
        }
        if ((i & 16) != 0) {
            z = photoProcessorRequest.shouldGenerateThumbnail;
        }
        boolean z2 = z;
        Boolean bool3 = bool;
        return photoProcessorRequest.copy(str, bArr, bool3, bool2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getImageBuffer() {
        return this.imageBuffer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getShouldTimeStamp() {
        return this.shouldTimeStamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getShouldSaveToGallery() {
        return this.shouldSaveToGallery;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldGenerateThumbnail() {
        return this.shouldGenerateThumbnail;
    }

    public final PhotoProcessorRequest copy(String guid, byte[] imageBuffer, Boolean shouldTimeStamp, Boolean shouldSaveToGallery, boolean shouldGenerateThumbnail) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(imageBuffer, "imageBuffer");
        return new PhotoProcessorRequest(guid, imageBuffer, shouldTimeStamp, shouldSaveToGallery, shouldGenerateThumbnail);
    }

    public String toString() {
        return "PhotoProcessorRequest(guid=" + this.guid + ", imageBuffer=" + Arrays.toString(this.imageBuffer) + ", shouldTimeStamp=" + this.shouldTimeStamp + ", shouldSaveToGallery=" + this.shouldSaveToGallery + ", shouldGenerateThumbnail=" + this.shouldGenerateThumbnail + ")";
    }

    public PhotoProcessorRequest(String guid, byte[] imageBuffer, Boolean bool, Boolean bool2, boolean z) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(imageBuffer, "imageBuffer");
        this.guid = guid;
        this.imageBuffer = imageBuffer;
        this.shouldTimeStamp = bool;
        this.shouldSaveToGallery = bool2;
        this.shouldGenerateThumbnail = z;
    }

    public /* synthetic */ PhotoProcessorRequest(String str, byte[] bArr, Boolean bool, Boolean bool2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bArr, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? true : z);
    }

    public final String getGuid() {
        return this.guid;
    }

    public final byte[] getImageBuffer() {
        return this.imageBuffer;
    }

    public final Boolean getShouldTimeStamp() {
        return this.shouldTimeStamp;
    }

    public final Boolean getShouldSaveToGallery() {
        return this.shouldSaveToGallery;
    }

    public final boolean getShouldGenerateThumbnail() {
        return this.shouldGenerateThumbnail;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        PhotoProcessorRequest photoProcessorRequest = (PhotoProcessorRequest) other;
        return Intrinsics.areEqual(this.guid, photoProcessorRequest.guid) && Arrays.equals(this.imageBuffer, photoProcessorRequest.imageBuffer) && Intrinsics.areEqual(this.shouldTimeStamp, photoProcessorRequest.shouldTimeStamp) && Intrinsics.areEqual(this.shouldSaveToGallery, photoProcessorRequest.shouldSaveToGallery) && this.shouldGenerateThumbnail == photoProcessorRequest.shouldGenerateThumbnail;
    }

    public int hashCode() {
        int iHashCode = ((this.guid.hashCode() * 31) + Arrays.hashCode(this.imageBuffer)) * 31;
        Boolean bool = this.shouldTimeStamp;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.shouldSaveToGallery;
        return ((iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldGenerateThumbnail);
    }
}
