package com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoProcessorResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u0096\u0080\u0004J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/PhotoProcessorResult;", "", "guid", "", "fullSizeImageBuffer", "", "thumbnailImageBuffer", "exifData", "<init>", "(Ljava/lang/String;[B[B[B)V", "getGuid", "()Ljava/lang/String;", "getFullSizeImageBuffer", "()[B", "getThumbnailImageBuffer", "getExifData", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PhotoProcessorResult {
    private final byte[] exifData;
    private final byte[] fullSizeImageBuffer;
    private final String guid;
    private final byte[] thumbnailImageBuffer;

    public static /* synthetic */ PhotoProcessorResult copy$default(PhotoProcessorResult photoProcessorResult, String str, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = photoProcessorResult.guid;
        }
        if ((i & 2) != 0) {
            bArr = photoProcessorResult.fullSizeImageBuffer;
        }
        if ((i & 4) != 0) {
            bArr2 = photoProcessorResult.thumbnailImageBuffer;
        }
        if ((i & 8) != 0) {
            bArr3 = photoProcessorResult.exifData;
        }
        return photoProcessorResult.copy(str, bArr, bArr2, bArr3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getFullSizeImageBuffer() {
        return this.fullSizeImageBuffer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getThumbnailImageBuffer() {
        return this.thumbnailImageBuffer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final byte[] getExifData() {
        return this.exifData;
    }

    public final PhotoProcessorResult copy(String guid, byte[] fullSizeImageBuffer, byte[] thumbnailImageBuffer, byte[] exifData) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(fullSizeImageBuffer, "fullSizeImageBuffer");
        return new PhotoProcessorResult(guid, fullSizeImageBuffer, thumbnailImageBuffer, exifData);
    }

    public String toString() {
        return "PhotoProcessorResult(guid=" + this.guid + ", fullSizeImageBuffer=" + Arrays.toString(this.fullSizeImageBuffer) + ", thumbnailImageBuffer=" + Arrays.toString(this.thumbnailImageBuffer) + ", exifData=" + Arrays.toString(this.exifData) + ")";
    }

    public PhotoProcessorResult(String guid, byte[] fullSizeImageBuffer, byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(fullSizeImageBuffer, "fullSizeImageBuffer");
        this.guid = guid;
        this.fullSizeImageBuffer = fullSizeImageBuffer;
        this.thumbnailImageBuffer = bArr;
        this.exifData = bArr2;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final byte[] getFullSizeImageBuffer() {
        return this.fullSizeImageBuffer;
    }

    public final byte[] getThumbnailImageBuffer() {
        return this.thumbnailImageBuffer;
    }

    public final byte[] getExifData() {
        return this.exifData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        PhotoProcessorResult photoProcessorResult = (PhotoProcessorResult) other;
        if (!Intrinsics.areEqual(this.guid, photoProcessorResult.guid) || !Arrays.equals(this.fullSizeImageBuffer, photoProcessorResult.fullSizeImageBuffer)) {
            return false;
        }
        byte[] bArr = this.thumbnailImageBuffer;
        if (bArr != null) {
            byte[] bArr2 = photoProcessorResult.thumbnailImageBuffer;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (photoProcessorResult.thumbnailImageBuffer != null) {
            return false;
        }
        byte[] bArr3 = this.exifData;
        if (bArr3 != null) {
            byte[] bArr4 = photoProcessorResult.exifData;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (photoProcessorResult.exifData != null) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((this.guid.hashCode() * 31) + Arrays.hashCode(this.fullSizeImageBuffer)) * 31;
        byte[] bArr = this.thumbnailImageBuffer;
        int iHashCode2 = (iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        byte[] bArr2 = this.exifData;
        return iHashCode2 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0);
    }
}
