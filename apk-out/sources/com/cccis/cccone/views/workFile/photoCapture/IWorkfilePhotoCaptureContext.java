package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.cccone.app.camera.IPhotoCaptureContext;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.framework.camera.CameraActivityKt;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0012\u0010\u001e\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0018\u0010 \u001a\u00020\u0019X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u0004\u0018\u00010$X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u0004\u0018\u00010$X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\u001a\u0010,\u001a\u0004\u0018\u00010\u0019X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u0004\u0018\u00010$X¦\u000e¢\u0006\f\u001a\u0004\b1\u0010&\"\u0004\b2\u0010(R\u0014\u00103\u001a\u0004\u0018\u000104X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0012\u00107\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u001bR\u0012\u00109\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u001b¨\u0006:À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoCaptureContext;", "Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "source", "Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;", "getSource", "()Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;", "createDate", "Ljava/util/Date;", "getCreateDate", "()Ljava/util/Date;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "setClassificationType", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "cameraType", "Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;", "getCameraType", "()Lcom/cccis/cccone/views/workFile/photoCapture/CameraType;", "cameraMode", "Lcom/cccis/cccone/views/workFile/photoCapture/CameraMode;", "getCameraMode", "()Lcom/cccis/cccone/views/workFile/photoCapture/CameraMode;", "allowMultiPhotoImport", "", "getAllowMultiPhotoImport", "()Z", "allowsMultiplePhotoCapture", "getAllowsMultiplePhotoCapture", CameraActivityKt.EXTRA_DISPLAY_THUMBNAILS, "getShouldDisplayThumbnails", "isRetake", "setRetake", "(Z)V", "imageGuid", "", "getImageGuid", "()Ljava/lang/String;", "setImageGuid", "(Ljava/lang/String;)V", "imageLabel", "getImageLabel", "setImageLabel", "isPrimary", "()Ljava/lang/Boolean;", "setPrimary", "(Ljava/lang/Boolean;)V", "analyticsLabel", "getAnalyticsLabel", "setAnalyticsLabel", "uiEventOrigin", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContextOrigin;", "getUiEventOrigin", "()Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContextOrigin;", "shouldScrollToBottom", "getShouldScrollToBottom", "isChecklist", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfilePhotoCaptureContext extends IPhotoCaptureContext {
    boolean getAllowMultiPhotoImport();

    boolean getAllowsMultiplePhotoCapture();

    String getAnalyticsLabel();

    CameraMode getCameraMode();

    CameraType getCameraType();

    AttachmentClassificationType getClassificationType();

    Date getCreateDate();

    String getImageGuid();

    String getImageLabel();

    boolean getShouldDisplayThumbnails();

    boolean getShouldScrollToBottom();

    PhotoCaptureSource getSource();

    WorkfilePhotoCaptureContextOrigin getUiEventOrigin();

    /* JADX INFO: renamed from: isChecklist */
    boolean getIsChecklist();

    /* JADX INFO: renamed from: isPrimary */
    Boolean getIsPrimary();

    @Override // com.cccis.cccone.app.camera.IPhotoCaptureContext
    /* JADX INFO: renamed from: isRetake */
    boolean getIsRetake();

    void setAnalyticsLabel(String str);

    void setClassificationType(AttachmentClassificationType attachmentClassificationType);

    void setImageGuid(String str);

    void setImageLabel(String str);

    void setPrimary(Boolean bool);

    void setRetake(boolean z);
}
