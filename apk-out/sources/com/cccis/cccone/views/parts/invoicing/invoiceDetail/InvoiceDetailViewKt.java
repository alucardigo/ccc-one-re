package com.cccis.cccone.views.parts.invoicing.invoiceDetail;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.R;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivityKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailActionButtonType;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel;
import com.cccis.cccone.views.parts.invoicing.NavigationRoutes;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.form.PDFButtonViewKt;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.form.RepairOrderDetailViewKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.cccone.xrfmobile.common.exceptions.Exception_ExtKt;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.datetime.LocalDateTime;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: InvoiceDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001aR\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0082@¢\u0006\u0002\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a<\u0010\u001a\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0002\u001aD\u0010 \u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0002\u001a-\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010'\u001a \u0010(\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¨\u0006)"}, d2 = {"InvoiceDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "onClose", "Lkotlin/Function0;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "context", "Landroid/content/Context;", "navigateToInvoiceItems", "", "navController", "Landroidx/navigation/NavController;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "loadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "onDismiss", "(Landroid/content/Context;ZLcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;Landroidx/navigation/NavController;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GreenIndicatorView", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "displaySaveChangesPrompt", LinkHeader.Parameters.Title, "", "message", "onSave", "onNo", "onInvoiceDetailActionButtonPressed", "actionButtonType", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailActionButtonType;", "onShowInvoiceScanner", "onDeleteConfirmed", "InvoiceDetailActionButtonView", "onPressed", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailActionButtonType;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "displaySaveErrorPrompt", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoiceDetailViewKt {

    /* JADX INFO: compiled from: InvoiceDetailView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvoiceDetailActionButtonType.values().length];
            try {
                iArr[InvoiceDetailActionButtonType.DeleteInvoiceScan.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvoiceDetailActionButtonType.ScanInvoice.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$save$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceDetailView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt", f = "InvoiceDetailView.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {335, 340, 353}, m = EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, n = {"context", "viewModel", "navController", "appDialog", "loadingView", "onDismiss", "navigateToInvoiceItems", "context", "viewModel", "navController", "appDialog", "loadingView", "onDismiss", "navigateToInvoiceItems", "context", "viewModel", "navController", "appDialog", "loadingView", "onDismiss", "ex", "navigateToInvoiceItems"}, nl = {339, 343, 356}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailViewKt.save(null, false, null, null, null, null, null, this);
        }
    }

    static final Unit GreenIndicatorView$lambda$0(Modifier modifier, int i, Composer composer, int i2) {
        GreenIndicatorView(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit InvoiceDetailActionButtonView$lambda$1(Modifier modifier, InvoiceDetailActionButtonType invoiceDetailActionButtonType, Function0 function0, int i, int i2, Composer composer, int i3) {
        InvoiceDetailActionButtonView(modifier, invoiceDetailActionButtonType, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit InvoiceDetailView$lambda$6(InvoiceDetailViewModel invoiceDetailViewModel, IAndroidPendoService iAndroidPendoService, Function0 function0, int i, Composer composer, int i2) {
        InvoiceDetailView(invoiceDetailViewModel, iAndroidPendoService, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final void displaySaveErrorPrompt$lambda$0(DialogInterface dialogInterface, int i) {
    }

    public static final void InvoiceDetailView(InvoiceDetailViewModel invoiceDetailViewModel, final IAndroidPendoService pendoService, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        boolean z;
        final InvoiceDetailViewModel viewModel = invoiceDetailViewModel;
        final Function0<Unit> onClose = function0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer composerStartRestartGroup = composer.startRestartGroup(-326567714);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoiceDetailView)N(viewModel,pendoService,onClose)92@5011L7,93@5051L52,94@5135L7,96@5249L24,97@5303L34,98@5373L7,99@5422L7,100@5476L31,101@5531L34,103@5592L348,103@5571L369,116@6016L162,123@6235L2119,173@8361L5606,114@5946L8021:InvoiceDetailView.kt#2r1ey9");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(pendoService) : composerStartRestartGroup.changedInstance(pendoService) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClose) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-326567714, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailView (InvoiceDetailView.kt:90)");
            }
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), Dispatchers.getMain().getImmediate(), composerStartRestartGroup, 0, 0);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume2;
            LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            final LoadingViewController loadingViewControllerCreate = companion.create((Activity) context, "Please wait...");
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -298946048, "CC(remember):InvoiceDetailView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue2 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume3;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
            Scope scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            int i3 = i2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(IAnalyticsService.class), null, null, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final IAnalyticsService iAnalyticsService = (IAnalyticsService) objRememberedValue3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -298938752, "CC(remember):InvoiceDetailView.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                z = false;
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                z = false;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -298936486, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            if ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(pendoService))) {
                z = true;
            }
            boolean zChangedInstance2 = zChangedInstance | z | composerStartRestartGroup.changedInstance(applicationDialog);
            InvoiceDetailViewKt$InvoiceDetailView$1$1 invoiceDetailViewKt$InvoiceDetailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || invoiceDetailViewKt$InvoiceDetailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                invoiceDetailViewKt$InvoiceDetailView$1$1RememberedValue = new InvoiceDetailViewKt$InvoiceDetailView$1$1(viewModel, pendoService, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(invoiceDetailViewKt$InvoiceDetailView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invoiceDetailViewKt$InvoiceDetailView$1$1RememberedValue, composerStartRestartGroup, 6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -298923104, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            InvoiceDetailViewKt$InvoiceDetailView$2$1 invoiceDetailViewKt$InvoiceDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || invoiceDetailViewKt$InvoiceDetailView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                invoiceDetailViewKt$InvoiceDetailView$2$1RememberedValue = new InvoiceDetailViewKt$InvoiceDetailView$2$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(invoiceDetailViewKt$InvoiceDetailView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion2, unit2, (PointerInputEventHandler) invoiceDetailViewKt$InvoiceDetailView$2$1RememberedValue);
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2115050658, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceDetailViewKt.InvoiceDetailView$lambda$4(viewModel, context, iAnalyticsService, navHostController, applicationDialog, loadingViewControllerCreate, onClose, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            viewModel = invoiceDetailViewModel;
            onClose = function0;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(modifierPointerInput, composableLambdaRememberComposableLambda, null, null, null, 0, jM6624getWhite0d7_KjU, 0L, null, ComposableLambdaKt.rememberComposableLambda(1682213037, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoiceDetailViewKt.InvoiceDetailView$lambda$5(viewModel, applicationDialog, stateCollectAsState, context, coroutineScope, loadingViewControllerCreate, navHostController, function0, mutableState, mutableState2, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879280, 444);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceDetailViewKt.InvoiceDetailView$lambda$6(viewModel, pendoService, onClose, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit InvoiceDetailView$lambda$4(final InvoiceDetailViewModel invoiceDetailViewModel, final Context context, final IAnalyticsService iAnalyticsService, final NavHostController navHostController, final ApplicationDialog applicationDialog, final LoadingViewController loadingViewController, final Function0 function0, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C128@6449L593,143@7044L1300,124@6249L2095:InvoiceDetailView.kt#2r1ey9");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2115050658, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailView.<anonymous> (InvoiceDetailView.kt:124)");
            }
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1951281809, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoiceDetailViewKt.InvoiceDetailView$lambda$4$0(invoiceDetailViewModel, context, navHostController, applicationDialog, loadingViewController, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 1044178518, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(invoiceDetailViewModel) | composer.changedInstance(context) | composer.changedInstance(iAnalyticsService) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog) | composer.changedInstance(loadingViewController) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function1 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$4$1$0(invoiceDetailViewModel, context, iAnalyticsService, mutableState, navHostController, function0, applicationDialog, loadingViewController);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc("Invoice Detail", false, true, true, false, true, 0.0f, composableLambdaRememberComposableLambda, (Function0) objRememberedValue, composer, 12782982, 82);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$4$0(final InvoiceDetailViewModel invoiceDetailViewModel, final Context context, final NavHostController navHostController, final ApplicationDialog applicationDialog, final LoadingViewController loadingViewController, RowScope CCCNavigationHeaderView, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCNavigationHeaderView, "$this$CCCNavigationHeaderView");
        ComposerKt.sourceInformation(composer, "C130@6493L398,130@6472L552:InvoiceDetailView.kt#2r1ey9");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1951281809, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailView.<anonymous>.<anonymous> (InvoiceDetailView.kt:130)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1718888097, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(invoiceDetailViewModel) | composer.changedInstance(context) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog) | composer.changedInstance(loadingViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$4$0$0$0(invoiceDetailViewModel, context, navHostController, applicationDialog, loadingViewController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$InvoiceDetailViewKt.INSTANCE.getLambda$1042856334$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$4$0$0$0(InvoiceDetailViewModel invoiceDetailViewModel, Context context, NavHostController navHostController, ApplicationDialog applicationDialog, LoadingViewController loadingViewController) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceDetailViewModel), null, null, new InvoiceDetailViewKt$InvoiceDetailView$3$1$1$1$1(context, invoiceDetailViewModel, navHostController, applicationDialog, loadingViewController, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$4$1$0(final InvoiceDetailViewModel invoiceDetailViewModel, final Context context, final IAnalyticsService iAnalyticsService, final MutableState mutableState, final NavHostController navHostController, final Function0 function0, final ApplicationDialog applicationDialog, final LoadingViewController loadingViewController) {
        if (invoiceDetailViewModel.isDirty()) {
            displaySaveChangesPrompt(context, invoiceDetailViewModel.getSaveChangesPromptTitle(), invoiceDetailViewModel.getSaveChangesPromptMessage(), new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceDetailViewKt.InvoiceDetailView$lambda$4$1$0$0(iAnalyticsService, invoiceDetailViewModel, context, navHostController, applicationDialog, loadingViewController, mutableState, function0);
                }
            }, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceDetailViewKt.InvoiceDetailView$lambda$4$1$0$1(iAnalyticsService, mutableState, navHostController, function0);
                }
            });
        } else {
            iAnalyticsService.trackEvent(InvoiceAnalyticsEvents.INSTANCE.getInvoiceDetailBackDiscard());
            ComposeNavigationUtilsKt.dismissOnClosed(mutableState, navHostController, function0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$4$1$0$0(IAnalyticsService iAnalyticsService, InvoiceDetailViewModel invoiceDetailViewModel, Context context, NavHostController navHostController, ApplicationDialog applicationDialog, LoadingViewController loadingViewController, MutableState mutableState, Function0 function0) {
        iAnalyticsService.trackEvent(InvoiceAnalyticsEvents.INSTANCE.getInvoiceDetailBackSave());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceDetailViewModel), null, null, new InvoiceDetailViewKt$InvoiceDetailView$3$2$1$1$1(context, invoiceDetailViewModel, navHostController, applicationDialog, loadingViewController, mutableState, function0, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$4$1$0$1(IAnalyticsService iAnalyticsService, MutableState mutableState, NavHostController navHostController, Function0 function0) {
        iAnalyticsService.trackEvent(InvoiceAnalyticsEvents.INSTANCE.getInvoiceDetailBackDiscard());
        ComposeNavigationUtilsKt.dismissOnClosed(mutableState, navHostController, function0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v47, types: [androidx.compose.runtime.SnapshotMutationPolicy, java.lang.Object, kotlin.coroutines.CoroutineContext] */
    static final Unit InvoiceDetailView$lambda$5(final InvoiceDetailViewModel invoiceDetailViewModel, final ApplicationDialog applicationDialog, State state, final Context context, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final NavHostController navHostController, final Function0 function0, final MutableState mutableState, final MutableState mutableState2, PaddingValues padding, Composer composer, int i) {
        int i2;
        char c;
        String str;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel;
        String str2;
        final VisualTransformation visualTransformation;
        final State state2;
        long warningOrange;
        String str3;
        final State state3;
        final VisualTransformation visualTransformation2;
        long warningOrange2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)179@8638L21,174@8382L5579:InvoiceDetailView.kt#2r1ey9");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1682213037, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailView.<anonymous> (InvoiceDetailView.kt:174)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(30.0f));
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(PaddingKt.m2047paddingqDBjuR0(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(Dp.m9424constructorimpl(30.0f) + padding.getTop()), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(0.0f)), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 2063748762, "C183@8803L499,181@8685L617,197@9316L42,200@9394L555,225@10392L94,217@9993L507,234@10676L66,231@10542L200,239@10850L66,239@10793L123,247@11112L92,244@10958L260,256@11408L90,253@11258L254,265@11710L94,262@11556L262,274@12020L93,271@11861L266,319@13921L30:InvoiceDetailView.kt#2r1ey9");
            FormFieldPropertyViewModel<RepairOrderDetails> roNumberField = invoiceDetailViewModel.getRoNumberField();
            ComposerKt.sourceInformationMarkerStart(composer, 482213546, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(invoiceDetailViewModel) | composer.changedInstance(applicationDialog);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$0$0(invoiceDetailViewModel, applicationDialog, (RepairOrderDetails) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView(null, roNumberField, (Function1) objRememberedValue, composer, 0, 1);
            RepairOrderDetailViewKt.RepairOrderDetailView(invoiceDetailViewModel.getRoDetails(), null, composer, 0, 2);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -310021557, "C210@9851L84,208@9684L251:InvoiceDetailView.kt#2r1ey9");
            VendorModel value = ((InvoiceDetailModel) state.getValue()).getVendor().getValue();
            if (value == null || !value.isElectronicVendor()) {
                c = 6;
                composer.startReplaceGroup(-309789647);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-309974159);
                ComposerKt.sourceInformation(composer, "202@9496L152");
                c = 6;
                GreenIndicatorView(SizeKt.m2092sizeVpY3zN4(OffsetKt.m2003offsetVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(-11.0f), Dp.m9424constructorimpl(21.0f)), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(38.0f)), composer, 6);
                composer.endReplaceGroup();
            }
            VendorSearchViewModel vendorSearchViewModel = invoiceDetailViewModel.getVendorSearchViewModel();
            FormFieldPropertyViewModel<VendorModel> vendor = invoiceDetailViewModel.getVendor();
            ComposerKt.sourceInformationMarkerStart(composer, -564176539, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$1$0$0(invoiceDetailViewModel, (VendorModel) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldVendorSearchViewKt.FormFieldVendorSearchView(null, vendorSearchViewModel, vendor, (Function1) objRememberedValue2, composer, 0, 1);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            FormFieldPropertyViewModel<String> invoiceNumber = invoiceDetailViewModel.getInvoiceNumber();
            final KeyboardOptions keyboardOptions = new KeyboardOptions(KeyboardCapitalization.INSTANCE.m9060getCharactersIUNYP9k(), (Boolean) false, KeyboardType.INSTANCE.m9089getTextPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 120, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composer, 482263989, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$2$0(invoiceDetailViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            final Function1 function1 = (Function1) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue4);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState = SnapshotStateKt.collectAsState(invoiceNumber.getModel(), null, composer, 0, 1);
            String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue6 = composer.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState5));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue8 = composer.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState5, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1);
                str = null;
                objRememberedValue8 = formFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
            } else {
                str = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged = composer.changed(strFormFieldText) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(invoiceNumber) | composer.changed((Object) null);
            FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composer.rememberedValue();
            if (zChanged || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                formFieldPropertyViewModel = invoiceNumber;
                str2 = strFormFieldText;
                visualTransformation = null;
                state2 = stateCollectAsState;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState, mutableState3, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
            } else {
                state2 = stateCollectAsState;
                formFieldPropertyViewModel = invoiceNumber;
                str2 = strFormFieldText;
                visualTransformation = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, composer, 0);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused();
            boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValidationError();
            String message = validationError != null ? validationError.getMessage() : str;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z2 = false;
            final Color color = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function2 function3 = null;
            final String str4 = str2;
            ?? r3 = str;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$lambda$5$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer3, Integer num) {
                    m11219invoke8Feqmps(dp.m9438unboximpl(), composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11219invoke8Feqmps(float f, Composer composer3, int i4) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer3, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer3.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i4, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    final String str5 = str4;
                    final long j = jFormFieldInitialSelection;
                    final boolean z3 = z;
                    boolean z4 = z2;
                    Color color2 = color;
                    int i5 = iM9282getStarte0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation3 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state4 = state2;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState6 = mutableState4;
                    final MutableState mutableState7 = mutableState3;
                    final MutableState mutableState8 = mutableState5;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer3, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance4 = composer3.changedInstance(formFieldPropertyViewModel3) | composer3.changed(str5) | composer3.changed(j) | composer3.changed(z3);
                    Object objRememberedValue9 = composer3.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        objRememberedValue9 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$lambda$5$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState6)) {
                                    MutableState mutableState9 = mutableState7;
                                    mutableState9.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9), str5, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, z3);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState6, focusState.isFocused());
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    } else {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue9);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z4 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError();
                    boolean z5 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isMultiLine();
                    boolean z6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i5, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation3 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation3;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer3, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer3, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance5 = composer3.changedInstance(cCCDecimalNumberFormatter2) | composer3.changed(state4) | composer3.changed(function4) | composer3.changed(function5) | composer3.changedInstance(formFieldPropertyViewModel4) | composer3.changed(visualTransformation3);
                    Object objRememberedValue10 = composer3.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$lambda$5$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str6;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState8) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str7 = (cCCDecimalNumberFormatter3 == null || (str6 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getDisplay())) == null) ? text : str6;
                                MutableState mutableState9 = mutableState7;
                                if (!Intrinsics.areEqual(str7, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str7);
                                }
                                mutableState9.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function7 = function4;
                                String str8 = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str8 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str8 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str8 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str8 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str8 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str8 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function8.invoke(str7);
                                        }
                                        str7 = str8;
                                        function8.invoke(str7);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str8 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str8 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str8 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str8 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str8 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str8 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str8 = str7;
                                    }
                                    function7.invoke(str8, str7);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation3);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7).getText())) {
                                    return;
                                }
                                MutableState mutableState10 = mutableState7;
                                mutableState10.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState10), strFormFieldText2));
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue10, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z5, 0, 0, true, z6, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer3, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 6, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(150.0f));
            FormFieldPropertyViewModel<LocalDateTime> invoiceDate = invoiceDetailViewModel.getInvoiceDate();
            ComposerKt.sourceInformationMarkerStart(composer, 482273049, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$3$0(invoiceDetailViewModel, (LocalDateTime) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDateViewKt.m10728FormFieldDateViewZfJ5j_A(modifierM2095width3ABfNKs, null, invoiceDate, (Function1) objRememberedValue9, composer, 6, 2);
            DropDownFormFieldPropertyViewModel<InvoicePaymentType> paymentType = invoiceDetailViewModel.getPaymentType();
            ComposerKt.sourceInformationMarkerStart(composer, 482278617, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance5 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue10 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$4$0(invoiceDetailViewModel, (PickerItem) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(null, paymentType, null, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue10, composer, 0, 509);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, r3);
            final FormFieldPropertyViewModel<String> checkNumber = invoiceDetailViewModel.getCheckNumber();
            ComposerKt.sourceInformationMarkerStart(composer, 482287027, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance6 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue11 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$5$0(invoiceDetailViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue11);
            }
            final Function1 function4 = (Function1) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl2 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk2 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition2 = TextBoxLabelPosition.Top;
            long sp2 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue12 = composer.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue12);
            }
            final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(checkNumber.getModel(), r3, composer, 0, 1);
            final String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composer.consume(localFocusManager2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager2 = (FocusManager) objConsume2;
            final long jFormFieldInitialSelection2 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), strFormFieldText2);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue13 = composer.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText2, strFormFieldText2.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection2, (TextRange) null, 4, (DefaultConstructorMarker) null), r3, 2, r3);
                composer.updateRememberedValue(objRememberedValue13);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue14 = composer.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, r3, 2, r3);
                composer.updateRememberedValue(objRememberedValue14);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue14;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z3 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue15 = composer.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, r3, 2, r3);
                composer.updateRememberedValue(objRememberedValue15);
            }
            final MutableState mutableState8 = (MutableState) objRememberedValue15;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf2 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState8));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue16 = composer.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$2 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState8, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$2);
                str3 = null;
                objRememberedValue16 = formFieldTextFieldViewKt$FormFieldTextFieldView$1$2;
            } else {
                str3 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue16, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged2 = composer.changed(strFormFieldText2) | composer.changed(stateCollectAsState2) | composer.changedInstance(focusManager2) | composer.changedInstance(checkNumber) | composer.changed((Object) null);
            FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 = composer.rememberedValue();
            if (zChanged2 || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 == Composer.INSTANCE.getEmpty()) {
                state3 = stateCollectAsState2;
                visualTransformation2 = null;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText2, focusManager2, checkNumber, null, state3, mutableState6, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2);
            } else {
                visualTransformation2 = null;
                state3 = stateCollectAsState2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2, composer, 0);
            String label2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getLabel();
            boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isEnabled();
            boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isReadOnly();
            boolean zIsFocused2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isFocused();
            boolean hasRequiredFieldError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError();
            FormFieldValidationError validationError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getValidationError();
            String message2 = validationError2 != null ? validationError2.getMessage() : str3;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError()) {
                warningOrange2 = ColorKt.getRed();
            } else {
                warningOrange2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z4 = false;
            final Color color2 = null;
            final KeyboardOptions keyboardOptions2 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = null;
            final Function2 function5 = null;
            final Function2 function6 = null;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default2, fM9424constructorimpl2, null, label2, textBoxLabelPosition2, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message2, warningOrange2, sp2, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$lambda$5$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer3, Integer num) {
                    m11220invoke8Feqmps(dp.m9438unboximpl(), composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11220invoke8Feqmps(float f, Composer composer3, int i4) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                    KeyboardOptions keyboardOptions3;
                    ComposerKt.sourceInformation(composer3, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer3.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i4, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl2);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl2;
                    FocusRequester focusRequester3 = focusRequester2;
                    FormFieldPropertyViewModel formFieldPropertyViewModel3 = checkNumber;
                    final String str5 = strFormFieldText2;
                    final long j = jFormFieldInitialSelection2;
                    final boolean z5 = z3;
                    boolean z6 = z4;
                    Color color3 = color2;
                    int i5 = iM9282getStarte0LSkKk2;
                    KeyboardOptions keyboardOptions4 = keyboardOptions2;
                    final VisualTransformation visualTransformation3 = visualTransformation2;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                    final State state4 = state3;
                    final Function2 function7 = function5;
                    final Function1 function8 = function4;
                    Function2 function9 = function6;
                    final MutableState mutableState9 = mutableState7;
                    final MutableState mutableState10 = mutableState6;
                    final MutableState mutableState11 = mutableState8;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester3);
                    ComposerKt.sourceInformationMarkerStart(composer3, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance7 = composer3.changedInstance(formFieldPropertyViewModel3) | composer3.changed(str5) | composer3.changed(j) | composer3.changed(z5);
                    Object objRememberedValue17 = composer3.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        objRememberedValue17 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$lambda$5$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState9)) {
                                    MutableState mutableState12 = mutableState10;
                                    mutableState12.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState12), str5, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState11, z5);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState11, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState9, focusState.isFocused());
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue17);
                    } else {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue17);
                    boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isEnabled();
                    boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError3 = z6 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError();
                    boolean z7 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isMultiLine();
                    boolean z8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly() || color3 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color3.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i5, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions4 == null) {
                        keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions3 = keyboardOptions4;
                    }
                    VisualTransformation none = visualTransformation3 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation3;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly() || color3 == null) ? ColorKt.getLightText() : color3.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer3, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer3, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance8 = composer3.changedInstance(cCCDecimalNumberFormatter3) | composer3.changed(state4) | composer3.changed(function7) | composer3.changed(function8) | composer3.changedInstance(formFieldPropertyViewModel4) | composer3.changed(visualTransformation3);
                    Object objRememberedValue18 = composer3.rememberedValue();
                    if (zChangedInstance8 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue18 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$InvoiceDetailView$lambda$5$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str6;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState11) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState10).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState11, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                                String str7 = (cCCDecimalNumberFormatter4 == null || (str6 = cCCDecimalNumberFormatter4.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getDisplay())) == null) ? text : str6;
                                MutableState mutableState12 = mutableState10;
                                if (!Intrinsics.areEqual(str7, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str7);
                                }
                                mutableState12.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function10 = function7;
                                String str8 = null;
                                if (function10 == null) {
                                    Function1 function11 = function8;
                                    if (function11 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str8 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str8 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str8 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str8 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str8 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str8 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function11.invoke(str7);
                                        }
                                        str7 = str8;
                                        function11.invoke(str7);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str8 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str8 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str8 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str8 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str8 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str8 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str8 = str7;
                                    }
                                    function10.invoke(str8, str7);
                                }
                                String strFormFieldText3 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation3);
                                if (Intrinsics.areEqual(strFormFieldText3, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState10).getText())) {
                                    return;
                                }
                                MutableState mutableState13 = mutableState10;
                                mutableState13.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState13), strFormFieldText3));
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue18);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue18, modifierOnFocusChanged, zIsEnabled3, zIsReadOnly3, false, textStyle, null, null, null, function9, null, null, null, hasRequiredFieldError3, none, keyboardOptions3, null, z7, 0, 0, true, z8, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer3, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 6, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(150.0f));
            FormFieldPropertyViewModel<CurrencyModel> tax = invoiceDetailViewModel.getTax();
            ComposerKt.sourceInformationMarkerStart(composer, 482296497, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance7 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue17 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$6$0(invoiceDetailViewModel, (Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(modifierM2095width3ABfNKs2, null, tax, 0, (Function1) objRememberedValue17, composer, 6, 10);
            Modifier modifierM2095width3ABfNKs3 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(150.0f));
            FormFieldPropertyViewModel<CurrencyModel> freight = invoiceDetailViewModel.getFreight();
            ComposerKt.sourceInformationMarkerStart(composer, 482306165, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance8 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue18 = composer.rememberedValue();
            if (zChangedInstance8 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$7$0(invoiceDetailViewModel, (Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue18);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(modifierM2095width3ABfNKs3, null, freight, 0, (Function1) objRememberedValue18, composer, 6, 10);
            Modifier modifierM2095width3ABfNKs4 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(150.0f));
            FormFieldPropertyViewModel<CurrencyModel> invoiceTotal = invoiceDetailViewModel.getInvoiceTotal();
            ComposerKt.sourceInformationMarkerStart(composer, 482316084, "CC(remember):InvoiceDetailView.kt#9igjgp");
            boolean zChangedInstance9 = composer.changedInstance(invoiceDetailViewModel);
            Object objRememberedValue19 = composer.rememberedValue();
            if (zChangedInstance9 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$8$0(invoiceDetailViewModel, (Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue19);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(modifierM2095width3ABfNKs4, null, invoiceTotal, 0, (Function1) objRememberedValue19, composer, 6, 10);
            final PDFViewModel pdfViewModel = invoiceDetailViewModel.getPdfViewModel();
            if (pdfViewModel == null) {
                composer.startReplaceGroup(2067051252);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2067051253);
                ComposerKt.sourceInformation(composer, "*280@12217L208,286@12427L162,280@12187L402");
                ComposerKt.sourceInformationMarkerStart(composer, -1746549436, "CC(remember):InvoiceDetailView.kt#9igjgp");
                boolean zChangedInstance10 = composer.changedInstance(pdfViewModel) | composer.changedInstance(context);
                Object objRememberedValue20 = composer.rememberedValue();
                if (zChangedInstance10 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue20 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$9$0$0(pdfViewModel, context, (PDFDocumentModel) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue20);
                }
                Function1 function7 = (Function1) objRememberedValue20;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, -1746542762, "CC(remember):InvoiceDetailView.kt#9igjgp");
                boolean zChangedInstance11 = composer.changedInstance(applicationDialog);
                Object objRememberedValue21 = composer.rememberedValue();
                if (zChangedInstance11 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue21 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$9$1$0(applicationDialog, (Exception) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue21);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                PDFButtonViewKt.PDFButtonView(pdfViewModel, function7, (Function1) objRememberedValue21, composer, 0);
                Unit unit = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            final InvoiceDetailActionButtonType actionButtonType = ((InvoiceDetailModel) state.getValue()).getActionButtonType();
            if (actionButtonType == null) {
                composer.startReplaceGroup(2067554878);
                composer.endReplaceGroup();
                composer2 = composer;
                i3 = 6;
            } else {
                composer.startReplaceGroup(2067554879);
                ComposerKt.sourceInformation(composer, "*292@12722L1171,292@12669L1224");
                ComposerKt.sourceInformationMarkerStart(composer, 1884095608, "CC(remember):InvoiceDetailView.kt#9igjgp");
                boolean zChangedInstance12 = composer.changedInstance(context) | composer.changedInstance(invoiceDetailViewModel) | composer.changed(actionButtonType.ordinal()) | composer.changedInstance(coroutineScope) | composer.changedInstance(loadingViewController) | composer.changedInstance(navHostController) | composer.changed(function0) | composer.changedInstance(applicationDialog);
                Object objRememberedValue22 = composer.rememberedValue();
                if (zChangedInstance12 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                    i3 = 6;
                    Function0 function8 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$10$0$0(context, invoiceDetailViewModel, actionButtonType, mutableState, coroutineScope, loadingViewController, mutableState2, navHostController, function0, applicationDialog);
                        }
                    };
                    composer.updateRememberedValue(function8);
                    objRememberedValue22 = function8;
                } else {
                    i3 = 6;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InvoiceDetailActionButtonView(null, actionButtonType, (Function0) objRememberedValue22, composer, 0, 1);
                composer2 = composer;
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(80.0f)), composer2, i3);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$0$0(InvoiceDetailViewModel invoiceDetailViewModel, ApplicationDialog applicationDialog, RepairOrderDetails repairOrderDetails) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceDetailViewModel), null, null, new InvoiceDetailViewKt$InvoiceDetailView$4$1$1$1$1(invoiceDetailViewModel, repairOrderDetails, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$1$0$0(InvoiceDetailViewModel invoiceDetailViewModel, VendorModel vendorModel) {
        invoiceDetailViewModel.onVendorChanged(vendorModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$2$0(InvoiceDetailViewModel invoiceDetailViewModel, String str) {
        invoiceDetailViewModel.onInvoiceNumberChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$3$0(InvoiceDetailViewModel invoiceDetailViewModel, LocalDateTime localDateTime) {
        invoiceDetailViewModel.onInvoiceDateChanged(localDateTime);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$4$0(InvoiceDetailViewModel invoiceDetailViewModel, PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        invoiceDetailViewModel.onPaymentTypeChanged(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$5$0(InvoiceDetailViewModel invoiceDetailViewModel, String str) {
        invoiceDetailViewModel.onCheckNumberChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$6$0(InvoiceDetailViewModel invoiceDetailViewModel, Double d) {
        invoiceDetailViewModel.onTaxAmountChanged(d);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$7$0(InvoiceDetailViewModel invoiceDetailViewModel, Double d) {
        invoiceDetailViewModel.onFreightAmountChanged(d);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$8$0(InvoiceDetailViewModel invoiceDetailViewModel, Double d) {
        invoiceDetailViewModel.onInvoiceTotalChanged(d);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$9$0$0(PDFViewModel pDFViewModel, Context context, PDFDocumentModel document) {
        Intrinsics.checkNotNullParameter(document, "document");
        PDFViewerActivityKt.launchPDFViewer(document.getId(), pDFViewModel.getModel().getValue().getFileName(), context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$9$1$0(ApplicationDialog applicationDialog, Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        applicationDialog.displayError(KMPErrorFactory.INSTANCE.createError(ex), "Failed to download the invoice scan PDF", "Download Error");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$10$0$0(Context context, final InvoiceDetailViewModel invoiceDetailViewModel, InvoiceDetailActionButtonType invoiceDetailActionButtonType, final MutableState mutableState, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final MutableState mutableState2, final NavHostController navHostController, final Function0 function0, final ApplicationDialog applicationDialog) {
        onInvoiceDetailActionButtonPressed(context, invoiceDetailViewModel.getDeleteInvoiceTitle(), invoiceDetailViewModel.getDeleteInvoiceMessage(), invoiceDetailActionButtonType, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$10$0$0$0(mutableState);
            }
        }, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvoiceDetailViewKt.InvoiceDetailView$lambda$5$0$10$0$0$1(coroutineScope, loadingViewController, invoiceDetailViewModel, mutableState2, navHostController, function0, applicationDialog);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$10$0$0$0(MutableState mutableState) {
        mutableState.setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailView$lambda$5$0$10$0$0$1(CoroutineScope coroutineScope, LoadingViewController loadingViewController, InvoiceDetailViewModel invoiceDetailViewModel, MutableState mutableState, NavHostController navHostController, Function0 function0, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceDetailViewKt$InvoiceDetailView$4$1$11$1$1$2$1(loadingViewController, invoiceDetailViewModel, mutableState, navHostController, function0, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2 A[Catch: Exception -> 0x014d, TryCatch #1 {Exception -> 0x014d, blocks: (B:40:0x00da, B:42:0x00e2, B:44:0x00e8), top: B:92:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8 A[Catch: Exception -> 0x014d, TRY_LEAVE, TryCatch #1 {Exception -> 0x014d, blocks: (B:40:0x00da, B:42:0x00e2, B:44:0x00e8), top: B:92:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d A[Catch: Exception -> 0x0141, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0141, blocks: (B:51:0x010d, B:60:0x0148), top: B:109:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0148 A[Catch: Exception -> 0x0141, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0141, blocks: (B:51:0x010d, B:60:0x0148), top: B:109:0x010b }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0177  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:82:0x019c  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2 A[PHI: r0 r8 r9 r15
  0x01a2: PHI (r0v26 com.cccis.framework.ui.android.ApplicationDialog) = (r0v20 com.cccis.framework.ui.android.ApplicationDialog), (r0v30 com.cccis.framework.ui.android.ApplicationDialog) binds: [B:78:0x0175, B:83:0x019f] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r8v12 com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel) = 
  (r8v8 com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel)
  (r8v13 com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel)
 binds: [B:78:0x0175, B:83:0x019f] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r9v15 android.content.Context) = (r9v9 android.content.Context), (r9v16 android.content.Context) binds: [B:78:0x0175, B:83:0x019f] A[DONT_GENERATE, DONT_INLINE]
  0x01a2: PHI (r15v12 java.lang.Exception) = (r15v5 java.lang.Exception), (r15v18 java.lang.Exception) binds: [B:78:0x0175, B:83:0x019f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c5  */
    public static final Object save(Context context, boolean z, InvoiceDetailViewModel invoiceDetailViewModel, NavController navController, ApplicationDialog applicationDialog, LoadingViewController loadingViewController, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        NavController navController2;
        ApplicationDialog applicationDialog2;
        Function0<Unit> function1;
        Context context2;
        Exception exc;
        ApplicationDialog applicationDialog3;
        InvoiceDetailViewModel invoiceDetailViewModel2;
        NavController navController3;
        ApplicationDialog applicationDialog4;
        InvoiceDetailViewModel invoiceDetailViewModel3;
        NavController navController4;
        Function0<Unit> function2;
        boolean z2;
        ApplicationDialog applicationDialog5;
        InvoiceDetailViewModel invoiceDetailViewModel4;
        Context context3;
        NavController navController5;
        Exception exc2;
        final LoadingViewController loadingViewController2 = loadingViewController;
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
        Object objOnNextPressed = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOnNextPressed);
            try {
                Function0<Unit> function3 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceDetailViewKt.save$lambda$0(loadingViewController2);
                    }
                };
                anonymousClass1.L$0 = context;
                anonymousClass1.L$1 = invoiceDetailViewModel;
                navController2 = navController;
                try {
                    anonymousClass1.L$2 = navController2;
                    applicationDialog2 = applicationDialog;
                    try {
                        anonymousClass1.L$3 = applicationDialog2;
                        anonymousClass1.L$4 = loadingViewController2;
                        function1 = function0;
                        try {
                            anonymousClass1.L$5 = function1;
                            z = z;
                            try {
                                anonymousClass1.Z$0 = z;
                                anonymousClass1.label = 1;
                                objOnNextPressed = invoiceDetailViewModel.onNextPressed(function3, anonymousClass1);
                                if (objOnNextPressed != coroutine_suspended) {
                                    navController3 = navController2;
                                    applicationDialog4 = applicationDialog2;
                                    invoiceDetailViewModel3 = invoiceDetailViewModel;
                                    if (((Boolean) objOnNextPressed).booleanValue()) {
                                        if (loadingViewController2.isShowing()) {
                                            anonymousClass1.L$0 = context;
                                            anonymousClass1.L$1 = invoiceDetailViewModel3;
                                            anonymousClass1.L$2 = navController3;
                                            anonymousClass1.L$3 = applicationDialog4;
                                            anonymousClass1.L$4 = loadingViewController2;
                                            anonymousClass1.L$5 = function1;
                                            anonymousClass1.Z$0 = z;
                                            anonymousClass1.label = 2;
                                            if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                                                navController4 = navController3;
                                                invoiceDetailViewModel2 = invoiceDetailViewModel3;
                                                function2 = function1;
                                                context2 = context;
                                                z2 = z;
                                                z = z2;
                                                function1 = function2;
                                                context = context2;
                                            }
                                        } else {
                                            navController4 = navController3;
                                            invoiceDetailViewModel2 = invoiceDetailViewModel3;
                                        }
                                        if (z) {
                                            navController5 = navController4;
                                            NavController.navigate$default(navController5, new NavigationRoutes.InvoiceItems(invoiceDetailViewModel2.getModel().getValue().getInvoiceItems().toJson(), invoiceDetailViewModel2.getScopeId()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                                        } else if (function1 != null) {
                                            function1.invoke();
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                ApplicationDialog applicationDialog6 = applicationDialog2;
                                context2 = context;
                                exc = e;
                                applicationDialog3 = applicationDialog6;
                                invoiceDetailViewModel2 = invoiceDetailViewModel;
                                if (loadingViewController2.isShowing()) {
                                    anonymousClass1.L$0 = context2;
                                    anonymousClass1.L$1 = invoiceDetailViewModel2;
                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(navController2);
                                    anonymousClass1.L$3 = applicationDialog3;
                                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function1);
                                    anonymousClass1.L$6 = exc;
                                    anonymousClass1.Z$0 = z;
                                    anonymousClass1.label = 3;
                                    if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                                        applicationDialog5 = applicationDialog3;
                                        invoiceDetailViewModel4 = invoiceDetailViewModel2;
                                        context3 = context2;
                                        applicationDialog3 = applicationDialog5;
                                        invoiceDetailViewModel2 = invoiceDetailViewModel4;
                                        context2 = context3;
                                        exc2 = exc;
                                        if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                                            Throwable firstExceptionOfType = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                            Intrinsics.checkNotNull(firstExceptionOfType);
                                            displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType).getMessage());
                                        } else {
                                            applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                                        }
                                    }
                                    return coroutine_suspended;
                                }
                                exc2 = exc;
                                if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                                    Throwable firstExceptionOfType2 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                    Intrinsics.checkNotNull(firstExceptionOfType2);
                                    displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType2).getMessage());
                                } else {
                                    applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z = z;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        z = z;
                        function1 = function0;
                        ApplicationDialog applicationDialog7 = applicationDialog2;
                        context2 = context;
                        exc = e;
                        applicationDialog3 = applicationDialog7;
                        invoiceDetailViewModel2 = invoiceDetailViewModel;
                        if (loadingViewController2.isShowing()) {
                            anonymousClass1.L$0 = context2;
                            anonymousClass1.L$1 = invoiceDetailViewModel2;
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(navController2);
                            anonymousClass1.L$3 = applicationDialog3;
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function1);
                            anonymousClass1.L$6 = exc;
                            anonymousClass1.Z$0 = z;
                            anonymousClass1.label = 3;
                            if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                                applicationDialog5 = applicationDialog3;
                                invoiceDetailViewModel4 = invoiceDetailViewModel2;
                                context3 = context2;
                                applicationDialog3 = applicationDialog5;
                                invoiceDetailViewModel2 = invoiceDetailViewModel4;
                                context2 = context3;
                                exc2 = exc;
                                if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                                    Throwable firstExceptionOfType3 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                    Intrinsics.checkNotNull(firstExceptionOfType3);
                                    displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType3).getMessage());
                                } else {
                                    applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                                }
                            }
                            return coroutine_suspended;
                        }
                        exc2 = exc;
                        if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                            Throwable firstExceptionOfType4 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                            Intrinsics.checkNotNull(firstExceptionOfType4);
                            displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType4).getMessage());
                        } else {
                            applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Exception e4) {
                    e = e4;
                    applicationDialog2 = applicationDialog;
                    function1 = function0;
                    ApplicationDialog applicationDialog8 = applicationDialog2;
                    context2 = context;
                    exc = e;
                    applicationDialog3 = applicationDialog8;
                    invoiceDetailViewModel2 = invoiceDetailViewModel;
                    if (loadingViewController2.isShowing()) {
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = invoiceDetailViewModel2;
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(navController2);
                        anonymousClass1.L$3 = applicationDialog3;
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function1);
                        anonymousClass1.L$6 = exc;
                        anonymousClass1.Z$0 = z;
                        anonymousClass1.label = 3;
                        if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                            applicationDialog5 = applicationDialog3;
                            invoiceDetailViewModel4 = invoiceDetailViewModel2;
                            context3 = context2;
                            applicationDialog3 = applicationDialog5;
                            invoiceDetailViewModel2 = invoiceDetailViewModel4;
                            context2 = context3;
                            exc2 = exc;
                            if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                                Throwable firstExceptionOfType5 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                Intrinsics.checkNotNull(firstExceptionOfType5);
                                displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType5).getMessage());
                            } else {
                                applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                            }
                        }
                        return coroutine_suspended;
                    }
                    exc2 = exc;
                    if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                        Throwable firstExceptionOfType6 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                        Intrinsics.checkNotNull(firstExceptionOfType6);
                        displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType6).getMessage());
                    } else {
                        applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                    }
                    return Unit.INSTANCE;
                }
            } catch (Exception e5) {
                e = e5;
                navController2 = navController;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            boolean z3 = anonymousClass1.Z$0;
            Function0<Unit> function4 = (Function0) anonymousClass1.L$5;
            loadingViewController2 = (LoadingViewController) anonymousClass1.L$4;
            applicationDialog4 = (ApplicationDialog) anonymousClass1.L$3;
            navController3 = (NavController) anonymousClass1.L$2;
            invoiceDetailViewModel3 = (InvoiceDetailViewModel) anonymousClass1.L$1;
            Context context4 = (Context) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objOnNextPressed);
                z = z3;
                context = context4;
                function1 = function4;
                try {
                    if (((Boolean) objOnNextPressed).booleanValue()) {
                        if (loadingViewController2.isShowing()) {
                            anonymousClass1.L$0 = context;
                            anonymousClass1.L$1 = invoiceDetailViewModel3;
                            anonymousClass1.L$2 = navController3;
                            anonymousClass1.L$3 = applicationDialog4;
                            anonymousClass1.L$4 = loadingViewController2;
                            anonymousClass1.L$5 = function1;
                            anonymousClass1.Z$0 = z;
                            anonymousClass1.label = 2;
                            if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                                navController4 = navController3;
                                invoiceDetailViewModel2 = invoiceDetailViewModel3;
                                function2 = function1;
                                context2 = context;
                                z2 = z;
                                z = z2;
                                function1 = function2;
                                context = context2;
                            }
                            return coroutine_suspended;
                        }
                        navController4 = navController3;
                        invoiceDetailViewModel2 = invoiceDetailViewModel3;
                        if (z) {
                            navController5 = navController4;
                            NavController.navigate$default(navController5, new NavigationRoutes.InvoiceItems(invoiceDetailViewModel2.getModel().getValue().getInvoiceItems().toJson(), invoiceDetailViewModel2.getScopeId()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                        } else if (function1 != null) {
                            function1.invoke();
                        }
                    }
                } catch (Exception e6) {
                    InvoiceDetailViewModel invoiceDetailViewModel5 = invoiceDetailViewModel3;
                    context2 = context;
                    exc = e6;
                    applicationDialog3 = applicationDialog4;
                    navController2 = navController3;
                    invoiceDetailViewModel2 = invoiceDetailViewModel5;
                    if (loadingViewController2.isShowing()) {
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = invoiceDetailViewModel2;
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(navController2);
                        anonymousClass1.L$3 = applicationDialog3;
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function1);
                        anonymousClass1.L$6 = exc;
                        anonymousClass1.Z$0 = z;
                        anonymousClass1.label = 3;
                        if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                            applicationDialog5 = applicationDialog3;
                            invoiceDetailViewModel4 = invoiceDetailViewModel2;
                            context3 = context2;
                            applicationDialog3 = applicationDialog5;
                            invoiceDetailViewModel2 = invoiceDetailViewModel4;
                            context2 = context3;
                            exc2 = exc;
                            if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                                Throwable firstExceptionOfType7 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                Intrinsics.checkNotNull(firstExceptionOfType7);
                                displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType7).getMessage());
                            } else {
                                applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                            }
                        }
                    } else {
                        exc2 = exc;
                        if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                            Throwable firstExceptionOfType8 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                            Intrinsics.checkNotNull(firstExceptionOfType8);
                            displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType8).getMessage());
                        } else {
                            applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                        }
                    }
                    return Unit.INSTANCE;
                }
            } catch (Exception e7) {
                z = z3;
                exc = e7;
                applicationDialog3 = applicationDialog4;
                navController2 = navController3;
                invoiceDetailViewModel2 = invoiceDetailViewModel3;
                context2 = context4;
                function1 = function4;
                if (loadingViewController2.isShowing()) {
                    anonymousClass1.L$0 = context2;
                    anonymousClass1.L$1 = invoiceDetailViewModel2;
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(navController2);
                    anonymousClass1.L$3 = applicationDialog3;
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$6 = exc;
                    anonymousClass1.Z$0 = z;
                    anonymousClass1.label = 3;
                    if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                        applicationDialog5 = applicationDialog3;
                        invoiceDetailViewModel4 = invoiceDetailViewModel2;
                        context3 = context2;
                        applicationDialog3 = applicationDialog5;
                        invoiceDetailViewModel2 = invoiceDetailViewModel4;
                        context2 = context3;
                        exc2 = exc;
                        if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                            Throwable firstExceptionOfType9 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                            Intrinsics.checkNotNull(firstExceptionOfType9);
                            displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType9).getMessage());
                        } else {
                            applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                        }
                    }
                    return coroutine_suspended;
                }
                exc2 = exc;
                if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                    Throwable firstExceptionOfType10 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                    Intrinsics.checkNotNull(firstExceptionOfType10);
                    displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType10).getMessage());
                } else {
                    applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                }
                return Unit.INSTANCE;
            }
        } else if (i == 2) {
            z2 = anonymousClass1.Z$0;
            function2 = (Function0) anonymousClass1.L$5;
            loadingViewController2 = (LoadingViewController) anonymousClass1.L$4;
            applicationDialog4 = (ApplicationDialog) anonymousClass1.L$3;
            navController4 = (NavController) anonymousClass1.L$2;
            invoiceDetailViewModel2 = (InvoiceDetailViewModel) anonymousClass1.L$1;
            context2 = (Context) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objOnNextPressed);
                z = z2;
                function1 = function2;
                context = context2;
                try {
                    if (z) {
                        navController5 = navController4;
                        try {
                            NavController.navigate$default(navController5, new NavigationRoutes.InvoiceItems(invoiceDetailViewModel2.getModel().getValue().getInvoiceItems().toJson(), invoiceDetailViewModel2.getScopeId()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
                        } catch (Exception e8) {
                            e = e8;
                            navController4 = navController5;
                            context2 = context;
                            exc = e;
                            applicationDialog3 = applicationDialog4;
                            navController2 = navController4;
                            if (loadingViewController2.isShowing()) {
                                anonymousClass1.L$0 = context2;
                                anonymousClass1.L$1 = invoiceDetailViewModel2;
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(navController2);
                                anonymousClass1.L$3 = applicationDialog3;
                                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function1);
                                anonymousClass1.L$6 = exc;
                                anonymousClass1.Z$0 = z;
                                anonymousClass1.label = 3;
                                if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                                    applicationDialog5 = applicationDialog3;
                                    invoiceDetailViewModel4 = invoiceDetailViewModel2;
                                    context3 = context2;
                                    applicationDialog3 = applicationDialog5;
                                    invoiceDetailViewModel2 = invoiceDetailViewModel4;
                                    context2 = context3;
                                    exc2 = exc;
                                    if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                                        Throwable firstExceptionOfType11 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                        Intrinsics.checkNotNull(firstExceptionOfType11);
                                        displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType11).getMessage());
                                    } else {
                                        applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                                    }
                                }
                                return coroutine_suspended;
                            }
                            exc2 = exc;
                            if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                                Throwable firstExceptionOfType12 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                                Intrinsics.checkNotNull(firstExceptionOfType12);
                                displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType12).getMessage());
                            } else {
                                applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                            }
                        }
                    } else if (function1 != null) {
                        function1.invoke();
                    }
                } catch (Exception e9) {
                    e = e9;
                }
            } catch (Exception e10) {
                z = z2;
                exc = e10;
                function1 = function2;
                applicationDialog3 = applicationDialog4;
                navController2 = navController4;
                if (loadingViewController2.isShowing()) {
                    anonymousClass1.L$0 = context2;
                    anonymousClass1.L$1 = invoiceDetailViewModel2;
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(navController2);
                    anonymousClass1.L$3 = applicationDialog3;
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(function1);
                    anonymousClass1.L$6 = exc;
                    anonymousClass1.Z$0 = z;
                    anonymousClass1.label = 3;
                    if (loadingViewController2.hideAsync(anonymousClass1) != coroutine_suspended) {
                        applicationDialog5 = applicationDialog3;
                        invoiceDetailViewModel4 = invoiceDetailViewModel2;
                        context3 = context2;
                        applicationDialog3 = applicationDialog5;
                        invoiceDetailViewModel2 = invoiceDetailViewModel4;
                        context2 = context3;
                        exc2 = exc;
                        if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                            Throwable firstExceptionOfType13 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                            Intrinsics.checkNotNull(firstExceptionOfType13);
                            displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType13).getMessage());
                        } else {
                            applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                        }
                    }
                    return coroutine_suspended;
                }
                exc2 = exc;
                if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                    Throwable firstExceptionOfType14 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                    Intrinsics.checkNotNull(firstExceptionOfType14);
                    displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType14).getMessage());
                } else {
                    applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z4 = anonymousClass1.Z$0;
            exc = (Exception) anonymousClass1.L$6;
            applicationDialog5 = (ApplicationDialog) anonymousClass1.L$3;
            invoiceDetailViewModel4 = (InvoiceDetailViewModel) anonymousClass1.L$1;
            context3 = (Context) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objOnNextPressed);
            applicationDialog3 = applicationDialog5;
            invoiceDetailViewModel2 = invoiceDetailViewModel4;
            context2 = context3;
            exc2 = exc;
            if (Exception_TypesKt.isCCCBusinessLogicException(exc2)) {
                Throwable firstExceptionOfType15 = Exception_ExtKt.getFirstExceptionOfType(exc2, Reflection.getOrCreateKotlinClass(CCCBusinessLogicException.class));
                Intrinsics.checkNotNull(firstExceptionOfType15);
                displaySaveErrorPrompt(context2, invoiceDetailViewModel2.getSaveErrorPromptTitle(), ((CCCBusinessLogicException) firstExceptionOfType15).getMessage());
            } else {
                applicationDialog3.displayError(KMPErrorFactory.INSTANCE.createError(exc2), "Failed to save Invoice scan");
            }
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object save$default(Context context, boolean z, InvoiceDetailViewModel invoiceDetailViewModel, NavController navController, ApplicationDialog applicationDialog, LoadingViewController loadingViewController, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 64) != 0) {
            function0 = null;
        }
        return save(context, z, invoiceDetailViewModel, navController, applicationDialog, loadingViewController, function0, continuation);
    }

    static final Unit save$lambda$0(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    public static final void GreenIndicatorView(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1519372216);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GreenIndicatorView)N(modifier)367@15325L139:InvoiceDetailView.kt#2r1ey9");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1519372216, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.GreenIndicatorView (InvoiceDetailView.kt:366)");
            }
            BoxKt.Box(BackgroundKt.m1454backgroundbw27NRU(modifier, ColorsKt.getGreen(), RectangleShapeKt.getRectangleShape()), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceDetailViewKt.GreenIndicatorView$lambda$0(modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void displaySaveChangesPrompt(Context context, String str, String str2, final Function0<Unit> function0, final Function0<Unit> function1) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda28
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceDetailViewKt.displaySaveChangesPrompt$lambda$0(function0, function1, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(R.string.save_all_caps, onClickListener).setPositiveButton(R.string.discardButton, onClickListener).show();
    }

    static final void displaySaveChangesPrompt$lambda$0(Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            function0.invoke();
        } else {
            if (i != -1) {
                return;
            }
            function1.invoke();
        }
    }

    private static final void onInvoiceDetailActionButtonPressed(Context context, String str, String str2, InvoiceDetailActionButtonType invoiceDetailActionButtonType, Function0<Unit> function0, final Function0<Unit> function1) {
        int i = WhenMappings.$EnumSwitchMapping$0[invoiceDetailActionButtonType.ordinal()];
        if (i == 1) {
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda20
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    InvoiceDetailViewKt.onInvoiceDetailActionButtonPressed$lambda$0(function1, dialogInterface, i2);
                }
            };
            new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(R.string.yes_all_caps, onClickListener).setPositiveButton(R.string.no_all_caps, onClickListener).show();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            function0.invoke();
        }
    }

    static final void onInvoiceDetailActionButtonPressed$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        function0.invoke();
    }

    public static final void InvoiceDetailActionButtonView(Modifier modifier, final InvoiceDetailActionButtonType actionButtonType, final Function0<Unit> onPressed, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(actionButtonType, "actionButtonType");
        Intrinsics.checkNotNullParameter(onPressed, "onPressed");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2112495734);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoiceDetailActionButtonView)N(modifier,actionButtonType,onPressed)451@17683L1494:InvoiceDetailView.kt#2r1ey9");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(actionButtonType.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onPressed) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2112495734, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailActionButtonView (InvoiceDetailView.kt:446)");
            }
            final boolean z = actionButtonType == InvoiceDetailActionButtonType.DeleteInvoiceScan;
            long jM6622getTransparent0d7_KjU = z ? Color.INSTANCE.m6622getTransparent0d7_KjU() : ColorKt.getPrimaryBlue();
            Color.Companion companion2 = Color.INSTANCE;
            final long jM6621getRed0d7_KjU = z ? companion2.m6621getRed0d7_KjU() : companion2.m6624getWhite0d7_KjU();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -376825983, "C461@18017L121,465@18149L1022,455@17799L1372:InvoiceDetailView.kt#2r1ey9");
            Modifier modifier4 = companion;
            ButtonKt.Button(onPressed, BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), jM6622getTransparent0d7_KjU, null, 2, null), false, null, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(jM6622getTransparent0d7_KjU, jM6621getRed0d7_KjU, 0L, 0L, composerStartRestartGroup, ButtonDefaults.$stable << 12, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1089734070, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoiceDetailViewKt.InvoiceDetailActionButtonView$lambda$0$0(z, actionButtonType, jM6621getRed0d7_KjU, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | 805306368, 492);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceDetailViewKt.InvoiceDetailActionButtonView$lambda$1(modifier3, actionButtonType, onPressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceDetailActionButtonView$lambda$0$0(boolean z, InvoiceDetailActionButtonType invoiceDetailActionButtonType, long j, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C:InvoiceDetailView.kt#2r1ey9");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1089734070, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailActionButtonView.<anonymous>.<anonymous> (InvoiceDetailView.kt:466)");
            }
            if (z) {
                composer.startReplaceGroup(-1390063879);
                ComposerKt.sourceInformation(composer, "468@18231L51,467@18195L251,473@18463L327");
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_delete_outlined, composer, 0), "Trash Icon", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), Color.INSTANCE.m6621getRed0d7_KjU(), composer, Painter.$stable | 3504, 0);
                TextKt.m4297TextNvy7gAk(invoiceDetailActionButtonType.getDisplayText(), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 0.0f, 14, null), j, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 1597488, 0, 261032);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1389427635);
                ComposerKt.sourceInformation(composer, "482@18828L319");
                TextKt.m4297TextNvy7gAk(invoiceDetailActionButtonType.getDisplayText(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), j, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 1597488, 0, 261032);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final void displaySaveErrorPrompt(Context context, String str, String str2) {
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog_Default).setCancelable(true).setTitle((CharSequence) str).setMessage((CharSequence) str2).setPositiveButton(com.cccis.framework.ui.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt$$ExternalSyntheticLambda21
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceDetailViewKt.displaySaveErrorPrompt$lambda$0(dialogInterface, i);
            }
        }).show();
    }
}
