package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoCaptureStatus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "", "<init>", "()V", "NewPhoto", "RetakePhoto", "CancelCapture", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus$CancelCapture;", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus$NewPhoto;", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus$RetakePhoto;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PhotoCaptureStatus {
    public static final int $stable = 0;

    public /* synthetic */ PhotoCaptureStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: PhotoCaptureStatus.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus$NewPhoto;", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "<init>", "(Ljava/util/List;)V", "getAttachments", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NewPhoto extends PhotoCaptureStatus {
        public static final int $stable = 8;
        private final List<WorkFileAttachment> attachments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NewPhoto copy$default(NewPhoto newPhoto, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = newPhoto.attachments;
            }
            return newPhoto.copy(list);
        }

        public final List<WorkFileAttachment> component1() {
            return this.attachments;
        }

        public final NewPhoto copy(List<? extends WorkFileAttachment> attachments) {
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            return new NewPhoto(attachments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NewPhoto) && Intrinsics.areEqual(this.attachments, ((NewPhoto) other).attachments);
        }

        public int hashCode() {
            return this.attachments.hashCode();
        }

        public String toString() {
            return "NewPhoto(attachments=" + this.attachments + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NewPhoto(List<? extends WorkFileAttachment> attachments) {
            super(null);
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            this.attachments = attachments;
        }

        public final List<WorkFileAttachment> getAttachments() {
            return this.attachments;
        }
    }

    private PhotoCaptureStatus() {
    }

    /* JADX INFO: compiled from: PhotoCaptureStatus.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus$RetakePhoto;", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "<init>", "(Ljava/util/List;)V", "getAttachments", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class RetakePhoto extends PhotoCaptureStatus {
        public static final int $stable = 8;
        private final List<WorkFileAttachment> attachments;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RetakePhoto copy$default(RetakePhoto retakePhoto, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = retakePhoto.attachments;
            }
            return retakePhoto.copy(list);
        }

        public final List<WorkFileAttachment> component1() {
            return this.attachments;
        }

        public final RetakePhoto copy(List<? extends WorkFileAttachment> attachments) {
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            return new RetakePhoto(attachments);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RetakePhoto) && Intrinsics.areEqual(this.attachments, ((RetakePhoto) other).attachments);
        }

        public int hashCode() {
            return this.attachments.hashCode();
        }

        public String toString() {
            return "RetakePhoto(attachments=" + this.attachments + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RetakePhoto(List<? extends WorkFileAttachment> attachments) {
            super(null);
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            this.attachments = attachments;
        }

        public final List<WorkFileAttachment> getAttachments() {
            return this.attachments;
        }
    }

    /* JADX INFO: compiled from: PhotoCaptureStatus.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus$CancelCapture;", "Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureStatus;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CancelCapture extends PhotoCaptureStatus {
        public static final int $stable = 0;
        public static final CancelCapture INSTANCE = new CancelCapture();

        private CancelCapture() {
            super(null);
        }
    }
}
