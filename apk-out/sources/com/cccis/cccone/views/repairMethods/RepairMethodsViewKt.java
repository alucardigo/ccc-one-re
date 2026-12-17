package com.cccis.cccone.views.repairMethods;

import android.content.DialogInterface;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.error.Exception_ExtKt;
import com.cccis.cccone.app.ui.compose.component.FullScreenLoadingCloudViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RepairMethodsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a8\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0002\u001a<\u0010\u0010\u001a\u00020\u00012\n\u0010\u0011\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0002\u001a\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a#\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"RepairMethodsView", "", "viewModel", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "onClosed", "Lkotlin/Function0;", "onHideKeyboard", "(Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;Lcom/cccis/framework/ui/android/ApplicationDialog;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "promptRetry", ImagesContract.URL, "", "dismissBehavior", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsDismissBehavior;", "closeHandler", "onWebViewError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "isDetailView", "", "getDismissBehavior", "TopBar", LinkHeader.Parameters.Title, "onBackPressed", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", "uiState", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsState;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsViewKt {

    /* JADX INFO: compiled from: RepairMethodsView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RepairMethodsDismissBehavior.values().length];
            try {
                iArr[RepairMethodsDismissBehavior.DismissAll.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RepairMethodsDismissBehavior.PopViewController.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RepairMethodsDismissBehavior.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int RepairMethodsView$lambda$5$0$1$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int RepairMethodsView$lambda$5$0$2$0(int i) {
        return i;
    }

    static final Unit RepairMethodsView$lambda$6(RepairMethodsViewModel repairMethodsViewModel, ApplicationDialog applicationDialog, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        RepairMethodsView(repairMethodsViewModel, applicationDialog, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TopBar$lambda$2(String str, Function0 function0, int i, Composer composer, int i2) {
        TopBar(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RepairMethodsView(final RepairMethodsViewModel viewModel, final ApplicationDialog appDialog, final Function0<Unit> onClosed, final Function0<Unit> onHideKeyboard, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        Intrinsics.checkNotNullParameter(onHideKeyboard, "onHideKeyboard");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1662910679);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RepairMethodsView)N(viewModel,appDialog,onClosed,onHideKeyboard)73@3362L16,74@3395L24,75@3461L7,87@3823L68,87@3758L133,95@3978L39,97@4059L90,101@4168L83,104@4271L2835,93@3897L3215:RepairMethodsView.kt#bj9xpk");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(appDialog) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClosed) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onHideKeyboard) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1662910679, i2, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsView (RepairMethodsView.kt:72)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getUiState(), null, composerStartRestartGroup, 0, 1);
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
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -329307379, "CC(remember):RepairMethodsView.kt#9igjgp");
            boolean zChangedInstance = ((i2 & 896) == 256) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RepairMethodsViewKt.RepairMethodsView$lambda$1$0(coroutineScope, viewModel, onClosed, stateCollectAsState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue2, composerStartRestartGroup, 6, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -329302448, "CC(remember):RepairMethodsView.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -329299805, "CC(remember):RepairMethodsView.kt#9igjgp");
            boolean zChangedInstance2 = ((i2 & 7168) == 2048) | composerStartRestartGroup.changedInstance(focusManager);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RepairMethodsViewKt.RepairMethodsView$lambda$3$0(focusManager, onHideKeyboard);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ScaffoldKt.m3138Scaffold27mzLpw(ClickableKt.m1486clickableO2vRcR0$default(companion, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue4, 28, null), null, ComposableLambdaKt.rememberComposableLambda(-1378479100, true, new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RepairMethodsViewKt.RepairMethodsView$lambda$4(stateCollectAsState, viewModel, onClosed, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1647535061, true, new Function3() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RepairMethodsViewKt.RepairMethodsView$lambda$5(viewModel, stateCollectAsState, appDialog, onClosed, onHideKeyboard, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 12582912, 131066);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RepairMethodsViewKt.RepairMethodsView$lambda$6(viewModel, appDialog, onClosed, onHideKeyboard, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RepairMethodsView$onBackPressed(RepairMethodsViewModel repairMethodsViewModel, Function0<Unit> function0, State<RepairMethodsState> state) {
        if (RepairMethodsView$lambda$0(state).getSelectedArticleUrl() != null) {
            repairMethodsViewModel.navigateBackToMainView();
            return;
        }
        if (RepairMethodsView$lambda$0(state).getMainUrl() == null) {
            repairMethodsViewModel.trackCloseDuringLoad();
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsView$lambda$1$0(CoroutineScope coroutineScope, RepairMethodsViewModel repairMethodsViewModel, Function0 function0, State state) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RepairMethodsViewKt$RepairMethodsView$1$1$1(repairMethodsViewModel, function0, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsView$lambda$3$0(FocusManager focusManager, Function0 function0) {
        focusManager.clearFocus(true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit RepairMethodsView$lambda$4(final State state, final RepairMethodsViewModel repairMethodsViewModel, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C102@4221L19,101@4170L80:RepairMethodsView.kt#bj9xpk");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1378479100, i, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsView.<anonymous> (RepairMethodsView.kt:101)");
            }
            String title = RepairMethodsView$lambda$0(state).getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, -1868486217, "CC(remember):RepairMethodsView.kt#9igjgp");
            boolean zChanged = composer.changed(state) | composer.changedInstance(repairMethodsViewModel) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RepairMethodsViewKt.RepairMethodsView$lambda$4$0$0(repairMethodsViewModel, function0, state);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TopBar(title, (Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsView$lambda$4$0$0(RepairMethodsViewModel repairMethodsViewModel, Function0 function0, State state) {
        RepairMethodsView$onBackPressed(repairMethodsViewModel, function0, state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsView$lambda$5$0$0$0$0$0(ApplicationDialog applicationDialog, RepairMethodsViewModel repairMethodsViewModel, Function0 function0, Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        onWebViewError(error, applicationDialog, repairMethodsViewModel, false, function0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsView$lambda$5$0$3(Function0 function0, State state, final RepairMethodsViewModel repairMethodsViewModel, final ApplicationDialog applicationDialog, final Function0 function1, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C152@6405L72,152@6362L115,156@6503L539:RepairMethodsView.kt#bj9xpk");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1549229870, i, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsView.<anonymous>.<anonymous>.<anonymous> (RepairMethodsView.kt:152)");
        }
        String selectedArticleUrl = RepairMethodsView$lambda$0(state).getSelectedArticleUrl();
        ComposerKt.sourceInformationMarkerStart(composer, 1543748922, "CC(remember):RepairMethodsView.kt#9igjgp");
        boolean zChanged = composer.changed(function0);
        RepairMethodsViewKt$RepairMethodsView$5$1$4$1$1 repairMethodsViewKt$RepairMethodsView$5$1$4$1$1RememberedValue = composer.rememberedValue();
        if (zChanged || repairMethodsViewKt$RepairMethodsView$5$1$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            repairMethodsViewKt$RepairMethodsView$5$1$4$1$1RememberedValue = new RepairMethodsViewKt$RepairMethodsView$5$1$4$1$1(function0, null);
            composer.updateRememberedValue(repairMethodsViewKt$RepairMethodsView$5$1$4$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(selectedArticleUrl, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) repairMethodsViewKt$RepairMethodsView$5$1$4$1$1RememberedValue, composer, 0);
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
        ComposerKt.sourceInformationMarkerStart(composer, 539312440, "C160@6696L162,157@6537L321:RepairMethodsView.kt#bj9xpk");
        String selectedArticleUrl2 = RepairMethodsView$lambda$0(state).getSelectedArticleUrl();
        Intrinsics.checkNotNull(selectedArticleUrl2);
        ComposerKt.sourceInformationMarkerStart(composer, -398240050, "CC(remember):RepairMethodsView.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(applicationDialog) | composer.changedInstance(repairMethodsViewModel) | composer.changed(function1);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RepairMethodsViewKt.RepairMethodsView$lambda$5$0$3$1$0$0(applicationDialog, repairMethodsViewModel, function1, (Exception) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        RepairMethodsDetailViewKt.RepairMethodsDetailView(selectedArticleUrl2, repairMethodsViewModel, (Function1) objRememberedValue, composer, 0);
        if (RepairMethodsView$lambda$0(state).getShouldShowLoadingCloud()) {
            composer.startReplaceGroup(539684346);
            ComposerKt.sourceInformation(composer, "165@6958L28");
            FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(539772758);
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsView$lambda$5$0$3$1$0$0(ApplicationDialog applicationDialog, RepairMethodsViewModel repairMethodsViewModel, Function0 function0, Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        onWebViewError(error, applicationDialog, repairMethodsViewModel, true, function0);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void promptRetry$default(String str, RepairMethodsViewModel repairMethodsViewModel, ApplicationDialog applicationDialog, RepairMethodsDismissBehavior repairMethodsDismissBehavior, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            repairMethodsDismissBehavior = RepairMethodsDismissBehavior.None;
        }
        promptRetry(str, repairMethodsViewModel, applicationDialog, repairMethodsDismissBehavior, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void promptRetry(final String str, final RepairMethodsViewModel repairMethodsViewModel, ApplicationDialog applicationDialog, final RepairMethodsDismissBehavior repairMethodsDismissBehavior, final Function0<Unit> function0) {
        applicationDialog.displayNegativePositivePickerDialog(R.string.repair_methods_retry_load_web_page_title, (CharSequence) null, R.string.okButton, R.string.retry_all_caps, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                RepairMethodsViewKt.promptRetry$lambda$0(repairMethodsViewModel, str, repairMethodsDismissBehavior, function0, dialogInterface, i);
            }
        });
    }

    static final void promptRetry$lambda$0(RepairMethodsViewModel repairMethodsViewModel, String str, RepairMethodsDismissBehavior repairMethodsDismissBehavior, Function0 function0, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            if (i != -1) {
                return;
            }
            dialogInterface.dismiss();
            repairMethodsViewModel.reloadPage(str);
            return;
        }
        dialogInterface.dismiss();
        int i2 = WhenMappings.$EnumSwitchMapping$0[repairMethodsDismissBehavior.ordinal()];
        if (i2 == 1) {
            function0.invoke();
        } else if (i2 == 2) {
            repairMethodsViewModel.navigateBackToMainView();
        } else if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
    }

    static /* synthetic */ void onWebViewError$default(Exception exc, ApplicationDialog applicationDialog, RepairMethodsViewModel repairMethodsViewModel, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        onWebViewError(exc, applicationDialog, repairMethodsViewModel, z, function0);
    }

    static /* synthetic */ void onWebViewError$logUrlLoadFailError$default(Exception exc, Long l, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        onWebViewError$logUrlLoadFailError(exc, l, str);
    }

    private static final void onWebViewError$logUrlLoadFailError(Exception exc, Long l, String str) {
        String str2;
        CCCException cCCException = new CCCException("Unable to load repair methods due to an error", exc);
        Object obj = l;
        if (l == null) {
            str2 = "NO WORKFILE";
        }
        if (str == null) {
            obj = str2;
            str = "NO VIN";
        }
        obj = str2;
        Tracer.traceError(cCCException, "Failed to load repair methods url. workfileId: " + obj + ", vin: " + str, new Object[0]);
    }

    private static final void onWebViewError$logAnalytics(RepairMethodsViewModel repairMethodsViewModel, boolean z, Exception exc) {
        if (Exception_ExtKt.isTimeout(exc)) {
            repairMethodsViewModel.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, EventNames.EVENT_NAME_REPAIR_METHODS_TIMEOUT_ERROR, null);
        } else {
            repairMethodsViewModel.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, z ? EventNames.EVENT_NAME_REPAIR_METHODS_DETAIL_WEB_ERROR : EventNames.EVENT_NAME_REPAIR_METHODS_WEB_ERROR, null);
        }
    }

    private static final void onWebViewError(Exception exc, ApplicationDialog applicationDialog, RepairMethodsViewModel repairMethodsViewModel, boolean z, Function0<Unit> function0) {
        onWebViewError$logAnalytics(repairMethodsViewModel, z, exc);
        if (!ExceptionUtilExtensions.INSTANCE.isNetworkError(exc)) {
            Long workfileId = repairMethodsViewModel.getWorkfileId();
            Vehicle vehicle = repairMethodsViewModel.getVehicle();
            onWebViewError$logUrlLoadFailError(exc, workfileId, vehicle != null ? vehicle.vin : null);
        }
        repairMethodsViewModel.setSearchInProgress(false);
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(exc, applicationDialog, repairMethodsViewModel, function0, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$onWebViewError$1, reason: invalid class name */
    /* JADX INFO: compiled from: RepairMethodsView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$onWebViewError$1", f = "RepairMethodsView.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {272, 277, 283}, m = "invokeSuspend", n = {"isForMainFrame", "isDeviceOffline", "isTimeout", "isForMainFrame", "isDeviceOffline", "isTimeout", "isForMainFrame", "isDeviceOffline", "isTimeout"}, nl = {276, 283, 291}, s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ApplicationDialog $appDialog;
        final /* synthetic */ Function0<Unit> $closeHandler;
        final /* synthetic */ Exception $error;
        final /* synthetic */ RepairMethodsViewModel $viewModel;
        int I$0;
        int I$1;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Exception exc, ApplicationDialog applicationDialog, RepairMethodsViewModel repairMethodsViewModel, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$error = exc;
            this.$appDialog = applicationDialog;
            this.$viewModel = repairMethodsViewModel;
            this.$closeHandler = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$error, this.$appDialog, this.$viewModel, this.$closeHandler, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayAlertBarAsync(r8.$appDialog, "The request timed out.", com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType.InternetConnection.toString(), r8) == r0) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r4, r8.$error, "Please try again.", com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType.InternetConnection.toString(), r8) == r0) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync(r4, r8.$error, "Unable to load web page", "Error occurred", r8) == r0) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00e3, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v9, types: [int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 260
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RepairMethodsDismissBehavior getDismissBehavior(RepairMethodsViewModel repairMethodsViewModel) {
        if (repairMethodsViewModel.getUiState().getValue().getSelectedArticleUrl() == null) {
            return repairMethodsViewModel.getUiState().getValue().getMainUrl() == null ? RepairMethodsDismissBehavior.DismissAll : RepairMethodsDismissBehavior.None;
        }
        return repairMethodsViewModel.getUiState().getValue().getDidShowDetailView() ? RepairMethodsDismissBehavior.None : RepairMethodsDismissBehavior.PopViewController;
    }

    private static final void TopBar(final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-388912589);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TopBar)N(title,onBackPressed)317@11719L335,328@12081L392,314@11603L938:RepairMethodsView.kt#bj9xpk");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-388912589, i2, -1, "com.cccis.cccone.views.repairMethods.TopBar (RepairMethodsView.kt:313)");
            }
            AppBarKt.m2920TopAppBarxWeB9s(ComposableLambdaKt.rememberComposableLambda(990032879, true, new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RepairMethodsViewKt.TopBar$lambda$0(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(36.0f), 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(657389741, true, new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RepairMethodsViewKt.TopBar$lambda$1(function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(0.0f), composerStartRestartGroup, 1794486, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RepairMethodsViewKt.TopBar$lambda$2(str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TopBar$lambda$0(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C318@11733L311:RepairMethodsView.kt#bj9xpk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(990032879, i, -1, "com.cccis.cccone.views.repairMethods.TopBar.<anonymous> (RepairMethodsView.kt:318)");
            }
            TextKt.m3238Text4IGK_g(str, PaddingKt.m2043absolutePaddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null), ColorKt.getMidGrey(), TextUnitKt.getSp(19), (FontStyle) null, FontWeight.INSTANCE.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200112, 3120, 120784);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TopBar$lambda$1(final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C329@12116L47,329@12095L368:RepairMethodsView.kt#bj9xpk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(657389741, i, -1, "com.cccis.cccone.views.repairMethods.TopBar.<anonymous> (RepairMethodsView.kt:329)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 391349756, "CC(remember):RepairMethodsView.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RepairMethodsViewKt.TopBar$lambda$1$0$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, ComposableSingletons$RepairMethodsViewKt.INSTANCE.m11268getLambda$267485295$androidApp(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TopBar$lambda$1$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final RepairMethodsState RepairMethodsView$lambda$0(State<RepairMethodsState> state) {
        return state.getValue();
    }

    static final Unit RepairMethodsView$lambda$5(final RepairMethodsViewModel repairMethodsViewModel, final State state, final ApplicationDialog applicationDialog, final Function0 function0, final Function0 function1, PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)105@4285L2811:RepairMethodsView.kt#bj9xpk");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1647535061, i, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsView.<anonymous> (RepairMethodsView.kt:105)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1370639236, "C108@4560L829:RepairMethodsView.kt#bj9xpk");
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1455backgroundbw27NRU$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -537682672, "C118@4883L488:RepairMethodsView.kt#bj9xpk");
            if (RepairMethodsView$lambda$0(state).isSearchAllowed()) {
                composer.startReplaceGroup(-537670614);
                ComposerKt.sourceInformation(composer, "115@4782L57");
                RepairMethodsSearchBarViewKt.RepairMethodsSearchBarView(RepairMethodsView$lambda$0(state).getSearchTerm(), repairMethodsViewModel, composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-537569709);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1290300934, "C122@5048L155,119@4913L290:RepairMethodsView.kt#bj9xpk");
            String baseUrl = RepairMethodsView$lambda$0(state).getBaseUrl();
            ComposerKt.sourceInformationMarkerStart(composer, -1759488668, "CC(remember):RepairMethodsView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(applicationDialog) | composer.changedInstance(repairMethodsViewModel) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RepairMethodsViewKt.RepairMethodsView$lambda$5$0$0$0$0$0(applicationDialog, repairMethodsViewModel, function0, (Exception) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RepairMethodsSideNavViewKt.RepairMethodsSideNavView(baseUrl, repairMethodsViewModel, (Function1) objRememberedValue, composer, 0);
            if (RepairMethodsView$lambda$0(state).getShouldShowLoadingCloud()) {
                composer.startReplaceGroup(1290639205);
                ComposerKt.sourceInformation(composer, "127@5295L28");
                FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1290719929);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (RepairMethodsView$lambda$0(state).getSelectedArticleUrl() != null) {
                composer.startReplaceGroup(1371571405);
                ComposerKt.sourceInformation(composer, "138@5770L6,145@6091L6,151@6336L728,134@5552L1512");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(300, 0, EasingKt.getLinearEasing(), 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1895412277, "CC(remember):RepairMethodsView.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(RepairMethodsViewKt.RepairMethodsView$lambda$5$0$1$0(((Integer) obj).intValue()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EnterTransition enterTransitionSlideInHorizontally = EnterExitTransitionKt.slideInHorizontally(tweenSpecTween$default, (Function1) objRememberedValue2);
                TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(300, 0, EasingKt.getLinearEasing(), 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1895402005, "CC(remember):RepairMethodsView.kt#9igjgp");
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(RepairMethodsViewKt.RepairMethodsView$lambda$5$0$2$0(((Integer) obj).intValue()));
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AnimatedVisibilityKt.AnimatedVisibility(true, modifierFillMaxWidth$default, enterTransitionSlideInHorizontally, EnterExitTransitionKt.slideOutHorizontally(tweenSpecTween$default2, (Function1) objRememberedValue3), (String) null, (Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1549229870, true, new Function3() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RepairMethodsViewKt.RepairMethodsView$lambda$5$0$3(function1, state, repairMethodsViewModel, applicationDialog, function0, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 196662, 16);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1373062877);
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
        }
        return Unit.INSTANCE;
    }
}
