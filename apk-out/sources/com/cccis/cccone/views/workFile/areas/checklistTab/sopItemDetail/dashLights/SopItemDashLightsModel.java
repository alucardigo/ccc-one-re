package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights;

import android.app.Activity;
import com.cccis.cccone.p002domainobjects.DashLight;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemUpdateRequest;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemUpdateResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SopItemDashLightsModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010\u0019J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\b\u0010$\u001a\u00020!H\u0016J\b\u0010%\u001a\u00020\u001fH\u0002J\u0018\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010)\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0015¨\u0006*"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/SopItemDashLightsModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/SopItemDashLightsDetailFragment;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;)V", "dashLights", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/DashLightViewModel;", "getDashLights", "()Ljava/util/List;", "setDashLights", "(Ljava/util/List;)V", "originalDashLightSelections", "", "wasOtherWarningLightSelected", "", "isNoteRequired", "()Z", "createDashLightItemsWithBefore", "dashlightsBefore", "dashlightsAfter", "(Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/util/List;", "isOtherWarningLightSelected", "dashLightSelections", "getDashLightSelections", "()I", "validateNoteInput", "", "onComplete", "", "activity", "Landroid/app/Activity;", "executeSaveItem", "generateDashLightNotes", "onWorkfileSave", "result", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateResult;", "isDirty", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemDashLightsModel extends SopItemDetailBaseModel<SopItemDashLightsModel, SopItemDashLightsDetailFragment> {
    public static final int $stable = 8;
    private List<DashLightViewModel> dashLights;
    private final int originalDashLightSelections;
    private final boolean wasOtherWarningLightSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemDashLightsModel(WorkFileSopItem sopItem, WorkFile workfile) {
        super(sopItem, workfile);
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        this.dashLights = createDashLightItemsWithBefore(workfile.dashboardLightsBefore, workfile.dashboardLightsAfter);
        int dashLightSelections = getDashLightSelections();
        this.originalDashLightSelections = dashLightSelections;
        int iIntValue = dashLightSelections & DashLight.DashLightOther.getValue().intValue();
        Integer value = DashLight.DashLightOther.getValue();
        this.wasOtherWarningLightSelected = value != null && iIntValue == value.intValue();
    }

    public final List<DashLightViewModel> getDashLights() {
        return this.dashLights;
    }

    public final void setDashLights(List<DashLightViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dashLights = list;
    }

    public final boolean isNoteRequired() {
        return isOtherWarningLightSelected() && !this.wasOtherWarningLightSelected;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    private final List<DashLightViewModel> createDashLightItemsWithBefore(Integer dashlightsBefore, Integer dashlightsAfter) {
        int iIntValue;
        if (getSopItem().sopItemType == SopItemType.DashLightsAfter) {
            if (dashlightsAfter != null) {
                iIntValue = dashlightsAfter.intValue();
            } else {
                iIntValue = 0;
            }
        } else if (dashlightsBefore != null) {
            iIntValue = dashlightsBefore.intValue();
        } else {
            iIntValue = 0;
        }
        return CollectionsKt.mutableListOf(new DashLightViewModel(DashLight.DashLightABS, iIntValue), new DashLightViewModel(DashLight.DashLightAirbag, iIntValue), new DashLightViewModel(DashLight.DashLightBattery, iIntValue), new DashLightViewModel(DashLight.DashLightBrake, iIntValue), new DashLightViewModel(DashLight.DashLightEngine, iIntValue), new DashLightViewModel(DashLight.DashLightOilPressure, iIntValue), new DashLightViewModel(DashLight.DashLightTemperature, iIntValue), new DashLightViewModel(DashLight.DashLightTirePressure, iIntValue), new DashLightViewModel(DashLight.DashLightTraction, iIntValue), new DashLightViewModel(DashLight.DashLightOther, iIntValue));
    }

    private final boolean isOtherWarningLightSelected() {
        int dashLightSelections = getDashLightSelections() & DashLight.DashLightOther.getValue().intValue();
        Integer value = DashLight.DashLightOther.getValue();
        return value != null && dashLightSelections == value.intValue();
    }

    private final int getDashLightSelections() {
        int iIntValue = 0;
        for (DashLightViewModel dashLightViewModel : this.dashLights) {
            if (dashLightViewModel.isSelected()) {
                Integer value = dashLightViewModel.getDashLight().getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getId(...)");
                iIntValue |= value.intValue();
            }
        }
        return iIntValue;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel
    public String validateNoteInput() {
        if (!isNoteRequired()) {
            return null;
        }
        String note = getNote();
        if (note == null || StringsKt.isBlank(note)) {
            return "Note is required";
        }
        return null;
    }

    public final void onComplete(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (validateNoteInput() != null) {
            SopItemDetailBaseFragment<SopItemDashLightsModel> fragment = getFragment();
            if (fragment != null) {
                fragment.showNoteRequiredError();
                return;
            }
            return;
        }
        saveItem(activity);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel
    public void executeSaveItem() {
        SopItemDashLightsModel sopItemDashLightsModel = this;
        WorkFileSopItemUpdateRequest workFileSopItemUpdateRequestCreateSopItemUpdateRequest = getService().createSopItemUpdateRequest(sopItemDashLightsModel);
        workFileSopItemUpdateRequestCreateSopItemUpdateRequest.status = WorkFileSopItemStatusType.Positive;
        String str = workFileSopItemUpdateRequestCreateSopItemUpdateRequest.notes;
        if (str == null || str.length() == 0) {
            workFileSopItemUpdateRequestCreateSopItemUpdateRequest.notes = generateDashLightNotes();
            String str2 = workFileSopItemUpdateRequestCreateSopItemUpdateRequest.notes;
            if (str2 == null || str2.length() == 0) {
                workFileSopItemUpdateRequestCreateSopItemUpdateRequest.notes = SopItemDashLightsModelKt.DEFAULT_NOTE;
            }
        }
        if (getSopItemType() == SopItemType.DashLightsAfter) {
            workFileSopItemUpdateRequestCreateSopItemUpdateRequest.dashboardLightsAfter = Integer.valueOf(getDashLightSelections());
        } else {
            workFileSopItemUpdateRequestCreateSopItemUpdateRequest.dashboardLightsBefore = Integer.valueOf(getDashLightSelections());
        }
        getService().updateSopItem(sopItemDashLightsModel, workFileSopItemUpdateRequestCreateSopItemUpdateRequest, this);
    }

    private final String generateDashLightNotes() {
        List<DashLightViewModel> list = this.dashLights;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((DashLightViewModel) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        int size = arrayList2.size() - 1;
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DashLightViewModel dashLightViewModel = (DashLightViewModel) obj2;
            if (dashLightViewModel.isSelected()) {
                sb.append(dashLightViewModel.getDashLight().toString());
                if (i != size) {
                    sb.append(", ");
                }
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel
    public int onWorkfileSave(SopItemUpdateResult result, WorkFile workfile) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        boolean zUpdateSopItem = workfile.updateSopItem(result.getSopItem());
        if (zUpdateSopItem) {
            WorkFileAttachment attachment = result.getAttachment();
            if (attachment != null) {
                workfile.addAttachment(attachment);
            }
            if (getSopItemType() == SopItemType.DashLightsAfter) {
                workfile.dashboardLightsAfter = Integer.valueOf(getDashLightSelections());
            } else {
                workfile.dashboardLightsBefore = Integer.valueOf(getDashLightSelections());
            }
            IWorkfileRepository.addWorkfile$default(getWorkfileRepository(), workfile, false, 2, null);
        }
        return zUpdateSopItem ? -1 : 0;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    /* JADX INFO: renamed from: isDirty */
    public boolean getIsDirty() {
        return super.getIsDirty() || this.originalDashLightSelections != getDashLightSelections();
    }
}
