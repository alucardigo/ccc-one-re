package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photoRequired;

import android.app.Activity;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemPhotoRequiredDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\nH\u0016¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/photoRequired/SopItemPhotoRequiredModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/photoRequired/SopItemPhotoRequiredDetailFragment;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;)V", "onComplete", "", "activity", "Landroid/app/Activity;", "executeSaveItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemPhotoRequiredModel extends SopItemDetailBaseModel<SopItemPhotoRequiredModel, SopItemPhotoRequiredDetailFragment> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemPhotoRequiredModel(WorkFileSopItem sopItem, WorkFile workfile) {
        super(sopItem, workfile);
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
    }

    public final void onComplete(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (validatePhotoInput() != null) {
            SopItemDetailBaseFragment<SopItemPhotoRequiredModel> fragment = getFragment();
            if (fragment != null) {
                fragment.showPhotoRequiredError();
                return;
            }
            return;
        }
        saveItem(activity);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel
    public void executeSaveItem() {
        getService().affirmSopItem(this, this);
    }
}
