package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.ui.android.base.IBindableViewModel;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: IThumbnailModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010&\u001a\u00020\u0012H\u0016R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0012\u0010\u001d\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0013R\u0012\u0010\u001f\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0013R\u0012\u0010!\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0013R\u0014\u0010\"\u001a\u0004\u0018\u00010#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/IThumbnailModel;", "Lcom/cccis/framework/ui/android/base/IBindableViewModel;", "guid", "", "getGuid", "()Ljava/lang/String;", "setGuid", "(Ljava/lang/String;)V", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "getAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "setAttachment", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;)V", "label", "getLabel", "setLabel", "isEditable", "", "()Z", "isClickable", "type", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "getType", "()Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "createDateTime", "Ljava/util/Date;", "getCreateDateTime", "()Ljava/util/Date;", "canCaptureNewPhoto", "getCanCaptureNewPhoto", "noPhotoAvailable", "getNoPhotoAvailable", "isImageResourceDisplayed", "imageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "getImageOptions", "()Lcom/cccis/framework/core/android/imaging/Options;", "isLabelVisible", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IThumbnailModel extends IBindableViewModel {
    WorkFileAttachment getAttachment();

    boolean getCanCaptureNewPhoto();

    Date getCreateDateTime();

    String getGuid();

    Options getImageOptions();

    String getLabel();

    boolean getNoPhotoAvailable();

    PhotoThumbnailType getType();

    boolean isClickable();

    boolean isEditable();

    boolean isImageResourceDisplayed();

    void setAttachment(WorkFileAttachment workFileAttachment);

    void setGuid(String str);

    void setLabel(String str);

    /* JADX INFO: compiled from: IThumbnailModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isLabelVisible(IThumbnailModel iThumbnailModel) {
            return IThumbnailModel.super.isLabelVisible();
        }
    }

    default boolean isLabelVisible() {
        String label = getLabel();
        return !(label == null || label.length() == 0);
    }
}
