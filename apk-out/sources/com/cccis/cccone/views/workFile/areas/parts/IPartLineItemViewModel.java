package com.cccis.cccone.views.workFile.areas.parts;

import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import kotlin.Metadata;

/* JADX INFO: compiled from: PartLineItemViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H'¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/IPartLineItemViewModel;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsItemsModel;", "partNumberText", "", "lineNumberText", "partDescriptionText", "dueDateText", "roQuantityText", "orderedQuantityText", "receivedQuantityText", "statusText", "partStatus", "Lcom/cccis/cccone/views/workFile/areas/parts/PartStatus;", "statusIndicatorResource", "Lcom/cccis/framework/core/android/objectModel/Resource;", "imageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "dueDateTextColor", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPartLineItemViewModel extends PartsItemsModel {
    String dueDateText();

    int dueDateTextColor();

    default Options imageOptions() {
        return null;
    }

    String lineNumberText();

    String orderedQuantityText();

    String partDescriptionText();

    String partNumberText();

    PartStatus partStatus();

    String receivedQuantityText();

    String roQuantityText();

    Resource statusIndicatorResource();

    String statusText();

    /* JADX INFO: compiled from: PartLineItemViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Options imageOptions(IPartLineItemViewModel iPartLineItemViewModel) {
            return IPartLineItemViewModel.super.imageOptions();
        }
    }
}
