package com.cccis.cccone.views.myAccount.view.edit;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.ButtonColors;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonElevation;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EditMyAccountView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\n\u001a\u001d\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001b\u0010\f\u001a\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"EditMyAccountView", "", "viewModel", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "delegate", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;", "(Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;Landroidx/compose/runtime/Composer;I)V", "EditAccountContent", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/foundation/layout/PaddingValues;Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;Landroidx/compose/runtime/Composer;I)V", "EditAccountSaveButton", "EditMyAccountTopBar", "onBackPressed", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Preview_EditAccountTopBar", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EditMyAccountViewKt {
    static final Unit EditAccountContent$lambda$2(PaddingValues paddingValues, MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate, int i, Composer composer, int i2) {
        EditAccountContent(paddingValues, myAccountEditViewModel, editMyAccountDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EditAccountSaveButton$lambda$1(MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate, int i, Composer composer, int i2) {
        EditAccountSaveButton(myAccountEditViewModel, editMyAccountDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EditMyAccountTopBar$lambda$1(Function0 function0, int i, Composer composer, int i2) {
        EditMyAccountTopBar(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EditMyAccountView$lambda$4(MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate, int i, Composer composer, int i2) {
        EditMyAccountView(myAccountEditViewModel, editMyAccountDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_EditAccountTopBar$lambda$1(int i, Composer composer, int i2) {
        Preview_EditAccountTopBar(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EditMyAccountView(final MyAccountEditViewModel viewModel, final EditMyAccountDelegate delegate, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(781822316);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EditMyAccountView)N(viewModel,delegate)72@3202L24,73@3258L7,74@3307L7,76@3385L87,76@3320L152,84@3548L174,90@3741L62,91@3810L59,82@3478L391:EditMyAccountView.kt#ro58a1");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        boolean z = false;
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(781822316, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountView (EditMyAccountView.kt:71)");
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
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -288021725, "CC(remember):EditMyAccountView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope);
            if ((i2 & 112) == 32 || ((i2 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) {
                z = true;
            }
            boolean z2 = zChangedInstance | z;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditMyAccountViewKt.EditMyAccountView$lambda$0$0(coroutineScope, delegate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue2, composerStartRestartGroup, 6, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -288016422, "CC(remember):EditMyAccountView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            EditMyAccountViewKt$EditMyAccountView$2$1 editMyAccountViewKt$EditMyAccountView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || editMyAccountViewKt$EditMyAccountView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                editMyAccountViewKt$EditMyAccountView$2$1RememberedValue = new EditMyAccountViewKt$EditMyAccountView$2$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(editMyAccountViewKt$EditMyAccountView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ScaffoldKt.m3138Scaffold27mzLpw(SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) editMyAccountViewKt$EditMyAccountView$2$1RememberedValue), null, ComposableLambdaKt.rememberComposableLambda(792593415, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountViewKt.EditMyAccountView$lambda$2(delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(2079473902, true, new Function3() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EditMyAccountViewKt.EditMyAccountView$lambda$3(viewModel, delegate, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 12582912, 131066);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountViewKt.EditMyAccountView$lambda$4(viewModel, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditMyAccountView$lambda$0$0(CoroutineScope coroutineScope, EditMyAccountDelegate editMyAccountDelegate) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new EditMyAccountViewKt$EditMyAccountView$1$1$1(editMyAccountDelegate, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit EditMyAccountView$lambda$2(final EditMyAccountDelegate editMyAccountDelegate, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@3763L38,90@3743L58:EditMyAccountView.kt#ro58a1");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(792593415, i, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountView.<anonymous> (EditMyAccountView.kt:90)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1473061165, "CC(remember):EditMyAccountView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(editMyAccountDelegate);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditMyAccountViewKt.EditMyAccountView$lambda$2$0$0(editMyAccountDelegate);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EditMyAccountTopBar((Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditMyAccountView$lambda$2$0$0(EditMyAccountDelegate editMyAccountDelegate) {
        editMyAccountDelegate.onClosed(false);
        return Unit.INSTANCE;
    }

    static final Unit EditMyAccountView$lambda$3(MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate, PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)92@3820L43:EditMyAccountView.kt#ro58a1");
        if ((i & 6) == 0) {
            i |= composer.changed(it) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2079473902, i, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountView.<anonymous> (EditMyAccountView.kt:92)");
            }
            EditAccountContent(it, myAccountEditViewModel, editMyAccountDelegate, composer, i & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void EditAccountContent(final PaddingValues paddingValues, final MyAccountEditViewModel viewModel, final EditMyAccountDelegate delegate, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(1380175471);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EditAccountContent)N(paddingValues,viewModel,delegate)103@4045L21,104@4100L3,104@4127L7,110@4290L7,106@4141L517:EditMyAccountView.kt#ro58a1");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(paddingValues) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1380175471, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.EditAccountContent (EditMyAccountView.kt:102)");
            }
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            WindowInsets ime = WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int bottom = ime.getBottom((Density) objConsume);
            Modifier.Companion companion = Modifier.INSTANCE;
            float top = paddingValues.getTop();
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(PaddingKt.m2048paddingqDBjuR0$default(companion, 0.0f, top, 0.0f, ((Density) objConsume2).mo1628toDpu2uoSUM(bottom), 5, null), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), scrollStateRememberScrollState, false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 30118169, "C116@4455L44,117@4508L43,118@4560L41,119@4610L42:EditMyAccountView.kt#ro58a1");
            int i3 = (i2 >> 3) & 126;
            EditPersonalInfoViewKt.PersonalInformationForm(viewModel, delegate, composerStartRestartGroup, i3);
            EditContactInfoViewKt.ContactInformationForm(viewModel, delegate, composerStartRestartGroup, i3);
            EditEmergencyContactViewKt.EmergencyContactForm(viewModel, delegate, composerStartRestartGroup, i3);
            EditAccountSaveButton(viewModel, delegate, composerStartRestartGroup, i3);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountViewKt.EditAccountContent$lambda$2(paddingValues, viewModel, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void EditAccountSaveButton(final MyAccountEditViewModel viewModel, final EditMyAccountDelegate delegate, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1301162058);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EditAccountSaveButton)N(viewModel,delegate)131@4857L105,135@4999L34,140@5215L226,129@4785L725:EditMyAccountView.kt#ro58a1");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        boolean z = false;
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1301162058, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.EditAccountSaveButton (EditMyAccountView.kt:128)");
            }
            Shape rectangleShape = RectangleShapeKt.getRectangleShape();
            int i3 = i2;
            ButtonColors buttonColorsM2952buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2952buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
            ButtonElevation buttonElevationM2953elevationR_JCAzs = ButtonDefaults.INSTANCE.m2953elevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(PaddingKt.m2047paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(25.0f), Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(25.0f), Dp.m9424constructorimpl(50.0f)), Dp.m9424constructorimpl(40.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -581237096, "CC(remember):EditMyAccountView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            if ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) {
                z = true;
            }
            boolean z2 = zChangedInstance | z;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditMyAccountViewKt.EditAccountSaveButton$lambda$0$0(viewModel, delegate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue, modifierM2076height3ABfNKs, false, null, buttonElevationM2953elevationR_JCAzs, rectangleShape, null, buttonColorsM2952buttonColorsro_MJ88, null, ComposableSingletons$EditMyAccountViewKt.INSTANCE.getLambda$91462086$androidApp(), composerStartRestartGroup, 805503024, 332);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountViewKt.EditAccountSaveButton$lambda$1(viewModel, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditAccountSaveButton$lambda$0$0(MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate) {
        if (myAccountEditViewModel.validate()) {
            EditMyAccountDelegate.tryUpdateEmployeeInfo$default(editMyAccountDelegate, false, 1, null);
        } else {
            myAccountEditViewModel.trackValidateError();
            editMyAccountDelegate.onInvalidRequest();
        }
        return Unit.INSTANCE;
    }

    private static final void EditMyAccountTopBar(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(599700640);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EditMyAccountTopBar)N(onBackPressed)168@6002L392,156@5597L904:EditMyAccountView.kt#ro58a1");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(599700640, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountTopBar (EditMyAccountView.kt:155)");
            }
            AppBarKt.m2920TopAppBarxWeB9s(ComposableSingletons$EditMyAccountViewKt.INSTANCE.getLambda$2011366492$androidApp(), null, ComposableLambdaKt.rememberComposableLambda(1426594842, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountViewKt.EditMyAccountTopBar$lambda$0(function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), Dp.m9424constructorimpl(0.0f), composerStartRestartGroup, 1794438, 10);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountViewKt.EditMyAccountTopBar$lambda$1(function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit EditMyAccountTopBar$lambda$0(final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C169@6037L47,169@6016L368:EditMyAccountView.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1426594842, i, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountTopBar.<anonymous> (EditMyAccountView.kt:169)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 863076905, "CC(remember):EditMyAccountView.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditMyAccountViewKt.EditMyAccountTopBar$lambda$0$0$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, ComposableSingletons$EditMyAccountViewKt.INSTANCE.m11096getLambda$914330370$androidApp(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditMyAccountTopBar$lambda$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void Preview_EditAccountTopBar(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1211113205);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_EditAccountTopBar)190@6585L2,190@6565L22:EditMyAccountView.kt#ro58a1");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1211113205, i, -1, "com.cccis.cccone.views.myAccount.view.edit.Preview_EditAccountTopBar (EditMyAccountView.kt:189)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -56345353, "CC(remember):EditMyAccountView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EditMyAccountTopBar((Function0) objRememberedValue, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountViewKt.Preview_EditAccountTopBar$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
