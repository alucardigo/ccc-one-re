package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail;

import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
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
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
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
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel;
import com.cccis.cccone.views.parts.invoicing.NavigationRoutes;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.WarningFieldValidationError;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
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

/* JADX INFO: compiled from: PartDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u001d\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a*\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002\u001a%\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a.\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"H\u0002\u001a\r\u0010#\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006%²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"REPAIR_ORDER_PART_KEY", "", "PartDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailViewModel;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailViewModel;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Landroidx/compose/runtime/Composer;I)V", "dismiss", "isNavigating", "Landroidx/compose/runtime/MutableState;", "", "navController", "Landroidx/navigation/NavHostController;", "DeletePartButton", "context", "Landroid/content/Context;", "(Landroid/content/Context;Landroidx/navigation/NavHostController;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailViewModel;Landroidx/compose/runtime/Composer;I)V", "LabelView", "label", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "WarningIconOverlay", "x", "Landroidx/compose/ui/unit/Dp;", "y", "WarningIconOverlay-ixp7dh8", "(FFLandroidx/compose/runtime/Composer;II)V", "displayConfirmDeletePartPrompt", LinkHeader.Parameters.Title, "message", "onYes", "Lkotlin/Function0;", "GridHeaderView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PartDetailViewKt {
    public static final String REPAIR_ORDER_PART_KEY = "repairOrderPart";

    static final Unit DeletePartButton$lambda$1(Context context, NavHostController navHostController, PartDetailViewModel partDetailViewModel, int i, Composer composer, int i2) {
        DeletePartButton(context, navHostController, partDetailViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit GridHeaderView$lambda$1(int i, Composer composer, int i2) {
        GridHeaderView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LabelView$lambda$1(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        LabelView(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PartDetailView$lambda$8(PartDetailViewModel partDetailViewModel, IAndroidPendoService iAndroidPendoService, int i, Composer composer, int i2) {
        PartDetailView(partDetailViewModel, iAndroidPendoService, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WarningIconOverlay_ixp7dh8$lambda$1(float f, float f2, int i, int i2, Composer composer, int i3) {
        m11254WarningIconOverlayixp7dh8(f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PartDetailView(PartDetailViewModel partDetailViewModel, final IAndroidPendoService pendoService, Composer composer, final int i) {
        int i2;
        Composer composer2;
        State stateObserveAsState;
        SavedStateHandle savedStateHandle;
        final PartDetailViewModel viewModel = partDetailViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Composer composerStartRestartGroup = composer.startRestartGroup(-900958251);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PartDetailView)N(viewModel,pendoService)91@4518L16,92@4578L7,93@4617L7,94@4666L7,95@4709L7,97@4789L52,104@5101L34,105@5165L33,107@5239L368,107@5204L403,118@5634L73,118@5613L94,124@5783L174,131@6014L2149,177@8170L8457,122@5713L10914:PartDetailView.kt#4qprwg");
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
                ComposerKt.traceEventStart(-900958251, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView (PartDetailView.kt:90)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume2;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume3;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume4;
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getRepairOrderPartsModel(), Dispatchers.getMain().getImmediate(), composerStartRestartGroup, 0, 0);
            NavBackStackEntry currentBackStackEntry = navHostController.getCurrentBackStackEntry();
            MutableLiveData liveData = (currentBackStackEntry == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null) ? null : savedStateHandle.getLiveData(REPAIR_ORDER_PART_KEY);
            if (liveData == null) {
                composerStartRestartGroup.startReplaceGroup(-1195994404);
                composerStartRestartGroup.endReplaceGroup();
                stateObserveAsState = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(1762534853);
                ComposerKt.sourceInformation(composerStartRestartGroup, "102@5019L16");
                stateObserveAsState = LiveDataAdapterKt.observeAsState(liveData, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            String str = stateObserveAsState != null ? (String) stateObserveAsState.getValue() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1762537495, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1762539542, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1762542245, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(str) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(navHostController);
            PartDetailViewKt$PartDetailView$1$1 partDetailViewKt$PartDetailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || partDetailViewKt$PartDetailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                partDetailViewKt$PartDetailView$1$1RememberedValue = new PartDetailViewKt$PartDetailView$1$1(str, viewModel, navHostController, null);
                composerStartRestartGroup.updateRememberedValue(partDetailViewKt$PartDetailView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) partDetailViewKt$PartDetailView$1$1RememberedValue, composerStartRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1762554590, "CC(remember):PartDetailView.kt#9igjgp");
            boolean z = (i2 & 112) == 32 || ((i2 & 64) != 0 && composerStartRestartGroup.changedInstance(pendoService));
            PartDetailViewKt$PartDetailView$2$1 partDetailViewKt$PartDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || partDetailViewKt$PartDetailView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                partDetailViewKt$PartDetailView$2$1RememberedValue = new PartDetailViewKt$PartDetailView$2$1(pendoService, null);
                composerStartRestartGroup.updateRememberedValue(partDetailViewKt$PartDetailView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) partDetailViewKt$PartDetailView$2$1RememberedValue, composerStartRestartGroup, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1762559459, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            PartDetailViewKt$PartDetailView$3$1 partDetailViewKt$PartDetailView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || partDetailViewKt$PartDetailView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                partDetailViewKt$PartDetailView$3$1RememberedValue = new PartDetailViewKt$PartDetailView$3$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(partDetailViewKt$PartDetailView$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit2, (PointerInputEventHandler) partDetailViewKt$PartDetailView$3$1RememberedValue);
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            final boolean z2 = true;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-170389871, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartDetailViewKt.PartDetailView$lambda$6(viewModel, z2, navHostController, applicationDialog, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            viewModel = partDetailViewModel;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(modifierPointerInput, composableLambdaRememberComposableLambda, null, null, null, 0, jM6624getWhite0d7_KjU, 0L, null, ComposableLambdaKt.rememberComposableLambda(1437430118, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartDetailViewKt.PartDetailView$lambda$7(viewModel, stateCollectAsState, context, navHostController, stateCollectAsState2, mutableIntState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879280, 444);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartDetailViewKt.PartDetailView$lambda$8(viewModel, pendoService, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PartDetailView$lambda$6(final PartDetailViewModel partDetailViewModel, final boolean z, final NavHostController navHostController, final ApplicationDialog applicationDialog, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@6253L1819,173@8074L79,132@6028L2125:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-170389871, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous> (PartDetailView.kt:132)");
            }
            String navigationTitle = partDetailViewModel.getNavigationTitle();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-883534334, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartDetailViewKt.PartDetailView$lambda$6$0(partDetailViewModel, navHostController, applicationDialog, z, mutableState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -535842784, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostController) | composer.changedInstance(partDetailViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartDetailViewKt.PartDetailView$lambda$6$1$0(mutableState, navHostController, partDetailViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc(navigationTitle, false, z, true, false, true, 0.0f, composableLambdaRememberComposableLambda, (Function0) objRememberedValue, composer, 12782976, 82);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$6$0(final PartDetailViewModel partDetailViewModel, final NavHostController navHostController, final ApplicationDialog applicationDialog, boolean z, final MutableState mutableState, RowScope CCCNavigationHeaderView, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCNavigationHeaderView, "$this$CCCNavigationHeaderView");
        ComposerKt.sourceInformation(composer, "C:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-883534334, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous> (PartDetailView.kt:137)");
            }
            if (partDetailViewModel.isNewPart()) {
                composer.startReplaceGroup(-1811673673);
                ComposerKt.sourceInformation(composer, "138@6347L729,138@6326L1049");
                ComposerKt.sourceInformationMarkerStart(composer, 1327033371, "CC(remember):PartDetailView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(partDetailViewModel) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PartDetailViewKt.PartDetailView$lambda$6$0$0$0(partDetailViewModel, mutableState, navHostController, applicationDialog);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.m11237getLambda$1655432790$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1810593323);
                ComposerKt.sourceInformation(composer, "");
                if (z) {
                    composer.startReplaceGroup(-1810426791);
                    ComposerKt.sourceInformation(composer, "163@7644L3,163@7633L373");
                    ComposerKt.sourceInformationMarkerStart(composer, 1327074149, "CC(remember):PartDetailView.kt#9igjgp");
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda22
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    androidx.compose.material.ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.m11238getLambda$544298874$androidApp(), composer, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1809989536);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$6$0$0$0(PartDetailViewModel partDetailViewModel, MutableState mutableState, NavHostController navHostController, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(partDetailViewModel), null, null, new PartDetailViewKt$PartDetailView$4$1$1$1$1(partDetailViewModel, mutableState, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$6$1$0(MutableState mutableState, NavHostController navHostController, PartDetailViewModel partDetailViewModel) {
        dismiss(mutableState, navHostController, partDetailViewModel);
        return Unit.INSTANCE;
    }

    static final Unit PartDetailView$lambda$7(final PartDetailViewModel partDetailViewModel, final State state, Context context, final NavHostController navHostController, final State state2, final MutableIntState mutableIntState, PaddingValues padding, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        State state3;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel;
        final VisualTransformation visualTransformation;
        long warningOrange;
        int i3;
        String str3;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel2;
        final VisualTransformation visualTransformation2;
        final State state4;
        long warningOrange2;
        int i4;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)188@8563L21,178@8191L8430:PartDetailView.kt#4qprwg");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1437430118, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous> (PartDetailView.kt:178)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m2047paddingqDBjuR0(PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(20.0f), 0.0f, 0.0f, 13, null), Dp.m9424constructorimpl(20.0f), padding.getTop(), Dp.m9424constructorimpl(54.0f), padding.getBottom()), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1817981436, "C191@8664L311,202@8989L30,205@9092L1125,231@10231L30,234@10330L306,244@10650L30,247@10721L16,249@10751L30,259@11154L1570,252@10822L1902,328@13861L2233,321@13529L2565,391@16108L30,393@16152L38,395@16204L30,400@16390L37,398@16284L157:PartDetailView.kt#4qprwg");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1902866414, "C194@8795L37,192@8686L164:PartDetailView.kt#4qprwg");
            FormFieldPropertyViewModel<String> partNumber = partDetailViewModel.getPartNumber();
            ComposerKt.sourceInformationMarkerStart(composer, 1723954023, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(partDetailViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$0$0$0(partDetailViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            final Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue2);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState = SnapshotStateKt.collectAsState(partNumber.getModel(), null, composer, 0, 1);
            String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                str = strFormFieldText;
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            } else {
                str = strFormFieldText;
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue6 = composer.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1);
                objRememberedValue6 = formFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged = composer.changed(str) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(partNumber) | composer.changed((Object) null);
            FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composer.rememberedValue();
            if (zChanged || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                str2 = str;
                state3 = stateCollectAsState;
                formFieldPropertyViewModel = partNumber;
                visualTransformation = null;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, partNumber, null, state3, mutableState, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
            } else {
                str2 = str;
                formFieldPropertyViewModel = partNumber;
                state3 = stateCollectAsState;
                visualTransformation = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, composer, 0);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isFocused();
            boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getValidationError();
            String message = validationError != null ? validationError.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z2 = false;
            final Color color = null;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function2 function3 = null;
            final String str4 = str2;
            final State state5 = state3;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion2, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11255invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11255invoke8Feqmps(float f, Composer composer2, int i5) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel3;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i5, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel;
                    final String str5 = str4;
                    final long j = jFormFieldInitialSelection;
                    final boolean z3 = z;
                    boolean z4 = z2;
                    Color color2 = color;
                    int i6 = iM9282getStarte0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation3 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state6 = state5;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState4 = mutableState2;
                    final MutableState mutableState5 = mutableState;
                    final MutableState mutableState6 = mutableState3;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(formFieldPropertyViewModel4) | composer2.changed(str5) | composer2.changed(j) | composer2.changed(z3);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel3 = formFieldPropertyViewModel4;
                        objRememberedValue7 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel3.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                    MutableState mutableState7 = mutableState5;
                                    mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str5, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z3);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    } else {
                        formFieldPropertyViewModel3 = formFieldPropertyViewModel4;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue7);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z4 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getHasRequiredFieldError();
                    boolean z5 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isMultiLine();
                    boolean z6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i6, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation3 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation3;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel5 = formFieldPropertyViewModel3;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state6) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel5) | composer2.changed(visualTransformation3);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str6;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str7 = (cCCDecimalNumberFormatter3 == null || (str6 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getDisplay())) == null) ? text : str6;
                                MutableState mutableState7 = mutableState5;
                                if (!Intrinsics.areEqual(str7, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str7);
                                }
                                mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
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
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel5.getModel().getValue(), visualTransformation3);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                    return;
                                }
                                MutableState mutableState8 = mutableState5;
                                mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue8, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z5, 0, 0, true, z6, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (PartDetailView$lambda$0(state).getPartNumber().getHasWarning()) {
                composer.startReplaceGroup(1903073028);
                ComposerKt.sourceInformation(composer, "198@8923L20");
                m11254WarningIconOverlayixp7dh8(0.0f, 0.0f, composer, 0, 3);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1903130688);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1839581527, "C208@9229L765,223@10027L42,206@9114L973:PartDetailView.kt#4qprwg");
            FormFieldPropertyViewModel<String> partDescription = partDetailViewModel.getPartDescription();
            final ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-882703394, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartDetailViewKt.PartDetailView$lambda$7$0$1$0(partDetailViewModel, state2, navHostController, state, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 1741802147, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(partDetailViewModel);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$1$1$0(partDetailViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            final Function1 function4 = (Function1) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            final float fM9424constructorimpl2 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk2 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition2 = TextBoxLabelPosition.Top;
            long sp2 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue8 = composer.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue8);
            }
            final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(partDescription.getModel(), null, composer, 0, 1);
            String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composer.consume(localFocusManager2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager2 = (FocusManager) objConsume2;
            final long jFormFieldInitialSelection2 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), strFormFieldText2);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue9 = composer.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                i3 = 2;
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText2, strFormFieldText2.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection2, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue9);
            } else {
                i3 = 2;
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue10 = composer.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                composer.updateRememberedValue(objRememberedValue10);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z3 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue11 = composer.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                composer.updateRememberedValue(objRememberedValue11);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf2 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = composer.rememberedValue();
            if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState6, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged2 = composer.changed(r17) | composer.changed(stateCollectAsState2) | composer.changedInstance(focusManager2) | composer.changedInstance(partDescription) | composer.changed((Object) null);
            FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 = composer.rememberedValue();
            if (zChanged2 || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 == Composer.INSTANCE.getEmpty()) {
                FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(r17, focusManager2, partDescription, null, stateCollectAsState2, mutableState4, null);
                str3 = r17;
                formFieldPropertyViewModel2 = partDescription;
                visualTransformation2 = null;
                state4 = stateCollectAsState2;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 = formFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2);
            } else {
                str3 = strFormFieldText2;
                state4 = stateCollectAsState2;
                formFieldPropertyViewModel2 = partDescription;
                visualTransformation2 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2, composer, 0);
            String label2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getLabel();
            boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isEnabled();
            boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly();
            boolean zIsFocused2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isFocused();
            boolean hasRequiredFieldError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError();
            FormFieldValidationError validationError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getValidationError();
            String message2 = validationError2 != null ? validationError2.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError()) {
                warningOrange2 = ColorKt.getRed();
            } else {
                warningOrange2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z4 = false;
            final Color color2 = null;
            final KeyboardOptions keyboardOptions2 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = null;
            final Function2 function5 = null;
            final String str5 = str3;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion4, fM9424constructorimpl2, null, label2, textBoxLabelPosition2, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message2, warningOrange2, sp2, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11256invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11256invoke8Feqmps(float f, Composer composer2, int i5) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel3;
                    KeyboardOptions keyboardOptions3;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i5, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl2);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl2;
                    FocusRequester focusRequester3 = focusRequester2;
                    FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                    final String str6 = str5;
                    final long j = jFormFieldInitialSelection2;
                    final boolean z5 = z3;
                    boolean z6 = z4;
                    Color color3 = color2;
                    int i6 = iM9282getStarte0LSkKk2;
                    KeyboardOptions keyboardOptions4 = keyboardOptions2;
                    final VisualTransformation visualTransformation3 = visualTransformation2;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                    final State state6 = state4;
                    final Function2 function6 = function5;
                    final Function1 function7 = function4;
                    Function2 function8 = composableLambdaRememberComposableLambda;
                    final MutableState mutableState7 = mutableState5;
                    final MutableState mutableState8 = mutableState4;
                    final MutableState mutableState9 = mutableState6;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester3);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(formFieldPropertyViewModel4) | composer2.changed(str6) | composer2.changed(j) | composer2.changed(z5);
                    Object objRememberedValue12 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel3 = formFieldPropertyViewModel4;
                        objRememberedValue12 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel3.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState7)) {
                                    MutableState mutableState10 = mutableState8;
                                    mutableState10.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState10), str6, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState9, z5);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState9, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState7, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    } else {
                        formFieldPropertyViewModel3 = formFieldPropertyViewModel4;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue12);
                    boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isEnabled();
                    boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError3 = z6 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getHasRequiredFieldError();
                    boolean z7 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isMultiLine();
                    boolean z8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isReadOnly() || color3 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color3.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i6, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions4 == null) {
                        keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions3 = keyboardOptions4;
                    }
                    VisualTransformation none = visualTransformation3 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation3;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel5 = formFieldPropertyViewModel3;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).isReadOnly() || color3 == null) ? ColorKt.getLightText() : color3.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance4 = composer2.changedInstance(cCCDecimalNumberFormatter3) | composer2.changed(state6) | composer2.changed(function6) | composer2.changed(function7) | composer2.changedInstance(formFieldPropertyViewModel5) | composer2.changed(visualTransformation3);
                    Object objRememberedValue13 = composer2.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str7;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState9) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState9, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                                String str8 = (cCCDecimalNumberFormatter4 == null || (str7 = cCCDecimalNumberFormatter4.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state6).getDisplay())) == null) ? text : str7;
                                MutableState mutableState10 = mutableState8;
                                if (!Intrinsics.areEqual(str8, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str8);
                                }
                                mutableState10.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function9 = function6;
                                String str9 = null;
                                if (function9 == null) {
                                    Function1 function10 = function7;
                                    if (function10 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str8, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str9 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str9 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str9 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str9 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str9 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str9 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function10.invoke(str8);
                                        }
                                        str8 = str9;
                                        function10.invoke(str8);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str8, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str9 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str9 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str9 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str9 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str9 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str9 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str9 = str8;
                                    }
                                    function9.invoke(str9, str8);
                                }
                                String strFormFieldText3 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel5.getModel().getValue(), visualTransformation3);
                                if (Intrinsics.areEqual(strFormFieldText3, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8).getText())) {
                                    return;
                                }
                                MutableState mutableState11 = mutableState8;
                                mutableState11.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState11), strFormFieldText3));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue13, modifierOnFocusChanged, zIsEnabled3, zIsReadOnly3, false, textStyle, null, null, null, function8, null, null, null, hasRequiredFieldError3, none, keyboardOptions3, null, z7, 0, 0, true, z8, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (PartDetailView$lambda$0(state).getPartDescription().getHasWarning()) {
                composer.startReplaceGroup(-1838592659);
                ComposerKt.sourceInformation(composer, "227@10165L20");
                m11254WarningIconOverlayixp7dh8(0.0f, 0.0f, composer, 0, 3);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1838534999);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion5);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -968785317, "C237@10463L34,235@10352L163:PartDetailView.kt#4qprwg");
            DropDownFormFieldPropertyViewModel<Account> account = partDetailViewModel.getAccount();
            ComposerKt.sourceInformationMarkerStart(composer, -723984484, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(partDetailViewModel);
            Object objRememberedValue12 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$2$0$0(partDetailViewModel, (PickerItem) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(null, account, null, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue12, composer, 0, 509);
            if (PartDetailView$lambda$0(state).getAccount().getHasWarning()) {
                composer.startReplaceGroup(-968583508);
                ComposerKt.sourceInformation(composer, "240@10584L20");
                m11254WarningIconOverlayixp7dh8(0.0f, 0.0f, composer, 0, 3);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-968525848);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer, 6);
            GridHeaderView(composer, 0);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer, 6);
            GridCells.Fixed fixed = new GridCells.Fixed(3);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(20.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(30.0f));
            Modifier modifierM2078heightInVpY3zN4$default = SizeKt.m2078heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(10000.0f), 1, null);
            GridCells.Fixed fixed2 = fixed;
            Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM1914spacedBy0680j_5;
            Arrangement.HorizontalOrVertical horizontalOrVertical2 = horizontalOrVerticalM1914spacedBy0680j_4;
            ComposerKt.sourceInformationMarkerStart(composer, 751454526, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(partDetailViewModel) | composer.changed(state);
            Object objRememberedValue13 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$3$0(partDetailViewModel, mutableIntState, state, (LazyGridScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyGridDslKt.LazyVerticalGrid(fixed2, modifierM2078heightInVpY3zN4$default, null, null, false, horizontalOrVertical, horizontalOrVertical2, null, false, null, (Function1) objRememberedValue13, composer, 1769520, 0, 924);
            Composer composer2 = composer;
            if (PartDetailView$lambda$0(state).getExpectedDiscountPercentage().getHasWarning()) {
                composer2.startReplaceGroup(1821845182);
                ComposerKt.sourceInformation(composer2, "311@13219L7,303@12805L569,315@13391L30");
                FormFieldValidationError validationError3 = partDetailViewModel.getExpectedDiscountPercentage().getModel().getValue().getValidationError();
                Intrinsics.checkNotNull(validationError3, "null cannot be cast to non-null type com.cccis.cccone.xrfmobile.core.ui.componentModel.WarningFieldValidationError");
                String validationMessage = ((WarningFieldValidationError) validationError3).getValidationMessage();
                Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                float fM9424constructorimpl3 = Dp.m9424constructorimpl(5.0f);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composer2.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TextKt.m4297TextNvy7gAk(validationMessage, PaddingKt.m2048paddingqDBjuR0$default(modifierWrapContentSize$default, Dp.m9424constructorimpl(((Density) objConsume3).mo1628toDpu2uoSUM(mutableIntState.getIntValue()) + Dp.m9424constructorimpl(20.0f)), fM9424constructorimpl3, 0.0f, 0.0f, 12, null), ColorsKt.getWarningOrange(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262120);
                composer2 = composer;
                i4 = 6;
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composer2, 6);
                composer2.endReplaceGroup();
            } else {
                i4 = 6;
                composer2.startReplaceGroup(1822487688);
                ComposerKt.sourceInformation(composer2, "318@13471L30");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer2, 6);
                composer2.endReplaceGroup();
            }
            GridCells.Fixed fixed3 = new GridCells.Fixed(3);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_6 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(20.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_7 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(30.0f));
            Modifier modifierM2078heightInVpY3zN4$default2 = SizeKt.m2078heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(10000.0f), 1, null);
            GridCells.Fixed fixed4 = fixed3;
            Arrangement.HorizontalOrVertical horizontalOrVertical3 = horizontalOrVerticalM1914spacedBy0680j_7;
            Arrangement.HorizontalOrVertical horizontalOrVertical4 = horizontalOrVerticalM1914spacedBy0680j_6;
            ComposerKt.sourceInformationMarkerStart(composer2, 751541813, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance5 = composer2.changedInstance(partDetailViewModel);
            Object objRememberedValue14 = composer2.rememberedValue();
            if (zChangedInstance5 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0(partDetailViewModel, (LazyGridScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            int i5 = i4;
            LazyGridDslKt.LazyVerticalGrid(fixed4, modifierM2078heightInVpY3zN4$default2, null, null, false, horizontalOrVertical3, horizontalOrVertical4, null, false, null, (Function1) objRememberedValue14, composer, 1769520, 0, 924);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer, i5);
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, ColorKt.getDividerGrey(), composer, 384, 3);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer, i5);
            DropDownFormFieldPropertyViewModel<String> flagReason = partDetailViewModel.getFlagReason();
            ComposerKt.sourceInformationMarkerStart(composer, 751620545, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance6 = composer.changedInstance(partDetailViewModel);
            Object objRememberedValue15 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$6$0(partDetailViewModel, (PickerItem) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue15);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(null, flagReason, null, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue15, composer, 0, 509);
            if (partDetailViewModel.isNewPart()) {
                composer.startReplaceGroup(1825618502);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1825493572);
                ComposerKt.sourceInformation(composer, "404@16499L30,405@16546L51");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composer, i5);
                DeletePartButton(context, navHostController, partDetailViewModel, composer, 0);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$0$0$0(PartDetailViewModel partDetailViewModel, String str) {
        partDetailViewModel.onPartNumberChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$1$0(final PartDetailViewModel partDetailViewModel, final State state, final NavHostController navHostController, State state2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C210@9300L65,214@9615L331,209@9255L717:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-882703394, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:209)");
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_search, composer, 0);
            Modifier modifierM2092sizeVpY3zN4 = SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(16.0f));
            boolean z = PartDetailView$lambda$0(state2).getRepairOrderPartItemModel() == null;
            ComposerKt.sourceInformationMarkerStart(composer, 2125575657, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(partDetailViewModel) | composer.changed(state) | composer.changedInstance(navHostController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$1$0$0$0(partDetailViewModel, state, navHostController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ImageKt.Image(painterPainterResource, (String) null, ClickableKt.m1490clickableoSLSa3U$default(modifierM2092sizeVpY3zN4, z, null, null, null, (Function0) objRememberedValue, 14, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable | 48, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$1$0$0$0(PartDetailViewModel partDetailViewModel, State state, NavHostController navHostController) {
        String json;
        partDetailViewModel.onLinkToRepairOrderTapped();
        LinkableRepairOrderPartsModel linkableRepairOrderPartsModel = (LinkableRepairOrderPartsModel) state.getValue();
        if (linkableRepairOrderPartsModel != null && (json = linkableRepairOrderPartsModel.toJson()) != null) {
            NavController.navigate$default(navHostController, new NavigationRoutes.RepairOrderParts(json), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$1$1$0(PartDetailViewModel partDetailViewModel, String str) {
        partDetailViewModel.onPartDescriptionChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$2$0$0(PartDetailViewModel partDetailViewModel, PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        partDetailViewModel.onAccountChanged(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0(final PartDetailViewModel partDetailViewModel, final MutableIntState mutableIntState, final State state, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.getLambda$1555512616$androidApp(), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1583663855, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$0(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1591044176, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$1(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1598424497, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$2(mutableIntState, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1605804818, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$3(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1613185139, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$4(partDetailViewModel, state, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$0(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C265@11409L2,262@11245L166:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1583663855, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:262)");
            }
            FormFieldPropertyViewModel<CurrencyModel> expectedUnitListPrice = partDetailViewModel.getExpectedUnitListPrice();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, -1482535917, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$0$0$0((Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, expectedUnitListPrice, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 24576, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$0$0$0(Double d) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$1(final PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C271@11629L102,268@11473L258:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1591044176, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:268)");
            }
            FormFieldPropertyViewModel<CurrencyModel> unitListPrice = partDetailViewModel.getUnitListPrice();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 14910038, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(partDetailViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$1$0$0(partDetailViewModel, (Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, unitListPrice, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$1$0$0(PartDetailViewModel partDetailViewModel, Double d) {
        partDetailViewModel.onUnitListPriceChanged(d);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$2(final MutableIntState mutableIntState, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C277@11848L115,277@11794L170:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1598424497, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:277)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1512352898, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$3$0$2$0$0(mutableIntState, (LayoutCoordinates) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LabelView("Discount %", OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) objRememberedValue), composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$2$0$0(MutableIntState mutableIntState, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        mutableIntState.setIntValue((int) (coordinates.mo8065getSizeYbymL2g() >> 32));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0(final PartDetailViewModel partDetailViewModel, LazyGridScope LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.getLambda$1364015135$androidApp(), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-317531704, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$0(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(1179914407, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$1(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.m11236getLambda$1617606778$androidApp(), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-120160667, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$2(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(1377285444, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda44
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$3(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.m11235getLambda$1420235741$androidApp(), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(77210370, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$4(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(1574656481, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$5(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.m11234getLambda$1222864704$androidApp(), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(-5756068, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$6(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        LazyGridScope.item$default(LazyVerticalGrid, null, null, null, ComposableLambdaKt.composableLambdaInstance(1491690043, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$7(partDetailViewModel, (LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 7, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$0(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C334@14116L2,331@13957L161:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-317531704, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:331)");
            }
            FormFieldPropertyViewModel<CurrencyModel> expectedUnitCost = partDetailViewModel.getExpectedUnitCost();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, -205283734, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$0$0$0((Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, expectedUnitCost, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 24576, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$0$0$0(Double d) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$1(final PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C340@14331L97,337@14180L248:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1179914407, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:337)");
            }
            FormFieldPropertyViewModel<CurrencyModel> unitCost = partDetailViewModel.getUnitCost();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 26384616, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(partDetailViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$1$0$0(partDetailViewModel, (Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, unitCost, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$1$0$0(PartDetailViewModel partDetailViewModel, Double d) {
        partDetailViewModel.onUnitCostChanged(d);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$3$0$0(PartDetailViewModel partDetailViewModel, Short sh) {
        partDetailViewModel.onReceiveQuantityChanged(sh);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$4(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C367@15350L2,364@15187L165:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(77210370, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:364)");
            }
            FormFieldPropertyViewModel<CurrencyModel> expectedExtendedCost = partDetailViewModel.getExpectedExtendedCost();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 1184727460, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$4$0$0((Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, expectedExtendedCost, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 24576, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$4$0$0(Double d) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$5(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C373@15569L2,370@15414L157:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1574656481, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:370)");
            }
            FormFieldPropertyViewModel<CurrencyModel> extendedCost = partDetailViewModel.getExtendedCost();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 1416395715, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$5$0$0((Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, extendedCost, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 24576, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$5$0$0(Double d) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$6(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C381@15843L2,378@15682L163:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-5756068, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:378)");
            }
            FormFieldPropertyViewModel<CurrencyModel> expectedMarginCost = partDetailViewModel.getExpectedMarginCost();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, -1236608194, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$6$0$0((Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, expectedMarginCost, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 24576, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$6$0$0(Double d) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$7(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C387@16060L2,384@15907L155:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1491690043, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:384)");
            }
            FormFieldPropertyViewModel<CurrencyModel> marginCost = partDetailViewModel.getMarginCost();
            int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, -1004939939, "CC(remember):PartDetailView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$7$0$0((Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldCurrencyViewKt.m10724FormFieldCurrencyViewlD080Zs(null, null, marginCost, iM9278getEnde0LSkKk, (Function1) objRememberedValue, composer, 24576, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$7$0$0(Double d) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$6$0(PartDetailViewModel partDetailViewModel, PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        partDetailViewModel.onFlagReasonChanged(it);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void dismiss$default(MutableState mutableState, NavHostController navHostController, PartDetailViewModel partDetailViewModel, int i, Object obj) {
        if ((i & 4) != 0) {
            partDetailViewModel = null;
        }
        dismiss(mutableState, navHostController, partDetailViewModel);
    }

    private static final void dismiss(MutableState<Boolean> mutableState, NavHostController navHostController, PartDetailViewModel partDetailViewModel) {
        if (mutableState.getValue().booleanValue()) {
            return;
        }
        if (partDetailViewModel != null) {
            partDetailViewModel.onBackPressed();
        }
        mutableState.setValue(true);
        navHostController.popBackStack();
    }

    public static final void DeletePartButton(final Context context, final NavHostController navController, final PartDetailViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-957390955);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DeletePartButton)N(context,navController,viewModel)429@17061L1196:PartDetailView.kt#4qprwg");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(context) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(navController) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-957390955, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.DeletePartButton (PartDetailView.kt:428)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(36.0f), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 351874951, "C436@17258L325,435@17224L1027:PartDetailView.kt#4qprwg");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -819932802, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(navController);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartDetailViewKt.DeletePartButton$lambda$0$0$0(context, viewModel, navController);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PartDetailViewKt.INSTANCE.m11239getLambda$590965450$androidApp(), composerStartRestartGroup, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartDetailViewKt.DeletePartButton$lambda$1(context, navController, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeletePartButton$lambda$0$0$0(Context context, final PartDetailViewModel partDetailViewModel, final NavHostController navHostController) {
        displayConfirmDeletePartPrompt(context, partDetailViewModel.getDeletePartPromptTitle(), partDetailViewModel.getDeletePartPromptMessage(), new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PartDetailViewKt.DeletePartButton$lambda$0$0$0$0(partDetailViewModel, navHostController);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeletePartButton$lambda$0$0$0$0(PartDetailViewModel partDetailViewModel, NavHostController navHostController) {
        partDetailViewModel.delete();
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x018a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0190  */
    /* JADX WARN: Code duplicated, block: B:47:0x019b  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public static final void LabelView(final String label, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        boolean z;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Function0<ComposeUiNode> constructor;
        Intrinsics.checkNotNullParameter(label, "label");
        Composer composerStartRestartGroup = composer.startRestartGroup(-3511564);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LabelView)N(label,modifier)470@18339L269:PartDetailView.kt#4qprwg");
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changed(label) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-3511564, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.LabelView (PartDetailView.kt:469)");
                }
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1056088797, "C474@18408L194:PartDetailView.kt#4qprwg");
                composer2 = composerStartRestartGroup;
                Modifier modifier3 = companion;
                TextKt.m4297TextNvy7gAk(label, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 13, null), ColorKt.getGrey46(), null, TextUnitKt.getSp(12), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i3 & 14) | 1597872, 0, 262056);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartDetailViewKt.LabelView$lambda$1(label, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3511564, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.LabelView (PartDetailView.kt:469)");
            }
            Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1056088797, "C474@18408L194:PartDetailView.kt#4qprwg");
            composer2 = composerStartRestartGroup;
            Modifier modifier4 = companion;
            TextKt.m4297TextNvy7gAk(label, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 13, null), ColorKt.getGrey46(), null, TextUnitKt.getSp(12), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i3 & 14) | 1597872, 0, 262056);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartDetailViewKt.LabelView$lambda$1(label, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:49:0x0180  */
    /* JADX WARN: Code duplicated, block: B:50:0x0184  */
    /* JADX WARN: Code duplicated, block: B:53:0x018f  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: WarningIconOverlay-ixp7dh8, reason: not valid java name */
    private static final void m11254WarningIconOverlayixp7dh8(float f, float f2, Composer composer, final int i, final int i2) {
        float f3;
        int i3;
        float f4;
        boolean z;
        final float fM9424constructorimpl;
        final float fM9424constructorimpl2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<ComposeUiNode> constructor;
        Composer composerStartRestartGroup = composer.startRestartGroup(589123164);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WarningIconOverlay)N(x:c#ui.unit.Dp,y:c#ui.unit.Dp)486@18691L425:PartDetailView.kt#4qprwg");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            f3 = f;
        } else if ((i & 6) == 0) {
            f3 = f;
            i3 = (composerStartRestartGroup.changed(f3) ? 4 : 2) | i;
        } else {
            f3 = f;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                f4 = f2;
                i3 |= composerStartRestartGroup.changed(f4) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                fM9424constructorimpl = f3;
                fM9424constructorimpl2 = f4;
            } else {
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(30.0f);
                } else {
                    fM9424constructorimpl = f3;
                }
                if (i5 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(30.0f);
                } else {
                    fM9424constructorimpl2 = f4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(589123164, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.WarningIconOverlay (PartDetailView.kt:485)");
                }
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1664569990, "C491@18825L38,493@18900L35,492@18872L238:PartDetailView.kt#4qprwg");
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.cccone.R.drawable.ic_info, composerStartRestartGroup, 0), (String) null, OffsetKt.m2003offsetVpY3zN4(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), fM9424constructorimpl, fM9424constructorimpl2), ColorsKt.getWarningOrange(), composerStartRestartGroup, Painter.$stable | 3120, 0);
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
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartDetailViewKt.WarningIconOverlay_ixp7dh8$lambda$1(fM9424constructorimpl, fM9424constructorimpl2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        f4 = f2;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            fM9424constructorimpl = f3;
            fM9424constructorimpl2 = f4;
        } else {
            if (i4 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(30.0f);
            } else {
                fM9424constructorimpl = f3;
            }
            if (i5 != 0) {
                fM9424constructorimpl2 = Dp.m9424constructorimpl(30.0f);
            } else {
                fM9424constructorimpl2 = f4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(589123164, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.WarningIconOverlay (PartDetailView.kt:485)");
            }
            Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1664569990, "C491@18825L38,493@18900L35,492@18872L238:PartDetailView.kt#4qprwg");
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.cccone.R.drawable.ic_info, composerStartRestartGroup, 0), (String) null, OffsetKt.m2003offsetVpY3zN4(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), fM9424constructorimpl, fM9424constructorimpl2), ColorsKt.getWarningOrange(), composerStartRestartGroup, Painter.$stable | 3120, 0);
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
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartDetailViewKt.WarningIconOverlay_ixp7dh8$lambda$1(fM9424constructorimpl, fM9424constructorimpl2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void displayConfirmDeletePartPrompt(Context context, String str, String str2, final Function0<Unit> function0) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda26
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PartDetailViewKt.displayConfirmDeletePartPrompt$lambda$0(function0, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, com.cccis.cccone.R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(com.cccis.cccone.R.string.yes_all_caps, onClickListener).setPositiveButton(com.cccis.cccone.R.string.no_all_caps, onClickListener).show();
    }

    static final void displayConfirmDeletePartPrompt$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        function0.invoke();
    }

    private static final void GridHeaderView(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1617744839);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GridHeaderView)531@19793L1137:PartDetailView.kt#4qprwg");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1617744839, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.GridHeaderView (PartDetailView.kt:530)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), androidx.compose.ui.graphics.ColorKt.Color(4294309365L), null, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1614325088, "C538@19996L40,539@20045L196,546@20250L231,554@20490L196,561@20695L229:PartDetailView.kt#4qprwg");
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk("", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 6, 0, 262140);
            DividerKt.m3625VerticalDivider9IZ8Weo(SizeKt.fillMaxHeight$default(PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f)), 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), 0.0f, 1, null), 0.0f, ColorKt.getDividerGrey(), composer2, 390, 2);
            TextKt.m4297TextNvy7gAk("EXPECTED", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer2, 1597830, 0, 261032);
            DividerKt.m3625VerticalDivider9IZ8Weo(SizeKt.fillMaxHeight$default(PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f)), 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), 0.0f, 1, null), 0.0f, ColorKt.getDividerGrey(), composer2, 390, 2);
            TextKt.m4297TextNvy7gAk("ACTUAL", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer2, 1597830, 0, 261032);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartDetailViewKt.GridHeaderView$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$3(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        String str;
        long warningOrange;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C282@12026L216:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1605804818, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:282)");
            }
            final FormFieldPropertyViewModel<Double> expectedDiscountPercentage = partDetailViewModel.getExpectedDiscountPercentage();
            final int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion = Modifier.INSTANCE;
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(expectedDiscountPercentage.getModel(), null, composer, 0, 1);
            String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z = TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            final VisualTransformation visualTransformation = null;
            boolean zChanged = composer.changed(strFormFieldText) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(expectedDiscountPercentage) | composer.changed((Object) null);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                str = strFormFieldText;
                objRememberedValue6 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str, focusManager, expectedDiscountPercentage, null, stateCollectAsState, mutableState, null);
                composer.updateRememberedValue(objRememberedValue6);
            } else {
                str = strFormFieldText;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composer, 0);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            long j = warningOrange;
            final boolean z2 = true;
            final Color color = null;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function1 function1 = null;
            final Function2 function3 = null;
            final boolean z3 = z;
            final String str2 = str;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, false, null, j, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$3$0$3$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11257invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11257invoke8Feqmps(float f, Composer composer2, int i2) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel2 = expectedDiscountPercentage;
                    final String str3 = str2;
                    final long j2 = jFormFieldInitialSelection;
                    final boolean z4 = z3;
                    boolean z5 = z2;
                    Color color2 = color;
                    int i3 = iM9278getEnde0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation2 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state = stateCollectAsState;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState4 = mutableState2;
                    final MutableState mutableState5 = mutableState;
                    final MutableState mutableState6 = mutableState3;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel2) | composer2.changed(str3) | composer2.changed(j2) | composer2.changed(z4);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                        objRememberedValue7 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$3$0$3$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                    MutableState mutableState7 = mutableState5;
                                    mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str3, j2, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z4);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    } else {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue7);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError = z5 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                    boolean z6 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    boolean z7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i3, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Double.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(visualTransformation2);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$3$0$3$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str4;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str5 = (cCCDecimalNumberFormatter3 == null || (str4 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getDisplay())) == null) ? text : str4;
                                MutableState mutableState7 = mutableState5;
                                if (!Intrinsics.areEqual(str5, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str5);
                                }
                                mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function7 = function4;
                                Double doubleOrNull = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(Double.class)) {
                                            String strReplace$default = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Double.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else if (Double.class == String.class) {
                                            doubleOrNull = (Double) str5;
                                        }
                                        function8.invoke(doubleOrNull);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(Double.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Double.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (Double.class == String.class) {
                                        doubleOrNull = (Double) str5;
                                    }
                                    function7.invoke(doubleOrNull, str5);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel3.getModel().getValue(), visualTransformation2);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                    return;
                                }
                                MutableState mutableState8 = mutableState5;
                                mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue8, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError, none, keyboardOptions2, null, z6, 0, 0, true, z7, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$3$0$4(PartDetailViewModel partDetailViewModel, State state, LazyGridItemScope item, Composer composer, int i) {
        String str;
        String message;
        long warningOrange;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C289@12304L388:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1613185139, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:289)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -385189428, "C290@12334L173:PartDetailView.kt#4qprwg");
            final FormFieldPropertyViewModel<Double> discountPercentage = partDetailViewModel.getDiscountPercentage();
            final int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(discountPercentage.getModel(), null, composer, 0, 1);
            String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z = TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            final VisualTransformation visualTransformation = null;
            boolean zChanged = composer.changed(strFormFieldText) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(discountPercentage) | composer.changed((Object) null);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                str = strFormFieldText;
                message = null;
                objRememberedValue6 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str, focusManager, discountPercentage, null, stateCollectAsState, mutableState, null);
                composer.updateRememberedValue(objRememberedValue6);
            } else {
                str = strFormFieldText;
                message = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composer, 0);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getValidationError();
            if (validationError != null) {
                message = validationError.getMessage();
            }
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            long j = warningOrange;
            final boolean z2 = false;
            final Color color = null;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function1 function1 = null;
            final Function2 function3 = null;
            final boolean z3 = z;
            final String str2 = str;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion2, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, j, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$3$0$4$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11258invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11258invoke8Feqmps(float f, Composer composer2, int i2) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel2 = discountPercentage;
                    final String str3 = str2;
                    final long j2 = jFormFieldInitialSelection;
                    final boolean z4 = z3;
                    boolean z5 = z2;
                    Color color2 = color;
                    int i3 = iM9278getEnde0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation2 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state2 = stateCollectAsState;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState4 = mutableState2;
                    final MutableState mutableState5 = mutableState;
                    final MutableState mutableState6 = mutableState3;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel2) | composer2.changed(str3) | composer2.changed(j2) | composer2.changed(z4);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                        objRememberedValue7 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$3$0$4$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                    MutableState mutableState7 = mutableState5;
                                    mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str3, j2, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z4);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    } else {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue7);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z5 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
                    boolean z6 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                    boolean z7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i3, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Double.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state2) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(visualTransformation2);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$3$0$4$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str4;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str5 = (cCCDecimalNumberFormatter3 == null || (str4 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getDisplay())) == null) ? text : str4;
                                MutableState mutableState7 = mutableState5;
                                if (!Intrinsics.areEqual(str5, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str5);
                                }
                                mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function7 = function4;
                                Double doubleOrNull = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(Double.class)) {
                                            String strReplace$default = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Double.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                doubleOrNull = (Double) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else if (Double.class == String.class) {
                                            doubleOrNull = (Double) str5;
                                        }
                                        function8.invoke(doubleOrNull);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(Double.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Double.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            doubleOrNull = (Double) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (Double.class == String.class) {
                                        doubleOrNull = (Double) str5;
                                    }
                                    function7.invoke(doubleOrNull, str5);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel3.getModel().getValue(), visualTransformation2);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                    return;
                                }
                                MutableState mutableState8 = mutableState5;
                                mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue8, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z6, 0, 0, true, z7, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (PartDetailView$lambda$0(state).getExpectedDiscountPercentage().getHasWarning()) {
                composer.startReplaceGroup(-384951101);
                ComposerKt.sourceInformation(composer, "296@12612L32");
                m11254WarningIconOverlayixp7dh8(Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(10.0f), composer, 54, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-384866533);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$2(PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        String str;
        String message;
        long warningOrange;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C347@14538L166:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-120160667, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:347)");
            }
            final FormFieldPropertyViewModel<Short> expectedReceiveQuantity = partDetailViewModel.getExpectedReceiveQuantity();
            final int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion = Modifier.INSTANCE;
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(expectedReceiveQuantity.getModel(), null, composer, 0, 1);
            String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z = TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            final VisualTransformation visualTransformation = null;
            boolean zChanged = composer.changed(strFormFieldText) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(expectedReceiveQuantity) | composer.changed((Object) null);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                str = strFormFieldText;
                message = null;
                objRememberedValue6 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str, focusManager, expectedReceiveQuantity, null, stateCollectAsState, mutableState, null);
                composer.updateRememberedValue(objRememberedValue6);
            } else {
                str = strFormFieldText;
                message = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composer, 0);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getValidationError();
            if (validationError != null) {
                message = validationError.getMessage();
            }
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            long j = warningOrange;
            final boolean z2 = false;
            final Color color = null;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function1 function1 = null;
            final Function2 function3 = null;
            final boolean z3 = z;
            final String str2 = str;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, j, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$5$0$2$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11259invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11259invoke8Feqmps(float f, Composer composer2, int i2) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel2 = expectedReceiveQuantity;
                    final String str3 = str2;
                    final long j2 = jFormFieldInitialSelection;
                    final boolean z4 = z3;
                    boolean z5 = z2;
                    Color color2 = color;
                    int i3 = iM9278getEnde0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation2 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state = stateCollectAsState;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState4 = mutableState2;
                    final MutableState mutableState5 = mutableState;
                    final MutableState mutableState6 = mutableState3;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel2) | composer2.changed(str3) | composer2.changed(j2) | composer2.changed(z4);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                        objRememberedValue7 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$5$0$2$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                    MutableState mutableState7 = mutableState5;
                                    mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str3, j2, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z4);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    } else {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue7);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z5 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                    boolean z6 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    boolean z7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i3, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Short.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(visualTransformation2);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$5$0$2$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str4;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str5 = (cCCDecimalNumberFormatter3 == null || (str4 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getDisplay())) == null) ? text : str4;
                                MutableState mutableState7 = mutableState5;
                                if (!Intrinsics.areEqual(str5, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str5);
                                }
                                mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function7 = function4;
                                Short shortOrNull = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(Short.class)) {
                                            String strReplace$default = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Short.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                shortOrNull = StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else if (Short.class == String.class) {
                                            shortOrNull = (Short) str5;
                                        }
                                        function8.invoke(shortOrNull);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(Short.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Short.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            shortOrNull = StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (Short.class == String.class) {
                                        shortOrNull = (Short) str5;
                                    }
                                    function7.invoke(shortOrNull, str5);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel3.getModel().getValue(), visualTransformation2);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                    return;
                                }
                                MutableState mutableState8 = mutableState5;
                                mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue8, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z6, 0, 0, true, z7, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartDetailView$lambda$7$0$5$0$3(final PartDetailViewModel partDetailViewModel, LazyGridItemScope item, Composer composer, int i) {
        String message;
        long warningOrange;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C356@14939L112,353@14766L307:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1377285444, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartDetailView.kt:353)");
            }
            final FormFieldPropertyViewModel<Short> receiveQuantity = partDetailViewModel.getReceiveQuantity();
            final int iM9278getEnde0LSkKk = TextAlign.INSTANCE.m9278getEnde0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 721390868, "CC(remember):PartDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(partDetailViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PartDetailViewKt.PartDetailView$lambda$7$0$5$0$3$0$0(partDetailViewModel, (Short) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            final Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion = Modifier.INSTANCE;
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue2);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(receiveQuantity.getModel(), null, composer, 0, 1);
            final String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z = TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9278getEnde0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue6 = composer.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
                composer.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            final VisualTransformation visualTransformation = null;
            boolean zChanged = composer.changed(strFormFieldText) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(receiveQuantity) | composer.changed((Object) null);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                message = null;
                objRememberedValue7 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText, focusManager, receiveQuantity, null, stateCollectAsState, mutableState, null);
                composer.updateRememberedValue(objRememberedValue7);
            } else {
                message = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composer, 0);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getValidationError();
            if (validationError != null) {
                message = validationError.getMessage();
            }
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z2 = z;
            final boolean z3 = false;
            final Color color = null;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function2 function3 = null;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$5$0$3$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11260invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11260invoke8Feqmps(float f, Composer composer2, int i2) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel2 = receiveQuantity;
                    final String str = strFormFieldText;
                    final long j = jFormFieldInitialSelection;
                    final boolean z4 = z2;
                    boolean z5 = z3;
                    Color color2 = color;
                    int i3 = iM9278getEnde0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation2 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state = stateCollectAsState;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState4 = mutableState2;
                    final MutableState mutableState5 = mutableState;
                    final MutableState mutableState6 = mutableState3;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(formFieldPropertyViewModel2) | composer2.changed(str) | composer2.changed(j) | composer2.changed(z4);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                        objRememberedValue8 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$5$0$3$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                    MutableState mutableState7 = mutableState5;
                                    mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z4);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    } else {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue8);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z5 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                    boolean z6 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    boolean z7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i3, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Short.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(visualTransformation2);
                    Object objRememberedValue9 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt$PartDetailView$lambda$7$0$5$0$3$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str2;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str3 = (cCCDecimalNumberFormatter3 == null || (str2 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getDisplay())) == null) ? text : str2;
                                MutableState mutableState7 = mutableState5;
                                if (!Intrinsics.areEqual(str3, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str3);
                                }
                                mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function7 = function4;
                                Short shortOrNull = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(Short.class)) {
                                            String strReplace$default = StringsKt.replace$default(str3, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Short.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                shortOrNull = StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else if (Short.class == String.class) {
                                            shortOrNull = (Short) str3;
                                        }
                                        function8.invoke(shortOrNull);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(Short.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str3, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Short.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            shortOrNull = StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            shortOrNull = (Short) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (Short.class == String.class) {
                                        shortOrNull = (Short) str3;
                                    }
                                    function7.invoke(shortOrNull, str3);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel3.getModel().getValue(), visualTransformation2);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                    return;
                                }
                                MutableState mutableState8 = mutableState5;
                                mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue9, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z6, 0, 0, true, z7, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final PartDetailModel PartDetailView$lambda$0(State<PartDetailModel> state) {
        return state.getValue();
    }
}
