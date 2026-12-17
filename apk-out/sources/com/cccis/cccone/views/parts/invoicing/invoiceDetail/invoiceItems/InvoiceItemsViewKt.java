package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.cccis.cccone.R;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTabBarViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTabBarViewModel;
import com.cccis.cccone.app.ui.compose.component.CCCTabViewModel;
import com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerKt;
import com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt;
import com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.modifier.BottomShadowModifierKt;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.FinishInvoicePromptType;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceFilterType;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.TabItemModel;
import com.cccis.cccone.views.parts.invoicing.NavigationRoutes;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: InvoiceItemsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001a>\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0015\u001a%\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0007¢\u0006\u0002\u0010\u001b\u001a0\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a0\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a^\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u0003H\u0002\u001a8\u0010$\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a<\u0010%\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002\u001a>\u0010(\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010)\u001a\u00020!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002\u001a.\u0010*\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002\u001a<\u0010,\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002\u001a.\u0010/\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0002\u001a\r\u00100\u001a\u00020\u0001H\u0007¢\u0006\u0002\u00101¨\u00062²\u0006\n\u00103\u001a\u000204X\u008a\u0084\u0002²\u0006\u0010\u00105\u001a\b\u0012\u0004\u0012\u00020706X\u008a\u0084\u0002²\u0006\"\u00108\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010:\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u000109X\u008a\u008e\u0002"}, d2 = {"EmptyPartsView", "", "message", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "InvoiceItemsView", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Landroidx/compose/runtime/Composer;I)V", "onFinishPressed", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "navController", "Landroidx/navigation/NavHostController;", "context", "Landroid/content/Context;", "loadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "savingDialog", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;Lcom/cccis/framework/ui/android/ApplicationDialog;Landroidx/navigation/NavHostController;Landroid/content/Context;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AddPartButton", "modifier", "Landroidx/compose/ui/Modifier;", "action", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "onFinishLaterPrompt", "onVarianceDetectedPrompt", "onFinishErrorPrompt", LinkHeader.Parameters.Title, "canEditInvoice", "", "canDeleteInvoice", "dismissButtonTitle", "onMissingPartsPrompt", "displayFinishErrorWithEditInvoicePrompt", "onEditInvoiceNumber", "onDeleteInvoice", "displayFinishErrorPrompt", "canDelete", "displayFinishLaterPrompt", "onYes", "displayMissingPartsPrompt", "onSaveDraft", "onFinishLater", "displayVarianceDetectedPrompt", "EmptyPartsViewPreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;", "flagPartCompletion", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoiceItemsViewKt {

    /* JADX INFO: compiled from: InvoiceItemsView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvoiceFilterType.values().length];
            try {
                iArr[InvoiceFilterType.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvoiceFilterType.Flagged.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvoiceFilterType.Received.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvoiceFilterType.All.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$onFinishPressed$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceItemsView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt", f = "InvoiceItemsView.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {389, 437}, m = "onFinishPressed", n = {"viewModel", "appDialog", "navController", "context", "loadingView", "savingDialog", "viewModel", "appDialog", "navController", "context", "loadingView", "savingDialog", "ex"}, nl = {435, 439}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceItemsViewKt.onFinishPressed(null, null, null, null, null, null, this);
        }
    }

    static final Unit AddPartButton$lambda$0(Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        AddPartButton(modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit EmptyPartsView$lambda$1(String str, int i, Composer composer, int i2) {
        EmptyPartsView(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EmptyPartsViewPreview$lambda$0(int i, Composer composer, int i2) {
        EmptyPartsViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit InvoiceItemsView$lambda$15(InvoiceItemsViewModel invoiceItemsViewModel, IAndroidPendoService iAndroidPendoService, int i, Composer composer, int i2) {
        InvoiceItemsView(invoiceItemsViewModel, iAndroidPendoService, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EmptyPartsView(final String message, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer composerStartRestartGroup = composer.startRestartGroup(-341988255);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EmptyPartsView)N(message)80@4185L692:InvoiceItemsView.kt#eka61e");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(message) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-341988255, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.EmptyPartsView (InvoiceItemsView.kt:79)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalM1916spacedByD5KLDUw = Arrangement.INSTANCE.m1916spacedByD5KLDUw(Dp.m9424constructorimpl(24.0f), Alignment.INSTANCE.getCenterVertically());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(verticalM1916spacedByD5KLDUw, centerHorizontally, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 130460115, "C85@4398L38,87@4474L51,86@4445L215,92@4669L155,98@4833L38:InvoiceItemsView.kt#eka61e");
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_door_no_padding, composerStartRestartGroup, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(56.0f), Dp.m9424constructorimpl(42.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 432, 120);
            TextKt.m4297TextNvy7gAk(message, null, ColorKt.Color(4285887861L), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, (i2 & 14) | 1597824, 0, 262058);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceItemsViewKt.EmptyPartsView$lambda$1(message, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void InvoiceItemsView(final InvoiceItemsViewModel viewModel, final IAndroidPendoService iAndroidPendoService, Composer composer, final int i) {
        final InvoiceItemsViewModel invoiceItemsViewModel;
        Composer composer2;
        IAndroidPendoService pendoService = iAndroidPendoService;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2065742430);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoiceItemsView)N(viewModel,pendoService)109@5070L52,110@5164L16,111@5224L7,112@5263L7,113@5306L7,114@5339L24,115@5410L31,134@6133L56,135@6220L55,136@6299L34,138@6360L75,138@6339L96,142@6464L106,142@6441L129,153@6689L731,150@6606L64,173@7465L8641,149@6576L9530:InvoiceItemsView.kt#eka61e");
        int i2 = (i & 6) == 0 ? i | (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(pendoService) : composerStartRestartGroup.changedInstance(pendoService) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            invoiceItemsViewModel = viewModel;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2065742430, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView (InvoiceItemsView.kt:108)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), Dispatchers.getMain().getImmediate(), composerStartRestartGroup, 0, 0);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getFilteredItems(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NavHostController navHostController = (NavHostController) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume2;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume3;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
            Scope scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(IAnalyticsService.class), null, null, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IAnalyticsService iAnalyticsService = (IAnalyticsService) objRememberedValue2;
            LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            final LoadingViewController loadingViewControllerCreate$default = LoadingViewController.Companion.create$default(companion, activity, viewModel.getFinishDialogTitle(), viewModel.getFinishDialogMessage(), false, 8, null);
            final LoadingViewController loadingViewControllerCreate$default2 = LoadingViewController.Companion.create$default(LoadingViewController.INSTANCE, activity, viewModel.getSavingDialogTitle(), viewModel.getSavingDialogMessage(), false, 8, null);
            List<TabItemModel<InvoiceFilterType>> items = InvoiceItemsView$lambda$0(stateCollectAsState).getTabs().getItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            int i3 = 0;
            for (Object obj : items) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(new CCCTabViewModel(i3, ((TabItemModel) obj).getName()));
                i3 = i4;
                navHostController = navHostController;
            }
            final NavHostController navHostController2 = navHostController;
            SnapshotStateList mutableStateList = SnapshotStateKt.toMutableStateList(arrayList);
            Iterator<T> it = mutableStateList.iterator();
            while (true) {
                if (it.hasNext()) {
                    CCCTabViewModel cCCTabViewModel = (CCCTabViewModel) it.next();
                    if (Intrinsics.areEqual(InvoiceItemsView$lambda$0(stateCollectAsState).getTabs().getSelectedTab().getName(), cCCTabViewModel.getTitle())) {
                        final CCCTabBarViewModel cCCTabBarViewModel = new CCCTabBarViewModel(mutableStateList, cCCTabViewModel);
                        final InvoiceFilterType data = InvoiceItemsView$lambda$0(stateCollectAsState).getTabs().getSelectedTab().getData();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -903546054, "CC(remember):InvoiceItemsView.kt#9igjgp");
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        final MutableState mutableState = (MutableState) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -903543271, "CC(remember):InvoiceItemsView.kt#9igjgp");
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        final MutableState mutableState2 = (MutableState) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -903540764, "CC(remember):InvoiceItemsView.kt#9igjgp");
                        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        final MutableState mutableState3 = (MutableState) objRememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Unit unit = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -903538771, "CC(remember):InvoiceItemsView.kt#9igjgp");
                        boolean z = (i2 & 112) == 32 || ((i2 & 64) != 0 && composerStartRestartGroup.changedInstance(pendoService));
                        InvoiceItemsViewKt$InvoiceItemsView$1$1 invoiceItemsViewKt$InvoiceItemsView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (z || invoiceItemsViewKt$InvoiceItemsView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            invoiceItemsViewKt$InvoiceItemsView$1$1RememberedValue = new InvoiceItemsViewKt$InvoiceItemsView$1$1(pendoService, null);
                            composerStartRestartGroup.updateRememberedValue(invoiceItemsViewKt$InvoiceItemsView$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invoiceItemsViewKt$InvoiceItemsView$1$1RememberedValue, composerStartRestartGroup, 6);
                        Unit unit2 = Unit.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -903535412, "CC(remember):InvoiceItemsView.kt#9igjgp");
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewControllerCreate$default) | composerStartRestartGroup.changedInstance(loadingViewControllerCreate$default2);
                        Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return InvoiceItemsViewKt.InvoiceItemsView$lambda$10$0(loadingViewControllerCreate$default, loadingViewControllerCreate$default2, (DisposableEffectScope) obj2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue6, composerStartRestartGroup, 6);
                        long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        final LoadingViewController loadingViewController = loadingViewControllerCreate$default2;
                        final LoadingViewController loadingViewController2 = loadingViewControllerCreate$default;
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(375875942, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return InvoiceItemsViewKt.InvoiceItemsView$lambda$11(viewModel, navHostController2, coroutineScope, applicationDialog, context, loadingViewController2, loadingViewController, mutableState3, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-32147673, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return InvoiceItemsViewKt.InvoiceItemsView$lambda$12(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        composer2 = composerStartRestartGroup;
                        final IAnalyticsService iAnalyticsService2 = iAnalyticsService;
                        final State state = stateCollectAsState;
                        final State state2 = stateCollectAsState2;
                        ScaffoldKt.m3990ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, null, 0, jM6624getWhite0d7_KjU, 0L, null, ComposableLambdaKt.rememberComposableLambda(-56961679, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return InvoiceItemsViewKt.InvoiceItemsView$lambda$13(viewModel, iAnalyticsService2, coroutineScope, applicationDialog, navHostController2, context, loadingViewController2, loadingViewController, cCCTabBarViewModel, data, state, state2, mutableState, mutableState2, (PaddingValues) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, 54), composer2, 806879664, 441);
                        final InvoiceItemViewModel invoiceItemViewModel = (InvoiceItemViewModel) mutableState.getValue();
                        if (invoiceItemViewModel != null) {
                            composer2.startReplaceGroup(2064790618);
                            ComposerKt.sourceInformation(composer2, "*348@16162L28,351@16246L209,360@16563L36,361@16611L512,350@16200L923");
                            final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState = CCCModalSheetKt.rememberCCCModalSheetState(composer2, 0);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1326843256, "CC(remember):InvoiceItemsView.kt#9igjgp");
                            boolean zChangedInstance2 = composer2.changedInstance(coroutineScope);
                            Object objRememberedValue7 = composer2.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda28
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$14$0$0(mutableState, coroutineScope, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue7);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            invoiceItemsViewModel = viewModel;
                            CCCModalSheetKt.m10778CCCModalSheetvBC9BWo((Function0) objRememberedValue7, null, cCCModalSheetStateRememberCCCModalSheetState, RectangleShapeKt.getRectangleShape(), 0L, 0L, StringResources_androidKt.stringResource(R.string.sheet_close, composer2, 0), null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(-1678664777, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return InvoiceItemsViewKt.InvoiceItemsView$lambda$14$1(cCCModalSheetStateRememberCCCModalSheetState, viewModel, invoiceItemViewModel, coroutineScope, state, mutableState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer2, 54), composer2, 3072, 3072, 8114);
                            Unit unit3 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit4 = Unit.INSTANCE;
                        } else {
                            composer2.startReplaceGroup(2064790617);
                            composer2.endReplaceGroup();
                            invoiceItemsViewModel = viewModel;
                        }
                        if (!ComposerKt.isTraceInProgress()) {
                            break;
                        }
                        ComposerKt.traceEventEnd();
                        break;
                    }
                    stateCollectAsState = stateCollectAsState;
                    iAnalyticsService = iAnalyticsService;
                    stateCollectAsState2 = stateCollectAsState2;
                    loadingViewControllerCreate$default = loadingViewControllerCreate$default;
                    loadingViewControllerCreate$default2 = loadingViewControllerCreate$default2;
                    mutableStateList = mutableStateList;
                    pendoService = iAndroidPendoService;
                } else {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return InvoiceItemsViewKt.InvoiceItemsView$lambda$15(invoiceItemsViewModel, iAndroidPendoService, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Continuation<? super Unit>, Object> InvoiceItemsView$lambda$6(MutableState<Function1<Continuation<? super Unit>, Object>> mutableState) {
        return mutableState.getValue();
    }

    static final Unit InvoiceItemsView$lambda$12(State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@6620L40:InvoiceItemsView.kt#eka61e");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-32147673, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView.<anonymous> (InvoiceItemsView.kt:151)");
            }
            InvoiceItemsTotalsViewKt.InvoiceItemsTotalView(InvoiceItemsView$lambda$0(state).getTotalsModel(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit InvoiceItemsView$lambda$11(final InvoiceItemsViewModel invoiceItemsViewModel, final NavHostController navHostController, final CoroutineScope coroutineScope, final ApplicationDialog applicationDialog, final Context context, final LoadingViewController loadingViewController, final LoadingViewController loadingViewController2, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C159@6929L410,167@7341L69,154@6703L707:InvoiceItemsView.kt#eka61e");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(375875942, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView.<anonymous> (InvoiceItemsView.kt:154)");
            }
            String navigationTitle = invoiceItemsViewModel.getNavigationTitle();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(212107093, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoiceItemsViewKt.InvoiceItemsView$lambda$11$0(coroutineScope, invoiceItemsViewModel, applicationDialog, navHostController, context, loadingViewController, loadingViewController2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, 439548331, "CC(remember):InvoiceItemsView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$11$1$0(mutableState, navHostController);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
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
    public static final Unit InvoiceItemsView$lambda$11$0(final CoroutineScope coroutineScope, final InvoiceItemsViewModel invoiceItemsViewModel, final ApplicationDialog applicationDialog, final NavHostController navHostController, final Context context, final LoadingViewController loadingViewController, final LoadingViewController loadingViewController2, RowScope CCCNavigationHeaderView, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCNavigationHeaderView, "$this$CCCNavigationHeaderView");
        ComposerKt.sourceInformation(composer, "C160@6972L214,160@6951L370:InvoiceItemsView.kt#eka61e");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(212107093, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView.<anonymous>.<anonymous> (InvoiceItemsView.kt:160)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1971455051, "CC(remember):InvoiceItemsView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoiceItemsViewModel) | composer.changedInstance(applicationDialog) | composer.changedInstance(navHostController) | composer.changedInstance(context) | composer.changedInstance(loadingViewController) | composer.changedInstance(loadingViewController2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$11$0$0$0(coroutineScope, invoiceItemsViewModel, applicationDialog, navHostController, context, loadingViewController, loadingViewController2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$InvoiceItemsViewKt.INSTANCE.m11222getLambda$696318382$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$11$0$0$0(CoroutineScope coroutineScope, InvoiceItemsViewModel invoiceItemsViewModel, ApplicationDialog applicationDialog, NavHostController navHostController, Context context, LoadingViewController loadingViewController, LoadingViewController loadingViewController2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$3$1$1$1$1(invoiceItemsViewModel, applicationDialog, navHostController, context, loadingViewController, loadingViewController2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$11$1$0(MutableState mutableState, NavHostController navHostController) {
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        return Unit.INSTANCE;
    }

    static final Unit InvoiceItemsView$lambda$13(final InvoiceItemsViewModel invoiceItemsViewModel, IAnalyticsService iAnalyticsService, final CoroutineScope coroutineScope, final ApplicationDialog applicationDialog, final NavHostController navHostController, final Context context, final LoadingViewController loadingViewController, final LoadingViewController loadingViewController2, CCCTabBarViewModel cCCTabBarViewModel, InvoiceFilterType invoiceFilterType, final State state, final State state2, final MutableState mutableState, final MutableState mutableState2, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)175@7487L8613:InvoiceItemsView.kt#eka61e");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-56961679, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView.<anonymous> (InvoiceItemsView.kt:175)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), padding);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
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
            ComposerKt.sourceInformationMarkerStart(composer, 500374231, "C:InvoiceItemsView.kt#eka61e");
            if (invoiceItemsViewModel.isFinishAllowed()) {
                composer.startReplaceGroup(500779772);
                ComposerKt.sourceInformation(composer, "199@8534L113,189@8097L550");
                Modifier modifierM10781bottomShadow17HBZg0 = BottomShadowModifierKt.m10781bottomShadow17HBZg0(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(2.0f), 7, null), Color.INSTANCE.m6613getBlack0d7_KjU(), Dp.m9424constructorimpl(5.0f), 0.25f, Dp.m9424constructorimpl(-5.0f));
                ComposerKt.sourceInformationMarkerStart(composer, -122386484, "CC(remember):InvoiceItemsView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(invoiceItemsViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$1$0(invoiceItemsViewModel, (CCCTabViewModel) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                CCCTabBarViewKt.m10668CCCTabBarView_UMDTes(cCCTabBarViewModel, modifierM10781bottomShadow17HBZg0, 0L, 0L, 0.0f, (Function1) objRememberedValue, composer, 0, 28);
                if (InvoiceItemsView$lambda$1(state2).isEmpty()) {
                    composer.startReplaceGroup(501240773);
                    ComposerKt.sourceInformation(composer, "");
                    int i3 = WhenMappings.$EnumSwitchMapping$0[invoiceFilterType.ordinal()];
                    if (i3 == 1) {
                        composer.startReplaceGroup(501294527);
                        ComposerKt.sourceInformation(composer, "");
                        if (InvoiceItemsView$lambda$0(state).getPartsExist()) {
                            composer.startReplaceGroup(502523801);
                            ComposerKt.sourceInformation(composer, "229@10231L612,227@10095L782");
                            ComposerKt.sourceInformationMarkerStart(composer, -122331681, "CC(remember):InvoiceItemsView.kt#9igjgp");
                            boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(invoiceItemsViewModel) | composer.changedInstance(applicationDialog) | composer.changedInstance(navHostController) | composer.changedInstance(context) | composer.changedInstance(loadingViewController) | composer.changedInstance(loadingViewController2);
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$3$0(coroutineScope, invoiceItemsViewModel, applicationDialog, navHostController, context, loadingViewController, loadingViewController2);
                                    }
                                };
                                composer.updateRememberedValue(function0);
                                objRememberedValue2 = function0;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            PendingPartsConfirmationViewKt.PendingPartsConfirmationView(invoiceItemsViewModel, (Function0) objRememberedValue2, composer, 0);
                            composer.endReplaceGroup();
                        } else {
                            composer.startReplaceGroup(501318242);
                            ComposerKt.sourceInformation(composer, "207@8890L1135,207@8868L1157");
                            ComposerKt.sourceInformationMarkerStart(composer, -122374070, "CC(remember):InvoiceItemsView.kt#9igjgp");
                            boolean zChangedInstance3 = composer.changedInstance(coroutineScope) | composer.changedInstance(invoiceItemsViewModel) | composer.changed(state) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog);
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                Function0 function1 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$2$0(coroutineScope, invoiceItemsViewModel, applicationDialog, state, navHostController);
                                    }
                                };
                                composer.updateRememberedValue(function1);
                                objRememberedValue3 = function1;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            PendingPartsEmptyViewKt.PendingPartsEmptyView((Function0) objRememberedValue3, composer, 0);
                            composer.endReplaceGroup();
                        }
                        composer.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                    } else if (i3 == 2) {
                        composer.startReplaceGroup(503420755);
                        ComposerKt.sourceInformation(composer, "246@11018L60");
                        EmptyPartsView(invoiceItemsViewModel.getEmptyFlaggedPartsMessage(), composer, 0);
                        composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    } else if (i3 == 3) {
                        composer.startReplaceGroup(503591410);
                        ComposerKt.sourceInformation(composer, "250@11190L61");
                        EmptyPartsView(invoiceItemsViewModel.getEmptyReceivedPartsMessage(), composer, 0);
                        composer.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                    } else {
                        if (i3 != 4) {
                            composer.startReplaceGroup(-122378275);
                            composer.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composer.startReplaceGroup(503757911);
                        ComposerKt.sourceInformation(composer, "254@11358L56");
                        EmptyPartsView(invoiceItemsViewModel.getEmptyAllPartsMessage(), composer, 0);
                        composer.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    }
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(504053465);
                    ComposerKt.sourceInformation(composer, "263@11725L4333,258@11508L4550");
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(BackgroundKt.m1455backgroundbw27NRU$default(PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(0.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer, -122280152, "CC(remember):InvoiceItemsView.kt#9igjgp");
                    boolean zChanged = composer.changed(state2) | composer.changedInstance(coroutineScope) | composer.changedInstance(invoiceItemsViewModel) | composer.changed(state) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        Function1 function2 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$4$0(state2, coroutineScope, invoiceItemsViewModel, state, navHostController, mutableState, mutableState2, applicationDialog, (LazyListScope) obj);
                            }
                        };
                        composer.updateRememberedValue(function2);
                        objRememberedValue4 = function2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, null, false, null, null, null, false, null, (Function1) objRememberedValue4, composer, 6, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(500156455);
                ComposerKt.sourceInformation(composer, "183@7861L198,183@7766L293");
                iAnalyticsService.trackEvent(InvoiceAnalyticsEvents.INSTANCE.getFinishBlocked());
                String finishNotSupportedTitle = invoiceItemsViewModel.getFinishNotSupportedTitle();
                String finishNotSupportedMessage = invoiceItemsViewModel.getFinishNotSupportedMessage();
                ComposerKt.sourceInformationMarkerStart(composer, -122407935, "CC(remember):InvoiceItemsView.kt#9igjgp");
                boolean zChangedInstance4 = composer.changedInstance(coroutineScope) | composer.changedInstance(invoiceItemsViewModel) | composer.changedInstance(applicationDialog) | composer.changedInstance(navHostController) | composer.changedInstance(context) | composer.changedInstance(loadingViewController) | composer.changedInstance(loadingViewController2);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    Function0 function3 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$0$0(coroutineScope, invoiceItemsViewModel, applicationDialog, navHostController, context, loadingViewController, loadingViewController2);
                        }
                    };
                    composer.updateRememberedValue(function3);
                    objRememberedValue5 = function3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                FinishNotSupportedViewKt.FinishNotSupportedView(finishNotSupportedTitle, finishNotSupportedMessage, (Function0) objRememberedValue5, composer, 0);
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
    public static final Unit InvoiceItemsView$lambda$13$0$0$0(CoroutineScope coroutineScope, InvoiceItemsViewModel invoiceItemsViewModel, ApplicationDialog applicationDialog, NavHostController navHostController, Context context, LoadingViewController loadingViewController, LoadingViewController loadingViewController2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$5$1$1$1$1(invoiceItemsViewModel, applicationDialog, navHostController, context, loadingViewController, loadingViewController2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$1$0(InvoiceItemsViewModel invoiceItemsViewModel, CCCTabViewModel tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        invoiceItemsViewModel.onFilterChanged(InvoiceFilterType.INSTANCE.fromString(tab.getTitle()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$2$0(CoroutineScope coroutineScope, InvoiceItemsViewModel invoiceItemsViewModel, ApplicationDialog applicationDialog, State state, NavHostController navHostController) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$5$1$3$1$1(invoiceItemsViewModel, applicationDialog, state, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$3$0(CoroutineScope coroutineScope, InvoiceItemsViewModel invoiceItemsViewModel, ApplicationDialog applicationDialog, NavHostController navHostController, Context context, LoadingViewController loadingViewController, LoadingViewController loadingViewController2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$5$1$4$1$1(invoiceItemsViewModel, applicationDialog, navHostController, context, loadingViewController, loadingViewController2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$4$0(final State state, final CoroutineScope coroutineScope, final InvoiceItemsViewModel invoiceItemsViewModel, final State state2, final NavHostController navHostController, final MutableState mutableState, final MutableState mutableState2, final ApplicationDialog applicationDialog, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, InvoiceItemsView$lambda$1(state).size(), null, null, ComposableLambdaKt.composableLambdaInstance(831783957, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$4$0$0(coroutineScope, invoiceItemsViewModel, state2, navHostController, state, mutableState, mutableState2, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(327265342, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$4$0$1(state2, coroutineScope, invoiceItemsViewModel, navHostController, applicationDialog, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$4$0$0(final CoroutineScope coroutineScope, final InvoiceItemsViewModel invoiceItemsViewModel, final State state, final NavHostController navHostController, State state2, final MutableState mutableState, final MutableState mutableState2, LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index)271@12081L830,267@11861L2202:InvoiceItemsView.kt#eka61e");
        if ((i2 & 48) == 0) {
            i3 = i2 | (composer.changed(i) ? 32 : 16);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(831783957, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoiceItemsView.kt:265)");
            }
            final InvoiceItemViewModel invoiceItemViewModel = InvoiceItemsView$lambda$1(state2).get(i);
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 480476435, "CC(remember):InvoiceItemsView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoiceItemsViewModel) | composer.changedInstance(invoiceItemViewModel) | composer.changed(state) | composer.changedInstance(navHostController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$4$0$0$0$0(coroutineScope, invoiceItemsViewModel, invoiceItemViewModel, state, navHostController);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default, false, null, null, null, (Function0) objRememberedValue, 15, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1490clickableoSLSa3U$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -861276797, "C289@13113L120,292@13289L640,287@12976L987,304@13996L37:InvoiceItemsView.kt#eka61e");
            ComposerKt.sourceInformationMarkerStart(composer, -1551800329, "CC(remember):InvoiceItemsView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(invoiceItemsViewModel) | composer.changedInstance(invoiceItemViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$4$0$0$1$0$0(invoiceItemsViewModel, invoiceItemViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1551794177, "CC(remember):InvoiceItemsView.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(invoiceItemViewModel) | composer.changedInstance(invoiceItemsViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$4$0$0$1$1$0(invoiceItemViewModel, mutableState, invoiceItemsViewModel, mutableState2, (Function1) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InvoiceItemRowKt.InvoiceItemRowView(invoiceItemViewModel, function0, (Function1) objRememberedValue3, composer, 0);
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(0.5f), 0L, composer, 48, 5);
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
    public static final Unit InvoiceItemsView$lambda$13$0$4$0$0$0$0(CoroutineScope coroutineScope, InvoiceItemsViewModel invoiceItemsViewModel, InvoiceItemViewModel invoiceItemViewModel, State state, NavHostController navHostController) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$1$1$1$1(invoiceItemsViewModel, invoiceItemViewModel, state, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$4$0$0$1$0$0(InvoiceItemsViewModel invoiceItemsViewModel, InvoiceItemViewModel invoiceItemViewModel) {
        invoiceItemsViewModel.onReceiveOrPendingTapped(invoiceItemViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$4$0$0$1$1$0(InvoiceItemViewModel invoiceItemViewModel, MutableState mutableState, InvoiceItemsViewModel invoiceItemsViewModel, MutableState mutableState2, Function1 function1) {
        if (invoiceItemViewModel.getModel().getValue().isFlagged()) {
            invoiceItemsViewModel.onFlaggedChanged(invoiceItemViewModel, null);
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceItemsViewModel), null, null, new InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$1$2$2$1$1(function1, null), 3, null);
        } else {
            mutableState2.setValue(function1);
            mutableState.setValue(invoiceItemViewModel);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$4$0$1(final State state, final CoroutineScope coroutineScope, final InvoiceItemsViewModel invoiceItemsViewModel, final NavHostController navHostController, final ApplicationDialog applicationDialog, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C:InvoiceItemsView.kt#eka61e");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(327265342, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoiceItemsView.kt:309)");
            }
            if (InvoiceItemsView$lambda$0(state).getTabs().getSelectedTab().getData() == InvoiceFilterType.Pending) {
                composer.startReplaceGroup(-13811394);
                ComposerKt.sourceInformation(composer, "310@14246L1734");
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(32.0f), 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2046paddingVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, -1393623573, "C316@14589L1357,316@14575L1371:InvoiceItemsView.kt#eka61e");
                ComposerKt.sourceInformationMarkerStart(composer, -876239158, "CC(remember):InvoiceItemsView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(invoiceItemsViewModel) | composer.changed(state) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InvoiceItemsViewKt.InvoiceItemsView$lambda$13$0$4$0$1$0$0$0(coroutineScope, invoiceItemsViewModel, applicationDialog, state, navHostController);
                        }
                    };
                    composer.updateRememberedValue(function0);
                    objRememberedValue = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AddPartButton(null, (Function0) objRememberedValue, composer, 0, 1);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-12083516);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$13$0$4$0$1$0$0$0(CoroutineScope coroutineScope, InvoiceItemsViewModel invoiceItemsViewModel, ApplicationDialog applicationDialog, State state, NavHostController navHostController) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$5$1$5$1$2$1$1$1$1(invoiceItemsViewModel, applicationDialog, state, navHostController, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$14$0$0(MutableState mutableState, CoroutineScope coroutineScope, MutableState mutableState2) {
        mutableState.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$6$1$1$1(mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$14$1(CCCModalSheetState cCCModalSheetState, final InvoiceItemsViewModel invoiceItemsViewModel, final InvoiceItemViewModel invoiceItemViewModel, final CoroutineScope coroutineScope, State state, final MutableState mutableState, final MutableState mutableState2, ColumnScope CCCModalSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCModalSheet, "$this$CCCModalSheet");
        ComposerKt.sourceInformation(composer, "C366@16801L298,362@16625L488:InvoiceItemsView.kt#eka61e");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1678664777, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsView.<anonymous>.<anonymous> (InvoiceItemsView.kt:362)");
            }
            List<PickerItem<String>> flagReasons = InvoiceItemsView$lambda$0(state).getFlagReasons();
            ComposerKt.sourceInformationMarkerStart(composer, 1710858977, "CC(remember):InvoiceItemsView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(invoiceItemsViewModel) | composer.changedInstance(invoiceItemViewModel) | composer.changedInstance(coroutineScope);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoiceItemsViewKt.InvoiceItemsView$lambda$14$1$0$0(invoiceItemsViewModel, invoiceItemViewModel, mutableState, coroutineScope, mutableState2, (PickerItem) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BottomSheetPickerKt.BottomSheetPickerView(cCCModalSheetState, "FLAG REASON", flagReasons, null, null, false, (Function1) objRememberedValue, composer, 48, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemsView$lambda$14$1$0$0(InvoiceItemsViewModel invoiceItemsViewModel, InvoiceItemViewModel invoiceItemViewModel, MutableState mutableState, CoroutineScope coroutineScope, MutableState mutableState2, PickerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        invoiceItemsViewModel.onFlaggedChanged(invoiceItemViewModel, item);
        mutableState.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoiceItemsViewKt$InvoiceItemsView$6$2$1$1$1(mutableState2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b6, code lost:
    
        if (r12.onFinishTapped(r0, r1, r3, r7) == r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f0, code lost:
    
        if (r6.hideAsync(r7) == r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object onFinishPressed(final com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel r12, final com.cccis.framework.ui.android.ApplicationDialog r13, final androidx.navigation.NavHostController r14, final android.content.Context r15, com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r16, final com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt.onFinishPressed(com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel, com.cccis.framework.ui.android.ApplicationDialog, androidx.navigation.NavHostController, android.content.Context, com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController, com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit onFinishPressed$lambda$0(Context context, InvoiceItemsViewModel invoiceItemsViewModel, LoadingViewController loadingViewController, NavHostController navHostController, ApplicationDialog applicationDialog, LoadingViewController loadingViewController2, FinishInvoicePromptType promptType) {
        Intrinsics.checkNotNullParameter(promptType, "promptType");
        if (Intrinsics.areEqual(promptType, FinishInvoicePromptType.FinishLater.INSTANCE)) {
            onFinishLaterPrompt(context, invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog);
        } else if (Intrinsics.areEqual(promptType, FinishInvoicePromptType.VarianceDetected.INSTANCE)) {
            onVarianceDetectedPrompt(context, invoiceItemsViewModel, loadingViewController2, navHostController, applicationDialog);
        } else if (Intrinsics.areEqual(promptType, FinishInvoicePromptType.MissingParts.INSTANCE)) {
            onMissingPartsPrompt(context, invoiceItemsViewModel, loadingViewController2, loadingViewController, navHostController, applicationDialog);
        } else {
            if (!(promptType instanceof FinishInvoicePromptType.FinishError)) {
                throw new NoWhenBranchMatchedException();
            }
            if (loadingViewController2.isShowing()) {
                LoadingViewController.hide$default(loadingViewController2, false, null, 3, null);
            }
            FinishInvoicePromptType.FinishError finishError = (FinishInvoicePromptType.FinishError) promptType;
            onFinishErrorPrompt(context, finishError.getTitle(), finishError.getErrorMessage(), invoiceItemsViewModel, loadingViewController2, navHostController, applicationDialog, finishError.getAllowEdit(), finishError.getAllowDelete(), finishError.getDismissButtonTitle());
        }
        return Unit.INSTANCE;
    }

    static final Unit onFinishPressed$lambda$1(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    static final Unit onFinishPressed$lambda$2(LoadingViewController loadingViewController, NavHostController navHostController) {
        if (loadingViewController.isShowing()) {
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        }
        NavController.popBackStack$default((NavController) navHostController, (Object) NavigationRoutes.Invoices.INSTANCE, false, false, 4, (Object) null);
        return Unit.INSTANCE;
    }

    public static final void AddPartButton(final Modifier modifier, final Function0<Unit> action, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(action, "action");
        Composer composerStartRestartGroup = composer.startRestartGroup(1795946273);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AddPartButton)N(modifier,action)445@19651L726:InvoiceItemsView.kt#eka61e");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(action) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1795946273, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.AddPartButton (InvoiceItemsView.kt:444)");
            }
            Modifier modifier2 = modifier;
            ButtonKt.TextButton(action, modifier2, false, null, null, null, null, null, null, ComposableSingletons$InvoiceItemsViewKt.INSTANCE.m11221getLambda$1293430076$androidApp(), composerStartRestartGroup, ((i3 >> 3) & 14) | 805306368 | ((i3 << 3) & 112), TypedValues.PositionType.TYPE_CURVE_FIT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceItemsViewKt.AddPartButton$lambda$0(modifier, action, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void onFinishLaterPrompt(Context context, final InvoiceItemsViewModel invoiceItemsViewModel, final LoadingViewController loadingViewController, final NavHostController navHostController, final ApplicationDialog applicationDialog) {
        displayFinishLaterPrompt(context, invoiceItemsViewModel.getFinishLaterPromptTitle(), invoiceItemsViewModel.getFinishLaterPromptMessage(), new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvoiceItemsViewKt.onFinishLaterPrompt$lambda$0(loadingViewController, invoiceItemsViewModel, navHostController, applicationDialog);
            }
        });
    }

    static final Unit onFinishLaterPrompt$lambda$0(LoadingViewController loadingViewController, InvoiceItemsViewModel invoiceItemsViewModel, NavHostController navHostController, ApplicationDialog applicationDialog) {
        loadingViewController.show();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new InvoiceItemsViewKt$onFinishLaterPrompt$1$1(invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final void onVarianceDetectedPrompt(final Context context, final InvoiceItemsViewModel invoiceItemsViewModel, final LoadingViewController loadingViewController, final NavHostController navHostController, final ApplicationDialog applicationDialog) {
        displayVarianceDetectedPrompt(context, invoiceItemsViewModel.getVarianceDetectedPromptTitle(), invoiceItemsViewModel.getVarianceDetectedPromptMessage(), new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvoiceItemsViewKt.onVarianceDetectedPrompt$lambda$0(loadingViewController, invoiceItemsViewModel, navHostController, applicationDialog, context);
            }
        });
    }

    static final Unit onVarianceDetectedPrompt$lambda$0(LoadingViewController loadingViewController, InvoiceItemsViewModel invoiceItemsViewModel, NavHostController navHostController, ApplicationDialog applicationDialog, Context context) {
        loadingViewController.show();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new InvoiceItemsViewKt$onVarianceDetectedPrompt$1$1(invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog, context, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishErrorPrompt(Context context, String str, String str2, final InvoiceItemsViewModel invoiceItemsViewModel, final LoadingViewController loadingViewController, final NavHostController navHostController, final ApplicationDialog applicationDialog, boolean z, boolean z2, String str3) {
        if (loadingViewController.isShowing()) {
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        }
        if (z && z2) {
            displayFinishErrorWithEditInvoicePrompt(context, str, str2, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemsViewKt.onFinishErrorPrompt$lambda$0(navHostController);
                }
            }, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemsViewKt.onFinishErrorPrompt$lambda$1(invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog);
                }
            });
        } else {
            displayFinishErrorPrompt(context, str, str2, str3, z2, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemsViewKt.onFinishErrorPrompt$lambda$2(invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object onFinishErrorPrompt$deleteInvoice(LoadingViewController loadingViewController, InvoiceItemsViewModel invoiceItemsViewModel, NavHostController navHostController, ApplicationDialog applicationDialog, Continuation<? super Unit> continuation) {
        InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1 invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1;
        Exception exc;
        ApplicationDialog applicationDialog2;
        if (continuation instanceof InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1) {
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1 = (InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1) continuation;
            if ((invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1.label & Integer.MIN_VALUE) != 0) {
                invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1.label -= Integer.MIN_VALUE;
            } else {
                invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1 = new InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1(continuation);
            }
        } else {
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1 = new InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1(continuation);
        }
        InvoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1 invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2 = invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$1;
        Object obj = invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                loadingViewController.show("Please wait...", null);
                invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$0 = loadingViewController;
                invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$1 = SpillingKt.nullOutSpilledVariable(invoiceItemsViewModel);
                invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$2 = navHostController;
                invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$3 = applicationDialog;
                invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.label = 1;
                if (invoiceItemsViewModel.onDeleteInvoiceScan(invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                applicationDialog = (ApplicationDialog) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$3;
                navHostController = (NavHostController) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$2;
                invoiceItemsViewModel = (InvoiceItemsViewModel) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$1;
                loadingViewController = (LoadingViewController) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    exc = (Exception) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$4;
                    applicationDialog2 = (ApplicationDialog) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$3;
                    ResultKt.throwOnFailure(obj);
                    applicationDialog2.displayError(KMPErrorFactory.INSTANCE.createError(exc), "Failed to delete invoice");
                    return Unit.INSTANCE;
                }
                applicationDialog = (ApplicationDialog) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$3;
                navHostController = (NavHostController) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$2;
                invoiceItemsViewModel = (InvoiceItemsViewModel) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$1;
                loadingViewController = (LoadingViewController) invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$0;
                ResultKt.throwOnFailure(obj);
            }
            NavController.popBackStack$default((NavController) navHostController, (Object) NavigationRoutes.Invoices.INSTANCE, false, false, 4, (Object) null);
            return Unit.INSTANCE;
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$0 = loadingViewController;
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$1 = SpillingKt.nullOutSpilledVariable(invoiceItemsViewModel);
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$2 = navHostController;
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$3 = applicationDialog;
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.label = 2;
            if (loadingViewController.hideAsync(invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            NavController.popBackStack$default((NavController) navHostController, (Object) NavigationRoutes.Invoices.INSTANCE, false, false, 4, (Object) null);
        } catch (Exception e) {
            InvoiceItemsViewModel invoiceItemsViewModel2 = invoiceItemsViewModel;
            LoadingViewController loadingViewController2 = loadingViewController;
            exc = e;
            ApplicationDialog applicationDialog3 = applicationDialog;
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$0 = SpillingKt.nullOutSpilledVariable(loadingViewController2);
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$1 = SpillingKt.nullOutSpilledVariable(invoiceItemsViewModel2);
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$2 = SpillingKt.nullOutSpilledVariable(navHostController);
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$3 = applicationDialog3;
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.L$4 = exc;
            invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2.label = 3;
            if (loadingViewController2.hideAsync(invoiceItemsViewKt$onFinishErrorPrompt$deleteInvoice$2) != coroutine_suspended) {
                applicationDialog2 = applicationDialog3;
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    static final Unit onFinishErrorPrompt$lambda$0(NavHostController navHostController) {
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    static final Unit onFinishErrorPrompt$lambda$1(InvoiceItemsViewModel invoiceItemsViewModel, LoadingViewController loadingViewController, NavHostController navHostController, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceItemsViewModel), null, null, new InvoiceItemsViewKt$onFinishErrorPrompt$2$1(loadingViewController, invoiceItemsViewModel, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit onFinishErrorPrompt$lambda$2(InvoiceItemsViewModel invoiceItemsViewModel, LoadingViewController loadingViewController, NavHostController navHostController, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceItemsViewModel), null, null, new InvoiceItemsViewKt$onFinishErrorPrompt$3$1(loadingViewController, invoiceItemsViewModel, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final void onMissingPartsPrompt(final Context context, final InvoiceItemsViewModel invoiceItemsViewModel, final LoadingViewController loadingViewController, final LoadingViewController loadingViewController2, final NavHostController navHostController, final ApplicationDialog applicationDialog) {
        displayMissingPartsPrompt(context, invoiceItemsViewModel.getMissingPartsPromptTitle(), invoiceItemsViewModel.getMissingPartsPromptMessage(), new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvoiceItemsViewKt.onMissingPartsPrompt$lambda$0(loadingViewController, invoiceItemsViewModel, navHostController, applicationDialog, context);
            }
        }, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return InvoiceItemsViewKt.onMissingPartsPrompt$lambda$1(loadingViewController2, invoiceItemsViewModel, navHostController, applicationDialog);
            }
        });
    }

    static final Unit onMissingPartsPrompt$lambda$0(LoadingViewController loadingViewController, InvoiceItemsViewModel invoiceItemsViewModel, NavHostController navHostController, ApplicationDialog applicationDialog, Context context) {
        loadingViewController.show();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new InvoiceItemsViewKt$onMissingPartsPrompt$1$1(invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog, context, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit onMissingPartsPrompt$lambda$1(LoadingViewController loadingViewController, InvoiceItemsViewModel invoiceItemsViewModel, NavHostController navHostController, ApplicationDialog applicationDialog) {
        loadingViewController.show();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new InvoiceItemsViewKt$onMissingPartsPrompt$2$1(invoiceItemsViewModel, loadingViewController, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final void displayFinishErrorWithEditInvoicePrompt(Context context, String str, String str2, final Function0<Unit> function0, final Function0<Unit> function1) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda15
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceItemsViewKt.displayFinishErrorWithEditInvoicePrompt$lambda$0(function0, function1, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(true).setTitle((CharSequence) str).setMessage((CharSequence) str2).setPositiveButton(R.string.delete_invoice, onClickListener).setNegativeButton(R.string.edit_invoice, onClickListener).show();
    }

    static final void displayFinishErrorWithEditInvoicePrompt$lambda$0(Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            function0.invoke();
        } else {
            if (i != -1) {
                return;
            }
            function1.invoke();
        }
    }

    private static final void displayFinishErrorPrompt(Context context, String str, String str2, String str3, boolean z, final Function0<Unit> function0) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda35
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceItemsViewKt.displayFinishErrorPrompt$lambda$0(function0, dialogInterface, i);
            }
        };
        MaterialAlertDialogBuilder positiveButton = new MaterialAlertDialogBuilder(context, z ? R.style.AppTheme_CCCMaterialDialog : R.style.AppTheme_CCCMaterialDialog_Default).setCancelable(true).setTitle((CharSequence) str).setMessage((CharSequence) str2).setPositiveButton((CharSequence) str3, onClickListener);
        Intrinsics.checkNotNullExpressionValue(positiveButton, "setPositiveButton(...)");
        if (z) {
            positiveButton.setNegativeButton(R.string.delete_invoice, onClickListener);
        }
        positiveButton.show();
    }

    static final void displayFinishErrorPrompt$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        function0.invoke();
    }

    private static final void displayFinishLaterPrompt(Context context, String str, String str2, final Function0<Unit> function0) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceItemsViewKt.displayFinishLaterPrompt$lambda$0(function0, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(R.string.yes_all_caps, onClickListener).setPositiveButton(R.string.no_all_caps, onClickListener).show();
    }

    static final void displayFinishLaterPrompt$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        function0.invoke();
    }

    private static final void displayMissingPartsPrompt(Context context, String str, String str2, final Function0<Unit> function0, final Function0<Unit> function1) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceItemsViewKt.displayMissingPartsPrompt$lambda$0(function1, function0, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(true).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(R.string.finish_later, onClickListener).setPositiveButton(R.string.save_draft, onClickListener).show();
    }

    static final void displayMissingPartsPrompt$lambda$0(Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            function0.invoke();
        } else {
            if (i != -1) {
                return;
            }
            function1.invoke();
        }
    }

    private static final void displayVarianceDetectedPrompt(Context context, String str, String str2, final Function0<Unit> function0) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda36
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceItemsViewKt.displayVarianceDetectedPrompt$lambda$0(function0, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(R.string.edit_invoice, onClickListener).setPositiveButton(R.string.save_draft, onClickListener).show();
    }

    static final void displayVarianceDetectedPrompt$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        if (i != -1) {
            return;
        }
        function0.invoke();
    }

    public static final void EmptyPartsViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1542906068);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EmptyPartsViewPreview)789@30133L47:InvoiceItemsView.kt#eka61e");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1542906068, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.EmptyPartsViewPreview (InvoiceItemsView.kt:788)");
            }
            EmptyPartsView("No parts available.", composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceItemsViewKt.EmptyPartsViewPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult InvoiceItemsView$lambda$10$0(final LoadingViewController loadingViewController, final LoadingViewController loadingViewController2, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt$InvoiceItemsView$lambda$10$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                loadingViewController.dispose();
                loadingViewController2.dispose();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InvoiceItemsModel InvoiceItemsView$lambda$0(State<InvoiceItemsModel> state) {
        return state.getValue();
    }

    private static final List<InvoiceItemViewModel> InvoiceItemsView$lambda$1(State<? extends List<InvoiceItemViewModel>> state) {
        return state.getValue();
    }
}
