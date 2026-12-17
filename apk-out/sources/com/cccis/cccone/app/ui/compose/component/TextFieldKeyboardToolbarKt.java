package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.IconKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowUpwardKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: TextFieldKeyboardToolbar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a7\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"TextFieldKeyboardToolbar", "", "modifier", "Landroidx/compose/ui/Modifier;", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "onSubmitText", "Lkotlin/Function1;", "", "TextFieldKeyboardToolbar-dmoMXtw", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TextFieldToolbar_Preview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TextFieldKeyboardToolbarKt {
    static final Unit TextFieldKeyboardToolbar_dmoMXtw$lambda$4(Modifier modifier, int i, Function1 function1, int i2, int i3, Composer composer, int i4) throws IOException {
        m10703TextFieldKeyboardToolbardmoMXtw(modifier, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit TextFieldToolbar_Preview$lambda$1(int i, Composer composer, int i2) throws IOException {
        TextFieldToolbar_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0167  */
    /* JADX WARN: Code duplicated, block: B:59:0x0173  */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:63:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:69:0x025d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0274  */
    /* JADX WARN: Code duplicated, block: B:74:0x027b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0285  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: TextFieldKeyboardToolbar-dmoMXtw, reason: not valid java name */
    public static final void m10703TextFieldKeyboardToolbardmoMXtw(Modifier modifier, int i, final Function1<? super String, Unit> onSubmitText, Composer composer, final int i2, final int i3) throws IOException {
        Modifier modifier2;
        int i4;
        int i5;
        boolean z;
        final int i6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier3;
        final int iM9089getTextPjHm6EE;
        Object objRememberedValue;
        final FocusRequester focusRequester;
        final BringIntoViewRequester BringIntoViewRequester;
        boolean zChangedInstance;
        Object objRememberedValue2;
        Function0<ComposeUiNode> constructor;
        String str;
        boolean zChanged;
        Object objRememberedValue3;
        int i7;
        Intrinsics.checkNotNullParameter(onSubmitText, "onSubmitText");
        Composer composerStartRestartGroup = composer.startRestartGroup(1459067504);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextFieldKeyboardToolbar)N(modifier,keyboardType:c#ui.text.input.KeyboardType,onSubmitText)40@1722L31,51@2093L202,44@1859L2294,98@4181L67,98@4158L90:TextFieldKeyboardToolbar.kt#odpykx");
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 == 0) {
            if ((i2 & 48) == 0) {
                i5 = i;
                i4 |= composerStartRestartGroup.changed(i5) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(onSubmitText)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i4 |= i7;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                i6 = i5;
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i9 != 0) {
                    iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
                } else {
                    iM9089getTextPjHm6EE = i5;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1459067504, i4, -1, "com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbar (TextFieldKeyboardToolbar.kt:39)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2004538511, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final MutableState mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusRequester = new FocusRequester();
                BringIntoViewRequester = BringIntoViewRequesterKt.BringIntoViewRequester();
                Modifier modifier4 = modifier3;
                Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(FocusableKt.focusable$default(PaddingKt.m2044padding3ABfNKs(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(modifier3, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(60.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(10.0f)), true, null, 2, null), BringIntoViewRequester);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2004550554, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(BringIntoViewRequester);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$1$0(BringIntoViewRequester, (FocusState) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(FocusEventModifierKt.onFocusEvent(modifierBringIntoViewRequester, (Function1) objRememberedValue2), focusRequester);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFocusRequester);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -890585598, "C70@2809L1328,61@2348L1799:TextFieldKeyboardToolbar.kt#odpykx");
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, iM9089getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 121, (DefaultConstructorMarker) null);
                int i10 = i4;
                long dividerGrey = ColorKt.getDividerGrey();
                long jColor = androidx.compose.ui.graphics.ColorKt.Color(4294638330L);
                if (KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                    str = "Input phone number";
                } else {
                    str = "Input text";
                }
                RoundedTextFieldKt.m10695RoundedTextFieldVkzZp88(mutableState, null, dividerGrey, jColor, iM9089getTextPjHm6EE, keyboardOptions, null, true, 1, str, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-349775725, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$2$0(iM9089getTextPjHm6EE, mutableState, onSubmitText, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i10 << 9) & 57344) | 113249670, 3072, 7234);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2004617235, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(focusRequester);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$3$0(focusRequester, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue3, composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i6 = iM9089getTextPjHm6EE;
                modifier2 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Modifier modifier5 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$4(modifier5, i6, onSubmitText, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        i5 = i;
        if ((i2 & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(onSubmitText)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i4 |= i7;
        }
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            i6 = i5;
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i9 != 0) {
                iM9089getTextPjHm6EE = KeyboardType.INSTANCE.m9089getTextPjHm6EE();
            } else {
                iM9089getTextPjHm6EE = i5;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1459067504, i4, -1, "com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbar (TextFieldKeyboardToolbar.kt:39)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2004538511, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusRequester = new FocusRequester();
            BringIntoViewRequester = BringIntoViewRequesterKt.BringIntoViewRequester();
            Modifier modifier6 = modifier3;
            Modifier modifierBringIntoViewRequester2 = BringIntoViewRequesterKt.bringIntoViewRequester(FocusableKt.focusable$default(PaddingKt.m2044padding3ABfNKs(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(modifier3, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(60.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(10.0f)), true, null, 2, null), BringIntoViewRequester);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2004550554, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(BringIntoViewRequester);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$1$0(BringIntoViewRequester, (FocusState) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$1$0(BringIntoViewRequester, (FocusState) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFocusRequester2 = FocusRequesterModifierKt.focusRequester(FocusEventModifierKt.onFocusEvent(modifierBringIntoViewRequester2, (Function1) objRememberedValue2), focusRequester);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFocusRequester2);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -890585598, "C70@2809L1328,61@2348L1799:TextFieldKeyboardToolbar.kt#odpykx");
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, false, iM9089getTextPjHm6EE, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 121, (DefaultConstructorMarker) null);
            int i11 = i4;
            long dividerGrey2 = ColorKt.getDividerGrey();
            long jColor2 = androidx.compose.ui.graphics.ColorKt.Color(4294638330L);
            if (KeyboardType.m9068equalsimpl0(iM9089getTextPjHm6EE, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
                str = "Input phone number";
            } else {
                str = "Input text";
            }
            RoundedTextFieldKt.m10695RoundedTextFieldVkzZp88(mutableState2, null, dividerGrey2, jColor2, iM9089getTextPjHm6EE, keyboardOptions2, null, true, 1, str, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-349775725, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$2$0(iM9089getTextPjHm6EE, mutableState2, onSubmitText, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i11 << 9) & 57344) | 113249670, 3072, 7234);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2004617235, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(focusRequester);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$3$0(focusRequester, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$3$0(focusRequester, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue3, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i6 = iM9089getTextPjHm6EE;
            modifier2 = modifier6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier7 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$4(modifier7, i6, onSubmitText, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextFieldKeyboardToolbar_dmoMXtw$lambda$1$0(BringIntoViewRequester bringIntoViewRequester, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isFocused()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1(bringIntoViewRequester, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextFieldKeyboardToolbar_dmoMXtw$lambda$2$0(final int i, final MutableState mutableState, final Function1 function1, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C87@3759L288,71@2827L1296:TextFieldKeyboardToolbar.kt#odpykx");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-349775725, i2, -1, "com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbar.<anonymous>.<anonymous> (TextFieldKeyboardToolbar.kt:71)");
            }
            ImageVector arrowUpward = ArrowUpwardKt.getArrowUpward(Icons.INSTANCE.getDefault());
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1454backgroundbw27NRU(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), Dp.m9424constructorimpl(30.0f)), (!(KeyboardType.m9068equalsimpl0(i, KeyboardType.INSTANCE.m9088getPhonePjHm6EE()) && ((String) mutableState.getValue()).length() == 10) && (KeyboardType.m9068equalsimpl0(i, KeyboardType.INSTANCE.m9088getPhonePjHm6EE()) || ((CharSequence) mutableState.getValue()).length() <= 0)) ? ColorKt.getDisabledGrey() : ColorKt.getPrimaryBlue(), RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f));
            boolean z = (KeyboardType.m9068equalsimpl0(i, KeyboardType.INSTANCE.m9088getPhonePjHm6EE()) && ((String) mutableState.getValue()).length() == 10) || (!KeyboardType.m9068equalsimpl0(i, KeyboardType.INSTANCE.m9088getPhonePjHm6EE()) && ((CharSequence) mutableState.getValue()).length() > 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1126991949, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
            boolean zChanged = composer.changed(i) | composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TextFieldKeyboardToolbarKt.TextFieldKeyboardToolbar_dmoMXtw$lambda$2$0$0$0(i, function1, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.m3074Iconww6aTOc(arrowUpward, "Send message", ClickableKt.m1490clickableoSLSa3U$default(modifierM2044padding3ABfNKs, z, null, null, null, (Function0) objRememberedValue, 14, null), jM6624getWhite0d7_KjU, composer, 3120, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextFieldKeyboardToolbar_dmoMXtw$lambda$2$0$0$0(int i, Function1 function1, MutableState mutableState) {
        if (KeyboardType.m9068equalsimpl0(i, KeyboardType.INSTANCE.m9088getPhonePjHm6EE())) {
            function1.invoke(RoundedTextFieldKt.formatToPhone((String) mutableState.getValue()));
        } else {
            function1.invoke(mutableState.getValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TextFieldKeyboardToolbar_dmoMXtw$lambda$3$0(FocusRequester focusRequester, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        FocusRequester.m6230requestFocus3ESFkO8$default(focusRequester, 0, 1, null);
        return new DisposableEffectResult() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar_dmoMXtw$lambda$3$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
            }
        };
    }

    public static final void TextFieldToolbar_Preview(Composer composer, final int i) throws IOException {
        Composer composerStartRestartGroup = composer.startRestartGroup(-767347549);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TextFieldToolbar_Preview)108@4336L2,108@4311L27:TextFieldKeyboardToolbar.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-767347549, i, -1, "com.cccis.cccone.app.ui.compose.component.TextFieldToolbar_Preview (TextFieldKeyboardToolbar.kt:107)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1313382309, "CC(remember):TextFieldKeyboardToolbar.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TextFieldKeyboardToolbarKt.TextFieldToolbar_Preview$lambda$0$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            m10703TextFieldKeyboardToolbardmoMXtw(null, 0, (Function1) objRememberedValue, composerStartRestartGroup, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextFieldKeyboardToolbarKt.TextFieldToolbar_Preview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextFieldToolbar_Preview$lambda$0$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
