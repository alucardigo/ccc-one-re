package com.cccis.cccone.views.workFile.photoDetail.license;

import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BaseBottomSheetPickerListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileLicensePlatePhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/license/IPhotoLicenseStateHandler;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BaseBottomSheetPickerListener;", "onLicenseStateItemClicked", "", "stateCode", "", "vm", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPhotoLicenseStateHandler extends BaseBottomSheetPickerListener {
    void onLicenseStateItemClicked(String stateCode, WorkfileLicensePlatePhotoDetailViewModel vm);
}
