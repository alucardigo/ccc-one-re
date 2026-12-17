package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardAccountType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ImageLoadState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeItemViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PreDefinedPunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchItemModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimeClockSelectLaborPreviews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002\u001a:\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0002\u001a\r\u0010\u0011\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0015\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0016\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013¨\u0006\u0017"}, d2 = {"previewPunch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "previewLaborAccount", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "id", "", "name", "", "previewRepairOrder", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "", "ownerName", "repairOrderNumber", "vehicleDetails", "isSelected", "", "selectedLaborAccount", "TimeClockLaborTypeRowSelectedLaboredPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "TimeClockLaborTypeRowUnselectedUnlaboredPreview", "TimeClockSelectLaborTypeViewFreshEntryDisabledPreview", "TimeClockSelectLaborTypeViewAllLaboredEnabledPreview", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectLaborPreviewsKt {
    static final Unit TimeClockLaborTypeRowSelectedLaboredPreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockLaborTypeRowSelectedLaboredPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockLaborTypeRowUnselectedUnlaboredPreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockLaborTypeRowUnselectedUnlaboredPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectLaborTypeViewAllLaboredEnabledPreview$lambda$4(int i, Composer composer, int i2) {
        TimeClockSelectLaborTypeViewAllLaboredEnabledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectLaborTypeViewFreshEntryDisabledPreview$lambda$4(int i, Composer composer, int i2) {
        TimeClockSelectLaborTypeViewFreshEntryDisabledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final TimeClockPunch previewPunch() {
        return new TimeClockPunch(new PunchTypeItem((String) null, (Long) null, (Long) null, "Default Punch Type", PunchType.Work, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, (PreDefinedPunchType) null, 262119, (DefaultConstructorMarker) null));
    }

    private static final TimecardLaborAccount previewLaborAccount(int i, String str) {
        return new TimecardLaborAccount(Integer.valueOf(i), str, (Integer) null, true, TimecardAccountType.LaborAccount, "Labor", TimecardLaborType.LAB, false, 0.0d, i, 4, (DefaultConstructorMarker) null);
    }

    private static final TimeClockRepairOrderModel previewRepairOrder(long j, String str, String str2, String str3, boolean z, TimecardLaborAccount timecardLaborAccount) {
        List listListOf = CollectionsKt.listOf((Object[]) new TimecardLaborAccount[]{previewLaborAccount(1, "Body"), previewLaborAccount(2, "Paint")});
        Repairer repairer = new Repairer();
        WorkfileSearchItemModel workfileSearchItemModel = new WorkfileSearchItemModel(j, str, str2, "First", "Last", str2, str3, "AB", false, 1, (String) null, (String) null, str2, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (Boolean) null, (Boolean) null, 1073736704, (DefaultConstructorMarker) null);
        PickerItem pickerItem = timecardLaborAccount != null ? new PickerItem(String.valueOf(timecardLaborAccount.getId()), timecardLaborAccount.getName(), timecardLaborAccount, true) : null;
        List<TimecardLaborAccount> list = listListOf;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (TimecardLaborAccount timecardLaborAccount2 : list) {
            arrayList.add(new PickerItem(String.valueOf(timecardLaborAccount2.getId()), timecardLaborAccount2.getName(), timecardLaborAccount2, Intrinsics.areEqual(timecardLaborAccount2.getId(), timecardLaborAccount != null ? timecardLaborAccount.getId() : null)));
        }
        return new TimeClockRepairOrderModel(repairer, z, (ImageLoadState) null, workfileSearchItemModel, false, listListOf, timecardLaborAccount, new DropDownFieldProperty("laborType", "Labor Type *", pickerItem, "Labor Type *", (List) arrayList, true, false, false, false, false, (FormFieldValidationError) null, 1984, (DefaultConstructorMarker) null), 20, (DefaultConstructorMarker) null);
    }

    private static final void TimeClockLaborTypeRowSelectedLaboredPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1119067918);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockLaborTypeRowSelectedLaboredPreview)104@4963L2,104@4992L2,104@4897L98:TimeClockSelectLaborPreviews.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1119067918, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockLaborTypeRowSelectedLaboredPreview (TimeClockSelectLaborPreviews.kt:92)");
            }
            TimeClockSelectLaborTypeItemViewModel timeClockSelectLaborTypeItemViewModel = new TimeClockSelectLaborTypeItemViewModel(previewRepairOrder(1L, "Jane Doe", "10234", "2022 Honda Accord", true, previewLaborAccount(1, "Body")), PreviewAttachmentService.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1682462384, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1682463312, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeClockSelectLaborPreviewsKt.TimeClockLaborTypeRowSelectedLaboredPreview$lambda$1$0((PickerItem) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectLaborTypeViewKt.TimeClockLaborTypeRow(timeClockSelectLaborTypeItemViewModel, function0, (Function1) objRememberedValue2, composerStartRestartGroup, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectLaborPreviewsKt.TimeClockLaborTypeRowSelectedLaboredPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockLaborTypeRowSelectedLaboredPreview$lambda$1$0(PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void TimeClockLaborTypeRowUnselectedUnlaboredPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1268142748);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockLaborTypeRowUnselectedUnlaboredPreview)121@5614L2,121@5643L2,121@5548L98:TimeClockSelectLaborPreviews.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1268142748, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockLaborTypeRowUnselectedUnlaboredPreview (TimeClockSelectLaborPreviews.kt:109)");
            }
            TimeClockSelectLaborTypeItemViewModel timeClockSelectLaborTypeItemViewModel = new TimeClockSelectLaborTypeItemViewModel(previewRepairOrder(2L, "John Smith", "10235", "2019 Toyota Camry", false, null), PreviewAttachmentService.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1085514658, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1085513730, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeClockSelectLaborPreviewsKt.TimeClockLaborTypeRowUnselectedUnlaboredPreview$lambda$1$0((PickerItem) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectLaborTypeViewKt.TimeClockLaborTypeRow(timeClockSelectLaborTypeItemViewModel, function0, (Function1) objRememberedValue2, composerStartRestartGroup, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectLaborPreviewsKt.TimeClockLaborTypeRowUnselectedUnlaboredPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockLaborTypeRowUnselectedUnlaboredPreview$lambda$1$0(PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void TimeClockSelectLaborTypeViewFreshEntryDisabledPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1065530237);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectLaborTypeViewFreshEntryDisabledPreview)139@6554L2,140@6583L2,141@6607L2,142@6638L2,137@6476L171:TimeClockSelectLaborPreviews.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1065530237, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborTypeViewFreshEntryDisabledPreview (TimeClockSelectLaborPreviews.kt:126)");
            }
            List<TimeClockRepairOrderModel> listListOf = CollectionsKt.listOf((Object[]) new TimeClockRepairOrderModel[]{previewRepairOrder(1L, "Jane Doe", "10234", "2022 Honda Accord", true, previewLaborAccount(1, "Body")), previewRepairOrder(2L, "John Smith", "10235", "2019 Toyota Camry", true, null), previewRepairOrder(3L, "Maria Garcia", "10236", "2021 Ford F-150", false, null)});
            TimeClockSelectLaborTypeViewModel timeClockSelectLaborTypeViewModel = new TimeClockSelectLaborTypeViewModel(TimeClockSelectLaborTypeModel.INSTANCE.create(listListOf, listListOf), PreviewAttachmentService.INSTANCE, previewPunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1772367583, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1772368511, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function1 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1772369279, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function0 function2 = (Function0) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1772370271, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectLaborTypeViewKt.TimeClockSelectLaborTypeView(timeClockSelectLaborTypeViewModel, function0, function1, function2, (Function0) objRememberedValue4, null, composerStartRestartGroup, 28080, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectLaborPreviewsKt.TimeClockSelectLaborTypeViewFreshEntryDisabledPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockSelectLaborTypeViewAllLaboredEnabledPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-23369424);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectLaborTypeViewAllLaboredEnabledPreview)160@7434L2,161@7463L2,162@7487L2,163@7518L2,158@7356L171:TimeClockSelectLaborPreviews.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-23369424, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborTypeViewAllLaboredEnabledPreview (TimeClockSelectLaborPreviews.kt:148)");
            }
            List<TimeClockRepairOrderModel> listListOf = CollectionsKt.listOf((Object[]) new TimeClockRepairOrderModel[]{previewRepairOrder(1L, "Jane Doe", "10234", "2022 Honda Accord", true, previewLaborAccount(1, "Body")), previewRepairOrder(2L, "John Smith", "10235", "2019 Toyota Camry", true, previewLaborAccount(2, "Paint"))});
            TimeClockSelectLaborTypeViewModel timeClockSelectLaborTypeViewModel = new TimeClockSelectLaborTypeViewModel(TimeClockSelectLaborTypeModel.INSTANCE.create(listListOf, listListOf), PreviewAttachmentService.INSTANCE, previewPunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -983157582, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -983156654, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function0 function1 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -983155886, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function0 function2 = (Function0) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -983154894, "CC(remember):TimeClockSelectLaborPreviews.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectLaborTypeViewKt.TimeClockSelectLaborTypeView(timeClockSelectLaborTypeViewModel, function0, function1, function2, (Function0) objRememberedValue4, null, composerStartRestartGroup, 28080, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectLaborPreviewsKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectLaborPreviewsKt.TimeClockSelectLaborTypeViewAllLaboredEnabledPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
