package com.cccis.cccone.views.parts.invoicing;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.FabPosition;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.GravityCompat;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.CameraOverlayType;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.app.ui.compose.component.CCCFloatingActionButtonKt;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCPullToRefreshViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalDrawerControllerCompositionKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalPhotoPickerCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel;
import com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListViewKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.widget.IDrawerController;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: InvoicesView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a.\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"InvoicesView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoicesViewModel;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoicesViewModel;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Landroidx/compose/runtime/Composer;I)V", "showInvoiceScanner", "photoPicker", "Lcom/cccis/cccone/app/photoCapture/PhotoPicker;", "capturedInvoiceGUID", "Landroidx/compose/runtime/MutableState;", "", "navController", "Landroidx/navigation/NavHostController;", "(Lcom/cccis/cccone/app/photoCapture/PhotoPicker;Landroidx/compose/runtime/MutableState;Landroidx/navigation/NavHostController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoicesViewKt {

    /* JADX INFO: renamed from: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$showInvoiceScanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoicesView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.InvoicesViewKt", f = "InvoicesView.kt", i = {0, 0, 0}, l = {142}, m = "showInvoiceScanner", n = {"photoPicker", "capturedInvoiceGUID", "navController"}, nl = {144}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicesViewKt.showInvoiceScanner(null, null, null, this);
        }
    }

    static final Unit InvoicesView$lambda$6(InvoicesViewModel invoicesViewModel, IAndroidPendoService iAndroidPendoService, int i, Composer composer, int i2) {
        InvoicesView(invoicesViewModel, iAndroidPendoService, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InvoicesView(final InvoicesViewModel invoicesViewModel, IAndroidPendoService iAndroidPendoService, Composer composer, final int i) {
        int i2;
        Composer composer2;
        LoadingViewController loadingViewController;
        ApplicationDialog applicationDialog;
        final InvoicesViewModel viewModel = invoicesViewModel;
        final IAndroidPendoService pendoService = iAndroidPendoService;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Composer composerStartRestartGroup = composer.startRestartGroup(-100325804);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoicesView)N(viewModel,pendoService)39@1937L24,40@1997L7,41@2044L7,43@2102L7,44@2153L7,45@2193L7,46@2235L79,47@2345L42,48@2434L16,49@2483L52,52@2643L431,52@2599L475,70@3143L134,76@3357L396,86@3760L1964,68@3080L2644:InvoicesView.kt#xr3c4h");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(pendoService) : composerStartRestartGroup.changedInstance(pendoService) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-100325804, i2, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesView (InvoicesView.kt:37)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ApplicationDialog applicationDialog2 = (ApplicationDialog) objConsume;
            ProvidableCompositionLocal<PhotoPicker> localPhotoPicker = LocalPhotoPickerCompositionKt.getLocalPhotoPicker();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localPhotoPicker);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final PhotoPicker photoPicker = (PhotoPicker) objConsume2;
            ProvidableCompositionLocal<IDrawerController> localDrawerController = LocalDrawerControllerCompositionKt.getLocalDrawerController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localDrawerController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final IDrawerController iDrawerController = (IDrawerController) objConsume3;
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume4;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Intrinsics.checkNotNull(objConsume5, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) objConsume5;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1923803965, "CC(remember):InvoicesView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(activity);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = LoadingViewController.INSTANCE.create(activity, "Please wait...");
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            LoadingViewController loadingViewController2 = (LoadingViewController) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1923800482, "CC(remember):InvoicesView.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i3 = i2;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.isRefreshing(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getModel(), Dispatchers.getMain().getImmediate(), composerStartRestartGroup, 0, 0);
            Boolean value = viewModel.isActivated().getValue();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1923790557, "CC(remember):InvoicesView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(loadingViewController2) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(pendoService))) | composerStartRestartGroup.changedInstance(applicationDialog2);
            InvoicesViewKt$InvoicesView$1$1 invoicesViewKt$InvoicesView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || invoicesViewKt$InvoicesView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                loadingViewController = loadingViewController2;
                applicationDialog = applicationDialog2;
                invoicesViewKt$InvoicesView$1$1RememberedValue = new InvoicesViewKt$InvoicesView$1$1(viewModel, loadingViewController2, iAndroidPendoService, applicationDialog2, null);
                composerStartRestartGroup.updateRememberedValue(invoicesViewKt$InvoicesView$1$1RememberedValue);
            } else {
                applicationDialog = applicationDialog2;
                loadingViewController = loadingViewController2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(value, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invoicesViewKt$InvoicesView$1$1RememberedValue, composerStartRestartGroup, 0);
            final LoadingViewController loadingViewController3 = loadingViewController;
            long primaryBg = ColorKt.getPrimaryBg();
            final ApplicationDialog applicationDialog3 = applicationDialog;
            viewModel = invoicesViewModel;
            composer2 = composerStartRestartGroup;
            pendoService = iAndroidPendoService;
            ScaffoldKt.m3990ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-6166768, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicesViewKt.InvoicesView$lambda$3(iDrawerController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, ComposableLambdaKt.rememberComposableLambda(-1537734867, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicesViewKt.InvoicesView$lambda$4(stateCollectAsState2, coroutineScope, invoicesViewModel, photoPicker, navHostController, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), FabPosition.INSTANCE.m3677getCenterERTFSPs(), primaryBg, 0L, null, ComposableLambdaKt.rememberComposableLambda(1360246117, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoicesViewKt.InvoicesView$lambda$5(stateCollectAsState, coroutineScope, viewModel, applicationDialog3, loadingViewController3, photoPicker, navHostController, stateCollectAsState2, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806903856, 397);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicesViewKt.InvoicesView$lambda$6(viewModel, pendoService, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit InvoicesView$lambda$3(final IDrawerController iDrawerController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3193L74,71@3157L110:InvoicesView.kt#xr3c4h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-6166768, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesView.<anonymous> (InvoicesView.kt:71)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1631295078, "CC(remember):InvoicesView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(iDrawerController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicesViewKt.InvoicesView$lambda$3$0$0(iDrawerController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc("Invoices", false, false, false, false, false, 0.0f, null, (Function0) objRememberedValue, composer, 6, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicesView$lambda$3$0$0(IDrawerController iDrawerController) {
        iDrawerController.openDrawer(GravityCompat.START);
        return Unit.INSTANCE;
    }

    static final Unit InvoicesView$lambda$4(State state, final CoroutineScope coroutineScope, final InvoicesViewModel invoicesViewModel, final PhotoPicker photoPicker, final NavHostController navHostController, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:InvoicesView.kt#xr3c4h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1537734867, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesView.<anonymous> (InvoicesView.kt:77)");
            }
            if (((InvoicesModel) state.getValue()).getHasAccess()) {
                composer.startReplaceGroup(-538192292);
                ComposerKt.sourceInformation(composer, "78@3495L234,78@3416L313");
                Integer numValueOf = Integer.valueOf(R.drawable.ic_add);
                ComposerKt.sourceInformationMarkerStart(composer, -294452713, "CC(remember):InvoicesView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoicesViewModel) | composer.changedInstance(photoPicker) | composer.changedInstance(navHostController);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InvoicesViewKt.InvoicesView$lambda$4$0$0(coroutineScope, invoicesViewModel, photoPicker, mutableState, navHostController);
                        }
                    };
                    composer.updateRememberedValue(function0);
                    objRememberedValue = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                CCCFloatingActionButtonKt.CCCFloatingActionButton(null, "SCAN INVOICE", numValueOf, (Function0) objRememberedValue, composer, 48, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-537860747);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicesView$lambda$4$0$0(CoroutineScope coroutineScope, InvoicesViewModel invoicesViewModel, PhotoPicker photoPicker, MutableState mutableState, NavHostController navHostController) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicesViewKt$InvoicesView$3$1$1$1(invoicesViewModel, photoPicker, mutableState, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit InvoicesView$lambda$5(State state, final CoroutineScope coroutineScope, final InvoicesViewModel invoicesViewModel, final ApplicationDialog applicationDialog, final LoadingViewController loadingViewController, final PhotoPicker photoPicker, final NavHostController navHostController, final State state2, final MutableState mutableState, final PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)88@3855L335,96@4192L1526,87@3781L1937:InvoicesView.kt#xr3c4h");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1360246117, i2, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesView.<anonymous> (InvoicesView.kt:87)");
            }
            boolean zBooleanValue = ((Boolean) state.getValue()).booleanValue();
            ComposerKt.sourceInformationMarkerStart(composer, 1526463828, "CC(remember):InvoicesView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoicesViewModel) | composer.changedInstance(applicationDialog);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicesViewKt.InvoicesView$lambda$5$0$0(coroutineScope, invoicesViewModel, applicationDialog);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCPullToRefreshViewKt.CCCPullToRefreshView(zBooleanValue, padding, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(1797777513, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoicesViewKt.InvoicesView$lambda$5$1(invoicesViewModel, padding, coroutineScope, loadingViewController, photoPicker, navHostController, state2, applicationDialog, mutableState, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, ((i2 << 3) & 112) | 3072);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicesView$lambda$5$0$0(CoroutineScope coroutineScope, InvoicesViewModel invoicesViewModel, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicesViewKt$InvoicesView$4$1$1$1(invoicesViewModel, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicesView$lambda$5$1(final InvoicesViewModel invoicesViewModel, PaddingValues paddingValues, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final PhotoPicker photoPicker, final NavHostController navHostController, final State state, final ApplicationDialog applicationDialog, final MutableState mutableState, BoxScope CCCPullToRefreshView, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCPullToRefreshView, "$this$CCCPullToRefreshView");
        ComposerKt.sourceInformation(composer, "C97@4264L1444,97@4206L1502:InvoicesView.kt#xr3c4h");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1797777513, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesView.<anonymous>.<anonymous> (InvoicesView.kt:97)");
            }
            InvoiceListViewModel invoiceListViewModel = invoicesViewModel.getInvoiceListViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1087340749, "CC(remember):InvoicesView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoicesViewModel) | composer.changedInstance(loadingViewController) | composer.changedInstance(photoPicker) | composer.changedInstance(navHostController) | composer.changed(state) | composer.changedInstance(applicationDialog);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoicesViewKt.InvoicesView$lambda$5$1$0$0(coroutineScope, invoicesViewModel, state, loadingViewController, applicationDialog, photoPicker, mutableState, navHostController, (InvoiceSearchResultViewModel) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InvoicesListViewKt.InvoicesListView(invoiceListViewModel, paddingValues, (Function1) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicesView$lambda$5$1$0$0(CoroutineScope coroutineScope, InvoicesViewModel invoicesViewModel, State state, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, PhotoPicker photoPicker, MutableState mutableState, NavHostController navHostController, InvoiceSearchResultViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicesViewKt$InvoicesView$4$2$1$1$1(invoicesViewModel, item, state, loadingViewController, applicationDialog, coroutineScope, photoPicker, mutableState, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object showInvoiceScanner(PhotoPicker photoPicker, MutableState<String> mutableState, NavHostController navHostController, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        MutableState<String> mutableState2;
        MutableState mutableState3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objCaptureImageFromCamera = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCaptureImageFromCamera);
            photoPicker.reset();
            CameraOverlayType cameraOverlayType = CameraOverlayType.Paper;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(photoPicker);
            anonymousClass1.L$1 = mutableState;
            anonymousClass1.L$2 = navHostController;
            anonymousClass1.L$3 = mutableState;
            anonymousClass1.label = 1;
            objCaptureImageFromCamera = photoPicker.captureImageFromCamera("Scan Invoice", cameraOverlayType, anonymousClass1);
            if (objCaptureImageFromCamera == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableState2 = mutableState;
            mutableState3 = mutableState;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutableState mutableState4 = (MutableState) anonymousClass1.L$3;
            navHostController = (NavHostController) anonymousClass1.L$2;
            MutableState<String> mutableState5 = (MutableState) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objCaptureImageFromCamera);
            mutableState2 = mutableState5;
            mutableState3 = mutableState4;
        }
        mutableState3.setValue(((Pair) objCaptureImageFromCamera).getFirst());
        String value = mutableState2.getValue();
        if (value != null) {
            NavController.navigate$default(navHostController, new NavigationRoutes.InvoicePreview(value), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
