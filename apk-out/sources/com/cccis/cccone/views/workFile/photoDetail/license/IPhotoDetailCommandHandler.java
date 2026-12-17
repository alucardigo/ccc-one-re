package com.cccis.cccone.views.workFile.photoDetail.license;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileLicensePlatePhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H&J\u0017\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/license/IPhotoDetailCommandHandler;", "", "onShareWithCustomerChanged", "", "shareWithCustomer", "", "onShareWithInsuranceChanged", "shareWithInsurance", "onIsPrimaryPhotoChanged", "isPrimary", "(Ljava/lang/Boolean;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPhotoDetailCommandHandler {
    void onIsPrimaryPhotoChanged(Boolean isPrimary);

    void onShareWithCustomerChanged(boolean shareWithCustomer);

    void onShareWithInsuranceChanged(boolean shareWithInsurance);
}
