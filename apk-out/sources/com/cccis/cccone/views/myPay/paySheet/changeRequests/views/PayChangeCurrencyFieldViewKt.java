package com.cccis.cccone.views.myPay.paySheet.changeRequests.views;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestAmountFieldVM;
import com.google.firebase.perf.util.Constants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PayChangeCurrencyFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"PayChangeCurrencyFieldView", "", "modifier", "Landroidx/compose/ui/Modifier;", "vm", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestAmountFieldVM;", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestAmountFieldVM;Landroidx/compose/runtime/Composer;II)V", "androidApp", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "text", "", "input", "textFieldValueState", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PayChangeCurrencyFieldViewKt {
    static final Unit PayChangeCurrencyFieldView$lambda$14(Modifier modifier, PayChangeRequestAmountFieldVM payChangeRequestAmountFieldVM, int i, int i2, Composer composer, int i3) {
        PayChangeCurrencyFieldView(modifier, payChangeRequestAmountFieldVM, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v9, types: [T, java.lang.String] */
    public static final void PayChangeCurrencyFieldView(Modifier modifier, final PayChangeRequestAmountFieldVM vm, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer composer2;
        State state;
        State state2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1191796273);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PayChangeCurrencyFieldView)N(modifier,vm)35@1530L29,36@1598L16,37@1655L16,38@1710L16,39@1755L16,40@1789L31,41@1862L7,43@1896L176,43@1875L197,53@2099L46,54@2177L315,72@2721L3085,65@2498L3314:PayChangeCurrencyFieldView.kt#waqws");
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
            i3 |= composerStartRestartGroup.changedInstance(vm) ? 32 : 16;
        }
        int i5 = i3;
        if (!composerStartRestartGroup.shouldExecute((i5 & 19) != 18, i5 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1191796273, i5, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeCurrencyFieldView (PayChangeCurrencyFieldView.kt:34)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1440053996, "CC(remember):PayChangeCurrencyFieldView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.isEnabledFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.isReadOnlyFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.isFocusedFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(vm.getTextFlow(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1440062286, "CC(remember):PayChangeCurrencyFieldView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume;
            String strPayChangeCurrencyFieldView$lambda$4 = PayChangeCurrencyFieldView$lambda$4(stateCollectAsState4);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1440065855, "CC(remember):PayChangeCurrencyFieldView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState4) | composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(focusManager);
            PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1 payChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || payChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                state = stateCollectAsState4;
                state2 = stateCollectAsState3;
                payChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1RememberedValue = new PayChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1(focusManager, state, mutableState, state2, null);
                composerStartRestartGroup.updateRememberedValue(payChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1RememberedValue);
            } else {
                state2 = stateCollectAsState3;
                state = stateCollectAsState4;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(strPayChangeCurrencyFieldView$lambda$4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) payChangeCurrencyFieldViewKt$PayChangeCurrencyFieldView$1$1RememberedValue, composerStartRestartGroup, 0);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String strPayChangeCurrencyFieldView$lambda$6 = PayChangeCurrencyFieldView$lambda$6(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1440072221, "CC(remember):PayChangeCurrencyFieldView.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(strPayChangeCurrencyFieldView$lambda$6);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = vm.formatToCurrency(PayChangeCurrencyFieldView$lambda$6(mutableState));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            objectRef.element = (String) objRememberedValue3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1440074986, "CC(remember):PayChangeCurrencyFieldView.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue((String) objectRef.element, ((CharSequence) objectRef.element).length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : TextRangeKt.TextRange(((String) objectRef.element).length(), ((String) objectRef.element).length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifier4 = modifier3;
            final State state3 = state;
            final State state4 = state2;
            composer2 = composerStartRestartGroup;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier4, 0.0f, null, vm.getLabel(), null, null, PayChangeCurrencyFieldView$lambda$1(stateCollectAsState), PayChangeCurrencyFieldView$lambda$2(stateCollectAsState2), PayChangeCurrencyFieldView$lambda$3(state2), false, null, 0L, 0L, null, null, true, ComposableLambdaKt.rememberComposableLambda(-1539016864, true, new Function3() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeCurrencyFieldViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView$lambda$13(vm, focusRequester, state4, state3, objectRef, mutableState2, mutableState, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, composer2, i5 & 14, 1769472, 425526);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeCurrencyFieldViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView$lambda$14(modifier2, vm, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String PayChangeCurrencyFieldView$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final TextFieldValue PayChangeCurrencyFieldView$lambda$11(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    static final Unit PayChangeCurrencyFieldView$lambda$13(final PayChangeRequestAmountFieldVM payChangeRequestAmountFieldVM, FocusRequester focusRequester, State state, State state2, final Ref.ObjectRef objectRef, final MutableState mutableState, final MutableState mutableState2, Dp dp, Composer composer, int i) {
        float f;
        Object obj;
        int i2;
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp)73@2735L3061:PayChangeCurrencyFieldView.kt#waqws");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1539016864, i, -1, "com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeCurrencyFieldView.<anonymous> (PayChangeCurrencyFieldView.kt:73)");
            }
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(38.0f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2076height3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1415238308, "C120@5068L696,94@3605L2177:PayChangeCurrencyFieldView.kt#waqws");
            if (!PayChangeCurrencyFieldView$lambda$3(state)) {
                composer.startReplaceGroup(-1415270394);
                ComposerKt.sourceInformation(composer, "80@2959L610");
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(8.0f), 0.0f, 2, null);
                String placeholder = (Intrinsics.areEqual(PayChangeCurrencyFieldView$lambda$4(state2), "$0.00") || StringsKt.isBlank(PayChangeCurrencyFieldView$lambda$4(state2))) ? payChangeRequestAmountFieldVM.getPlaceholder() : PayChangeCurrencyFieldView$lambda$4(state2);
                long sp = TextUnitKt.getSp(15);
                if (Intrinsics.areEqual(PayChangeCurrencyFieldView$lambda$4(state2), "$0.00") || StringsKt.isBlank(PayChangeCurrencyFieldView$lambda$4(state2))) {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), payChangeRequestAmountFieldVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getPrimaryText(), payChangeRequestAmountFieldVM.getIsEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                obj = null;
                i2 = 1;
                f = 0.0f;
                TextKt.m4297TextNvy7gAk(placeholder, modifierM2046paddingVpY3zN4$default, jM6586copywmQWz5c$default, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24624, 0, 262120);
                composer.endReplaceGroup();
            } else {
                f = 0.0f;
                obj = null;
                i2 = 1;
                composer.startReplaceGroup(-1414666328);
                composer.endReplaceGroup();
            }
            CCCTextFieldKt.CCCTextField(PayChangeCurrencyFieldView$lambda$3(state) ? PayChangeCurrencyFieldView$lambda$11(mutableState) : new TextFieldValue("", 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeCurrencyFieldViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView$lambda$13$0$1(objectRef, payChangeRequestAmountFieldVM, mutableState2, mutableState, (TextFieldValue) obj2);
                }
            }, FocusChangedModifierKt.onFocusChanged(FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i2, obj), Dp.m9424constructorimpl(38.0f)), focusRequester), new Function1() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.views.PayChangeCurrencyFieldViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PayChangeCurrencyFieldViewKt.PayChangeCurrencyFieldView$lambda$13$0$0(payChangeRequestAmountFieldVM, objectRef, mutableState, (FocusState) obj2);
                }
            }), false, false, false, new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), null, null, null, null, null, null, null, false, null, new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9085getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), null, true, 0, 0, true, false, null, null, null, null, TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, ColorKt.getLightText(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), 0L, new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 115040640, 3510, 0, 0, 3072, 2147467787, 4095), composer, 1572864, 102236160, 48, 131792824);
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
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit PayChangeCurrencyFieldView$lambda$13$0$0(PayChangeRequestAmountFieldVM payChangeRequestAmountFieldVM, Ref.ObjectRef objectRef, MutableState mutableState, FocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        payChangeRequestAmountFieldVM.setFocused(focusState.isFocused());
        if (focusState.isFocused()) {
            mutableState.setValue(TextFieldValue.m9093copy3r_uNRQ$default(PayChangeCurrencyFieldView$lambda$11(mutableState), (String) objectRef.element, TextRangeKt.TextRange(((String) objectRef.element).length(), ((String) objectRef.element).length()), (TextRange) null, 4, (Object) null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.String] */
    public static final Unit PayChangeCurrencyFieldView$lambda$13$0$1(Ref.ObjectRef objectRef, PayChangeRequestAmountFieldVM payChangeRequestAmountFieldVM, MutableState mutableState, MutableState mutableState2, TextFieldValue newValue) throws IOException {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        String text = newValue.getText();
        StringBuilder sb = new StringBuilder();
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = text.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        mutableState.setValue(sb.toString());
        objectRef.element = payChangeRequestAmountFieldVM.formatToCurrency(PayChangeCurrencyFieldView$lambda$6(mutableState));
        mutableState2.setValue(TextFieldValue.m9093copy3r_uNRQ$default(PayChangeCurrencyFieldView$lambda$11(mutableState2), (String) objectRef.element, TextRangeKt.TextRange(((String) objectRef.element).length(), ((String) objectRef.element).length()), (TextRange) null, 4, (Object) null));
        return Unit.INSTANCE;
    }

    private static final boolean PayChangeCurrencyFieldView$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean PayChangeCurrencyFieldView$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PayChangeCurrencyFieldView$lambda$3(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PayChangeCurrencyFieldView$lambda$4(State<String> state) {
        return state.getValue();
    }
}
