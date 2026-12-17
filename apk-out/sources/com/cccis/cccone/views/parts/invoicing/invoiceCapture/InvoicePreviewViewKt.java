package com.cccis.cccone.views.parts.invoicing.invoiceCapture;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import androidx.window.core.layout.WindowSizeClass;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.CameraOverlayType;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalPhotoPickerCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoiceError;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel;
import com.cccis.cccone.views.parts.invoicing.InvoicesUtil;
import com.cccis.cccone.views.parts.invoicing.NavigationRoutes;
import com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewControllerKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: InvoicePreviewView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001ah\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0018\u001a&\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u001c\u001a<\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010$H\u0002¨\u0006&"}, d2 = {"InvoicePreviewView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePreviewViewModel;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "onInvoiceUploaded", "Lkotlin/Function1;", "", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePreviewViewModel;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "uploadInvoice", "", "loadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "pages", "Landroidx/compose/runtime/State;", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePageViewModel;", "navController", "Landroidx/navigation/NavHostController;", "shouldDismiss", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "retryOnInvalidSession", "(Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Landroidx/compose/runtime/State;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePreviewViewModel;Landroidx/navigation/NavHostController;ZLcom/cccis/framework/ui/android/ApplicationDialog;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showInvoiceScanner", "photoPicker", "Lcom/cccis/cccone/app/photoCapture/PhotoPicker;", "(Lcom/cccis/cccone/app/photoCapture/PhotoPicker;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Landroidx/navigation/NavHostController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayConfirmExitPrompt", "context", "Landroid/content/Context;", LinkHeader.Parameters.Title, "", "message", "onYes", "Lkotlin/Function0;", "onNo", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoicePreviewViewKt {

    /* JADX INFO: renamed from: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$showInvoiceScanner$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoicePreviewView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt", f = "InvoicePreviewView.kt", i = {0, 0, 0}, l = {PaddleTextPredictor.INPUT_WIDTH}, m = "showInvoiceScanner", n = {"photoPicker", "pendoService", "navController"}, nl = {319}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicePreviewViewKt.showInvoiceScanner(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$uploadInvoice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoicePreviewView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt", f = "InvoicePreviewView.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {257, 259, 268, 270, EditColorViewControllerKt.EDIT_INTERIOR_COLOR_REQUEST_CODE, 288, 295}, m = "uploadInvoice", n = {"loadingView", "pages", "viewModel", "navController", "appDialog", "onInvoiceUploaded", "compressedInvoices", "shouldDismiss", "retryOnInvalidSession", "loadingView", "pages", "viewModel", "navController", "appDialog", "onInvoiceUploaded", "compressedInvoices", "shouldDismiss", "retryOnInvalidSession", "invoiceId", "loadingView", "pages", "viewModel", "navController", "appDialog", "onInvoiceUploaded", "uifex", "shouldDismiss", "retryOnInvalidSession", "loadingView", "pages", "viewModel", "navController", "appDialog", "onInvoiceUploaded", "uifex", "shouldDismiss", "retryOnInvalidSession", "loadingView", "pages", "viewModel", "navController", "appDialog", "onInvoiceUploaded", "ex", "shouldDismiss", "retryOnInvalidSession", "loadingView", "pages", "viewModel", "navController", "appDialog", "onInvoiceUploaded", "ex", "mappedError", "shouldDismiss", "retryOnInvalidSession", "loadingView", "pages", "viewModel", "navController", "appDialog", "onInvoiceUploaded", "ex", "mappedError", "shouldDismiss", "retryOnInvalidSession"}, nl = {258, 261, 270, 277, 286, 293, 307}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1"}, v = 2)
    static final class C11131 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C11131(Continuation<? super C11131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicePreviewViewKt.uploadInvoice(null, null, null, null, false, null, null, false, this);
        }
    }

    static final Unit InvoicePreviewView$lambda$6(InvoicePreviewViewModel invoicePreviewViewModel, IAndroidPendoService iAndroidPendoService, Function1 function1, int i, Composer composer, int i2) {
        InvoicePreviewView(invoicePreviewViewModel, iAndroidPendoService, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InvoicePreviewView(final InvoicePreviewViewModel invoicePreviewViewModel, final IAndroidPendoService iAndroidPendoService, Function1<? super Long, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final InvoicePreviewViewModel viewModel = invoicePreviewViewModel;
        final IAndroidPendoService pendoService = iAndroidPendoService;
        final Function1<? super Long, Unit> onInvoiceUploaded = function1;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(onInvoiceUploaded, "onInvoiceUploaded");
        Composer composerStartRestartGroup = composer.startRestartGroup(-246349455);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoicePreviewView)N(viewModel,pendoService,onInvoiceUploaded)69@3378L7,70@3421L7,71@3472L7,72@3519L7,73@3552L24,75@3607L214,82@3854L16,83@3925L16,84@3982L20,84@3963L39,87@4042L123,87@4009L156,94@4234L2047,145@6295L1484,180@7786L2184,92@4171L5799:InvoicePreviewView.kt#uvjdtk");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(pendoService) : composerStartRestartGroup.changedInstance(pendoService) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onInvoiceUploaded) ? 256 : 128;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246349455, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewView (InvoicePreviewView.kt:68)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume2;
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume3;
            ProvidableCompositionLocal<PhotoPicker> localPhotoPicker = LocalPhotoPickerCompositionKt.getLocalPhotoPicker();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localPhotoPicker);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final PhotoPicker photoPicker = (PhotoPicker) objConsume4;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -518611769, "CC(remember):InvoicePreviewView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                objRememberedValue2 = LoadingViewController.Companion.create$default(companion, (Activity) context, viewModel.getUploadInvoiceScanTitle(), viewModel.getUploadInvoiceScanMessage(), false, 8, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final LoadingViewController loadingViewController = (LoadingViewController) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getPages(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.isUploadDisabled(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -518599963, "CC(remember):InvoicePreviewView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(InvoicePreviewViewKt.InvoicePreviewView$lambda$1$0(stateCollectAsState));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final PagerState pagerStateRememberPagerState = PagerStateKt.rememberPagerState(0, 0.0f, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 3);
            Integer numValueOf = Integer.valueOf(((List) stateCollectAsState.getValue()).size());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -518597940, "CC(remember):InvoicePreviewView.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changed(stateCollectAsState) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(pendoService)));
            InvoicePreviewViewKt$InvoicePreviewView$1$1 invoicePreviewViewKt$InvoicePreviewView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || invoicePreviewViewKt$InvoicePreviewView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                invoicePreviewViewKt$InvoicePreviewView$1$1RememberedValue = new InvoicePreviewViewKt$InvoicePreviewView$1$1(pagerStateRememberPagerState, stateCollectAsState, pendoService, null);
                composerStartRestartGroup.updateRememberedValue(invoicePreviewViewKt$InvoicePreviewView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invoicePreviewViewKt$InvoicePreviewView$1$1RememberedValue, composerStartRestartGroup, 0);
            long primaryBg = ColorKt.getPrimaryBg();
            composer2 = composerStartRestartGroup;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1993974581, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$3(viewModel, stateCollectAsState, context, coroutineScope, loadingViewController, navHostController, applicationDialog, onInvoiceUploaded, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54);
            onInvoiceUploaded = function1;
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1722226570, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$4(stateCollectAsState2, coroutineScope, invoicePreviewViewModel, loadingViewController, stateCollectAsState, navHostController, applicationDialog, onInvoiceUploaded, photoPicker, pendoService, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54);
            viewModel = invoicePreviewViewModel;
            pendoService = iAndroidPendoService;
            ScaffoldKt.m3990ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, null, 0, primaryBg, 0L, null, ComposableLambdaKt.rememberComposableLambda(-32370240, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$5(viewModel, pagerStateRememberPagerState, stateCollectAsState, coroutineScope, photoPicker, iAndroidPendoService, navHostController, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 806879664, 441);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$6(viewModel, pendoService, onInvoiceUploaded, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int InvoicePreviewView$lambda$1$0(State state) {
        return ((List) state.getValue()).size();
    }

    static final Unit InvoicePreviewView$lambda$3(final InvoicePreviewViewModel invoicePreviewViewModel, final State state, final Context context, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final NavHostController navHostController, final ApplicationDialog applicationDialog, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C100@4474L740,119@5229L1042,95@4248L2023:InvoicePreviewView.kt#uvjdtk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1993974581, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewView.<anonymous> (InvoicePreviewView.kt:95)");
            }
            String navigationTitle = invoicePreviewViewModel.getNavigationTitle();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1001138596, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$3$0(coroutineScope, invoicePreviewViewModel, loadingViewController, state, navHostController, applicationDialog, function1, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 654191207, "CC(remember):InvoicePreviewView.kt#9igjgp");
            boolean zChanged = composer.changed(state) | composer.changedInstance(context) | composer.changedInstance(invoicePreviewViewModel) | composer.changedInstance(coroutineScope) | composer.changedInstance(loadingViewController) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog) | composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicePreviewViewKt.InvoicePreviewView$lambda$3$1$0(state, context, invoicePreviewViewModel, navHostController, coroutineScope, loadingViewController, applicationDialog, function1);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc(navigationTitle, false, true, true, false, true, 0.0f, composableLambdaRememberComposableLambda, (Function0) objRememberedValue, composer, 12782976, 82);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$3$0(final CoroutineScope coroutineScope, final InvoicePreviewViewModel invoicePreviewViewModel, final LoadingViewController loadingViewController, final State state, final NavHostController navHostController, final ApplicationDialog applicationDialog, final Function1 function1, RowScope CCCNavigationHeaderView, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCNavigationHeaderView, "$this$CCCNavigationHeaderView");
        ComposerKt.sourceInformation(composer, "C101@4517L546,101@4496L700:InvoicePreviewView.kt#uvjdtk");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1001138596, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewView.<anonymous>.<anonymous> (InvoicePreviewView.kt:101)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 21518374, "CC(remember):InvoicePreviewView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoicePreviewViewModel) | composer.changedInstance(loadingViewController) | composer.changed(state) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog) | composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicePreviewViewKt.InvoicePreviewView$lambda$3$0$0$0(coroutineScope, invoicePreviewViewModel, loadingViewController, state, navHostController, applicationDialog, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$InvoicePreviewViewKt.INSTANCE.m11203getLambda$155129311$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$3$0$0$0(CoroutineScope coroutineScope, InvoicePreviewViewModel invoicePreviewViewModel, LoadingViewController loadingViewController, State state, NavHostController navHostController, ApplicationDialog applicationDialog, Function1 function1) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicePreviewViewKt$InvoicePreviewView$2$1$1$1$1(invoicePreviewViewModel, loadingViewController, state, navHostController, applicationDialog, function1, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$3$1$0(final State state, Context context, final InvoicePreviewViewModel invoicePreviewViewModel, final NavHostController navHostController, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final ApplicationDialog applicationDialog, final Function1 function1) {
        if (!((Collection) state.getValue()).isEmpty()) {
            displayConfirmExitPrompt(context, invoicePreviewViewModel.getConfirmExitPromptTitle(), invoicePreviewViewModel.getConfirmExitPromptMessage(), new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$3$1$0$0(coroutineScope, loadingViewController, state, invoicePreviewViewModel, navHostController, applicationDialog, function1);
                }
            }, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$3$1$0$1(navHostController);
                }
            });
        } else {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$3$1$0$0(CoroutineScope coroutineScope, LoadingViewController loadingViewController, State state, InvoicePreviewViewModel invoicePreviewViewModel, NavHostController navHostController, ApplicationDialog applicationDialog, Function1 function1) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicePreviewViewKt$InvoicePreviewView$2$2$1$1$1(loadingViewController, state, invoicePreviewViewModel, navHostController, applicationDialog, function1, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$3$1$0$1(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    static final Unit InvoicePreviewView$lambda$4(State state, final CoroutineScope coroutineScope, final InvoicePreviewViewModel invoicePreviewViewModel, final LoadingViewController loadingViewController, final State state2, final NavHostController navHostController, final ApplicationDialog applicationDialog, final Function1 function1, final PhotoPicker photoPicker, final IAndroidPendoService iAndroidPendoService, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C146@6309L1460:InvoicePreviewView.kt#uvjdtk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1722226570, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewView.<anonymous> (InvoicePreviewView.kt:146)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 173141518, "C153@6685L140,157@6857L740,175@7671L84,147@6370L1385:InvoicePreviewView.kt#uvjdtk");
            Shape rectangleShape = RectangleShapeKt.getRectangleShape();
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(columnScopeInstance.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getCenterHorizontally()), Dp.m9424constructorimpl(30.0f), 0.0f, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(30.0f), 2, null);
            ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.INSTANCE.m6624getWhite0d7_KjU(), ColorKt.getPrimaryBlue(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 54, 12);
            boolean z = !((Boolean) state.getValue()).booleanValue();
            ComposerKt.sourceInformationMarkerStart(composer, -1241325840, "CC(remember):InvoicePreviewView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoicePreviewViewModel) | composer.changedInstance(loadingViewController) | composer.changed(state2) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog) | composer.changed(function1) | composer.changedInstance(photoPicker) | composer.changedInstance(iAndroidPendoService);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicePreviewViewKt.InvoicePreviewView$lambda$4$0$0$0(coroutineScope, invoicePreviewViewModel, loadingViewController, state2, navHostController, applicationDialog, function1, photoPicker, iAndroidPendoService);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, modifierM2048paddingqDBjuR0$default, z, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-733853732, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$4$0$1(invoicePreviewViewModel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805309440, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$4$0$0$0(CoroutineScope coroutineScope, InvoicePreviewViewModel invoicePreviewViewModel, LoadingViewController loadingViewController, State state, NavHostController navHostController, ApplicationDialog applicationDialog, Function1 function1, PhotoPicker photoPicker, IAndroidPendoService iAndroidPendoService) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicePreviewViewKt$InvoicePreviewView$3$1$1$1$1(invoicePreviewViewModel, loadingViewController, state, navHostController, applicationDialog, function1, photoPicker, iAndroidPendoService, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$4$0$1(InvoicePreviewViewModel invoicePreviewViewModel, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C176@7693L44:InvoicePreviewView.kt#uvjdtk");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-733853732, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewView.<anonymous>.<anonymous>.<anonymous> (InvoicePreviewView.kt:176)");
            }
            TextKt.m4297TextNvy7gAk(invoicePreviewViewModel.getNextInvoiceButtonText(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit InvoicePreviewView$lambda$5(final InvoicePreviewViewModel invoicePreviewViewModel, PagerState pagerState, final State state, final CoroutineScope coroutineScope, final PhotoPicker photoPicker, final IAndroidPendoService iAndroidPendoService, final NavHostController navHostController, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)181@7807L2157:InvoicePreviewView.kt#uvjdtk");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-32370240, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewView.<anonymous> (InvoicePreviewView.kt:181)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, padding.getTop(), 0.0f, 0.0f, 13, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 91423804, "C188@8069L331,198@8414L38,206@8735L1167,200@8466L1436,235@9916L38:InvoicePreviewView.kt#uvjdtk");
            String instructionsText = invoicePreviewViewModel.getInstructionsText();
            long sp = TextUnitKt.getSp(16);
            TextKt.m4297TextNvy7gAk(instructionsText, PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(50.0f), Dp.m9424constructorimpl(35.0f), Dp.m9424constructorimpl(50.0f), 0.0f, 8, null), ColorKt.getSecondaryText(), null, sp, null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 261096);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            PagerKt.m2298HorizontalPager8jOkeI(pagerState, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(0.0f), 7, null), PaddingKt.m2038PaddingValuesYgX7TsA(Dp.m9424constructorimpl(50.0f), Dp.m9424constructorimpl(0.0f)), null, 0, Dp.m9424constructorimpl(20.0f), null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1795292841, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$5$0$0(state, invoicePreviewViewModel, coroutineScope, photoPicker, iAndroidPendoService, navHostController, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), composer, 197040, 24576, 16344);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$5$0$0(final State state, final InvoicePreviewViewModel invoicePreviewViewModel, final CoroutineScope coroutineScope, final PhotoPicker photoPicker, final IAndroidPendoService iAndroidPendoService, final NavHostController navHostController, PagerScope HorizontalPager, final int i, Composer composer, int i2) throws XmlPullParserException {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(pageIndex)210@8885L316,226@9677L76,229@9790L80,217@9238L405,208@8767L1121:InvoicePreviewView.kt#uvjdtk");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1795292841, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewView.<anonymous>.<anonymous>.<anonymous> (InvoicePreviewView.kt:208)");
        }
        InvoicePageViewModel invoicePageViewModel = (InvoicePageViewModel) ((List) state.getValue()).get(i);
        ComposerKt.sourceInformationMarkerStart(composer, -1300427675, "CC(remember):InvoicePreviewView.kt#9igjgp");
        boolean zChangedInstance = ((((i2 & 112) ^ 48) > 32 && composer.changed(i)) || (i2 & 48) == 32) | composer.changedInstance(invoicePreviewViewModel) | composer.changed(state);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$5$0$0$0$0(invoicePreviewViewModel, state, i, (Bitmap) obj, (InvoicePageViewModel) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function2 function2 = (Function2) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1300402571, "CC(remember):InvoicePreviewView.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(invoicePreviewViewModel);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$5$0$0$1$0(invoicePreviewViewModel);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function0 = (Function0) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1300398951, "CC(remember):InvoicePreviewView.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(invoicePreviewViewModel);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$5$0$0$2$0(invoicePreviewViewModel);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        Function0 function1 = (Function0) objRememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1300416290, "CC(remember):InvoicePreviewView.kt#9igjgp");
        boolean zChangedInstance4 = composer.changedInstance(coroutineScope) | composer.changedInstance(invoicePreviewViewModel) | composer.changed(state) | composer.changedInstance(photoPicker) | composer.changedInstance(iAndroidPendoService) | composer.changedInstance(navHostController);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            Function1 function3 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InvoicePreviewViewKt.InvoicePreviewView$lambda$5$0$0$3$0(coroutineScope, invoicePreviewViewModel, state, photoPicker, iAndroidPendoService, navHostController, (InvoicePageViewModel) obj);
                }
            };
            composer.updateRememberedValue(function3);
            objRememberedValue4 = function3;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        InvoicePageCaptureViewKt.InvoicePageCaptureView(invoicePageViewModel, function2, function0, function1, (Function1) objRememberedValue4, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$5$0$0$0$0(InvoicePreviewViewModel invoicePreviewViewModel, State state, int i, Bitmap capturedImage, InvoicePageViewModel invoicePageViewModel) {
        Intrinsics.checkNotNullParameter(capturedImage, "capturedImage");
        if (invoicePageViewModel != null) {
            invoicePreviewViewModel.updatePage((InvoicePageViewModel) ((List) state.getValue()).get(i), capturedImage);
        } else {
            invoicePreviewViewModel.addPage(((List) state.getValue()).size(), capturedImage);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$5$0$0$3$0(CoroutineScope coroutineScope, InvoicePreviewViewModel invoicePreviewViewModel, State state, PhotoPicker photoPicker, IAndroidPendoService iAndroidPendoService, NavHostController navHostController, InvoicePageViewModel pageToRemove) {
        Intrinsics.checkNotNullParameter(pageToRemove, "pageToRemove");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicePreviewViewKt$InvoicePreviewView$4$1$1$4$1$1(invoicePreviewViewModel, pageToRemove, state, photoPicker, iAndroidPendoService, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$5$0$0$1$0(InvoicePreviewViewModel invoicePreviewViewModel) {
        invoicePreviewViewModel.onAddPagePressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePreviewView$lambda$5$0$0$2$0(InvoicePreviewViewModel invoicePreviewViewModel) {
        invoicePreviewViewModel.onRetakeImagePressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:117:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:121:0x0313 A[DONT_INVERT, PHI: r0 r1 r4 r5 r7 r8 r9 r10 r11 r12 r13
  0x0313: PHI (r0v62 com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel) = 
  (r0v60 com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel)
  (r0v65 com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel)
 binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r1v32 boolean) = (r1v30 boolean), (r1v35 boolean) binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r4v55 boolean) = (r4v53 boolean), (r4v56 boolean) binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r5v23 java.lang.Throwable) = (r5v20 java.lang.Throwable), (r5v25 java.lang.Throwable) binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r7v26 java.lang.Exception) = (r7v22 java.lang.Exception), (r7v28 java.lang.Exception) binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r8v44 com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$uploadInvoice$1) = 
  (r8v41 com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$uploadInvoice$1)
  (r8v47 com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$uploadInvoice$1)
 binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r9v36 com.cccis.framework.ui.android.ApplicationDialog) = (r9v33 com.cccis.framework.ui.android.ApplicationDialog), (r9v38 com.cccis.framework.ui.android.ApplicationDialog) binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r10v34 androidx.navigation.NavHostController) = (r10v31 androidx.navigation.NavHostController), (r10v36 androidx.navigation.NavHostController) binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r11v31 kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit>) = 
  (r11v27 kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit>)
  (r11v34 kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit>)
 binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r12v39 androidx.compose.runtime.State<? extends java.util.List<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel>>) = 
  (r12v35 androidx.compose.runtime.State<? extends java.util.List<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel>>)
  (r12v41 androidx.compose.runtime.State<? extends java.util.List<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel>>)
 binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0313: PHI (r13v28 com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController) = 
  (r13v26 com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController)
  (r13v30 com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController)
 binds: [B:119:0x030f, B:14:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x0315  */
    /* JADX WARN: Code duplicated, block: B:141:0x03af  */
    /* JADX WARN: Code duplicated, block: B:145:0x0405  */
    /* JADX WARN: Code duplicated, block: B:147:0x0408  */
    /* JADX WARN: Code duplicated, block: B:172:0x023d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0235  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object uploadInvoice(LoadingViewController loadingViewController, State<? extends List<InvoicePageViewModel>> state, InvoicePreviewViewModel invoicePreviewViewModel, NavHostController navHostController, boolean z, ApplicationDialog applicationDialog, Function1<? super Long, Unit> function1, boolean z2, Continuation<? super Boolean> continuation) {
        C11131 c11131;
        LoadingViewController loadingViewController2;
        State<? extends List<InvoicePageViewModel>> state2;
        NavHostController navHostController2;
        ApplicationDialog applicationDialog2;
        Function1<? super Long, Unit> function2;
        boolean z3;
        List<byte[]> listCompressInvoices;
        InvoicePreviewViewModel invoicePreviewViewModel2;
        Function1<? super Long, Unit> function3;
        LoadingViewController loadingViewController3;
        boolean z4;
        InvoiceError.UploadInvoiceScanFailedError uploadInvoiceScanFailedError;
        Function1<? super Long, Unit> function4;
        ApplicationDialog applicationDialog3;
        InvoicePreviewViewModel invoicePreviewViewModel3;
        boolean z5;
        boolean z6;
        LoadingViewController loadingViewController4;
        Exception exc;
        InvoicePreviewViewModel invoicePreviewViewModel4;
        boolean z7;
        LoadingViewController loadingViewController5;
        boolean z8;
        State<? extends List<InvoicePageViewModel>> state3;
        ApplicationDialog applicationDialog4;
        Function1<? super Long, Unit> function5;
        State<? extends List<InvoicePageViewModel>> state4;
        ApplicationDialog applicationDialog5;
        InvoicePreviewViewModel invoicePreviewViewModel5;
        boolean z9;
        LoadingViewController loadingViewController6;
        Throwable thCreateError;
        NavHostController navHostController3;
        NavHostController navHostController4;
        Throwable thCreateError2;
        C11131 c11132;
        ApplicationDialog applicationDialog6;
        ApplicationDialog applicationDialog7;
        C11131 c11133;
        InvoicePreviewViewModel invoicePreviewViewModel6 = invoicePreviewViewModel;
        if (continuation instanceof C11131) {
            c11131 = (C11131) continuation;
            if ((c11131.label & Integer.MIN_VALUE) != 0) {
                c11131.label -= Integer.MIN_VALUE;
            } else {
                c11131 = new C11131(continuation);
            }
        } else {
            c11131 = new C11131(continuation);
        }
        Object objUploadInvoice = c11131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11131.label) {
            case 0:
                ResultKt.throwOnFailure(objUploadInvoice);
                loadingViewController.show();
                try {
                    InvoicesUtil.Companion companion = InvoicesUtil.INSTANCE;
                    List<InvoicePageViewModel> value = state.getValue();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        Object image = ((InvoicePageViewModel) it.next()).getImage();
                        Bitmap bitmap = image instanceof Bitmap ? (Bitmap) image : null;
                        if (bitmap != null) {
                            arrayList.add(bitmap);
                        }
                    }
                    listCompressInvoices = companion.compressInvoices(arrayList);
                    loadingViewController2 = loadingViewController;
                    try {
                        c11131.L$0 = loadingViewController2;
                        state2 = state;
                        try {
                            c11131.L$1 = state2;
                            c11131.L$2 = invoicePreviewViewModel6;
                            navHostController2 = navHostController;
                            try {
                                c11131.L$3 = navHostController2;
                                applicationDialog2 = applicationDialog;
                                try {
                                    c11131.L$4 = applicationDialog2;
                                    function2 = function1;
                                    try {
                                        c11131.L$5 = function2;
                                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(listCompressInvoices);
                                        z = z;
                                        try {
                                            c11131.Z$0 = z;
                                            z3 = z2;
                                            try {
                                                c11131.Z$1 = z3;
                                                c11131.label = 1;
                                                objUploadInvoice = invoicePreviewViewModel6.uploadInvoice(listCompressInvoices, c11131);
                                                if (objUploadInvoice != coroutine_suspended) {
                                                    invoicePreviewViewModel2 = invoicePreviewViewModel6;
                                                    function3 = function2;
                                                    loadingViewController3 = loadingViewController2;
                                                    z4 = z3;
                                                    try {
                                                        long jLongValue = ((Number) objUploadInvoice).longValue();
                                                        function3.invoke(Boxing.boxLong(jLongValue));
                                                        c11131.L$0 = loadingViewController3;
                                                        c11131.L$1 = state2;
                                                        c11131.L$2 = invoicePreviewViewModel2;
                                                        c11131.L$3 = navHostController2;
                                                        c11131.L$4 = applicationDialog2;
                                                        c11131.L$5 = function3;
                                                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(listCompressInvoices);
                                                        c11131.Z$0 = z;
                                                        c11131.Z$1 = z4;
                                                        c11131.J$0 = jLongValue;
                                                        c11131.label = 2;
                                                        if (loadingViewController3.hideAsync(c11131) != coroutine_suspended) {
                                                            function4 = function3;
                                                            applicationDialog3 = applicationDialog2;
                                                            invoicePreviewViewModel3 = invoicePreviewViewModel2;
                                                            z5 = z4;
                                                            z6 = z;
                                                            loadingViewController4 = loadingViewController3;
                                                            if (z6) {
                                                                try {
                                                                    navHostController2.popBackStack();
                                                                } catch (InvoiceError.UploadInvoiceScanFailedError e) {
                                                                    InvoicePreviewViewModel invoicePreviewViewModel7 = invoicePreviewViewModel3;
                                                                    applicationDialog2 = applicationDialog3;
                                                                    invoicePreviewViewModel6 = invoicePreviewViewModel7;
                                                                    LoadingViewController loadingViewController7 = loadingViewController4;
                                                                    z = z6;
                                                                    loadingViewController2 = loadingViewController7;
                                                                    uploadInvoiceScanFailedError = e;
                                                                    z3 = z5;
                                                                    function2 = function4;
                                                                    c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                                                    c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                                                                    c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                                                                    c11131.L$3 = navHostController2;
                                                                    c11131.L$4 = applicationDialog2;
                                                                    c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                                                                    c11131.L$6 = uploadInvoiceScanFailedError;
                                                                    c11131.Z$0 = z;
                                                                    c11131.Z$1 = z3;
                                                                    c11131.label = 3;
                                                                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                                        function5 = function2;
                                                                        state4 = state2;
                                                                        applicationDialog5 = applicationDialog2;
                                                                        invoicePreviewViewModel5 = invoicePreviewViewModel6;
                                                                        z9 = z;
                                                                        loadingViewController6 = loadingViewController2;
                                                                        thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                                                                        c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                                                                        c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                                                                        c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                                                                        c11131.L$3 = navHostController2;
                                                                        c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                                                                        c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                                                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                                                                        c11131.Z$0 = z9;
                                                                        c11131.Z$1 = z3;
                                                                        c11131.label = 4;
                                                                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                                                            navHostController3 = navHostController2;
                                                                            if (z9) {
                                                                                navHostController3.popBackStack();
                                                                            }
                                                                            return Boxing.boxBoolean(false);
                                                                        }
                                                                    }
                                                                    return coroutine_suspended;
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    InvoicePreviewViewModel invoicePreviewViewModel8 = invoicePreviewViewModel3;
                                                                    applicationDialog2 = applicationDialog3;
                                                                    invoicePreviewViewModel6 = invoicePreviewViewModel8;
                                                                    LoadingViewController loadingViewController8 = loadingViewController4;
                                                                    z = z6;
                                                                    loadingViewController2 = loadingViewController8;
                                                                    z3 = z5;
                                                                    function2 = function4;
                                                                    c11131.L$0 = loadingViewController2;
                                                                    c11131.L$1 = state2;
                                                                    c11131.L$2 = invoicePreviewViewModel6;
                                                                    c11131.L$3 = navHostController2;
                                                                    c11131.L$4 = applicationDialog2;
                                                                    c11131.L$5 = function2;
                                                                    c11131.L$6 = e;
                                                                    c11131.Z$0 = z;
                                                                    c11131.Z$1 = z3;
                                                                    c11131.label = 5;
                                                                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                                        exc = e;
                                                                        invoicePreviewViewModel4 = invoicePreviewViewModel6;
                                                                        z7 = z3;
                                                                        loadingViewController5 = loadingViewController2;
                                                                        z8 = z;
                                                                        state3 = state2;
                                                                        applicationDialog4 = applicationDialog2;
                                                                        navHostController4 = navHostController2;
                                                                        thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                                                                        c11131.L$0 = loadingViewController5;
                                                                        c11131.L$1 = state3;
                                                                        c11131.L$2 = invoicePreviewViewModel4;
                                                                        c11131.L$3 = navHostController4;
                                                                        c11131.L$4 = applicationDialog4;
                                                                        c11131.L$5 = function2;
                                                                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                                                                        c11131.L$7 = thCreateError2;
                                                                        c11131.Z$0 = z8;
                                                                        c11131.Z$1 = z7;
                                                                        c11131.label = 6;
                                                                        c11132 = c11131;
                                                                        applicationDialog6 = applicationDialog4;
                                                                        applicationDialog7 = applicationDialog6;
                                                                        c11133 = c11132;
                                                                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                                                            if (!z7) {
                                                                                break;
                                                                            }
                                                                            return Boxing.boxBoolean(false);
                                                                        }
                                                                    }
                                                                    return coroutine_suspended;
                                                                }
                                                            }
                                                            return Boxing.boxBoolean(true);
                                                        }
                                                    } catch (InvoiceError.UploadInvoiceScanFailedError e3) {
                                                        e = e3;
                                                        InvoicePreviewViewModel invoicePreviewViewModel9 = invoicePreviewViewModel2;
                                                        function2 = function3;
                                                        invoicePreviewViewModel6 = invoicePreviewViewModel9;
                                                        LoadingViewController loadingViewController9 = loadingViewController3;
                                                        z3 = z4;
                                                        loadingViewController2 = loadingViewController9;
                                                        uploadInvoiceScanFailedError = e;
                                                        c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                                        c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                                                        c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                                                        c11131.L$3 = navHostController2;
                                                        c11131.L$4 = applicationDialog2;
                                                        c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                                                        c11131.L$6 = uploadInvoiceScanFailedError;
                                                        c11131.Z$0 = z;
                                                        c11131.Z$1 = z3;
                                                        c11131.label = 3;
                                                        if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                            function5 = function2;
                                                            state4 = state2;
                                                            applicationDialog5 = applicationDialog2;
                                                            invoicePreviewViewModel5 = invoicePreviewViewModel6;
                                                            z9 = z;
                                                            loadingViewController6 = loadingViewController2;
                                                            thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                                                            c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                                                            c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                                                            c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                                                            c11131.L$3 = navHostController2;
                                                            c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                                                            c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                                            c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                                                            c11131.Z$0 = z9;
                                                            c11131.Z$1 = z3;
                                                            c11131.label = 4;
                                                            if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                                                navHostController3 = navHostController2;
                                                                if (z9) {
                                                                    navHostController3.popBackStack();
                                                                }
                                                                return Boxing.boxBoolean(false);
                                                            }
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                        InvoicePreviewViewModel invoicePreviewViewModel10 = invoicePreviewViewModel2;
                                                        function2 = function3;
                                                        invoicePreviewViewModel6 = invoicePreviewViewModel10;
                                                        LoadingViewController loadingViewController10 = loadingViewController3;
                                                        z3 = z4;
                                                        loadingViewController2 = loadingViewController10;
                                                        c11131.L$0 = loadingViewController2;
                                                        c11131.L$1 = state2;
                                                        c11131.L$2 = invoicePreviewViewModel6;
                                                        c11131.L$3 = navHostController2;
                                                        c11131.L$4 = applicationDialog2;
                                                        c11131.L$5 = function2;
                                                        c11131.L$6 = e;
                                                        c11131.Z$0 = z;
                                                        c11131.Z$1 = z3;
                                                        c11131.label = 5;
                                                        if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                            exc = e;
                                                            invoicePreviewViewModel4 = invoicePreviewViewModel6;
                                                            z7 = z3;
                                                            loadingViewController5 = loadingViewController2;
                                                            z8 = z;
                                                            state3 = state2;
                                                            applicationDialog4 = applicationDialog2;
                                                            navHostController4 = navHostController2;
                                                            thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                                                            c11131.L$0 = loadingViewController5;
                                                            c11131.L$1 = state3;
                                                            c11131.L$2 = invoicePreviewViewModel4;
                                                            c11131.L$3 = navHostController4;
                                                            c11131.L$4 = applicationDialog4;
                                                            c11131.L$5 = function2;
                                                            c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                                                            c11131.L$7 = thCreateError2;
                                                            c11131.Z$0 = z8;
                                                            c11131.Z$1 = z7;
                                                            c11131.label = 6;
                                                            c11132 = c11131;
                                                            applicationDialog6 = applicationDialog4;
                                                            applicationDialog7 = applicationDialog6;
                                                            c11133 = c11132;
                                                            if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                                                if (!z7) {
                                                                    break;
                                                                }
                                                                return Boxing.boxBoolean(false);
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (InvoiceError.UploadInvoiceScanFailedError e5) {
                                                e = e5;
                                                uploadInvoiceScanFailedError = e;
                                                c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                                c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                                                c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                                                c11131.L$3 = navHostController2;
                                                c11131.L$4 = applicationDialog2;
                                                c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                                                c11131.L$6 = uploadInvoiceScanFailedError;
                                                c11131.Z$0 = z;
                                                c11131.Z$1 = z3;
                                                c11131.label = 3;
                                                if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                    function5 = function2;
                                                    state4 = state2;
                                                    applicationDialog5 = applicationDialog2;
                                                    invoicePreviewViewModel5 = invoicePreviewViewModel6;
                                                    z9 = z;
                                                    loadingViewController6 = loadingViewController2;
                                                    thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                                                    c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                                                    c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                                                    c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                                                    c11131.L$3 = navHostController2;
                                                    c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                                                    c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                                    c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                                                    c11131.Z$0 = z9;
                                                    c11131.Z$1 = z3;
                                                    c11131.label = 4;
                                                    if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                                        navHostController3 = navHostController2;
                                                        if (z9) {
                                                            navHostController3.popBackStack();
                                                        }
                                                        return Boxing.boxBoolean(false);
                                                    }
                                                }
                                                return coroutine_suspended;
                                            } catch (Exception e6) {
                                                e = e6;
                                                c11131.L$0 = loadingViewController2;
                                                c11131.L$1 = state2;
                                                c11131.L$2 = invoicePreviewViewModel6;
                                                c11131.L$3 = navHostController2;
                                                c11131.L$4 = applicationDialog2;
                                                c11131.L$5 = function2;
                                                c11131.L$6 = e;
                                                c11131.Z$0 = z;
                                                c11131.Z$1 = z3;
                                                c11131.label = 5;
                                                if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                    exc = e;
                                                    invoicePreviewViewModel4 = invoicePreviewViewModel6;
                                                    z7 = z3;
                                                    loadingViewController5 = loadingViewController2;
                                                    z8 = z;
                                                    state3 = state2;
                                                    applicationDialog4 = applicationDialog2;
                                                    navHostController4 = navHostController2;
                                                    thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                                                    c11131.L$0 = loadingViewController5;
                                                    c11131.L$1 = state3;
                                                    c11131.L$2 = invoicePreviewViewModel4;
                                                    c11131.L$3 = navHostController4;
                                                    c11131.L$4 = applicationDialog4;
                                                    c11131.L$5 = function2;
                                                    c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                                                    c11131.L$7 = thCreateError2;
                                                    c11131.Z$0 = z8;
                                                    c11131.Z$1 = z7;
                                                    c11131.label = 6;
                                                    c11132 = c11131;
                                                    applicationDialog6 = applicationDialog4;
                                                    applicationDialog7 = applicationDialog6;
                                                    c11133 = c11132;
                                                    if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                                        if (!z7) {
                                                            break;
                                                        }
                                                        return Boxing.boxBoolean(false);
                                                    }
                                                }
                                                return coroutine_suspended;
                                            }
                                        } catch (InvoiceError.UploadInvoiceScanFailedError e7) {
                                            e = e7;
                                            z3 = z2;
                                            uploadInvoiceScanFailedError = e;
                                            c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                            c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                                            c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                                            c11131.L$3 = navHostController2;
                                            c11131.L$4 = applicationDialog2;
                                            c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                                            c11131.L$6 = uploadInvoiceScanFailedError;
                                            c11131.Z$0 = z;
                                            c11131.Z$1 = z3;
                                            c11131.label = 3;
                                            if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                function5 = function2;
                                                state4 = state2;
                                                applicationDialog5 = applicationDialog2;
                                                invoicePreviewViewModel5 = invoicePreviewViewModel6;
                                                z9 = z;
                                                loadingViewController6 = loadingViewController2;
                                                thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                                                c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                                                c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                                                c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                                                c11131.L$3 = navHostController2;
                                                c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                                                c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                                c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                                                c11131.Z$0 = z9;
                                                c11131.Z$1 = z3;
                                                c11131.label = 4;
                                                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                                    navHostController3 = navHostController2;
                                                    if (z9) {
                                                        navHostController3.popBackStack();
                                                    }
                                                    return Boxing.boxBoolean(false);
                                                }
                                            }
                                            return coroutine_suspended;
                                        } catch (Exception e8) {
                                            e = e8;
                                            z3 = z2;
                                            c11131.L$0 = loadingViewController2;
                                            c11131.L$1 = state2;
                                            c11131.L$2 = invoicePreviewViewModel6;
                                            c11131.L$3 = navHostController2;
                                            c11131.L$4 = applicationDialog2;
                                            c11131.L$5 = function2;
                                            c11131.L$6 = e;
                                            c11131.Z$0 = z;
                                            c11131.Z$1 = z3;
                                            c11131.label = 5;
                                            if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                                exc = e;
                                                invoicePreviewViewModel4 = invoicePreviewViewModel6;
                                                z7 = z3;
                                                loadingViewController5 = loadingViewController2;
                                                z8 = z;
                                                state3 = state2;
                                                applicationDialog4 = applicationDialog2;
                                                navHostController4 = navHostController2;
                                                thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                                                c11131.L$0 = loadingViewController5;
                                                c11131.L$1 = state3;
                                                c11131.L$2 = invoicePreviewViewModel4;
                                                c11131.L$3 = navHostController4;
                                                c11131.L$4 = applicationDialog4;
                                                c11131.L$5 = function2;
                                                c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                                                c11131.L$7 = thCreateError2;
                                                c11131.Z$0 = z8;
                                                c11131.Z$1 = z7;
                                                c11131.label = 6;
                                                c11132 = c11131;
                                                applicationDialog6 = applicationDialog4;
                                                applicationDialog7 = applicationDialog6;
                                                c11133 = c11132;
                                                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                                    if (!z7) {
                                                        break;
                                                    }
                                                    return Boxing.boxBoolean(false);
                                                }
                                            }
                                            return coroutine_suspended;
                                        }
                                    } catch (InvoiceError.UploadInvoiceScanFailedError e9) {
                                        e = e9;
                                        z = z;
                                    } catch (Exception e10) {
                                        e = e10;
                                        z = z;
                                    }
                                } catch (InvoiceError.UploadInvoiceScanFailedError e11) {
                                    e = e11;
                                    function2 = function1;
                                    z3 = z2;
                                    uploadInvoiceScanFailedError = e;
                                    c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                    c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                                    c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                                    c11131.L$3 = navHostController2;
                                    c11131.L$4 = applicationDialog2;
                                    c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                                    c11131.L$6 = uploadInvoiceScanFailedError;
                                    c11131.Z$0 = z;
                                    c11131.Z$1 = z3;
                                    c11131.label = 3;
                                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                        function5 = function2;
                                        state4 = state2;
                                        applicationDialog5 = applicationDialog2;
                                        invoicePreviewViewModel5 = invoicePreviewViewModel6;
                                        z9 = z;
                                        loadingViewController6 = loadingViewController2;
                                        thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                                        c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                                        c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                                        c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                                        c11131.L$3 = navHostController2;
                                        c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                                        c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                                        c11131.Z$0 = z9;
                                        c11131.Z$1 = z3;
                                        c11131.label = 4;
                                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                            navHostController3 = navHostController2;
                                            if (z9) {
                                                navHostController3.popBackStack();
                                            }
                                            return Boxing.boxBoolean(false);
                                        }
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e12) {
                                    e = e12;
                                    function2 = function1;
                                    z3 = z2;
                                    c11131.L$0 = loadingViewController2;
                                    c11131.L$1 = state2;
                                    c11131.L$2 = invoicePreviewViewModel6;
                                    c11131.L$3 = navHostController2;
                                    c11131.L$4 = applicationDialog2;
                                    c11131.L$5 = function2;
                                    c11131.L$6 = e;
                                    c11131.Z$0 = z;
                                    c11131.Z$1 = z3;
                                    c11131.label = 5;
                                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                        exc = e;
                                        invoicePreviewViewModel4 = invoicePreviewViewModel6;
                                        z7 = z3;
                                        loadingViewController5 = loadingViewController2;
                                        z8 = z;
                                        state3 = state2;
                                        applicationDialog4 = applicationDialog2;
                                        navHostController4 = navHostController2;
                                        thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                                        c11131.L$0 = loadingViewController5;
                                        c11131.L$1 = state3;
                                        c11131.L$2 = invoicePreviewViewModel4;
                                        c11131.L$3 = navHostController4;
                                        c11131.L$4 = applicationDialog4;
                                        c11131.L$5 = function2;
                                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                                        c11131.L$7 = thCreateError2;
                                        c11131.Z$0 = z8;
                                        c11131.Z$1 = z7;
                                        c11131.label = 6;
                                        c11132 = c11131;
                                        applicationDialog6 = applicationDialog4;
                                        applicationDialog7 = applicationDialog6;
                                        c11133 = c11132;
                                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                            if (!z7) {
                                                break;
                                            }
                                            return Boxing.boxBoolean(false);
                                        }
                                    }
                                    return coroutine_suspended;
                                }
                            } catch (InvoiceError.UploadInvoiceScanFailedError e13) {
                                e = e13;
                                applicationDialog2 = applicationDialog;
                                function2 = function1;
                                z3 = z2;
                                uploadInvoiceScanFailedError = e;
                                c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                                c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                                c11131.L$3 = navHostController2;
                                c11131.L$4 = applicationDialog2;
                                c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                                c11131.L$6 = uploadInvoiceScanFailedError;
                                c11131.Z$0 = z;
                                c11131.Z$1 = z3;
                                c11131.label = 3;
                                if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                    function5 = function2;
                                    state4 = state2;
                                    applicationDialog5 = applicationDialog2;
                                    invoicePreviewViewModel5 = invoicePreviewViewModel6;
                                    z9 = z;
                                    loadingViewController6 = loadingViewController2;
                                    thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                                    c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                                    c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                                    c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                                    c11131.L$3 = navHostController2;
                                    c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                                    c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                    c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                                    c11131.Z$0 = z9;
                                    c11131.Z$1 = z3;
                                    c11131.label = 4;
                                    if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                        navHostController3 = navHostController2;
                                        if (z9) {
                                            navHostController3.popBackStack();
                                        }
                                        return Boxing.boxBoolean(false);
                                    }
                                }
                                return coroutine_suspended;
                            } catch (Exception e14) {
                                e = e14;
                                applicationDialog2 = applicationDialog;
                                function2 = function1;
                                z3 = z2;
                                c11131.L$0 = loadingViewController2;
                                c11131.L$1 = state2;
                                c11131.L$2 = invoicePreviewViewModel6;
                                c11131.L$3 = navHostController2;
                                c11131.L$4 = applicationDialog2;
                                c11131.L$5 = function2;
                                c11131.L$6 = e;
                                c11131.Z$0 = z;
                                c11131.Z$1 = z3;
                                c11131.label = 5;
                                if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                    exc = e;
                                    invoicePreviewViewModel4 = invoicePreviewViewModel6;
                                    z7 = z3;
                                    loadingViewController5 = loadingViewController2;
                                    z8 = z;
                                    state3 = state2;
                                    applicationDialog4 = applicationDialog2;
                                    navHostController4 = navHostController2;
                                    thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                                    c11131.L$0 = loadingViewController5;
                                    c11131.L$1 = state3;
                                    c11131.L$2 = invoicePreviewViewModel4;
                                    c11131.L$3 = navHostController4;
                                    c11131.L$4 = applicationDialog4;
                                    c11131.L$5 = function2;
                                    c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                                    c11131.L$7 = thCreateError2;
                                    c11131.Z$0 = z8;
                                    c11131.Z$1 = z7;
                                    c11131.label = 6;
                                    c11132 = c11131;
                                    applicationDialog6 = applicationDialog4;
                                    applicationDialog7 = applicationDialog6;
                                    c11133 = c11132;
                                    if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                        if (!z7) {
                                            break;
                                        }
                                        return Boxing.boxBoolean(false);
                                    }
                                }
                                return coroutine_suspended;
                            }
                        } catch (InvoiceError.UploadInvoiceScanFailedError e15) {
                            e = e15;
                            navHostController2 = navHostController;
                            applicationDialog2 = applicationDialog;
                            function2 = function1;
                            z3 = z2;
                            uploadInvoiceScanFailedError = e;
                            c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                            c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                            c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                            c11131.L$3 = navHostController2;
                            c11131.L$4 = applicationDialog2;
                            c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                            c11131.L$6 = uploadInvoiceScanFailedError;
                            c11131.Z$0 = z;
                            c11131.Z$1 = z3;
                            c11131.label = 3;
                            if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                function5 = function2;
                                state4 = state2;
                                applicationDialog5 = applicationDialog2;
                                invoicePreviewViewModel5 = invoicePreviewViewModel6;
                                z9 = z;
                                loadingViewController6 = loadingViewController2;
                                thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                                c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                                c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                                c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                                c11131.L$3 = navHostController2;
                                c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                                c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                                c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                                c11131.Z$0 = z9;
                                c11131.Z$1 = z3;
                                c11131.label = 4;
                                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                    navHostController3 = navHostController2;
                                    if (z9) {
                                        navHostController3.popBackStack();
                                    }
                                    return Boxing.boxBoolean(false);
                                }
                            }
                            return coroutine_suspended;
                        } catch (Exception e16) {
                            e = e16;
                            navHostController2 = navHostController;
                            applicationDialog2 = applicationDialog;
                            function2 = function1;
                            z3 = z2;
                            c11131.L$0 = loadingViewController2;
                            c11131.L$1 = state2;
                            c11131.L$2 = invoicePreviewViewModel6;
                            c11131.L$3 = navHostController2;
                            c11131.L$4 = applicationDialog2;
                            c11131.L$5 = function2;
                            c11131.L$6 = e;
                            c11131.Z$0 = z;
                            c11131.Z$1 = z3;
                            c11131.label = 5;
                            if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                                exc = e;
                                invoicePreviewViewModel4 = invoicePreviewViewModel6;
                                z7 = z3;
                                loadingViewController5 = loadingViewController2;
                                z8 = z;
                                state3 = state2;
                                applicationDialog4 = applicationDialog2;
                                navHostController4 = navHostController2;
                                thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                                c11131.L$0 = loadingViewController5;
                                c11131.L$1 = state3;
                                c11131.L$2 = invoicePreviewViewModel4;
                                c11131.L$3 = navHostController4;
                                c11131.L$4 = applicationDialog4;
                                c11131.L$5 = function2;
                                c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                                c11131.L$7 = thCreateError2;
                                c11131.Z$0 = z8;
                                c11131.Z$1 = z7;
                                c11131.label = 6;
                                c11132 = c11131;
                                applicationDialog6 = applicationDialog4;
                                applicationDialog7 = applicationDialog6;
                                c11133 = c11132;
                                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                    if (!z7) {
                                        break;
                                    }
                                    return Boxing.boxBoolean(false);
                                }
                            }
                            return coroutine_suspended;
                        }
                    } catch (InvoiceError.UploadInvoiceScanFailedError e17) {
                        e = e17;
                        state2 = state;
                        navHostController2 = navHostController;
                        applicationDialog2 = applicationDialog;
                        function2 = function1;
                        z3 = z2;
                        uploadInvoiceScanFailedError = e;
                        c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                        c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                        c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                        c11131.L$3 = navHostController2;
                        c11131.L$4 = applicationDialog2;
                        c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                        c11131.L$6 = uploadInvoiceScanFailedError;
                        c11131.Z$0 = z;
                        c11131.Z$1 = z3;
                        c11131.label = 3;
                        if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                            function5 = function2;
                            state4 = state2;
                            applicationDialog5 = applicationDialog2;
                            invoicePreviewViewModel5 = invoicePreviewViewModel6;
                            z9 = z;
                            loadingViewController6 = loadingViewController2;
                            thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                            c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                            c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                            c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                            c11131.L$3 = navHostController2;
                            c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                            c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                            c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                            c11131.Z$0 = z9;
                            c11131.Z$1 = z3;
                            c11131.label = 4;
                            if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                                navHostController3 = navHostController2;
                                if (z9) {
                                    navHostController3.popBackStack();
                                }
                                return Boxing.boxBoolean(false);
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e18) {
                        e = e18;
                        state2 = state;
                        navHostController2 = navHostController;
                        applicationDialog2 = applicationDialog;
                        function2 = function1;
                        z3 = z2;
                        c11131.L$0 = loadingViewController2;
                        c11131.L$1 = state2;
                        c11131.L$2 = invoicePreviewViewModel6;
                        c11131.L$3 = navHostController2;
                        c11131.L$4 = applicationDialog2;
                        c11131.L$5 = function2;
                        c11131.L$6 = e;
                        c11131.Z$0 = z;
                        c11131.Z$1 = z3;
                        c11131.label = 5;
                        if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                            exc = e;
                            invoicePreviewViewModel4 = invoicePreviewViewModel6;
                            z7 = z3;
                            loadingViewController5 = loadingViewController2;
                            z8 = z;
                            state3 = state2;
                            applicationDialog4 = applicationDialog2;
                            navHostController4 = navHostController2;
                            thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                            c11131.L$0 = loadingViewController5;
                            c11131.L$1 = state3;
                            c11131.L$2 = invoicePreviewViewModel4;
                            c11131.L$3 = navHostController4;
                            c11131.L$4 = applicationDialog4;
                            c11131.L$5 = function2;
                            c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                            c11131.L$7 = thCreateError2;
                            c11131.Z$0 = z8;
                            c11131.Z$1 = z7;
                            c11131.label = 6;
                            c11132 = c11131;
                            applicationDialog6 = applicationDialog4;
                            applicationDialog7 = applicationDialog6;
                            c11133 = c11132;
                            if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                                if (!z7) {
                                    break;
                                }
                                return Boxing.boxBoolean(false);
                            }
                        }
                        return coroutine_suspended;
                    }
                } catch (InvoiceError.UploadInvoiceScanFailedError e19) {
                    e = e19;
                    loadingViewController2 = loadingViewController;
                } catch (Exception e20) {
                    e = e20;
                    loadingViewController2 = loadingViewController;
                }
                return coroutine_suspended;
            case 1:
                boolean z10 = c11131.Z$1;
                boolean z11 = c11131.Z$0;
                listCompressInvoices = (List) c11131.L$6;
                Function1<? super Long, Unit> function6 = (Function1) c11131.L$5;
                ApplicationDialog applicationDialog8 = (ApplicationDialog) c11131.L$4;
                NavHostController navHostController5 = (NavHostController) c11131.L$3;
                invoicePreviewViewModel2 = (InvoicePreviewViewModel) c11131.L$2;
                State<? extends List<InvoicePageViewModel>> state5 = (State) c11131.L$1;
                loadingViewController3 = (LoadingViewController) c11131.L$0;
                try {
                    ResultKt.throwOnFailure(objUploadInvoice);
                    z4 = z10;
                    function3 = function6;
                    state2 = state5;
                    z = z11;
                    applicationDialog2 = applicationDialog8;
                    navHostController2 = navHostController5;
                    long jLongValue2 = ((Number) objUploadInvoice).longValue();
                    function3.invoke(Boxing.boxLong(jLongValue2));
                    c11131.L$0 = loadingViewController3;
                    c11131.L$1 = state2;
                    c11131.L$2 = invoicePreviewViewModel2;
                    c11131.L$3 = navHostController2;
                    c11131.L$4 = applicationDialog2;
                    c11131.L$5 = function3;
                    c11131.L$6 = SpillingKt.nullOutSpilledVariable(listCompressInvoices);
                    c11131.Z$0 = z;
                    c11131.Z$1 = z4;
                    c11131.J$0 = jLongValue2;
                    c11131.label = 2;
                    if (loadingViewController3.hideAsync(c11131) != coroutine_suspended) {
                        function4 = function3;
                        applicationDialog3 = applicationDialog2;
                        invoicePreviewViewModel3 = invoicePreviewViewModel2;
                        z5 = z4;
                        z6 = z;
                        loadingViewController4 = loadingViewController3;
                        if (z6) {
                            navHostController2.popBackStack();
                        }
                        return Boxing.boxBoolean(true);
                    }
                } catch (InvoiceError.UploadInvoiceScanFailedError e21) {
                    e = e21;
                    z3 = z10;
                    invoicePreviewViewModel6 = invoicePreviewViewModel2;
                    function2 = function6;
                    state2 = state5;
                    z = z11;
                    loadingViewController2 = loadingViewController3;
                    applicationDialog2 = applicationDialog8;
                    navHostController2 = navHostController5;
                    uploadInvoiceScanFailedError = e;
                    c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                    c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                    c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                    c11131.L$3 = navHostController2;
                    c11131.L$4 = applicationDialog2;
                    c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                    c11131.L$6 = uploadInvoiceScanFailedError;
                    c11131.Z$0 = z;
                    c11131.Z$1 = z3;
                    c11131.label = 3;
                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                        function5 = function2;
                        state4 = state2;
                        applicationDialog5 = applicationDialog2;
                        invoicePreviewViewModel5 = invoicePreviewViewModel6;
                        z9 = z;
                        loadingViewController6 = loadingViewController2;
                        thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                        c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                        c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                        c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                        c11131.L$3 = navHostController2;
                        c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                        c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                        c11131.Z$0 = z9;
                        c11131.Z$1 = z3;
                        c11131.label = 4;
                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                            navHostController3 = navHostController2;
                            if (z9) {
                                navHostController3.popBackStack();
                            }
                            return Boxing.boxBoolean(false);
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e22) {
                    e = e22;
                    z3 = z10;
                    invoicePreviewViewModel6 = invoicePreviewViewModel2;
                    function2 = function6;
                    state2 = state5;
                    z = z11;
                    loadingViewController2 = loadingViewController3;
                    applicationDialog2 = applicationDialog8;
                    navHostController2 = navHostController5;
                    c11131.L$0 = loadingViewController2;
                    c11131.L$1 = state2;
                    c11131.L$2 = invoicePreviewViewModel6;
                    c11131.L$3 = navHostController2;
                    c11131.L$4 = applicationDialog2;
                    c11131.L$5 = function2;
                    c11131.L$6 = e;
                    c11131.Z$0 = z;
                    c11131.Z$1 = z3;
                    c11131.label = 5;
                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                        exc = e;
                        invoicePreviewViewModel4 = invoicePreviewViewModel6;
                        z7 = z3;
                        loadingViewController5 = loadingViewController2;
                        z8 = z;
                        state3 = state2;
                        applicationDialog4 = applicationDialog2;
                        navHostController4 = navHostController2;
                        thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                        c11131.L$0 = loadingViewController5;
                        c11131.L$1 = state3;
                        c11131.L$2 = invoicePreviewViewModel4;
                        c11131.L$3 = navHostController4;
                        c11131.L$4 = applicationDialog4;
                        c11131.L$5 = function2;
                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                        c11131.L$7 = thCreateError2;
                        c11131.Z$0 = z8;
                        c11131.Z$1 = z7;
                        c11131.label = 6;
                        c11132 = c11131;
                        applicationDialog6 = applicationDialog4;
                        applicationDialog7 = applicationDialog6;
                        c11133 = c11132;
                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                            if (!z7) {
                                break;
                            }
                            return Boxing.boxBoolean(false);
                        }
                    }
                    return coroutine_suspended;
                }
                return coroutine_suspended;
            case 2:
                long j = c11131.J$0;
                boolean z12 = c11131.Z$1;
                z6 = c11131.Z$0;
                function4 = (Function1) c11131.L$5;
                ApplicationDialog applicationDialog9 = (ApplicationDialog) c11131.L$4;
                navHostController2 = (NavHostController) c11131.L$3;
                invoicePreviewViewModel3 = (InvoicePreviewViewModel) c11131.L$2;
                State<? extends List<InvoicePageViewModel>> state6 = (State) c11131.L$1;
                loadingViewController4 = (LoadingViewController) c11131.L$0;
                try {
                    ResultKt.throwOnFailure(objUploadInvoice);
                    z5 = z12;
                    applicationDialog3 = applicationDialog9;
                    state2 = state6;
                    if (z6) {
                        navHostController2.popBackStack();
                    }
                    return Boxing.boxBoolean(true);
                } catch (InvoiceError.UploadInvoiceScanFailedError e23) {
                    z = z6;
                    loadingViewController2 = loadingViewController4;
                    uploadInvoiceScanFailedError = e23;
                    z3 = z12;
                    invoicePreviewViewModel6 = invoicePreviewViewModel3;
                    applicationDialog2 = applicationDialog9;
                    state2 = state6;
                    function2 = function4;
                    c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                    c11131.L$1 = SpillingKt.nullOutSpilledVariable(state2);
                    c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel6);
                    c11131.L$3 = navHostController2;
                    c11131.L$4 = applicationDialog2;
                    c11131.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                    c11131.L$6 = uploadInvoiceScanFailedError;
                    c11131.Z$0 = z;
                    c11131.Z$1 = z3;
                    c11131.label = 3;
                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                        function5 = function2;
                        state4 = state2;
                        applicationDialog5 = applicationDialog2;
                        invoicePreviewViewModel5 = invoicePreviewViewModel6;
                        z9 = z;
                        loadingViewController6 = loadingViewController2;
                        thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                        c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                        c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                        c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                        c11131.L$3 = navHostController2;
                        c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                        c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                        c11131.Z$0 = z9;
                        c11131.Z$1 = z3;
                        c11131.label = 4;
                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                            navHostController3 = navHostController2;
                            if (z9) {
                                navHostController3.popBackStack();
                            }
                            return Boxing.boxBoolean(false);
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e24) {
                    e = e24;
                    z = z6;
                    loadingViewController2 = loadingViewController4;
                    z3 = z12;
                    invoicePreviewViewModel6 = invoicePreviewViewModel3;
                    applicationDialog2 = applicationDialog9;
                    state2 = state6;
                    function2 = function4;
                    c11131.L$0 = loadingViewController2;
                    c11131.L$1 = state2;
                    c11131.L$2 = invoicePreviewViewModel6;
                    c11131.L$3 = navHostController2;
                    c11131.L$4 = applicationDialog2;
                    c11131.L$5 = function2;
                    c11131.L$6 = e;
                    c11131.Z$0 = z;
                    c11131.Z$1 = z3;
                    c11131.label = 5;
                    if (loadingViewController2.hideAsync(c11131) != coroutine_suspended) {
                        exc = e;
                        invoicePreviewViewModel4 = invoicePreviewViewModel6;
                        z7 = z3;
                        loadingViewController5 = loadingViewController2;
                        z8 = z;
                        state3 = state2;
                        applicationDialog4 = applicationDialog2;
                        navHostController4 = navHostController2;
                        thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                        c11131.L$0 = loadingViewController5;
                        c11131.L$1 = state3;
                        c11131.L$2 = invoicePreviewViewModel4;
                        c11131.L$3 = navHostController4;
                        c11131.L$4 = applicationDialog4;
                        c11131.L$5 = function2;
                        c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                        c11131.L$7 = thCreateError2;
                        c11131.Z$0 = z8;
                        c11131.Z$1 = z7;
                        c11131.label = 6;
                        c11132 = c11131;
                        applicationDialog6 = applicationDialog4;
                        applicationDialog7 = applicationDialog6;
                        c11133 = c11132;
                        if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                            if (!z7) {
                                break;
                            }
                            return Boxing.boxBoolean(false);
                        }
                    }
                    return coroutine_suspended;
                }
            case 3:
                boolean z13 = c11131.Z$1;
                boolean z14 = c11131.Z$0;
                uploadInvoiceScanFailedError = (InvoiceError.UploadInvoiceScanFailedError) c11131.L$6;
                function5 = (Function1) c11131.L$5;
                applicationDialog5 = (ApplicationDialog) c11131.L$4;
                navHostController2 = (NavHostController) c11131.L$3;
                invoicePreviewViewModel5 = (InvoicePreviewViewModel) c11131.L$2;
                state4 = (State) c11131.L$1;
                loadingViewController6 = (LoadingViewController) c11131.L$0;
                ResultKt.throwOnFailure(objUploadInvoice);
                z3 = z13;
                z9 = z14;
                thCreateError = KMPErrorFactory.INSTANCE.createError(uploadInvoiceScanFailedError);
                c11131.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController6);
                c11131.L$1 = SpillingKt.nullOutSpilledVariable(state4);
                c11131.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel5);
                c11131.L$3 = navHostController2;
                c11131.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog5);
                c11131.L$5 = SpillingKt.nullOutSpilledVariable(function5);
                c11131.L$6 = SpillingKt.nullOutSpilledVariable(uploadInvoiceScanFailedError);
                c11131.Z$0 = z9;
                c11131.Z$1 = z3;
                c11131.label = 4;
                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog5, thCreateError, "Failed to upload invoice", null, c11131, 4, null) != coroutine_suspended) {
                    navHostController3 = navHostController2;
                    if (z9) {
                        navHostController3.popBackStack();
                    }
                    return Boxing.boxBoolean(false);
                }
                return coroutine_suspended;
            case 4:
                boolean z15 = c11131.Z$1;
                z9 = c11131.Z$0;
                navHostController3 = (NavHostController) c11131.L$3;
                ResultKt.throwOnFailure(objUploadInvoice);
                if (z9) {
                    navHostController3.popBackStack();
                }
                return Boxing.boxBoolean(false);
            case 5:
                z7 = c11131.Z$1;
                z8 = c11131.Z$0;
                Exception exc2 = (Exception) c11131.L$6;
                Function1<? super Long, Unit> function7 = (Function1) c11131.L$5;
                applicationDialog4 = (ApplicationDialog) c11131.L$4;
                navHostController2 = (NavHostController) c11131.L$3;
                InvoicePreviewViewModel invoicePreviewViewModel11 = (InvoicePreviewViewModel) c11131.L$2;
                State<? extends List<InvoicePageViewModel>> state7 = (State) c11131.L$1;
                LoadingViewController loadingViewController11 = (LoadingViewController) c11131.L$0;
                ResultKt.throwOnFailure(objUploadInvoice);
                invoicePreviewViewModel4 = invoicePreviewViewModel11;
                loadingViewController5 = loadingViewController11;
                state3 = state7;
                function2 = function7;
                exc = exc2;
                navHostController4 = navHostController2;
                thCreateError2 = KMPErrorFactory.INSTANCE.createError(exc);
                c11131.L$0 = loadingViewController5;
                c11131.L$1 = state3;
                c11131.L$2 = invoicePreviewViewModel4;
                c11131.L$3 = navHostController4;
                c11131.L$4 = applicationDialog4;
                c11131.L$5 = function2;
                c11131.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                c11131.L$7 = thCreateError2;
                c11131.Z$0 = z8;
                c11131.Z$1 = z7;
                c11131.label = 6;
                c11132 = c11131;
                applicationDialog6 = applicationDialog4;
                applicationDialog7 = applicationDialog6;
                c11133 = c11132;
                if (ApplicationDialog_AsyncKt.displayErrorAsync$default(applicationDialog6, thCreateError2, "Failed to upload invoice", null, c11132, 4, null) != coroutine_suspended) {
                    if (!z7 && ExceptionUtilKt.isUnauthorizedError(thCreateError2)) {
                        c11133.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController5);
                        c11133.L$1 = SpillingKt.nullOutSpilledVariable(state3);
                        c11133.L$2 = SpillingKt.nullOutSpilledVariable(invoicePreviewViewModel4);
                        c11133.L$3 = SpillingKt.nullOutSpilledVariable(navHostController4);
                        c11133.L$4 = SpillingKt.nullOutSpilledVariable(applicationDialog7);
                        c11133.L$5 = SpillingKt.nullOutSpilledVariable(function2);
                        c11133.L$6 = SpillingKt.nullOutSpilledVariable(exc);
                        c11133.L$7 = SpillingKt.nullOutSpilledVariable(thCreateError2);
                        c11133.Z$0 = z8;
                        c11133.Z$1 = z7;
                        c11133.label = 7;
                        LoadingViewController loadingViewController12 = loadingViewController5;
                        Object objUploadInvoice2 = uploadInvoice(loadingViewController12, state3, invoicePreviewViewModel4, navHostController4, z8, applicationDialog7, function2, false, c11133);
                        if (objUploadInvoice2 != coroutine_suspended) {
                            return objUploadInvoice2;
                        }
                    } else {
                        return Boxing.boxBoolean(false);
                    }
                }
                return coroutine_suspended;
            case 6:
                z7 = c11131.Z$1;
                z8 = c11131.Z$0;
                thCreateError2 = (Throwable) c11131.L$7;
                exc = (Exception) c11131.L$6;
                Function1<? super Long, Unit> function8 = (Function1) c11131.L$5;
                applicationDialog7 = (ApplicationDialog) c11131.L$4;
                navHostController4 = (NavHostController) c11131.L$3;
                InvoicePreviewViewModel invoicePreviewViewModel12 = (InvoicePreviewViewModel) c11131.L$2;
                state3 = (State) c11131.L$1;
                loadingViewController5 = (LoadingViewController) c11131.L$0;
                ResultKt.throwOnFailure(objUploadInvoice);
                invoicePreviewViewModel4 = invoicePreviewViewModel12;
                function2 = function8;
                c11133 = c11131;
                if (!z7) {
                    break;
                }
                return Boxing.boxBoolean(false);
            case 7:
                boolean z16 = c11131.Z$1;
                boolean z17 = c11131.Z$0;
                ResultKt.throwOnFailure(objUploadInvoice);
                return objUploadInvoice;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object showInvoiceScanner(PhotoPicker photoPicker, IAndroidPendoService iAndroidPendoService, NavHostController navHostController, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCaptureImageFromCamera);
                photoPicker.reset();
                iAndroidPendoService.trackPage("Invoice-scan-camera-screen");
                CameraOverlayType cameraOverlayType = CameraOverlayType.Paper;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(photoPicker);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(iAndroidPendoService);
                anonymousClass1.L$2 = navHostController;
                anonymousClass1.label = 1;
                objCaptureImageFromCamera = photoPicker.captureImageFromCamera("Scan Invoice", cameraOverlayType, anonymousClass1);
                if (objCaptureImageFromCamera == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                navHostController = (NavHostController) anonymousClass1.L$2;
                ResultKt.throwOnFailure(objCaptureImageFromCamera);
            }
            String str = (String) ((Pair) objCaptureImageFromCamera).getFirst();
            navHostController.popBackStack();
            NavController.navigate$default(navHostController, new NavigationRoutes.InvoicePreview(str), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        } catch (CancellationException unused) {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }

    private static final void displayConfirmExitPrompt(Context context, String str, String str2, final Function0<Unit> function0, final Function0<Unit> function1) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoicePreviewViewKt.displayConfirmExitPrompt$lambda$0(function0, function1, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(R.string.yes_all_caps, onClickListener).setPositiveButton(R.string.no_all_caps, onClickListener).show();
    }

    static final void displayConfirmExitPrompt$lambda$0(Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            function0.invoke();
        } else {
            if (i != -1) {
                return;
            }
            function1.invoke();
        }
    }
}
