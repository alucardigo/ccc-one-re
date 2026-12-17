package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail;

import android.app.Activity;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemPassFailDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\rH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/passFail/SopItemPassFailModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/passFail/SopItemPassFailDetailFragment;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;)V", "canSavePass", "", "canSaveFail", "onPass", "", "activity", "Landroid/app/Activity;", "onFail", "executeSaveItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemPassFailModel extends SopItemDetailBaseModel<SopItemPassFailModel, SopItemPassFailDetailFragment> {
    public static final int $stable = 8;
    private boolean canSaveFail;
    private boolean canSavePass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemPassFailModel(WorkFileSopItem sopItem, WorkFile workfile) {
        super(sopItem, workfile);
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
    }

    public final void onPass(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.canSavePass = true;
        saveItem(activity);
    }

    public final void onFail(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (validateNoteInput() != null) {
            SopItemDetailBaseFragment<SopItemPassFailModel> fragment = getFragment();
            if (fragment != null) {
                fragment.showNoteRequiredError();
                return;
            }
            return;
        }
        this.canSaveFail = true;
        saveItem(activity);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel
    public void executeSaveItem() {
        if (this.canSavePass) {
            getService().passSopItem(this, this);
        } else if (this.canSaveFail) {
            getService().failSopItem(this, this);
        }
        this.canSavePass = false;
        this.canSaveFail = false;
    }
}
