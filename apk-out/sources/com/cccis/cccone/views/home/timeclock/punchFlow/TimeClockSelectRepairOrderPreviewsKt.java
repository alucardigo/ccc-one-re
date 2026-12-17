package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.AssignedToMeFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ImageLoadState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.RepairOrderFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ResumeLastROsFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PreDefinedPunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchItemModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderPreviews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000?\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002*\u0001\u0001\u001a\b\u0010\u0003\u001a\u00020\u0004H\u0002\u001aX\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0002\u001a\r\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"previewAttachmentService", "com/cccis/cccone/views/home/timeclock/punchFlow/TimeClockSelectRepairOrderPreviewsKt$previewAttachmentService$1", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/TimeClockSelectRepairOrderPreviewsKt$previewAttachmentService$1;", "previewPunch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "previewRepairOrderModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "id", "", "ownerName", "", "jobNumber", "vehicleDetails", "estimatorInitials", "isEstimator", "", "isSelected", "imageLoadState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ImageLoadState;", "primaryPhotoGuid", "TimeClockRepairOrderRowPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "TimeClockSelectRepairOrderViewPreview", "androidApp", "previewAppDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectRepairOrderPreviewsKt {
    private static final TimeClockSelectRepairOrderPreviewsKt$previewAttachmentService$1 previewAttachmentService = new IAttachmentService() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$previewAttachmentService$1
        @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
        public Object downloadImage(String str, boolean z, Continuation<? super byte[]> continuation) {
            throw new UnsupportedOperationException("preview");
        }

        @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
        public Object downloadBitmap(String str, boolean z, Continuation<? super byte[]> continuation) {
            throw new UnsupportedOperationException("preview");
        }

        @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
        public Object downloadPDFAttachment(String str, Continuation<? super byte[]> continuation) {
            throw new UnsupportedOperationException("preview");
        }

        @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
        public Object updateAttachments(Long l, List<AttachmentHeader> list, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TimeClockRepairOrderRowPreview$lambda$1$0$0$0(boolean z) {
        return true;
    }

    static final Unit TimeClockRepairOrderRowPreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockRepairOrderRowPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectRepairOrderViewPreview$lambda$4(int i, Composer composer, int i2) {
        TimeClockSelectRepairOrderViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final TimeClockPunch previewPunch() {
        return new TimeClockPunch(new PunchTypeItem((String) null, (Long) null, (Long) null, "Default Punch Type", PunchType.Work, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, (PreDefinedPunchType) null, 262119, (DefaultConstructorMarker) null));
    }

    static /* synthetic */ TimeClockRepairOrderModel previewRepairOrderModel$default(long j, String str, String str2, String str3, String str4, boolean z, boolean z2, ImageLoadState imageLoadState, String str5, int i, Object obj) {
        return previewRepairOrderModel(j, str, str2, str3, str4, z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? ImageLoadState.Idle.INSTANCE : imageLoadState, (i & 256) != 0 ? null : str5);
    }

    private static final TimeClockRepairOrderModel previewRepairOrderModel(long j, String str, String str2, String str3, String str4, boolean z, boolean z2, ImageLoadState imageLoadState, String str5) {
        return new TimeClockRepairOrderModel(new Repairer(), z2, imageLoadState, new WorkfileSearchItemModel(j, str, str2, str, str, str2, str3, str4, z, 1, str5, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (Boolean) null, (Boolean) null, 1073739776, (DefaultConstructorMarker) null), false, (List) null, (TimecardLaborAccount) null, new DropDownFieldProperty("laborType", (String) null, (PickerItem) null, (String) null, CollectionsKt.emptyList(), false, false, false, false, false, (FormFieldValidationError) null, 2026, (DefaultConstructorMarker) null), 112, (DefaultConstructorMarker) null);
    }

    private static final void TimeClockRepairOrderRowPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(493249816);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockRepairOrderRowPreview)77@3883L1158,108@5046L124:TimeClockSelectRepairOrderPreviews.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(493249816, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockRepairOrderRowPreview (TimeClockSelectRepairOrderPreviews.kt:76)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1566673502, "CC(remember):TimeClockSelectRepairOrderPreviews.kt#9igjgp");
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                List listListOf = CollectionsKt.listOf((Object[]) new TimeClockRepairOrderModel[]{previewRepairOrderModel$default(1L, "Jane Doe", "RO-10234", "2022 Toyota Camry", "JD", false, true, null, null, 384, null), previewRepairOrderModel$default(2L, "John Smith", "RO-10235", "2019 Honda Civic", "AB", true, false, null, null, 448, null), previewRepairOrderModel$default(3L, "Alex Chen", "RO-10236", "", "CD", false, false, new ImageLoadState.Error(ImageLoadState.ImageLoadStateErrorReason.LoadFailed), "preview-guid", 64, null)});
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TimeClockRepairOrderViewModel((TimeClockRepairOrderModel) it.next(), previewAttachmentService));
                }
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            List<TimeClockRepairOrderViewModel> list = (List) arrayListRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1046822864, "C:TimeClockSelectRepairOrderPreviews.kt#7hypj7");
            composerStartRestartGroup.startReplaceGroup(-1557788978);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*109@5153L8,109@5087L75");
            for (TimeClockRepairOrderViewModel timeClockRepairOrderViewModel : list) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 92220163, "CC(remember):TimeClockSelectRepairOrderPreviews.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(TimeClockSelectRepairOrderPreviewsKt.TimeClockRepairOrderRowPreview$lambda$1$0$0$0(((Boolean) obj).booleanValue()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow(timeClockRepairOrderViewModel, (Function1) objRememberedValue, composerStartRestartGroup, 48);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectRepairOrderPreviewsKt.TimeClockRepairOrderRowPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockSelectRepairOrderViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(406602211);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectRepairOrderViewPreview)116@5355L552,133@5929L1032,153@7034L99,153@6967L166:TimeClockSelectRepairOrderPreviews.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(406602211, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewPreview (TimeClockSelectRepairOrderPreviews.kt:115)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -97295477, "CC(remember):TimeClockSelectRepairOrderPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockSelectRepairOrderPreviewsKt.TimeClockSelectRepairOrderViewPreview$lambda$0$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Lazy lazy = LazyKt.lazy((Function0) objRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -97276629, "CC(remember):TimeClockSelectRepairOrderPreviews.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new TimeClockSelectRepairOrderViewModel(new TimeClockSelectRepairOrderModel(CollectionsKt.listOf((Object[]) new TimeClockRepairOrderModel[]{previewRepairOrderModel$default(1L, "Jane Doe", "RO-10234", "2022 Toyota Camry 2022 Toyota Camry 2022 Toyota Camry 2022 Toyota Camry", "JD", false, true, null, null, 384, null), previewRepairOrderModel$default(2L, "John Smith", "RO-10235", "2019 Honda Civic", "AB", true, false, null, null, 448, null), previewRepairOrderModel$default(3L, "Alex Chen", "RO-10236", "2021 Ford F-150", "CD", false, false, null, null, 448, null)}), (List) null, true, false, (String) null, "CLOCK INTO 1 RO", true, (List) null, (RepairOrderFilterModel) null, CollectionsKt.listOf(2L), CollectionsKt.listOf((Object[]) new RepairOrderFilterModel[]{new AssignedToMeFilterModel(), new ResumeLastROsFilterModel()}), 282, (DefaultConstructorMarker) null), previewAttachmentService, previewPunch());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel = (TimeClockSelectRepairOrderViewModel) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CompositionLocalKt.CompositionLocalProvider(LocalAppDialogCompositionKt.getLocalAppDialog().provides(TimeClockSelectRepairOrderViewPreview$lambda$1(lazy)), ComposableLambdaKt.rememberComposableLambda(1933034787, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectRepairOrderPreviewsKt.TimeClockSelectRepairOrderViewPreview$lambda$3(timeClockSelectRepairOrderViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectRepairOrderPreviewsKt.TimeClockSelectRepairOrderViewPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ApplicationDialog TimeClockSelectRepairOrderViewPreview$lambda$1(Lazy<? extends ApplicationDialog> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApplicationDialog TimeClockSelectRepairOrderViewPreview$lambda$0$0() {
        Object objNewProxyInstance = Proxy.newProxyInstance(ApplicationDialog.class.getClassLoader(), new Class[]{ApplicationDialog.class}, new InvocationHandler() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda7
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return TimeClockSelectRepairOrderPreviewsKt.TimeClockSelectRepairOrderViewPreview$lambda$0$0$0(obj, method, objArr);
            }
        });
        Intrinsics.checkNotNull(objNewProxyInstance, "null cannot be cast to non-null type com.cccis.framework.ui.android.ApplicationDialog");
        return (ApplicationDialog) objNewProxyInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object TimeClockSelectRepairOrderViewPreview$lambda$0$0$0(Object obj, Method method, Object[] objArr) {
        Class<?> returnType = method.getReturnType();
        if (Intrinsics.areEqual(returnType, Boolean.TYPE)) {
            return false;
        }
        if (Intrinsics.areEqual(returnType, Integer.TYPE)) {
            return 0;
        }
        if (Intrinsics.areEqual(returnType, Long.TYPE)) {
            return 0L;
        }
        if (Intrinsics.areEqual(returnType, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (Intrinsics.areEqual(returnType, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (Intrinsics.areEqual(returnType, Void.TYPE)) {
            return Unit.INSTANCE;
        }
        return null;
    }

    static final Unit TimeClockSelectRepairOrderViewPreview$lambda$3(TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C154@7107L2,154@7124L2,154@7044L83:TimeClockSelectRepairOrderPreviews.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1933034787, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewPreview.<anonymous> (TimeClockSelectRepairOrderPreviews.kt:154)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -2074406523, "CC(remember):TimeClockSelectRepairOrderPreviews.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -2074405979, "CC(remember):TimeClockSelectRepairOrderPreviews.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderPreviewsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView(null, timeClockSelectRepairOrderViewModel, function0, (Function0) objRememberedValue2, null, null, composer, 3456, 49);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
