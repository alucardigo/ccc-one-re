package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note;

import android.app.Activity;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemNoteDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\fH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/note/SopItemNoteDetailModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/note/SopItemNoteDetailFragment;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "statusOverride", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;)V", "saveAsync", "", "activity", "Landroid/app/Activity;", "executeSaveItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemNoteDetailModel extends SopItemDetailBaseModel<SopItemNoteDetailModel, SopItemNoteDetailFragment> {
    public static final int $stable = 8;
    private final WorkFileSopItemStatusType statusOverride;

    /* JADX INFO: compiled from: SopItemNoteDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkFileSopItemStatusType.values().length];
            try {
                iArr[WorkFileSopItemStatusType.Positive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkFileSopItemStatusType.Negative.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkFileSopItemStatusType.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkFileSopItemStatusType.NotTriggered.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemNoteDetailModel(WorkFileSopItem sopItem, WorkFile workfile, WorkFileSopItemStatusType workFileSopItemStatusType) {
        super(sopItem, workfile);
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        this.statusOverride = workFileSopItemStatusType;
    }

    public final void saveAsync(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (validateNoteInput() != null) {
            SopItemDetailBaseFragment<SopItemNoteDetailModel> fragment = getFragment();
            if (fragment != null) {
                fragment.showNoteRequiredError();
                return;
            }
            return;
        }
        WorkFileSopItemStatusType workFileSopItemStatusType = this.statusOverride;
        if (workFileSopItemStatusType != null) {
            setStatus(workFileSopItemStatusType);
        }
        saveItem(activity);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel
    public void executeSaveItem() {
        int i = WhenMappings.$EnumSwitchMapping$0[getStatus().ordinal()];
        if (i == 1) {
            getService().affirmSopItem(this, this);
            return;
        }
        if (i == 2) {
            getService().failSopItem(this, this);
        } else if (i == 3) {
            getService().denySopItem(this, this);
        } else {
            if (i == 4) {
                throw new RuntimeException();
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
