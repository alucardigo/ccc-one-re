package com.cccis.cccone.views.workFile.photoCapture;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.framework.camera.CameraActivityKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB¿\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010@\u001a\u00020AH\u0016J\u0018\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020AH\u0016R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0014\u0010\u000f\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0014\u0010\u0010\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u001a\u0010\u0011\u001a\u00020\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010+\"\u0004\b.\u0010/R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00101\"\u0004\b5\u00103R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0096\u000e¢\u0006\u0010\n\u0002\u00109\u001a\u0004\b\u0015\u00106\"\u0004\b7\u00108R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00101\"\u0004\b;\u00103R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0014\u0010\u0019\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010+R\u0014\u0010\u001a\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010+R\u0014\u0010\u001b\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010+¨\u0006H"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoCaptureContext;", "Landroid/os/Parcelable;", "source", "Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;", "createDate", "Ljava/util/Date;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "cameraType", "Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;", "cameraMode", "Lcom/cccis/cccone/views/workFile/photoCapture/CameraMode;", "allowMultiPhotoImport", "", CameraActivityKt.EXTRA_DISPLAY_THUMBNAILS, "allowsMultiplePhotoCapture", "isRetake", "imageGuid", "", "imageLabel", "isPrimary", "analyticsLabel", "uiEventOrigin", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContextOrigin;", "shouldScrollToBottom", "useFrontCamera", "isChecklist", "<init>", "(Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;Ljava/util/Date;Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;Lcom/cccis/cccone/views/workFile/photoCapture/CameraMode;ZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContextOrigin;ZZZ)V", "getSource", "()Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;", "getCreateDate", "()Ljava/util/Date;", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "setClassificationType", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getCameraType", "()Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;", "getCameraMode", "()Lcom/cccis/cccone/views/workFile/photoCapture/CameraMode;", "getAllowMultiPhotoImport", "()Z", "getShouldDisplayThumbnails", "getAllowsMultiplePhotoCapture", "setRetake", "(Z)V", "getImageGuid", "()Ljava/lang/String;", "setImageGuid", "(Ljava/lang/String;)V", "getImageLabel", "setImageLabel", "()Ljava/lang/Boolean;", "setPrimary", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAnalyticsLabel", "setAnalyticsLabel", "getUiEventOrigin", "()Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContextOrigin;", "getShouldScrollToBottom", "getUseFrontCamera", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfilePhotoCaptureContext implements IWorkfilePhotoCaptureContext, Parcelable {
    private final boolean allowMultiPhotoImport;
    private final boolean allowsMultiplePhotoCapture;
    private String analyticsLabel;
    private final CameraMode cameraMode;
    private final CameraType cameraType;
    private AttachmentClassificationType classificationType;
    private final Date createDate;
    private String imageGuid;
    private String imageLabel;
    private final boolean isChecklist;
    private Boolean isPrimary;
    private boolean isRetake;
    private final boolean shouldDisplayThumbnails;
    private final boolean shouldScrollToBottom;
    private final PhotoCaptureSource source;
    private final WorkfilePhotoCaptureContextOrigin uiEventOrigin;
    private final boolean useFrontCamera;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<WorkfilePhotoCaptureContext> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkfilePhotoCaptureContext> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfilePhotoCaptureContext createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PhotoCaptureSource photoCaptureSourceValueOf = parcel.readInt() == 0 ? null : PhotoCaptureSource.valueOf(parcel.readString());
            Date date = (Date) parcel.readSerializable();
            AttachmentClassificationType attachmentClassificationTypeValueOf = AttachmentClassificationType.valueOf(parcel.readString());
            CameraType cameraTypeValueOf = CameraType.valueOf(parcel.readString());
            CameraMode cameraModeValueOf = CameraMode.valueOf(parcel.readString());
            boolean z2 = true;
            boolean z3 = false;
            boolean z4 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = z2;
            }
            if (parcel.readInt() != 0) {
                z = false;
            } else {
                z2 = z3;
                z = z2;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? true : z);
            }
            boolean z5 = true;
            String string3 = parcel.readString();
            WorkfilePhotoCaptureContextOrigin workfilePhotoCaptureContextOriginValueOf = parcel.readInt() != 0 ? WorkfilePhotoCaptureContextOrigin.valueOf(parcel.readString()) : null;
            if (parcel.readInt() == 0) {
                z5 = z;
            }
            if (parcel.readInt() == 0) {
                z5 = z;
            }
            if (parcel.readInt() == 0) {
                z5 = z;
            }
            return new WorkfilePhotoCaptureContext(photoCaptureSourceValueOf, date, attachmentClassificationTypeValueOf, cameraTypeValueOf, cameraModeValueOf, z4, z2, z3, z2, string, string2, boolValueOf, string3, workfilePhotoCaptureContextOriginValueOf, z5, z5, z5);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfilePhotoCaptureContext[] newArray(int i) {
            return new WorkfilePhotoCaptureContext[i];
        }
    }

    public WorkfilePhotoCaptureContext() {
        this(null, null, null, null, null, false, false, false, false, null, null, null, null, null, false, false, false, 131071, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        PhotoCaptureSource photoCaptureSource = this.source;
        if (photoCaptureSource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(photoCaptureSource.name());
        }
        dest.writeSerializable(this.createDate);
        dest.writeString(this.classificationType.name());
        dest.writeString(this.cameraType.name());
        dest.writeString(this.cameraMode.name());
        dest.writeInt(this.allowMultiPhotoImport ? 1 : 0);
        dest.writeInt(this.shouldDisplayThumbnails ? 1 : 0);
        dest.writeInt(this.allowsMultiplePhotoCapture ? 1 : 0);
        dest.writeInt(this.isRetake ? 1 : 0);
        dest.writeString(this.imageGuid);
        dest.writeString(this.imageLabel);
        Boolean bool = this.isPrimary;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.analyticsLabel);
        WorkfilePhotoCaptureContextOrigin workfilePhotoCaptureContextOrigin = this.uiEventOrigin;
        if (workfilePhotoCaptureContextOrigin == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(workfilePhotoCaptureContextOrigin.name());
        }
        dest.writeInt(this.shouldScrollToBottom ? 1 : 0);
        dest.writeInt(this.useFrontCamera ? 1 : 0);
        dest.writeInt(this.isChecklist ? 1 : 0);
    }

    public WorkfilePhotoCaptureContext(PhotoCaptureSource photoCaptureSource, Date date, AttachmentClassificationType classificationType, CameraType cameraType, CameraMode cameraMode, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, Boolean bool, String str3, WorkfilePhotoCaptureContextOrigin workfilePhotoCaptureContextOrigin, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(classificationType, "classificationType");
        Intrinsics.checkNotNullParameter(cameraType, "cameraType");
        Intrinsics.checkNotNullParameter(cameraMode, "cameraMode");
        this.source = photoCaptureSource;
        this.createDate = date;
        this.classificationType = classificationType;
        this.cameraType = cameraType;
        this.cameraMode = cameraMode;
        this.allowMultiPhotoImport = z;
        this.shouldDisplayThumbnails = z2;
        this.allowsMultiplePhotoCapture = z3;
        this.isRetake = z4;
        this.imageGuid = str;
        this.imageLabel = str2;
        this.isPrimary = bool;
        this.analyticsLabel = str3;
        this.uiEventOrigin = workfilePhotoCaptureContextOrigin;
        this.shouldScrollToBottom = z5;
        this.useFrontCamera = z6;
        this.isChecklist = z7;
    }

    public /* synthetic */ WorkfilePhotoCaptureContext(PhotoCaptureSource photoCaptureSource, Date date, AttachmentClassificationType attachmentClassificationType, CameraType cameraType, CameraMode cameraMode, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, Boolean bool, String str3, WorkfilePhotoCaptureContextOrigin workfilePhotoCaptureContextOrigin, boolean z5, boolean z6, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PhotoCaptureSource.Camera : photoCaptureSource, (i & 2) != 0 ? null : date, (i & 4) != 0 ? AttachmentClassificationType.Undefined : attachmentClassificationType, (i & 8) != 0 ? CameraType.Normal : cameraType, (i & 16) != 0 ? CameraMode.Manual : cameraMode, (i & 32) != 0 ? true : z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? null : str, (i & 1024) != 0 ? null : str2, (i & 2048) != 0 ? null : bool, (i & 4096) != 0 ? null : str3, (i & 8192) != 0 ? null : workfilePhotoCaptureContextOrigin, (i & 16384) != 0 ? false : z5, (i & 32768) != 0 ? false : z6, (i & 65536) != 0 ? false : z7);
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public PhotoCaptureSource getSource() {
        return this.source;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public Date getCreateDate() {
        return this.createDate;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public AttachmentClassificationType getClassificationType() {
        return this.classificationType;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public void setClassificationType(AttachmentClassificationType attachmentClassificationType) {
        Intrinsics.checkNotNullParameter(attachmentClassificationType, "<set-?>");
        this.classificationType = attachmentClassificationType;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public CameraType getCameraType() {
        return this.cameraType;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public CameraMode getCameraMode() {
        return this.cameraMode;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public boolean getAllowMultiPhotoImport() {
        return this.allowMultiPhotoImport;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public boolean getShouldDisplayThumbnails() {
        return this.shouldDisplayThumbnails;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public boolean getAllowsMultiplePhotoCapture() {
        return this.allowsMultiplePhotoCapture;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext, com.cccis.cccone.app.camera.IPhotoCaptureContext
    /* JADX INFO: renamed from: isRetake, reason: from getter */
    public boolean getIsRetake() {
        return this.isRetake;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public void setRetake(boolean z) {
        this.isRetake = z;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public String getImageGuid() {
        return this.imageGuid;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public void setImageGuid(String str) {
        this.imageGuid = str;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public String getImageLabel() {
        return this.imageLabel;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public void setImageLabel(String str) {
        this.imageLabel = str;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    /* JADX INFO: renamed from: isPrimary, reason: from getter */
    public Boolean getIsPrimary() {
        return this.isPrimary;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public void setPrimary(Boolean bool) {
        this.isPrimary = bool;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public String getAnalyticsLabel() {
        return this.analyticsLabel;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public void setAnalyticsLabel(String str) {
        this.analyticsLabel = str;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public WorkfilePhotoCaptureContextOrigin getUiEventOrigin() {
        return this.uiEventOrigin;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    public boolean getShouldScrollToBottom() {
        return this.shouldScrollToBottom;
    }

    @Override // com.cccis.cccone.app.camera.IPhotoCaptureContext
    public boolean getUseFrontCamera() {
        return this.useFrontCamera;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoCaptureContext
    /* JADX INFO: renamed from: isChecklist, reason: from getter */
    public boolean getIsChecklist() {
        return this.isChecklist;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "isRetake", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ WorkfilePhotoCaptureContext createInstance$default(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.createInstance(z);
        }

        public final WorkfilePhotoCaptureContext createInstance(boolean isRetake) {
            return new WorkfilePhotoCaptureContext(null, null, null, null, null, false, false, false, isRetake, null, null, null, null, null, false, false, false, 130815, null);
        }
    }
}
