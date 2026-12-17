package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail;

import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.checkbox.SopItemBooleanDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.checkbox.SopItemBooleanModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history.SopItemHistoryModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note.SopItemNoteDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note.SopItemNoteDetailModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.noteRequired.SopItemNoteRequiredDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.noteRequired.SopItemNoteRequiredModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail.SopItemPassFailDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail.SopItemPassFailModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photoRequired.SopItemPhotoRequiredDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.photoRequired.SopItemPhotoRequiredModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.SopItemUPDDetailFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.SopItemUPDDetailModel;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDetailFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/SopItemDetailFactory;", "", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "createViewModelFor", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseModel;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "createHistoryModelFor", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryModel;", "createNoteDetailModelFor", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/note/SopItemNoteDetailModel;", "statusOverride", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "createFragmentFor", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseFragment;", "vm", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemDetailFactory {
    public static final int $stable = 8;
    private final ITimeFormatProvider timeFormatProvider;

    /* JADX INFO: compiled from: SopItemDetailFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SopItemType.values().length];
            try {
                iArr[SopItemType.Checkbox.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SopItemType.PassFail.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SopItemType.YesNo.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SopItemType.NoteRequired.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SopItemType.PhotoRequired.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SopItemType.DashLightsBefore.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SopItemType.DashLightsAfter.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SopItemType.UPD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SopItemType.RadioPresets.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SopItemType.SeatPositions.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SopItemType.ConvertRO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SopItemType.Signature.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SopItemType.FormLetter.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public SopItemDetailFactory(ITimeFormatProvider timeFormatProvider) {
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        this.timeFormatProvider = timeFormatProvider;
    }

    public final SopItemDetailBaseModel<?, ?> createViewModelFor(WorkFileSopItem sopItem, WorkFile workfile) {
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        switch (WhenMappings.$EnumSwitchMapping$0[sopItem.sopItemType.ordinal()]) {
            case 1:
                return new SopItemBooleanModel(sopItem, workfile);
            case 2:
            case 3:
                return new SopItemPassFailModel(sopItem, workfile);
            case 4:
                return new SopItemNoteRequiredModel(sopItem, workfile);
            case 5:
                return new SopItemPhotoRequiredModel(sopItem, workfile);
            case 6:
            case 7:
                return new SopItemDashLightsModel(sopItem, workfile);
            case 8:
                return new SopItemUPDDetailModel(sopItem, workfile);
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException("SopItemDetailFactory::createViewModelFor " + sopItem.sopItemType.name() + " not implemented");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final SopItemHistoryModel createHistoryModelFor(WorkFileSopItem sopItem, WorkFile workfile) {
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        return new SopItemHistoryModel(sopItem, workfile, this.timeFormatProvider);
    }

    public final SopItemNoteDetailModel createNoteDetailModelFor(WorkFileSopItem sopItem, WorkFile workfile, WorkFileSopItemStatusType statusOverride) {
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        return new SopItemNoteDetailModel(sopItem, workfile, statusOverride);
    }

    public final SopItemBaseFragment createFragmentFor(SopItemBaseModel<?> vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (vm instanceof SopItemNoteDetailModel) {
            return new SopItemNoteDetailFragment((SopItemNoteDetailModel) vm);
        }
        if (vm instanceof SopItemBooleanModel) {
            return new SopItemBooleanDetailFragment((SopItemBooleanModel) vm);
        }
        if (vm instanceof SopItemPassFailModel) {
            return new SopItemPassFailDetailFragment((SopItemPassFailModel) vm);
        }
        if (vm instanceof SopItemNoteRequiredModel) {
            return new SopItemNoteRequiredDetailFragment((SopItemNoteRequiredModel) vm);
        }
        if (vm instanceof SopItemPhotoRequiredModel) {
            return new SopItemPhotoRequiredDetailFragment((SopItemPhotoRequiredModel) vm);
        }
        if (vm instanceof SopItemDashLightsModel) {
            return new SopItemDashLightsDetailFragment((SopItemDashLightsModel) vm);
        }
        if (vm instanceof SopItemUPDDetailModel) {
            return new SopItemUPDDetailFragment((SopItemUPDDetailModel) vm);
        }
        if (vm instanceof SopItemHistoryModel) {
            return new SopItemHistoryFragment((SopItemHistoryModel) vm);
        }
        throw new IllegalArgumentException("SopItemDetailFactory::createFragmentFor " + vm.getClass().getSimpleName() + " not implemented");
    }
}
