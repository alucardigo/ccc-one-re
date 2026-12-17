package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems;

import android.content.Context;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.ChecklistActions;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.CellActionInfo;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.CellActionSide;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemLeftRightSwipeCell;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemLeftSwipeCell;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemNoSwipeCell;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemCellFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/SopItemCellFactory;", "", "<init>", "()V", "createCellWithActions", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "context", "Landroid/content/Context;", "sopItemViewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemCellFactory {
    public static final int $stable = 0;
    public static final SopItemCellFactory INSTANCE = new SopItemCellFactory();

    /* JADX INFO: compiled from: SopItemCellFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SopItemType.values().length];
            try {
                iArr[SopItemType.PassFail.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SopItemType.YesNo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SopItemType.Checkbox.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SopItemType.DashLightsBefore.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SopItemType.DashLightsAfter.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SopItemType.NoteRequired.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SopItemType.PhotoRequired.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SopItemType.UPD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private SopItemCellFactory() {
    }

    public final SopItemCell createCellWithActions(Context context, ChecklistSopItemModel sopItemViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sopItemViewModel, "sopItemViewModel");
        if (!sopItemViewModel.isComplete()) {
            SopItemType sopItemType = sopItemViewModel.getSopItemType();
            switch (sopItemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[sopItemType.ordinal()]) {
                case 1:
                    SopItemLeftRightSwipeCell sopItemLeftRightSwipeCell = new SopItemLeftRightSwipeCell(context, null, 0, 6, null);
                    sopItemLeftRightSwipeCell.setCellActions(new CellActionInfo(CellActionSide.Left, ChecklistActions.Pass, R.color.secondaryGreen), new CellActionInfo(CellActionSide.Right, ChecklistActions.Fail, R.color.indicator_red));
                    return sopItemLeftRightSwipeCell;
                case 2:
                    SopItemLeftRightSwipeCell sopItemLeftRightSwipeCell2 = new SopItemLeftRightSwipeCell(context, null, 0, 6, null);
                    sopItemLeftRightSwipeCell2.setCellActions(new CellActionInfo(CellActionSide.Left, ChecklistActions.Yes, R.color.secondaryGreen), new CellActionInfo(CellActionSide.Right, ChecklistActions.No, R.color.indicator_red));
                    return sopItemLeftRightSwipeCell2;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    SopItemLeftSwipeCell sopItemLeftSwipeCell = new SopItemLeftSwipeCell(context, null, 0, 6, null);
                    sopItemLeftSwipeCell.setCellActions(new CellActionInfo(CellActionSide.Left, ChecklistActions.Complete, R.color.secondaryGreen), null);
                    return sopItemLeftSwipeCell;
                default:
                    return new SopItemNoSwipeCell(context, null, 0, 6, null);
            }
        }
        return new SopItemNoSwipeCell(context, null, 0, 6, null);
    }
}
