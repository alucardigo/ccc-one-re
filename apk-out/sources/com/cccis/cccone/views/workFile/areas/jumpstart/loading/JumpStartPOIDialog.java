package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.CCCLifecycleOwner;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidationMessage;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartValidator;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt;
import com.cccis.cccone.views.workFile.models.ImmutableModelsKt;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.Overlay;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartPOIDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010%\u001a\u00020\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpStartPOIDialog;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpstartPointOfImpactListener;", "context", "Landroid/content/Context;", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "connectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "poiSelectViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/JumpstartPoiSelectViewModel;", "bottomDialog", "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "validationError", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidationMessage;", "poiBottomSheetPickerItems", "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "getPoiBottomSheetPickerItems", "()Ljava/util/List;", "poiBottomSheetPickerItems$delegate", "Lkotlin/Lazy;", "onPoiBottomsheetItemClicked", "", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "vm", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;", "show", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/POIDialogResult;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidationMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showPrimaryPoiBottomSheet", "reset", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartPOIDialog implements JumpstartPointOfImpactListener {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private CCCBottomSheetDialog bottomDialog;
    private final NetworkConnectivityService connectivityService;
    private final Context context;

    /* JADX INFO: renamed from: poiBottomSheetPickerItems$delegate, reason: from kotlin metadata */
    private final Lazy poiBottomSheetPickerItems;
    private final JumpstartPoiSelectViewModel poiSelectViewModel;
    private JumpStartValidationMessage validationError;
    private final WorkfileViewModel workfileViewModel;

    public JumpStartPOIDialog(Context context, WorkfileViewModel workfileViewModel, NetworkConnectivityService connectivityService, IAnalyticsService analyticsService, ApplicationDialog appDialog) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workfileViewModel, "workfileViewModel");
        Intrinsics.checkNotNullParameter(connectivityService, "connectivityService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        this.context = context;
        this.workfileViewModel = workfileViewModel;
        this.connectivityService = connectivityService;
        this.analyticsService = analyticsService;
        this.appDialog = appDialog;
        Vehicle vehicleInfo = workfileViewModel.getWorkfile().vehicleInfo;
        Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
        this.poiSelectViewModel = new JumpstartPoiSelectViewModel(ImmutableModelsKt.immutable(vehicleInfo));
        this.poiBottomSheetPickerItems = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return JumpStartPOIDialog.poiBottomSheetPickerItems_delegate$lambda$0();
            }
        });
    }

    private final List<BottomSheetPickerItem> getPoiBottomSheetPickerItems() {
        return (List) this.poiBottomSheetPickerItems.getValue();
    }

    static final List poiBottomSheetPickerItems_delegate$lambda$0() {
        List<PointOfImpact> validPrimaryPoiList = JumpStartValidator.INSTANCE.getValidPrimaryPoiList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(validPrimaryPoiList, 10));
        for (PointOfImpact pointOfImpact : validPrimaryPoiList) {
            String string = pointOfImpact.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(new BottomSheetPickerItem(0L, string, pointOfImpact));
        }
        return arrayList;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPointOfImpactListener
    public void onPoiBottomsheetItemClicked(PointOfImpact poi, IJumpstartPoiSelectViewModel vm) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        Intrinsics.checkNotNullParameter(vm, "vm");
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        if (cCCBottomSheetDialog != null) {
            if (cCCBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                cCCBottomSheetDialog = null;
            }
            cCCBottomSheetDialog.dismiss();
        }
        vm.onPoiSelected(poi, PoiSelectionSource.DropdownButton);
    }

    public final Object show(final JumpStartValidationMessage jumpStartValidationMessage, Continuation<? super POIDialogResult> continuation) {
        CCCLifecycleOwner cCCLifecycleOwner;
        ViewModelStoreOwner viewModelStoreOwner;
        CCCLifecycleOwner cCCLifecycleOwner2;
        Window window;
        View decorView;
        JumpstartPoiSelectViewModel jumpstartPoiSelectViewModel;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        final SafeContinuation safeContinuation2 = safeContinuation;
        this.validationError = jumpStartValidationMessage;
        if (this.workfileViewModel.getWorkfile().vehicleInfo.primaryPOI == null && (jumpstartPoiSelectViewModel = this.poiSelectViewModel) != null) {
            jumpstartPoiSelectViewModel.reset();
        }
        if (this.poiSelectViewModel != null) {
            if (!this.connectivityService.isDeviceOnline()) {
                this.appDialog.displayError(new DeviceOfflineException(), Strings.GENERAL_NETWORK_ERROR_MESSAGE);
                Result.Companion companion = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m12054constructorimpl(new POIDialogResult.Cancelled()));
            } else {
                boolean isCompleteButOffline = this.poiSelectViewModel.getIsCompleteButOffline();
                JumpstartPoiSelectViewModel jumpstartPoiSelectViewModel2 = this.poiSelectViewModel;
                if (isCompleteButOffline) {
                    jumpstartPoiSelectViewModel2.setCompleteButOffline(false);
                    Result.Companion companion2 = Result.INSTANCE;
                    PointOfImpact selectedPoi = this.poiSelectViewModel.getSelectedPoi();
                    Intrinsics.checkNotNull(selectedPoi);
                    safeContinuation2.resumeWith(Result.m12054constructorimpl(new POIDialogResult.PrimaryPOISelected(selectedPoi)));
                } else {
                    jumpstartPoiSelectViewModel2.onPoiSelected(null, null);
                }
                ComposeView composeView = new ComposeView(this.context, null, 0, 6, null);
                final ViewModelStore viewModelStore = new ViewModelStore();
                ViewModelStoreOwner viewModelStoreOwner2 = new ViewModelStoreOwner() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$viewModelStoreOwner$1
                    @Override // androidx.lifecycle.ViewModelStoreOwner
                    /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
                    public ViewModelStore get$viewModelStore() {
                        return viewModelStore;
                    }
                };
                final Overlay overlay = new Overlay(this.context);
                CCCLifecycleOwner cCCLifecycleOwner3 = new CCCLifecycleOwner();
                cCCLifecycleOwner3.performRestore(null);
                cCCLifecycleOwner3.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                cCCLifecycleOwner3.handleLifecycleEvent(Lifecycle.Event.ON_START);
                ComposeView composeView2 = composeView;
                cCCLifecycleOwner = cCCLifecycleOwner3;
                ViewTreeLifecycleOwner.set(composeView2, cCCLifecycleOwner);
                viewModelStoreOwner = viewModelStoreOwner2;
                ViewTreeViewModelStoreOwner.set(composeView2, viewModelStoreOwner);
                cCCLifecycleOwner2 = cCCLifecycleOwner3;
                ViewTreeSavedStateRegistryOwner.set(composeView2, cCCLifecycleOwner2);
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(245273218, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer, int i) {
                        ComposerKt.sourceInformation(composer, "C111@5160L1633,111@5148L1645:JumpStartPOIDialog.kt#embway");
                        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(245273218, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog.show.<anonymous>.<anonymous> (JumpStartPOIDialog.kt:111)");
                        }
                        final JumpStartPOIDialog jumpStartPOIDialog = this.this$0;
                        final JumpStartValidationMessage jumpStartValidationMessage2 = jumpStartValidationMessage;
                        final Overlay overlay2 = overlay;
                        final Continuation<POIDialogResult> continuation2 = safeContinuation2;
                        ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(-1419600356, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i2) {
                                ComposerKt.sourceInformation(composer2, "C115@5375L101,118@5524L73,121@5646L1107,112@5182L1593:JumpStartPOIDialog.kt#embway");
                                if (composer2.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1419600356, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog.show.<anonymous>.<anonymous>.<anonymous> (JumpStartPOIDialog.kt:112)");
                                    }
                                    JumpstartPoiSelectViewModel jumpstartPoiSelectViewModel3 = jumpStartPOIDialog.poiSelectViewModel;
                                    JumpStartValidationMessage jumpStartValidationMessage3 = jumpStartValidationMessage2;
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1563664993, "CC(remember):JumpStartPOIDialog.kt#9igjgp");
                                    boolean zChangedInstance = composer2.changedInstance(jumpStartPOIDialog);
                                    final JumpStartPOIDialog jumpStartPOIDialog2 = jumpStartPOIDialog;
                                    Object objRememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1$1$1$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                JumpStartPOIDialog jumpStartPOIDialog3 = jumpStartPOIDialog2;
                                                jumpStartPOIDialog3.showPrimaryPoiBottomSheet(jumpStartPOIDialog3.poiSelectViewModel);
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue);
                                    }
                                    Function0 function0 = (Function0) objRememberedValue;
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1563669733, "CC(remember):JumpStartPOIDialog.kt#9igjgp");
                                    boolean zChangedInstance2 = composer2.changedInstance(overlay2);
                                    final Overlay overlay3 = overlay2;
                                    Object objRememberedValue2 = composer2.rememberedValue();
                                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1$1$2$1
                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                invoke2();
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                overlay3.dismiss();
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue2);
                                    }
                                    Function0 function1 = (Function0) objRememberedValue2;
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    ComposerKt.sourceInformationMarkerStart(composer2, 1563674671, "CC(remember):JumpStartPOIDialog.kt#9igjgp");
                                    boolean zChangedInstance3 = composer2.changedInstance(overlay2) | composer2.changedInstance(jumpStartPOIDialog) | composer2.changedInstance(continuation2);
                                    final Overlay overlay4 = overlay2;
                                    final JumpStartPOIDialog jumpStartPOIDialog3 = jumpStartPOIDialog;
                                    final Continuation<POIDialogResult> continuation3 = continuation2;
                                    Object objRememberedValue3 = composer2.rememberedValue();
                                    if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = (Function1) new Function1<PoiSelectionSource, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1$1$3$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Unit invoke(PoiSelectionSource poiSelectionSource) {
                                                invoke2(poiSelectionSource);
                                                return Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(PoiSelectionSource poiSelectionSource) {
                                                Intrinsics.checkNotNullParameter(poiSelectionSource, "poiSelectionSource");
                                                overlay4.dismiss();
                                                jumpStartPOIDialog3.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_POI_SELECTED, poiSelectionSource.toString());
                                                if (!jumpStartPOIDialog3.connectivityService.isDeviceOnline()) {
                                                    jumpStartPOIDialog3.poiSelectViewModel.setCompleteButOffline(true);
                                                    jumpStartPOIDialog3.appDialog.displayError(new DeviceOfflineException(), Strings.GENERAL_NETWORK_ERROR_MESSAGE);
                                                    return;
                                                }
                                                Continuation<POIDialogResult> continuation4 = continuation3;
                                                Result.Companion companion3 = Result.INSTANCE;
                                                PointOfImpact selectedPoi2 = jumpStartPOIDialog3.poiSelectViewModel.getSelectedPoi();
                                                Intrinsics.checkNotNull(selectedPoi2);
                                                continuation4.resumeWith(Result.m12054constructorimpl(new POIDialogResult.PrimaryPOISelected(selectedPoi2)));
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer2);
                                    JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog(jumpstartPoiSelectViewModel3, jumpStartValidationMessage3, function0, function1, (Function1) objRememberedValue3, composer2, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }, composer, 54), composer, 48, 1);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }));
                overlay.setContentView(composeView2);
                overlay.show();
                window = overlay.getWindow();
                if (window != null) {
                    ViewTreeLifecycleOwner.set(decorView, cCCLifecycleOwner);
                    ViewTreeViewModelStoreOwner.set(decorView, viewModelStoreOwner);
                    ViewTreeSavedStateRegistryOwner.set(decorView, cCCLifecycleOwner2);
                }
            }
        } else {
            ComposeView composeView3 = new ComposeView(this.context, null, 0, 6, null);
            final ViewModelStore viewModelStore2 = new ViewModelStore();
            ViewModelStoreOwner viewModelStoreOwner3 = new ViewModelStoreOwner() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$viewModelStoreOwner$1
                @Override // androidx.lifecycle.ViewModelStoreOwner
                /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
                public ViewModelStore get$viewModelStore() {
                    return viewModelStore2;
                }
            };
            final Overlay overlay2 = new Overlay(this.context);
            CCCLifecycleOwner cCCLifecycleOwner4 = new CCCLifecycleOwner();
            cCCLifecycleOwner4.performRestore(null);
            cCCLifecycleOwner4.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            cCCLifecycleOwner4.handleLifecycleEvent(Lifecycle.Event.ON_START);
            ComposeView composeView4 = composeView3;
            cCCLifecycleOwner = cCCLifecycleOwner4;
            ViewTreeLifecycleOwner.set(composeView4, cCCLifecycleOwner);
            viewModelStoreOwner = viewModelStoreOwner3;
            ViewTreeViewModelStoreOwner.set(composeView4, viewModelStoreOwner);
            cCCLifecycleOwner2 = cCCLifecycleOwner4;
            ViewTreeSavedStateRegistryOwner.set(composeView4, cCCLifecycleOwner2);
            composeView3.setContent(ComposableLambdaKt.composableLambdaInstance(245273218, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    ComposerKt.sourceInformation(composer, "C111@5160L1633,111@5148L1645:JumpStartPOIDialog.kt#embway");
                    if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(245273218, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog.show.<anonymous>.<anonymous> (JumpStartPOIDialog.kt:111)");
                    }
                    final JumpStartPOIDialog jumpStartPOIDialog = this.this$0;
                    final JumpStartValidationMessage jumpStartValidationMessage2 = jumpStartValidationMessage;
                    final Overlay overlay3 = overlay2;
                    final Continuation<? super POIDialogResult> continuation2 = safeContinuation2;
                    ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(-1419600356, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i2) {
                            ComposerKt.sourceInformation(composer2, "C115@5375L101,118@5524L73,121@5646L1107,112@5182L1593:JumpStartPOIDialog.kt#embway");
                            if (composer2.shouldExecute((i2 & 3) != 2, i2 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1419600356, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog.show.<anonymous>.<anonymous>.<anonymous> (JumpStartPOIDialog.kt:112)");
                                }
                                JumpstartPoiSelectViewModel jumpstartPoiSelectViewModel3 = jumpStartPOIDialog.poiSelectViewModel;
                                JumpStartValidationMessage jumpStartValidationMessage3 = jumpStartValidationMessage2;
                                ComposerKt.sourceInformationMarkerStart(composer2, 1563664993, "CC(remember):JumpStartPOIDialog.kt#9igjgp");
                                boolean zChangedInstance = composer2.changedInstance(jumpStartPOIDialog);
                                final JumpStartPOIDialog jumpStartPOIDialog2 = jumpStartPOIDialog;
                                Object objRememberedValue = composer2.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1$1$1$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            invoke2();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            JumpStartPOIDialog jumpStartPOIDialog3 = jumpStartPOIDialog2;
                                            jumpStartPOIDialog3.showPrimaryPoiBottomSheet(jumpStartPOIDialog3.poiSelectViewModel);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                Function0 function0 = (Function0) objRememberedValue;
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerStart(composer2, 1563669733, "CC(remember):JumpStartPOIDialog.kt#9igjgp");
                                boolean zChangedInstance2 = composer2.changedInstance(overlay3);
                                final Overlay overlay4 = overlay3;
                                Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1$1$2$1
                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            invoke2();
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            overlay4.dismiss();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                Function0 function1 = (Function0) objRememberedValue2;
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ComposerKt.sourceInformationMarkerStart(composer2, 1563674671, "CC(remember):JumpStartPOIDialog.kt#9igjgp");
                                boolean zChangedInstance3 = composer2.changedInstance(overlay3) | composer2.changedInstance(jumpStartPOIDialog) | composer2.changedInstance(continuation2);
                                final Overlay overlay5 = overlay3;
                                final JumpStartPOIDialog jumpStartPOIDialog3 = jumpStartPOIDialog;
                                final Continuation<? super POIDialogResult> continuation3 = continuation2;
                                Object objRememberedValue3 = composer2.rememberedValue();
                                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (Function1) new Function1<PoiSelectionSource, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpStartPOIDialog$show$2$1$1$3$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(PoiSelectionSource poiSelectionSource) {
                                            invoke2(poiSelectionSource);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(PoiSelectionSource poiSelectionSource) {
                                            Intrinsics.checkNotNullParameter(poiSelectionSource, "poiSelectionSource");
                                            overlay5.dismiss();
                                            jumpStartPOIDialog3.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_POI_SELECTED, poiSelectionSource.toString());
                                            if (!jumpStartPOIDialog3.connectivityService.isDeviceOnline()) {
                                                jumpStartPOIDialog3.poiSelectViewModel.setCompleteButOffline(true);
                                                jumpStartPOIDialog3.appDialog.displayError(new DeviceOfflineException(), Strings.GENERAL_NETWORK_ERROR_MESSAGE);
                                                return;
                                            }
                                            Continuation<POIDialogResult> continuation4 = continuation3;
                                            Result.Companion companion3 = Result.INSTANCE;
                                            PointOfImpact selectedPoi2 = jumpStartPOIDialog3.poiSelectViewModel.getSelectedPoi();
                                            Intrinsics.checkNotNull(selectedPoi2);
                                            continuation4.resumeWith(Result.m12054constructorimpl(new POIDialogResult.PrimaryPOISelected(selectedPoi2)));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog(jumpstartPoiSelectViewModel3, jumpStartValidationMessage3, function0, function1, (Function1) objRememberedValue3, composer2, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
            overlay2.setContentView(composeView4);
            overlay2.show();
            window = overlay2.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                ViewTreeLifecycleOwner.set(decorView, cCCLifecycleOwner);
                ViewTreeViewModelStoreOwner.set(decorView, viewModelStoreOwner);
                ViewTreeSavedStateRegistryOwner.set(decorView, cCCLifecycleOwner2);
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPrimaryPoiBottomSheet(IJumpstartPoiSelectViewModel vm) {
        CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = new CCCBottomSheetDialog(this.context, R.style.BottomSheetDialogTheme).initContentView(new BottomSheetPickerView(this.context, R.string.vehicleCardFieldPrimaryPointOfImpact).initBottomSheetPickerAdapter(new BottomSheetJumpstartPoiPickerAdapter(getPoiBottomSheetPickerItems(), this, vm, 0, 8, null)));
        this.bottomDialog = cCCBottomSheetDialogInitContentView;
        if (cCCBottomSheetDialogInitContentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
            cCCBottomSheetDialogInitContentView = null;
        }
        cCCBottomSheetDialogInitContentView.show();
    }

    public final void reset() {
        this.poiSelectViewModel.reset();
    }
}
