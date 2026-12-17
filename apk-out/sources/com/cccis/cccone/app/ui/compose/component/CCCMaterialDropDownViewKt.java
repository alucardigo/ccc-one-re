package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.framework.ui.R;
import com.google.zxing.pdf417.PDF417Common;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCMaterialDropDownView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u007f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a+\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\nX\u008a\u0084\u0002"}, d2 = {"CCCMaterialDropDownView", "", "modifier", "Landroidx/compose/ui/Modifier;", "label", "", "value", "onTextChange", "Lkotlin/Function1;", "isError", "", "supportingText", "isRequired", "shouldEnable", "onClicked", "Lkotlin/Function0;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "dropDownTextColor", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "enabled", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "Preview_CCCMaterialDropDown", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "isFocused", "focused"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCMaterialDropDownViewKt {
    static final Unit CCCMaterialDropDownView$lambda$4(Modifier modifier, String str, String str2, Function1 function1, boolean z, String str3, boolean z2, boolean z3, Function0 function0, MutableInteractionSource mutableInteractionSource, int i, int i2, Composer composer, int i3) {
        CCCMaterialDropDownView(modifier, str, str2, function1, z, str3, z2, z3, function0, mutableInteractionSource, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_CCCMaterialDropDown$lambda$1(int i, Composer composer, int i2) {
        Preview_CCCMaterialDropDown(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0140  */
    /* JADX WARN: Code duplicated, block: B:105:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x014b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0150  */
    /* JADX WARN: Code duplicated, block: B:109:0x0153  */
    /* JADX WARN: Code duplicated, block: B:111:0x0156  */
    /* JADX WARN: Code duplicated, block: B:112:0x0159  */
    /* JADX WARN: Code duplicated, block: B:114:0x015c  */
    /* JADX WARN: Code duplicated, block: B:115:0x015e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0161  */
    /* JADX WARN: Code duplicated, block: B:118:0x0164  */
    /* JADX WARN: Code duplicated, block: B:120:0x0168  */
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0170  */
    /* JADX WARN: Code duplicated, block: B:126:0x0182  */
    /* JADX WARN: Code duplicated, block: B:128:0x0191  */
    /* JADX WARN: Code duplicated, block: B:131:0x0199  */
    /* JADX WARN: Code duplicated, block: B:135:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:148:0x0316  */
    /* JADX WARN: Code duplicated, block: B:150:0x0360  */
    /* JADX WARN: Code duplicated, block: B:153:0x036c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0370  */
    /* JADX WARN: Code duplicated, block: B:157:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:160:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:161:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:164:0x0561  */
    /* JADX WARN: Code duplicated, block: B:165:0x0566  */
    /* JADX WARN: Code duplicated, block: B:167:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:169:0x0645  */
    /* JADX WARN: Code duplicated, block: B:171:0x066a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0672  */
    /* JADX WARN: Code duplicated, block: B:178:0x067e  */
    /* JADX WARN: Code duplicated, block: B:180:0x069f  */
    /* JADX WARN: Code duplicated, block: B:183:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:185:0x0709  */
    /* JADX WARN: Code duplicated, block: B:188:0x071f  */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100  */
    /* JADX WARN: Code duplicated, block: B:85:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:91:0x0115  */
    /* JADX WARN: Code duplicated, block: B:93:0x0119  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Code duplicated, block: B:96:0x0126  */
    public static final void CCCMaterialDropDownView(Modifier modifier, final String label, final String value, final Function1<? super String, Unit> onTextChange, boolean z, String str, boolean z2, boolean z3, Function0<Unit> function0, MutableInteractionSource mutableInteractionSource, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final boolean z4;
        int i4;
        String str2;
        int i5;
        int i6;
        boolean z5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z6;
        final Function0<Unit> function1;
        final MutableInteractionSource mutableInteractionSource2;
        Composer composer2;
        final Modifier modifier3;
        final boolean z7;
        final String str3;
        final boolean z8;
        final boolean z9;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        final String str4;
        final boolean z10;
        boolean z11;
        Function0<Unit> function2;
        MutableInteractionSource mutableInteractionSource3;
        final State<Boolean> stateCollectIsFocusedAsState;
        long jM8877getColor0d7_KjU;
        Object objRememberedValue;
        TextStyle textStyleMerge;
        Function0<Unit> function3;
        Function0<ComposeUiNode> constructor;
        int i14;
        BoxScopeInstance boxScopeInstance;
        Modifier modifier4;
        final String str5;
        final boolean z12;
        BoxScopeInstance boxScopeInstance2;
        int i15;
        boolean z13;
        boolean z14;
        boolean z15;
        Composer composer3;
        final Function0<Unit> function4;
        Modifier modifierMatchParentSize;
        Object objRememberedValue2;
        Function0<ComposeUiNode> constructor2;
        boolean z16;
        Function0<ComposeUiNode> constructor3;
        long midGrey;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onTextChange, "onTextChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(270137215);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCMaterialDropDownView)N(modifier,label,value,onTextChange,isError,supportingText,isRequired,shouldEnable,onClicked,interactionSource)54@2270L39,56@2353L25,57@2414L7,63@2652L7,65@2701L3595:CCCMaterialDropDownView.kt#odpykx");
        int i16 = i2 & 1;
        if (i16 != 0) {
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
            i3 |= composerStartRestartGroup.changed(label) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(value) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onTextChange) ? 2048 : 1024;
        }
        int i17 = i2 & 16;
        if (i17 == 0) {
            if ((i & 24576) == 0) {
                z4 = z;
                i3 |= composerStartRestartGroup.changed(z4) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    str2 = str;
                    if (composerStartRestartGroup.changed(str2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    if ((1572864 & i) == 0) {
                        z5 = z2;
                        if (composerStartRestartGroup.changed(z5)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 128;
                    if (i8 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 256;
                    if (i10 != 0) {
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(function0)) {
                                i11 = 67108864;
                            } else {
                                i11 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i3 |= i11;
                        }
                        i12 = i2 & 512;
                        if (i12 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                    i13 = GroupFlagsKt.HasMovableContentFlag;
                                } else {
                                    i13 = 268435456;
                                }
                                i3 |= i13;
                            }
                            if ((i3 & 306783379) != 306783378) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                                if (i16 != 0) {
                                    companion = Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i17 != 0) {
                                    z4 = false;
                                }
                                if (i4 != 0) {
                                    str4 = "";
                                } else {
                                    str4 = str2;
                                }
                                if (i6 != 0) {
                                    z10 = false;
                                } else {
                                    z10 = z5;
                                }
                                if (i8 != 0) {
                                    z11 = true;
                                } else {
                                    z11 = z3;
                                }
                                if (i10 != 0) {
                                    function2 = null;
                                } else {
                                    function2 = function0;
                                }
                                if (i12 != 0) {
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                                } else {
                                    mutableInteractionSource3 = mutableInteractionSource;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                                }
                                stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                                composerStartRestartGroup.startReplaceGroup(1903842453);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                                ProvidableCompositionLocal<TextStyle> localTextStyle = TextKt.getLocalTextStyle();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume = composerStartRestartGroup.consume(localTextStyle);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                jM8877getColor0d7_KjU = ((TextStyle) objConsume).m8877getColor0d7_KjU();
                                if (jM8877getColor0d7_KjU == 16) {
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                                }
                                long j = jM8877getColor0d7_KjU;
                                composerStartRestartGroup.endReplaceGroup();
                                ProvidableCompositionLocal<TextStyle> localTextStyle2 = TextKt.getLocalTextStyle();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object objConsume2 = composerStartRestartGroup.consume(localTextStyle2);
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                textStyleMerge = ((TextStyle) objConsume2).merge(new TextStyle(j, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                                Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                function3 = function2;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                i14 = i3;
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
                                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                boxScopeInstance = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                                if (z11) {
                                    composerStartRestartGroup.startReplaceGroup(-273079270);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                                    modifier4 = companion;
                                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composerStartRestartGroup.startReusableNode();
                                    if (composerStartRestartGroup.getInserting()) {
                                        composerStartRestartGroup.createNode(constructor2);
                                    } else {
                                        composerStartRestartGroup.useNode();
                                    }
                                    Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                    Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                    Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                    Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                                    int i18 = i14 >> 6;
                                    z16 = z4;
                                    i15 = i14;
                                    str5 = str4;
                                    z12 = z10;
                                    boxScopeInstance2 = boxScopeInstance;
                                    CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i18 & 14) | 12610944 | (i18 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                    composer3 = composerStartRestartGroup;
                                    Modifier modifierMatchParentSize2 = boxScopeInstance3.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                                    Alignment bottomEnd = Alignment.INSTANCE.getBottomEnd();
                                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd, false);
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize2);
                                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                                    Modifier modifierM2092sizeVpY3zN4 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                                    Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                                    if (z16) {
                                        midGrey = ColorKt.getRed();
                                    } else {
                                        midGrey = ColorKt.getMidGrey();
                                    }
                                    z13 = false;
                                    IconKt.m3744Iconww6aTOc(painterPainterResource, label, modifierM2092sizeVpY3zN4, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endReplaceGroup();
                                    z15 = z16;
                                    z14 = true;
                                } else {
                                    modifier4 = companion;
                                    str5 = str4;
                                    z12 = z10;
                                    boxScopeInstance2 = boxScopeInstance;
                                    final boolean z17 = z4;
                                    i15 = i14;
                                    z13 = false;
                                    composerStartRestartGroup.startReplaceGroup(-271021831);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                                    int i19 = i15 >> 6;
                                    z14 = true;
                                    CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z17, str5, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    }, composerStartRestartGroup, 54), z17, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i19 & 112) | (i19 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                    z15 = z17;
                                    composer3 = composerStartRestartGroup;
                                    composer3.endReplaceGroup();
                                }
                                if (z11) {
                                    composer3.startReplaceGroup(822581450);
                                    ComposerKt.sourceInformation(composer3, "149@6172L59");
                                    Modifier modifierMatchParentSize3 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                                    ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                    if ((i15 & 234881024) == 67108864) {
                                        z13 = z14;
                                    }
                                    objRememberedValue2 = composer3.rememberedValue();
                                    if (!z13 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        function4 = function3;
                                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                            }
                                        };
                                        composer3.updateRememberedValue(objRememberedValue2);
                                    } else {
                                        function4 = function3;
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize3, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                                    composer3.endReplaceGroup();
                                } else {
                                    function4 = function3;
                                    composer3.startReplaceGroup(822584630);
                                    composer3.endReplaceGroup();
                                    modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                                }
                                TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                function1 = function4;
                                composer2 = composer3;
                                z9 = z11;
                                mutableInteractionSource2 = mutableInteractionSource3;
                                modifier3 = modifier4;
                                z8 = z12;
                                str3 = str5;
                                z7 = z15;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                function1 = function0;
                                mutableInteractionSource2 = mutableInteractionSource;
                                composer2 = composerStartRestartGroup;
                                modifier3 = modifier2;
                                z7 = z4;
                                str3 = str2;
                                z8 = z5;
                                z9 = z3;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i3 |= 805306368;
                        if ((i3 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            if (i16 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i17 != 0) {
                                z4 = false;
                            }
                            if (i4 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i6 != 0) {
                                z10 = false;
                            } else {
                                z10 = z5;
                            }
                            if (i8 != 0) {
                                z11 = true;
                            } else {
                                z11 = z3;
                            }
                            if (i10 != 0) {
                                function2 = null;
                            } else {
                                function2 = function0;
                            }
                            if (i12 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                            }
                            stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                            composerStartRestartGroup.startReplaceGroup(1903842453);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                            ProvidableCompositionLocal<TextStyle> localTextStyle3 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume3 = composerStartRestartGroup.consume(localTextStyle3);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = ((TextStyle) objConsume3).m8877getColor0d7_KjU();
                            if (jM8877getColor0d7_KjU == 16) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                            }
                            long j2 = jM8877getColor0d7_KjU;
                            composerStartRestartGroup.endReplaceGroup();
                            ProvidableCompositionLocal<TextStyle> localTextStyle4 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume4 = composerStartRestartGroup.consume(localTextStyle4);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            textStyleMerge = ((TextStyle) objConsume4).merge(new TextStyle(j2, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                            Modifier modifierWrapContentSize$default2 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            function3 = function2;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default2);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            i14 = i3;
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
                            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                            if (z11) {
                                composerStartRestartGroup.startReplaceGroup(-273079270);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                                modifier4 = companion;
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor2);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                                int i110 = i14 >> 6;
                                z16 = z4;
                                i15 = i14;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i110 & 14) | 12610944 | (i110 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                composer3 = composerStartRestartGroup;
                                Modifier modifierMatchParentSize4 = boxScopeInstance5.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance5.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                                Alignment bottomEnd2 = Alignment.INSTANCE.getBottomEnd();
                                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd2, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize4);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                                Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer3);
                                Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                                Modifier modifierM2092sizeVpY3zN5 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                                Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                                if (z16) {
                                    midGrey = ColorKt.getRed();
                                } else {
                                    midGrey = ColorKt.getMidGrey();
                                }
                                z13 = false;
                                IconKt.m3744Iconww6aTOc(painterPainterResource2, label, modifierM2092sizeVpY3zN5, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                                z15 = z16;
                                z14 = true;
                            } else {
                                modifier4 = companion;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                final boolean z18 = z4;
                                i15 = i14;
                                z13 = false;
                                composerStartRestartGroup.startReplaceGroup(-271021831);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                                int i111 = i15 >> 6;
                                z14 = true;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z18, str5, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z18, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111 & 112) | (i111 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                z15 = z18;
                                composer3 = composerStartRestartGroup;
                                composer3.endReplaceGroup();
                            }
                            if (z11) {
                                composer3.startReplaceGroup(822581450);
                                ComposerKt.sourceInformation(composer3, "149@6172L59");
                                Modifier modifierMatchParentSize5 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                                ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                if ((i15 & 234881024) == 67108864) {
                                    z13 = z14;
                                }
                                objRememberedValue2 = composer3.rememberedValue();
                                if (z13) {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                } else {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize5, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                                composer3.endReplaceGroup();
                            } else {
                                function4 = function3;
                                composer3.startReplaceGroup(822584630);
                                composer3.endReplaceGroup();
                                modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            }
                            TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function1 = function4;
                            composer2 = composer3;
                            z9 = z11;
                            mutableInteractionSource2 = mutableInteractionSource3;
                            modifier3 = modifier4;
                            z8 = z12;
                            str3 = str5;
                            z7 = z15;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            function1 = function0;
                            mutableInteractionSource2 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            z7 = z4;
                            str3 = str2;
                            z8 = z5;
                            z9 = z3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 100663296;
                    i12 = i2 & 512;
                    if (i12 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i13 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i13 = 268435456;
                            }
                            i3 |= i13;
                        }
                        if ((i3 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            if (i16 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i17 != 0) {
                                z4 = false;
                            }
                            if (i4 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i6 != 0) {
                                z10 = false;
                            } else {
                                z10 = z5;
                            }
                            if (i8 != 0) {
                                z11 = true;
                            } else {
                                z11 = z3;
                            }
                            if (i10 != 0) {
                                function2 = null;
                            } else {
                                function2 = function0;
                            }
                            if (i12 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                            }
                            stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                            composerStartRestartGroup.startReplaceGroup(1903842453);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                            ProvidableCompositionLocal<TextStyle> localTextStyle5 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume5 = composerStartRestartGroup.consume(localTextStyle5);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = ((TextStyle) objConsume5).m8877getColor0d7_KjU();
                            if (jM8877getColor0d7_KjU == 16) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                            }
                            long j3 = jM8877getColor0d7_KjU;
                            composerStartRestartGroup.endReplaceGroup();
                            ProvidableCompositionLocal<TextStyle> localTextStyle6 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume6 = composerStartRestartGroup.consume(localTextStyle6);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            textStyleMerge = ((TextStyle) objConsume6).merge(new TextStyle(j3, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                            Modifier modifierWrapContentSize$default3 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            function3 = function2;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default3);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            i14 = i3;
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
                            Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                            if (z11) {
                                composerStartRestartGroup.startReplaceGroup(-273079270);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                                modifier4 = companion;
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor2);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                                int i112 = i14 >> 6;
                                z16 = z4;
                                i15 = i14;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i112 & 14) | 12610944 | (i112 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                composer3 = composerStartRestartGroup;
                                Modifier modifierMatchParentSize6 = boxScopeInstance7.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance7.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                                Alignment bottomEnd3 = Alignment.INSTANCE.getBottomEnd();
                                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd3, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize6);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                                Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composer3);
                                Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                                Modifier modifierM2092sizeVpY3zN6 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                                Painter painterPainterResource3 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                                if (z16) {
                                    midGrey = ColorKt.getRed();
                                } else {
                                    midGrey = ColorKt.getMidGrey();
                                }
                                z13 = false;
                                IconKt.m3744Iconww6aTOc(painterPainterResource3, label, modifierM2092sizeVpY3zN6, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                                z15 = z16;
                                z14 = true;
                            } else {
                                modifier4 = companion;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                final boolean z19 = z4;
                                i15 = i14;
                                z13 = false;
                                composerStartRestartGroup.startReplaceGroup(-271021831);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                                int i113 = i15 >> 6;
                                z14 = true;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z19, str5, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z19, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i113 & 112) | (i113 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                z15 = z19;
                                composer3 = composerStartRestartGroup;
                                composer3.endReplaceGroup();
                            }
                            if (z11) {
                                composer3.startReplaceGroup(822581450);
                                ComposerKt.sourceInformation(composer3, "149@6172L59");
                                Modifier modifierMatchParentSize7 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                                ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                if ((i15 & 234881024) == 67108864) {
                                    z13 = z14;
                                }
                                objRememberedValue2 = composer3.rememberedValue();
                                if (z13) {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                } else {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize7, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                                composer3.endReplaceGroup();
                            } else {
                                function4 = function3;
                                composer3.startReplaceGroup(822584630);
                                composer3.endReplaceGroup();
                                modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            }
                            TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function1 = function4;
                            composer2 = composer3;
                            z9 = z11;
                            mutableInteractionSource2 = mutableInteractionSource3;
                            modifier3 = modifier4;
                            z8 = z12;
                            str3 = str5;
                            z7 = z15;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            function1 = function0;
                            mutableInteractionSource2 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            z7 = z4;
                            str3 = str2;
                            z8 = z5;
                            z9 = z3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 805306368;
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle7 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume7 = composerStartRestartGroup.consume(localTextStyle7);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume7).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j4 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle8 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume8 = composerStartRestartGroup.consume(localTextStyle8);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume8).merge(new TextStyle(j4, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default4 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i114 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i114 & 14) | 12610944 | (i114 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize8 = boxScopeInstance9.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance9.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd4 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd4, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap12 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize8);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN7 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource4 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource4, label, modifierM2092sizeVpY3zN7, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z110 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i115 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z110, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z110, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i115 & 112) | (i115 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z110;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize9 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize9, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 1572864;
                z5 = z2;
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 512;
                    if (i12 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i13 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i13 = 268435456;
                            }
                            i3 |= i13;
                        }
                        if ((i3 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            if (i16 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i17 != 0) {
                                z4 = false;
                            }
                            if (i4 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i6 != 0) {
                                z10 = false;
                            } else {
                                z10 = z5;
                            }
                            if (i8 != 0) {
                                z11 = true;
                            } else {
                                z11 = z3;
                            }
                            if (i10 != 0) {
                                function2 = null;
                            } else {
                                function2 = function0;
                            }
                            if (i12 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                            }
                            stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                            composerStartRestartGroup.startReplaceGroup(1903842453);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                            ProvidableCompositionLocal<TextStyle> localTextStyle9 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume9 = composerStartRestartGroup.consume(localTextStyle9);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = ((TextStyle) objConsume9).m8877getColor0d7_KjU();
                            if (jM8877getColor0d7_KjU == 16) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                            }
                            long j5 = jM8877getColor0d7_KjU;
                            composerStartRestartGroup.endReplaceGroup();
                            ProvidableCompositionLocal<TextStyle> localTextStyle10 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume10 = composerStartRestartGroup.consume(localTextStyle10);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            textStyleMerge = ((TextStyle) objConsume10).merge(new TextStyle(j5, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                            Modifier modifierWrapContentSize$default5 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            function3 = function2;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default5);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            i14 = i3;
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
                            Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                            if (z11) {
                                composerStartRestartGroup.startReplaceGroup(-273079270);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                                modifier4 = companion;
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor2);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                                int i116 = i14 >> 6;
                                z16 = z4;
                                i15 = i14;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i116 & 14) | 12610944 | (i116 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                composer3 = composerStartRestartGroup;
                                Modifier modifierMatchParentSize10 = boxScopeInstance11.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance11.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                                Alignment bottomEnd5 = Alignment.INSTANCE.getBottomEnd();
                                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd5, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap15 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize10);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                                Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composer3);
                                Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                                Modifier modifierM2092sizeVpY3zN8 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                                Painter painterPainterResource5 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                                if (z16) {
                                    midGrey = ColorKt.getRed();
                                } else {
                                    midGrey = ColorKt.getMidGrey();
                                }
                                z13 = false;
                                IconKt.m3744Iconww6aTOc(painterPainterResource5, label, modifierM2092sizeVpY3zN8, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                                z15 = z16;
                                z14 = true;
                            } else {
                                modifier4 = companion;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                final boolean z111 = z4;
                                i15 = i14;
                                z13 = false;
                                composerStartRestartGroup.startReplaceGroup(-271021831);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                                int i117 = i15 >> 6;
                                z14 = true;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z111, str5, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z111, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i117 & 112) | (i117 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                z15 = z111;
                                composer3 = composerStartRestartGroup;
                                composer3.endReplaceGroup();
                            }
                            if (z11) {
                                composer3.startReplaceGroup(822581450);
                                ComposerKt.sourceInformation(composer3, "149@6172L59");
                                Modifier modifierMatchParentSize11 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                                ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                if ((i15 & 234881024) == 67108864) {
                                    z13 = z14;
                                }
                                objRememberedValue2 = composer3.rememberedValue();
                                if (z13) {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                } else {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize11, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                                composer3.endReplaceGroup();
                            } else {
                                function4 = function3;
                                composer3.startReplaceGroup(822584630);
                                composer3.endReplaceGroup();
                                modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            }
                            TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function1 = function4;
                            composer2 = composer3;
                            z9 = z11;
                            mutableInteractionSource2 = mutableInteractionSource3;
                            modifier3 = modifier4;
                            z8 = z12;
                            str3 = str5;
                            z7 = z15;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            function1 = function0;
                            mutableInteractionSource2 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            z7 = z4;
                            str3 = str2;
                            z8 = z5;
                            z9 = z3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 805306368;
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle11 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume11 = composerStartRestartGroup.consume(localTextStyle11);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume11).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j6 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle12 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume12 = composerStartRestartGroup.consume(localTextStyle12);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume12).merge(new TextStyle(j6, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default6 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default6);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl17 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl17, measurePolicyMaybeCachedBoxMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i118 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i118 & 14) | 12610944 | (i118 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize12 = boxScopeInstance13.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance13.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd6 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd6, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap18 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize12);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl18 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl18, measurePolicyMaybeCachedBoxMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl18, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl18, Integer.valueOf(iHashCode18), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl18, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl18, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN9 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource6 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource6, label, modifierM2092sizeVpY3zN9, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z112 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i119 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z112, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z112, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i119 & 112) | (i119 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z112;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize13 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize13, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                i12 = i2 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle13 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume13 = composerStartRestartGroup.consume(localTextStyle13);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume13).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j7 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle14 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume14 = composerStartRestartGroup.consume(localTextStyle14);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume14).merge(new TextStyle(j7, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default7 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy19 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default7);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl19 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl19, measurePolicyMaybeCachedBoxMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl110, measurePolicyMaybeCachedBoxMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl110, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl110, Integer.valueOf(iHashCode110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl110, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i1110 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1110 & 14) | 12610944 | (i1110 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize14 = boxScopeInstance15.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance15.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd7 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd7, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap111 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize14);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl111 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl111, measurePolicyMaybeCachedBoxMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN10 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource7 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource7, label, modifierM2092sizeVpY3zN10, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z113 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i1111 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z113, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z113, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111 & 112) | (i1111 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z113;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize15 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize15, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle15 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume15 = composerStartRestartGroup.consume(localTextStyle15);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume15).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j8 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle16 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume16 = composerStartRestartGroup.consume(localTextStyle16);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume16).merge(new TextStyle(j8, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default8 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default8);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl112, measurePolicyMaybeCachedBoxMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl112, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl112, Integer.valueOf(iHashCode112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl112, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl113, measurePolicyMaybeCachedBoxMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i1112 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1112 & 14) | 12610944 | (i1112 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize16 = boxScopeInstance17.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance17.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd8 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy114 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd8, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap114 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize16);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl114 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl114, measurePolicyMaybeCachedBoxMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl114, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl114, Integer.valueOf(iHashCode114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl114, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN11 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource8 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource8, label, modifierM2092sizeVpY3zN11, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z114 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i1113 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z114, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z114, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1113 & 112) | (i1113 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z114;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize17 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize17, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            str2 = str;
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 512;
                    if (i12 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i13 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i13 = 268435456;
                            }
                            i3 |= i13;
                        }
                        if ((i3 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            if (i16 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i17 != 0) {
                                z4 = false;
                            }
                            if (i4 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i6 != 0) {
                                z10 = false;
                            } else {
                                z10 = z5;
                            }
                            if (i8 != 0) {
                                z11 = true;
                            } else {
                                z11 = z3;
                            }
                            if (i10 != 0) {
                                function2 = null;
                            } else {
                                function2 = function0;
                            }
                            if (i12 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                            }
                            stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                            composerStartRestartGroup.startReplaceGroup(1903842453);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                            ProvidableCompositionLocal<TextStyle> localTextStyle17 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume17 = composerStartRestartGroup.consume(localTextStyle17);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = ((TextStyle) objConsume17).m8877getColor0d7_KjU();
                            if (jM8877getColor0d7_KjU == 16) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                            }
                            long j9 = jM8877getColor0d7_KjU;
                            composerStartRestartGroup.endReplaceGroup();
                            ProvidableCompositionLocal<TextStyle> localTextStyle18 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume18 = composerStartRestartGroup.consume(localTextStyle18);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            textStyleMerge = ((TextStyle) objConsume18).merge(new TextStyle(j9, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                            Modifier modifierWrapContentSize$default9 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            function3 = function2;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default9);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            i14 = i3;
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
                            Composer composerM5689constructorimpl115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl115, measurePolicyMaybeCachedBoxMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl115, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl115, Integer.valueOf(iHashCode115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl115, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                            if (z11) {
                                composerStartRestartGroup.startReplaceGroup(-273079270);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                                modifier4 = companion;
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor2);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                Composer composerM5689constructorimpl116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl116, measurePolicyMaybeCachedBoxMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl116, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl116, Integer.valueOf(iHashCode116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl116, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                                int i1114 = i14 >> 6;
                                z16 = z4;
                                i15 = i14;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1114 & 14) | 12610944 | (i1114 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                composer3 = composerStartRestartGroup;
                                Modifier modifierMatchParentSize18 = boxScopeInstance19.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance19.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                                Alignment bottomEnd9 = Alignment.INSTANCE.getBottomEnd();
                                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy117 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd9, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap117 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize18);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                                Composer composerM5689constructorimpl117 = Updater.m5689constructorimpl(composer3);
                                Updater.m5697setimpl(composerM5689constructorimpl117, measurePolicyMaybeCachedBoxMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl117, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl117, Integer.valueOf(iHashCode117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl117, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                                Modifier modifierM2092sizeVpY3zN12 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                                Painter painterPainterResource9 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                                if (z16) {
                                    midGrey = ColorKt.getRed();
                                } else {
                                    midGrey = ColorKt.getMidGrey();
                                }
                                z13 = false;
                                IconKt.m3744Iconww6aTOc(painterPainterResource9, label, modifierM2092sizeVpY3zN12, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                                z15 = z16;
                                z14 = true;
                            } else {
                                modifier4 = companion;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                final boolean z115 = z4;
                                i15 = i14;
                                z13 = false;
                                composerStartRestartGroup.startReplaceGroup(-271021831);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                                int i1115 = i15 >> 6;
                                z14 = true;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z115, str5, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z115, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1115 & 112) | (i1115 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                z15 = z115;
                                composer3 = composerStartRestartGroup;
                                composer3.endReplaceGroup();
                            }
                            if (z11) {
                                composer3.startReplaceGroup(822581450);
                                ComposerKt.sourceInformation(composer3, "149@6172L59");
                                Modifier modifierMatchParentSize19 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                                ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                if ((i15 & 234881024) == 67108864) {
                                    z13 = z14;
                                }
                                objRememberedValue2 = composer3.rememberedValue();
                                if (z13) {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                } else {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize19, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                                composer3.endReplaceGroup();
                            } else {
                                function4 = function3;
                                composer3.startReplaceGroup(822584630);
                                composer3.endReplaceGroup();
                                modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            }
                            TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function1 = function4;
                            composer2 = composer3;
                            z9 = z11;
                            mutableInteractionSource2 = mutableInteractionSource3;
                            modifier3 = modifier4;
                            z8 = z12;
                            str3 = str5;
                            z7 = z15;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            function1 = function0;
                            mutableInteractionSource2 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            z7 = z4;
                            str3 = str2;
                            z8 = z5;
                            z9 = z3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 805306368;
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle19 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume19 = composerStartRestartGroup.consume(localTextStyle19);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume19).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j10 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle110 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume110 = composerStartRestartGroup.consume(localTextStyle110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume110).merge(new TextStyle(j10, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default10 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default10);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl118, measurePolicyMaybeCachedBoxMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl118, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl118, Integer.valueOf(iHashCode118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl118, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl119, measurePolicyMaybeCachedBoxMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl119, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl119, Integer.valueOf(iHashCode119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl119, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance111 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i1116 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1116 & 14) | 12610944 | (i1116 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize110 = boxScopeInstance111.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance111.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd10 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1110 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd10, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap1110 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize110);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl1110 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl1110, measurePolicyMaybeCachedBoxMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1110, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1110, Integer.valueOf(iHashCode1110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1110, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance112 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN13 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource10 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource10, label, modifierM2092sizeVpY3zN13, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z116 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i1117 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z116, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z116, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1117 & 112) | (i1117 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z116;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize111 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize111, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                i12 = i2 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle111 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume111 = composerStartRestartGroup.consume(localTextStyle111);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume111).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j11 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle112 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume112 = composerStartRestartGroup.consume(localTextStyle112);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume112).merge(new TextStyle(j11, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default11 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default11);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl1111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl1111, measurePolicyMaybeCachedBoxMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1111, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1111, Integer.valueOf(iHashCode1111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1111, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl1112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl1112, measurePolicyMaybeCachedBoxMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1112, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1112, Integer.valueOf(iHashCode1112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1112, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance113 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i1118 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1118 & 14) | 12610944 | (i1118 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize112 = boxScopeInstance113.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance113.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd11 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1113 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd11, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap1113 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize112);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl1113 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl1113, measurePolicyMaybeCachedBoxMeasurePolicy1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1113, currentCompositionLocalMap1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1113, Integer.valueOf(iHashCode1113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1113, modifierMaterializeModifier1113, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance114 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN14 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource11 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource11, label, modifierM2092sizeVpY3zN14, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z117 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i1119 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z117, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z117, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1119 & 112) | (i1119 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z117;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize113 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize113, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle113 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume113 = composerStartRestartGroup.consume(localTextStyle113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume113).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j12 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle114 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume114 = composerStartRestartGroup.consume(localTextStyle114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume114).merge(new TextStyle(j12, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default12 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default12);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl1114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1114, measurePolicyMaybeCachedBoxMeasurePolicy1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1114, currentCompositionLocalMap1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1114, Integer.valueOf(iHashCode1114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1114, modifierMaterializeModifier1114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl1115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl1115, measurePolicyMaybeCachedBoxMeasurePolicy1115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1115, currentCompositionLocalMap1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1115, Integer.valueOf(iHashCode1115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1115, modifierMaterializeModifier1115, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance115 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i11110 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11110 & 14) | 12610944 | (i11110 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize114 = boxScopeInstance115.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance115.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd12 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1116 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd12, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1116 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize114);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl1116 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl1116, measurePolicyMaybeCachedBoxMeasurePolicy1116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1116, currentCompositionLocalMap1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1116, Integer.valueOf(iHashCode1116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1116, modifierMaterializeModifier1116, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance116 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN15 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource12 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource12, label, modifierM2092sizeVpY3zN15, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z118 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i11111 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z118, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z118, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111 & 112) | (i11111 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z118;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize115 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize115, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            z5 = z2;
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle115 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume115 = composerStartRestartGroup.consume(localTextStyle115);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume115).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j13 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle116 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume116 = composerStartRestartGroup.consume(localTextStyle116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume116).merge(new TextStyle(j13, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default13 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default13);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl1117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl1117, measurePolicyMaybeCachedBoxMeasurePolicy1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1117, currentCompositionLocalMap1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1117, Integer.valueOf(iHashCode1117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1117, modifierMaterializeModifier1117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap1118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl1118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl1118, measurePolicyMaybeCachedBoxMeasurePolicy1118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1118, currentCompositionLocalMap1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1118, Integer.valueOf(iHashCode1118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1118, modifierMaterializeModifier1118, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance117 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i11112 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11112 & 14) | 12610944 | (i11112 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize116 = boxScopeInstance117.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance117.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd13 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1119 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd13, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap1119 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize116);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl1119 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl1119, measurePolicyMaybeCachedBoxMeasurePolicy1119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1119, currentCompositionLocalMap1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1119, Integer.valueOf(iHashCode1119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1119, modifierMaterializeModifier1119, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance118 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN16 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource13 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource13, label, modifierM2092sizeVpY3zN16, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z119 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i11113 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z119, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z119, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11113 & 112) | (i11113 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z119;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize117 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize117, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle117 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume117 = composerStartRestartGroup.consume(localTextStyle117);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume117).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j14 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle118 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume118 = composerStartRestartGroup.consume(localTextStyle118);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume118).merge(new TextStyle(j14, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default14 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default14);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl11110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11110, measurePolicyMaybeCachedBoxMeasurePolicy11110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11110, currentCompositionLocalMap11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11110, Integer.valueOf(iHashCode11110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11110, modifierMaterializeModifier11110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl11111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11111, measurePolicyMaybeCachedBoxMeasurePolicy11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11111, currentCompositionLocalMap11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11111, Integer.valueOf(iHashCode11111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11111, modifierMaterializeModifier11111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance119 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i11114 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11114 & 14) | 12610944 | (i11114 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize118 = boxScopeInstance119.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance119.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd14 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11112 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd14, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap11112 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize118);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl11112 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl11112, measurePolicyMaybeCachedBoxMeasurePolicy11112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11112, currentCompositionLocalMap11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11112, Integer.valueOf(iHashCode11112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11112, modifierMaterializeModifier11112, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance1110 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN17 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource14 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource14, label, modifierM2092sizeVpY3zN17, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z1110 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i11115 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1110, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z1110, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11115 & 112) | (i11115 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z1110;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize119 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize119, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            i12 = i2 & 512;
            if (i12 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i13 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle119 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume119 = composerStartRestartGroup.consume(localTextStyle119);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume119).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j15 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle1110 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume1110 = composerStartRestartGroup.consume(localTextStyle1110);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume1110).merge(new TextStyle(j15, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default15 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default15);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl11113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11113, measurePolicyMaybeCachedBoxMeasurePolicy11113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11113, currentCompositionLocalMap11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11113, Integer.valueOf(iHashCode11113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11113, modifierMaterializeModifier11113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl11114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11114, measurePolicyMaybeCachedBoxMeasurePolicy11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11114, currentCompositionLocalMap11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11114, Integer.valueOf(iHashCode11114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11114, modifierMaterializeModifier11114, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance1111 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i11116 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11116 & 14) | 12610944 | (i11116 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize1110 = boxScopeInstance1111.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1111.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd15 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11115 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd15, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap11115 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1110);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl11115 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl11115, measurePolicyMaybeCachedBoxMeasurePolicy11115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11115, currentCompositionLocalMap11115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11115, Integer.valueOf(iHashCode11115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11115, modifierMaterializeModifier11115, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance1112 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN18 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource15 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource15, label, modifierM2092sizeVpY3zN18, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z1111 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i11117 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1111, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z1111, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11117 & 112) | (i11117 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z1111;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize1111 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1111, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 805306368;
            if ((i3 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                if (i16 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i17 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                if (i8 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i10 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i12 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                }
                stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                composerStartRestartGroup.startReplaceGroup(1903842453);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                ProvidableCompositionLocal<TextStyle> localTextStyle1111 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1111 = composerStartRestartGroup.consume(localTextStyle1111);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                jM8877getColor0d7_KjU = ((TextStyle) objConsume1111).m8877getColor0d7_KjU();
                if (jM8877getColor0d7_KjU == 16) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                }
                long j16 = jM8877getColor0d7_KjU;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<TextStyle> localTextStyle1112 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1112 = composerStartRestartGroup.consume(localTextStyle1112);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                textStyleMerge = ((TextStyle) objConsume1112).merge(new TextStyle(j16, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                Modifier modifierWrapContentSize$default16 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                function3 = function2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default16);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i14 = i3;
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
                Composer composerM5689constructorimpl11116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl11116, measurePolicyMaybeCachedBoxMeasurePolicy11116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11116, currentCompositionLocalMap11116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11116, Integer.valueOf(iHashCode11116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11116, modifierMaterializeModifier11116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                if (z11) {
                    composerStartRestartGroup.startReplaceGroup(-273079270);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    modifier4 = companion;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl11117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11117, measurePolicyMaybeCachedBoxMeasurePolicy11117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11117, currentCompositionLocalMap11117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11117, Integer.valueOf(iHashCode11117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11117, modifierMaterializeModifier11117, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1113 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                    int i11118 = i14 >> 6;
                    z16 = z4;
                    i15 = i14;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11118 & 14) | 12610944 | (i11118 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    composer3 = composerStartRestartGroup;
                    Modifier modifierMatchParentSize1112 = boxScopeInstance1113.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1113.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                    Alignment bottomEnd16 = Alignment.INSTANCE.getBottomEnd();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11118 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd16, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11118 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1112);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl11118 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl11118, measurePolicyMaybeCachedBoxMeasurePolicy11118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11118, currentCompositionLocalMap11118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11118, Integer.valueOf(iHashCode11118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11118, modifierMaterializeModifier11118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1114 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                    Modifier modifierM2092sizeVpY3zN19 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                    Painter painterPainterResource16 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                    if (z16) {
                        midGrey = ColorKt.getRed();
                    } else {
                        midGrey = ColorKt.getMidGrey();
                    }
                    z13 = false;
                    IconKt.m3744Iconww6aTOc(painterPainterResource16, label, modifierM2092sizeVpY3zN19, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    z15 = z16;
                    z14 = true;
                } else {
                    modifier4 = companion;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    final boolean z1112 = z4;
                    i15 = i14;
                    z13 = false;
                    composerStartRestartGroup.startReplaceGroup(-271021831);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                    int i11119 = i15 >> 6;
                    z14 = true;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1112, str5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z1112, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11119 & 112) | (i11119 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    z15 = z1112;
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                }
                if (z11) {
                    composer3.startReplaceGroup(822581450);
                    ComposerKt.sourceInformation(composer3, "149@6172L59");
                    Modifier modifierMatchParentSize1113 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    if ((i15 & 234881024) == 67108864) {
                        z13 = z14;
                    }
                    objRememberedValue2 = composer3.rememberedValue();
                    if (z13) {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    } else {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1113, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                    composer3.endReplaceGroup();
                } else {
                    function4 = function3;
                    composer3.startReplaceGroup(822584630);
                    composer3.endReplaceGroup();
                    modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                }
                TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function4;
                composer2 = composer3;
                z9 = z11;
                mutableInteractionSource2 = mutableInteractionSource3;
                modifier3 = modifier4;
                z8 = z12;
                str3 = str5;
                z7 = z15;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function1 = function0;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                z7 = z4;
                str3 = str2;
                z8 = z5;
                z9 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z4 = z;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                str2 = str;
                if (composerStartRestartGroup.changed(str2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i11 = 67108864;
                        } else {
                            i11 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & 512;
                    if (i12 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i13 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i13 = 268435456;
                            }
                            i3 |= i13;
                        }
                        if ((i3 & 306783379) != 306783378) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                            if (i16 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i17 != 0) {
                                z4 = false;
                            }
                            if (i4 != 0) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            if (i6 != 0) {
                                z10 = false;
                            } else {
                                z10 = z5;
                            }
                            if (i8 != 0) {
                                z11 = true;
                            } else {
                                z11 = z3;
                            }
                            if (i10 != 0) {
                                function2 = null;
                            } else {
                                function2 = function0;
                            }
                            if (i12 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                            }
                            stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                            composerStartRestartGroup.startReplaceGroup(1903842453);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                            ProvidableCompositionLocal<TextStyle> localTextStyle1113 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume1113 = composerStartRestartGroup.consume(localTextStyle1113);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = ((TextStyle) objConsume1113).m8877getColor0d7_KjU();
                            if (jM8877getColor0d7_KjU == 16) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                            }
                            long j17 = jM8877getColor0d7_KjU;
                            composerStartRestartGroup.endReplaceGroup();
                            ProvidableCompositionLocal<TextStyle> localTextStyle1114 = TextKt.getLocalTextStyle();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume1114 = composerStartRestartGroup.consume(localTextStyle1114);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            textStyleMerge = ((TextStyle) objConsume1114).merge(new TextStyle(j17, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                            Modifier modifierWrapContentSize$default17 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            function3 = function2;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap11119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default17);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            i14 = i3;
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
                            Composer composerM5689constructorimpl11119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl11119, measurePolicyMaybeCachedBoxMeasurePolicy11119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11119, currentCompositionLocalMap11119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11119, Integer.valueOf(iHashCode11119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11119, modifierMaterializeModifier11119, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                            if (z11) {
                                composerStartRestartGroup.startReplaceGroup(-273079270);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                                modifier4 = companion;
                                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(constructor2);
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                Composer composerM5689constructorimpl111110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                                Updater.m5697setimpl(composerM5689constructorimpl111110, measurePolicyMaybeCachedBoxMeasurePolicy111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl111110, currentCompositionLocalMap111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl111110, Integer.valueOf(iHashCode111110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl111110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl111110, modifierMaterializeModifier111110, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance1115 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                                int i111110 = i14 >> 6;
                                z16 = z4;
                                i15 = i14;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111110 & 14) | 12610944 | (i111110 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                composer3 = composerStartRestartGroup;
                                Modifier modifierMatchParentSize1114 = boxScopeInstance1115.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1115.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                                Alignment bottomEnd17 = Alignment.INSTANCE.getBottomEnd();
                                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd17, false);
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                                int iHashCode111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap111111 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier111111 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1114);
                                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                                Composer composerM5689constructorimpl111111 = Updater.m5689constructorimpl(composer3);
                                Updater.m5697setimpl(composerM5689constructorimpl111111, measurePolicyMaybeCachedBoxMeasurePolicy111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5697setimpl(composerM5689constructorimpl111111, currentCompositionLocalMap111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Updater.m5693initimpl(composerM5689constructorimpl111111, Integer.valueOf(iHashCode111111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                                Updater.m5695reconcileimpl(composerM5689constructorimpl111111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                                Updater.m5697setimpl(composerM5689constructorimpl111111, modifierMaterializeModifier111111, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance1116 = BoxScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                                Modifier modifierM2092sizeVpY3zN110 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                                Painter painterPainterResource17 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                                if (z16) {
                                    midGrey = ColorKt.getRed();
                                } else {
                                    midGrey = ColorKt.getMidGrey();
                                }
                                z13 = false;
                                IconKt.m3744Iconww6aTOc(painterPainterResource17, label, modifierM2092sizeVpY3zN110, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                                z15 = z16;
                                z14 = true;
                            } else {
                                modifier4 = companion;
                                str5 = str4;
                                z12 = z10;
                                boxScopeInstance2 = boxScopeInstance;
                                final boolean z1113 = z4;
                                i15 = i14;
                                z13 = false;
                                composerStartRestartGroup.startReplaceGroup(-271021831);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                                int i111111 = i15 >> 6;
                                z14 = true;
                                CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1113, str5, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composerStartRestartGroup, 54), z1113, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111111 & 112) | (i111111 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                                z15 = z1113;
                                composer3 = composerStartRestartGroup;
                                composer3.endReplaceGroup();
                            }
                            if (z11) {
                                composer3.startReplaceGroup(822581450);
                                ComposerKt.sourceInformation(composer3, "149@6172L59");
                                Modifier modifierMatchParentSize1115 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                                ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                                if ((i15 & 234881024) == 67108864) {
                                    z13 = z14;
                                }
                                objRememberedValue2 = composer3.rememberedValue();
                                if (z13) {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                } else {
                                    function4 = function3;
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                        }
                                    };
                                    composer3.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1115, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                                composer3.endReplaceGroup();
                            } else {
                                function4 = function3;
                                composer3.startReplaceGroup(822584630);
                                composer3.endReplaceGroup();
                                modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            }
                            TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function1 = function4;
                            composer2 = composer3;
                            z9 = z11;
                            mutableInteractionSource2 = mutableInteractionSource3;
                            modifier3 = modifier4;
                            z8 = z12;
                            str3 = str5;
                            z7 = z15;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            function1 = function0;
                            mutableInteractionSource2 = mutableInteractionSource;
                            composer2 = composerStartRestartGroup;
                            modifier3 = modifier2;
                            z7 = z4;
                            str3 = str2;
                            z8 = z5;
                            z9 = z3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 805306368;
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle1115 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume1115 = composerStartRestartGroup.consume(localTextStyle1115);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume1115).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j18 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle1116 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume1116 = composerStartRestartGroup.consume(localTextStyle1116);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume1116).merge(new TextStyle(j18, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default18 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default18);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl111112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111112, measurePolicyMaybeCachedBoxMeasurePolicy111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111112, currentCompositionLocalMap111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111112, Integer.valueOf(iHashCode111112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111112, modifierMaterializeModifier111112, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl111113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl111113, measurePolicyMaybeCachedBoxMeasurePolicy111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl111113, currentCompositionLocalMap111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl111113, Integer.valueOf(iHashCode111113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl111113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl111113, modifierMaterializeModifier111113, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance1117 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i111112 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111112 & 14) | 12610944 | (i111112 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize1116 = boxScopeInstance1117.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1117.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd18 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111114 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd18, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap111114 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111114 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1116);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl111114 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl111114, measurePolicyMaybeCachedBoxMeasurePolicy111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl111114, currentCompositionLocalMap111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl111114, Integer.valueOf(iHashCode111114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl111114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl111114, modifierMaterializeModifier111114, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance1118 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN111 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource18 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource18, label, modifierM2092sizeVpY3zN111, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z1114 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i111113 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1114, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z1114, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111113 & 112) | (i111113 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z1114;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize1117 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1117, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                i12 = i2 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle1117 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume1117 = composerStartRestartGroup.consume(localTextStyle1117);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume1117).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j19 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle1118 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume1118 = composerStartRestartGroup.consume(localTextStyle1118);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume1118).merge(new TextStyle(j19, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default19 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default19);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl111115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111115, measurePolicyMaybeCachedBoxMeasurePolicy111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111115, currentCompositionLocalMap111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111115, Integer.valueOf(iHashCode111115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111115, modifierMaterializeModifier111115, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap111116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl111116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl111116, measurePolicyMaybeCachedBoxMeasurePolicy111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl111116, currentCompositionLocalMap111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl111116, Integer.valueOf(iHashCode111116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl111116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl111116, modifierMaterializeModifier111116, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance1119 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i111114 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111114 & 14) | 12610944 | (i111114 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize1118 = boxScopeInstance1119.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1119.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd19 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111117 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd19, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap111117 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111117 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1118);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl111117 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl111117, measurePolicyMaybeCachedBoxMeasurePolicy111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl111117, currentCompositionLocalMap111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl111117, Integer.valueOf(iHashCode111117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl111117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl111117, modifierMaterializeModifier111117, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance11110 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN112 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource19 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource19, label, modifierM2092sizeVpY3zN112, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z1115 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i111115 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1115, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z1115, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111115 & 112) | (i111115 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z1115;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize1119 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1119, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle1119 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume1119 = composerStartRestartGroup.consume(localTextStyle1119);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume1119).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j110 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle11110 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume11110 = composerStartRestartGroup.consume(localTextStyle11110);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume11110).merge(new TextStyle(j110, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default110 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default110);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl111118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111118, measurePolicyMaybeCachedBoxMeasurePolicy111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111118, currentCompositionLocalMap111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111118, Integer.valueOf(iHashCode111118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111118, modifierMaterializeModifier111118, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl111119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111119, measurePolicyMaybeCachedBoxMeasurePolicy111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111119, currentCompositionLocalMap111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111119, Integer.valueOf(iHashCode111119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111119, modifierMaterializeModifier111119, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11111 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i111116 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111116 & 14) | 12610944 | (i111116 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize11110 = boxScopeInstance11111.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance11111.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd110 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111110 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd110, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1111110 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111110 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize11110);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl1111110 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl1111110, measurePolicyMaybeCachedBoxMeasurePolicy1111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1111110, currentCompositionLocalMap1111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1111110, Integer.valueOf(iHashCode1111110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1111110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1111110, modifierMaterializeModifier1111110, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11112 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN113 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource110 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource110, label, modifierM2092sizeVpY3zN113, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z1116 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i111117 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1116, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z1116, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111117 & 112) | (i111117 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z1116;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize11111 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize11111, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            z5 = z2;
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle11111 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume11111 = composerStartRestartGroup.consume(localTextStyle11111);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume11111).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j111 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle11112 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume11112 = composerStartRestartGroup.consume(localTextStyle11112);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume11112).merge(new TextStyle(j111, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default111 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default111);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl1111111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl1111111, measurePolicyMaybeCachedBoxMeasurePolicy1111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1111111, currentCompositionLocalMap1111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1111111, Integer.valueOf(iHashCode1111111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1111111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1111111, modifierMaterializeModifier1111111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap1111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl1111112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl1111112, measurePolicyMaybeCachedBoxMeasurePolicy1111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1111112, currentCompositionLocalMap1111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1111112, Integer.valueOf(iHashCode1111112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1111112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1111112, modifierMaterializeModifier1111112, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance11113 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i111118 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111118 & 14) | 12610944 | (i111118 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize11112 = boxScopeInstance11113.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance11113.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd111 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111113 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd111, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode1111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap1111113 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1111113 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize11112);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl1111113 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl1111113, measurePolicyMaybeCachedBoxMeasurePolicy1111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl1111113, currentCompositionLocalMap1111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl1111113, Integer.valueOf(iHashCode1111113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl1111113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl1111113, modifierMaterializeModifier1111113, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance11114 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN114 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource111 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource111, label, modifierM2092sizeVpY3zN114, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z1117 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i111119 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1117, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z1117, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111119 & 112) | (i111119 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z1117;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize11113 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize11113, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle11113 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume11113 = composerStartRestartGroup.consume(localTextStyle11113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume11113).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j112 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle11114 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume11114 = composerStartRestartGroup.consume(localTextStyle11114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume11114).merge(new TextStyle(j112, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default112 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default112);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl1111114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1111114, measurePolicyMaybeCachedBoxMeasurePolicy1111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111114, currentCompositionLocalMap1111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111114, Integer.valueOf(iHashCode1111114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111114, modifierMaterializeModifier1111114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl1111115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl1111115, measurePolicyMaybeCachedBoxMeasurePolicy1111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1111115, currentCompositionLocalMap1111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1111115, Integer.valueOf(iHashCode1111115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1111115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1111115, modifierMaterializeModifier1111115, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11115 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i1111110 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111110 & 14) | 12610944 | (i1111110 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize11114 = boxScopeInstance11115.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance11115.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd112 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111116 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd112, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1111116 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111116 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize11114);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl1111116 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl1111116, measurePolicyMaybeCachedBoxMeasurePolicy1111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1111116, currentCompositionLocalMap1111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1111116, Integer.valueOf(iHashCode1111116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1111116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1111116, modifierMaterializeModifier1111116, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11116 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN115 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource112 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource112, label, modifierM2092sizeVpY3zN115, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z1118 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i1111111 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1118, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z1118, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111111 & 112) | (i1111111 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z1118;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize11115 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize11115, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            i12 = i2 & 512;
            if (i12 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i13 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle11115 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume11115 = composerStartRestartGroup.consume(localTextStyle11115);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume11115).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j113 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle11116 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume11116 = composerStartRestartGroup.consume(localTextStyle11116);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume11116).merge(new TextStyle(j113, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default113 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1111117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default113);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl1111117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1111117, measurePolicyMaybeCachedBoxMeasurePolicy1111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111117, currentCompositionLocalMap1111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111117, Integer.valueOf(iHashCode1111117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111117, modifierMaterializeModifier1111117, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap1111118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl1111118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl1111118, measurePolicyMaybeCachedBoxMeasurePolicy1111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1111118, currentCompositionLocalMap1111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1111118, Integer.valueOf(iHashCode1111118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1111118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1111118, modifierMaterializeModifier1111118, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11117 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i1111112 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111112 & 14) | 12610944 | (i1111112 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize11116 = boxScopeInstance11117.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance11117.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd113 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111119 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd113, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode1111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1111119 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111119 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize11116);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl1111119 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl1111119, measurePolicyMaybeCachedBoxMeasurePolicy1111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl1111119, currentCompositionLocalMap1111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl1111119, Integer.valueOf(iHashCode1111119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl1111119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl1111119, modifierMaterializeModifier1111119, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11118 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN116 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource113 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource113, label, modifierM2092sizeVpY3zN116, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z1119 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i1111113 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z1119, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z1119, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111113 & 112) | (i1111113 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z1119;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize11117 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize11117, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 805306368;
            if ((i3 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                if (i16 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i17 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                if (i8 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i10 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i12 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                }
                stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                composerStartRestartGroup.startReplaceGroup(1903842453);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                ProvidableCompositionLocal<TextStyle> localTextStyle11117 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume11117 = composerStartRestartGroup.consume(localTextStyle11117);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                jM8877getColor0d7_KjU = ((TextStyle) objConsume11117).m8877getColor0d7_KjU();
                if (jM8877getColor0d7_KjU == 16) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                }
                long j114 = jM8877getColor0d7_KjU;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<TextStyle> localTextStyle11118 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume11118 = composerStartRestartGroup.consume(localTextStyle11118);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                textStyleMerge = ((TextStyle) objConsume11118).merge(new TextStyle(j114, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                Modifier modifierWrapContentSize$default114 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                function3 = function2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default114);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i14 = i3;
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
                Composer composerM5689constructorimpl11111110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl11111110, measurePolicyMaybeCachedBoxMeasurePolicy11111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11111110, currentCompositionLocalMap11111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11111110, Integer.valueOf(iHashCode11111110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11111110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11111110, modifierMaterializeModifier11111110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                if (z11) {
                    composerStartRestartGroup.startReplaceGroup(-273079270);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    modifier4 = companion;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl11111111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11111111, measurePolicyMaybeCachedBoxMeasurePolicy11111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11111111, currentCompositionLocalMap11111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11111111, Integer.valueOf(iHashCode11111111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11111111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11111111, modifierMaterializeModifier11111111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance11119 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                    int i1111114 = i14 >> 6;
                    z16 = z4;
                    i15 = i14;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111114 & 14) | 12610944 | (i1111114 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    composer3 = composerStartRestartGroup;
                    Modifier modifierMatchParentSize11118 = boxScopeInstance11119.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance11119.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                    Alignment bottomEnd114 = Alignment.INSTANCE.getBottomEnd();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111112 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd114, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11111112 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111112 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize11118);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl11111112 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl11111112, measurePolicyMaybeCachedBoxMeasurePolicy11111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11111112, currentCompositionLocalMap11111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11111112, Integer.valueOf(iHashCode11111112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11111112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11111112, modifierMaterializeModifier11111112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance111110 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                    Modifier modifierM2092sizeVpY3zN117 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                    Painter painterPainterResource114 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                    if (z16) {
                        midGrey = ColorKt.getRed();
                    } else {
                        midGrey = ColorKt.getMidGrey();
                    }
                    z13 = false;
                    IconKt.m3744Iconww6aTOc(painterPainterResource114, label, modifierM2092sizeVpY3zN117, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    z15 = z16;
                    z14 = true;
                } else {
                    modifier4 = companion;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    final boolean z11110 = z4;
                    i15 = i14;
                    z13 = false;
                    composerStartRestartGroup.startReplaceGroup(-271021831);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                    int i1111115 = i15 >> 6;
                    z14 = true;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11110, str5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z11110, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111115 & 112) | (i1111115 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    z15 = z11110;
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                }
                if (z11) {
                    composer3.startReplaceGroup(822581450);
                    ComposerKt.sourceInformation(composer3, "149@6172L59");
                    Modifier modifierMatchParentSize11119 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    if ((i15 & 234881024) == 67108864) {
                        z13 = z14;
                    }
                    objRememberedValue2 = composer3.rememberedValue();
                    if (z13) {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    } else {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize11119, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                    composer3.endReplaceGroup();
                } else {
                    function4 = function3;
                    composer3.startReplaceGroup(822584630);
                    composer3.endReplaceGroup();
                    modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                }
                TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function4;
                composer2 = composer3;
                z9 = z11;
                mutableInteractionSource2 = mutableInteractionSource3;
                modifier3 = modifier4;
                z8 = z12;
                str3 = str5;
                z7 = z15;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function1 = function0;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                z7 = z4;
                str3 = str2;
                z8 = z5;
                z9 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        str2 = str;
        i6 = i2 & 64;
        if (i6 != 0) {
            if ((1572864 & i) == 0) {
                z5 = z2;
                if (composerStartRestartGroup.changed(z5)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 512;
                if (i12 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i13 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i13 = 268435456;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                        if (i16 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i17 != 0) {
                            z4 = false;
                        }
                        if (i4 != 0) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            z10 = false;
                        } else {
                            z10 = z5;
                        }
                        if (i8 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        if (i10 != 0) {
                            function2 = null;
                        } else {
                            function2 = function0;
                        }
                        if (i12 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                        }
                        stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                        composerStartRestartGroup.startReplaceGroup(1903842453);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                        ProvidableCompositionLocal<TextStyle> localTextStyle11119 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume11119 = composerStartRestartGroup.consume(localTextStyle11119);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = ((TextStyle) objConsume11119).m8877getColor0d7_KjU();
                        if (jM8877getColor0d7_KjU == 16) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                        }
                        long j115 = jM8877getColor0d7_KjU;
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<TextStyle> localTextStyle111110 = TextKt.getLocalTextStyle();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume111110 = composerStartRestartGroup.consume(localTextStyle111110);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        textStyleMerge = ((TextStyle) objConsume111110).merge(new TextStyle(j115, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                        Modifier modifierWrapContentSize$default115 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        function3 = function2;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default115);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i14 = i3;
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
                        Composer composerM5689constructorimpl11111113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11111113, measurePolicyMaybeCachedBoxMeasurePolicy11111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11111113, currentCompositionLocalMap11111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11111113, Integer.valueOf(iHashCode11111113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11111113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11111113, modifierMaterializeModifier11111113, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                        if (z11) {
                            composerStartRestartGroup.startReplaceGroup(-273079270);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap11111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            modifier4 = companion;
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl11111114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl11111114, measurePolicyMaybeCachedBoxMeasurePolicy11111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11111114, currentCompositionLocalMap11111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11111114, Integer.valueOf(iHashCode11111114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11111114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11111114, modifierMaterializeModifier11111114, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance111111 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                            int i1111116 = i14 >> 6;
                            z16 = z4;
                            i15 = i14;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111116 & 14) | 12610944 | (i1111116 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            composer3 = composerStartRestartGroup;
                            Modifier modifierMatchParentSize111110 = boxScopeInstance111111.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance111111.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                            Alignment bottomEnd115 = Alignment.INSTANCE.getBottomEnd();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111115 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd115, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode11111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap11111115 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11111115 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize111110);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            Composer composerM5689constructorimpl11111115 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl11111115, measurePolicyMaybeCachedBoxMeasurePolicy11111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl11111115, currentCompositionLocalMap11111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl11111115, Integer.valueOf(iHashCode11111115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl11111115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl11111115, modifierMaterializeModifier11111115, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance111112 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                            Modifier modifierM2092sizeVpY3zN118 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                            Painter painterPainterResource115 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                            if (z16) {
                                midGrey = ColorKt.getRed();
                            } else {
                                midGrey = ColorKt.getMidGrey();
                            }
                            z13 = false;
                            IconKt.m3744Iconww6aTOc(painterPainterResource115, label, modifierM2092sizeVpY3zN118, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            z15 = z16;
                            z14 = true;
                        } else {
                            modifier4 = companion;
                            str5 = str4;
                            z12 = z10;
                            boxScopeInstance2 = boxScopeInstance;
                            final boolean z11111 = z4;
                            i15 = i14;
                            z13 = false;
                            composerStartRestartGroup.startReplaceGroup(-271021831);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                            int i1111117 = i15 >> 6;
                            z14 = true;
                            CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11111, str5, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), z11111, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111117 & 112) | (i1111117 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                            z15 = z11111;
                            composer3 = composerStartRestartGroup;
                            composer3.endReplaceGroup();
                        }
                        if (z11) {
                            composer3.startReplaceGroup(822581450);
                            ComposerKt.sourceInformation(composer3, "149@6172L59");
                            Modifier modifierMatchParentSize111111 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                            ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                            if ((i15 & 234881024) == 67108864) {
                                z13 = z14;
                            }
                            objRememberedValue2 = composer3.rememberedValue();
                            if (z13) {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            } else {
                                function4 = function3;
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize111111, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                            composer3.endReplaceGroup();
                        } else {
                            function4 = function3;
                            composer3.startReplaceGroup(822584630);
                            composer3.endReplaceGroup();
                            modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        }
                        TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function1 = function4;
                        composer2 = composer3;
                        z9 = z11;
                        mutableInteractionSource2 = mutableInteractionSource3;
                        modifier3 = modifier4;
                        z8 = z12;
                        str3 = str5;
                        z7 = z15;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        function1 = function0;
                        mutableInteractionSource2 = mutableInteractionSource;
                        composer2 = composerStartRestartGroup;
                        modifier3 = modifier2;
                        z7 = z4;
                        str3 = str2;
                        z8 = z5;
                        z9 = z3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle111111 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111111 = composerStartRestartGroup.consume(localTextStyle111111);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume111111).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j116 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle111112 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111112 = composerStartRestartGroup.consume(localTextStyle111112);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume111112).merge(new TextStyle(j116, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default116 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11111116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default116);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl11111116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11111116, measurePolicyMaybeCachedBoxMeasurePolicy11111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11111116, currentCompositionLocalMap11111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11111116, Integer.valueOf(iHashCode11111116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11111116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11111116, modifierMaterializeModifier11111116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap11111117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11111117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl11111117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl11111117, measurePolicyMaybeCachedBoxMeasurePolicy11111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11111117, currentCompositionLocalMap11111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11111117, Integer.valueOf(iHashCode11111117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11111117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11111117, modifierMaterializeModifier11111117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance111113 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i1111118 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111118 & 14) | 12610944 | (i1111118 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize111112 = boxScopeInstance111113.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance111113.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd116 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111118 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd116, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode11111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap11111118 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11111118 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize111112);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl11111118 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl11111118, measurePolicyMaybeCachedBoxMeasurePolicy11111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl11111118, currentCompositionLocalMap11111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl11111118, Integer.valueOf(iHashCode11111118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl11111118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl11111118, modifierMaterializeModifier11111118, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance111114 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN119 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource116 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource116, label, modifierM2092sizeVpY3zN119, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z11112 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i1111119 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11112, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z11112, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i1111119 & 112) | (i1111119 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z11112;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize111113 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize111113, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            i12 = i2 & 512;
            if (i12 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i13 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle111113 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111113 = composerStartRestartGroup.consume(localTextStyle111113);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume111113).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j117 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle111114 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111114 = composerStartRestartGroup.consume(localTextStyle111114);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume111114).merge(new TextStyle(j117, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default117 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11111119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11111119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default117);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl11111119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11111119, measurePolicyMaybeCachedBoxMeasurePolicy11111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11111119, currentCompositionLocalMap11111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11111119, Integer.valueOf(iHashCode11111119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11111119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11111119, modifierMaterializeModifier11111119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111111110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111111110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl111111110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111111110, measurePolicyMaybeCachedBoxMeasurePolicy111111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111111110, currentCompositionLocalMap111111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111111110, Integer.valueOf(iHashCode111111110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111111110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111111110, modifierMaterializeModifier111111110, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance111115 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i11111110 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111110 & 14) | 12610944 | (i11111110 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize111114 = boxScopeInstance111115.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance111115.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd117 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111111 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd117, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap111111111 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111111111 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize111114);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl111111111 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl111111111, measurePolicyMaybeCachedBoxMeasurePolicy111111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111111111, currentCompositionLocalMap111111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111111111, Integer.valueOf(iHashCode111111111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111111111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111111111, modifierMaterializeModifier111111111, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance111116 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN1110 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource117 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource117, label, modifierM2092sizeVpY3zN1110, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z11113 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i11111111 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11113, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z11113, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111111 & 112) | (i11111111 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z11113;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize111115 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize111115, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 805306368;
            if ((i3 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                if (i16 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i17 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                if (i8 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i10 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i12 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                }
                stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                composerStartRestartGroup.startReplaceGroup(1903842453);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                ProvidableCompositionLocal<TextStyle> localTextStyle111115 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume111115 = composerStartRestartGroup.consume(localTextStyle111115);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                jM8877getColor0d7_KjU = ((TextStyle) objConsume111115).m8877getColor0d7_KjU();
                if (jM8877getColor0d7_KjU == 16) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                }
                long j118 = jM8877getColor0d7_KjU;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<TextStyle> localTextStyle111116 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume111116 = composerStartRestartGroup.consume(localTextStyle111116);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                textStyleMerge = ((TextStyle) objConsume111116).merge(new TextStyle(j118, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                Modifier modifierWrapContentSize$default118 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                function3 = function2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode111111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap111111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default118);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i14 = i3;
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
                Composer composerM5689constructorimpl111111112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl111111112, measurePolicyMaybeCachedBoxMeasurePolicy111111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl111111112, currentCompositionLocalMap111111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl111111112, Integer.valueOf(iHashCode111111112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl111111112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl111111112, modifierMaterializeModifier111111112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                if (z11) {
                    composerStartRestartGroup.startReplaceGroup(-273079270);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111113 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111111113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111111113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    modifier4 = companion;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl111111113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111111113, measurePolicyMaybeCachedBoxMeasurePolicy111111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111111113, currentCompositionLocalMap111111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111111113, Integer.valueOf(iHashCode111111113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111111113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111111113, modifierMaterializeModifier111111113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance111117 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                    int i11111112 = i14 >> 6;
                    z16 = z4;
                    i15 = i14;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111112 & 14) | 12610944 | (i11111112 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    composer3 = composerStartRestartGroup;
                    Modifier modifierMatchParentSize111116 = boxScopeInstance111117.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance111117.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                    Alignment bottomEnd118 = Alignment.INSTANCE.getBottomEnd();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111114 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd118, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap111111114 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111111114 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize111116);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl111111114 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl111111114, measurePolicyMaybeCachedBoxMeasurePolicy111111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111111114, currentCompositionLocalMap111111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111111114, Integer.valueOf(iHashCode111111114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111111114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111111114, modifierMaterializeModifier111111114, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance111118 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                    Modifier modifierM2092sizeVpY3zN1111 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                    Painter painterPainterResource118 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                    if (z16) {
                        midGrey = ColorKt.getRed();
                    } else {
                        midGrey = ColorKt.getMidGrey();
                    }
                    z13 = false;
                    IconKt.m3744Iconww6aTOc(painterPainterResource118, label, modifierM2092sizeVpY3zN1111, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    z15 = z16;
                    z14 = true;
                } else {
                    modifier4 = companion;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    final boolean z11114 = z4;
                    i15 = i14;
                    z13 = false;
                    composerStartRestartGroup.startReplaceGroup(-271021831);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                    int i11111113 = i15 >> 6;
                    z14 = true;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11114, str5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z11114, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111113 & 112) | (i11111113 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    z15 = z11114;
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                }
                if (z11) {
                    composer3.startReplaceGroup(822581450);
                    ComposerKt.sourceInformation(composer3, "149@6172L59");
                    Modifier modifierMatchParentSize111117 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    if ((i15 & 234881024) == 67108864) {
                        z13 = z14;
                    }
                    objRememberedValue2 = composer3.rememberedValue();
                    if (z13) {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    } else {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize111117, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                    composer3.endReplaceGroup();
                } else {
                    function4 = function3;
                    composer3.startReplaceGroup(822584630);
                    composer3.endReplaceGroup();
                    modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                }
                TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function4;
                composer2 = composer3;
                z9 = z11;
                mutableInteractionSource2 = mutableInteractionSource3;
                modifier3 = modifier4;
                z8 = z12;
                str3 = str5;
                z7 = z15;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function1 = function0;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                z7 = z4;
                str3 = str2;
                z8 = z5;
                z9 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        z5 = z2;
        i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        i10 = i2 & 256;
        if (i10 != 0) {
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i11 = 67108864;
                } else {
                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i11;
            }
            i12 = i2 & 512;
            if (i12 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i13 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i13 = 268435456;
                    }
                    i3 |= i13;
                }
                if ((i3 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                    if (i16 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i17 != 0) {
                        z4 = false;
                    }
                    if (i4 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        z10 = false;
                    } else {
                        z10 = z5;
                    }
                    if (i8 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    if (i10 != 0) {
                        function2 = null;
                    } else {
                        function2 = function0;
                    }
                    if (i12 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                    }
                    stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                    composerStartRestartGroup.startReplaceGroup(1903842453);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                    ProvidableCompositionLocal<TextStyle> localTextStyle111117 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111117 = composerStartRestartGroup.consume(localTextStyle111117);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = ((TextStyle) objConsume111117).m8877getColor0d7_KjU();
                    if (jM8877getColor0d7_KjU == 16) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                    }
                    long j119 = jM8877getColor0d7_KjU;
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<TextStyle> localTextStyle111118 = TextKt.getLocalTextStyle();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111118 = composerStartRestartGroup.consume(localTextStyle111118);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    textStyleMerge = ((TextStyle) objConsume111118).merge(new TextStyle(j119, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                    Modifier modifierWrapContentSize$default119 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    function3 = function2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default119);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i14 = i3;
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
                    Composer composerM5689constructorimpl111111115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111111115, measurePolicyMaybeCachedBoxMeasurePolicy111111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111111115, currentCompositionLocalMap111111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111111115, Integer.valueOf(iHashCode111111115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111111115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111111115, modifierMaterializeModifier111111115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                    if (z11) {
                        composerStartRestartGroup.startReplaceGroup(-273079270);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111116 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap111111116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111111116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        modifier4 = companion;
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl111111116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl111111116, measurePolicyMaybeCachedBoxMeasurePolicy111111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111111116, currentCompositionLocalMap111111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111111116, Integer.valueOf(iHashCode111111116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111111116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111111116, modifierMaterializeModifier111111116, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance111119 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                        int i11111114 = i14 >> 6;
                        z16 = z4;
                        i15 = i14;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111114 & 14) | 12610944 | (i11111114 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        composer3 = composerStartRestartGroup;
                        Modifier modifierMatchParentSize111118 = boxScopeInstance111119.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance111119.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                        Alignment bottomEnd119 = Alignment.INSTANCE.getBottomEnd();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111117 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd119, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode111111117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap111111117 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111111117 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize111118);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl111111117 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl111111117, measurePolicyMaybeCachedBoxMeasurePolicy111111117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl111111117, currentCompositionLocalMap111111117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl111111117, Integer.valueOf(iHashCode111111117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl111111117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl111111117, modifierMaterializeModifier111111117, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance1111110 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                        Modifier modifierM2092sizeVpY3zN1112 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                        Painter painterPainterResource119 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                        if (z16) {
                            midGrey = ColorKt.getRed();
                        } else {
                            midGrey = ColorKt.getMidGrey();
                        }
                        z13 = false;
                        IconKt.m3744Iconww6aTOc(painterPainterResource119, label, modifierM2092sizeVpY3zN1112, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        z15 = z16;
                        z14 = true;
                    } else {
                        modifier4 = companion;
                        str5 = str4;
                        z12 = z10;
                        boxScopeInstance2 = boxScopeInstance;
                        final boolean z11115 = z4;
                        i15 = i14;
                        z13 = false;
                        composerStartRestartGroup.startReplaceGroup(-271021831);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                        int i11111115 = i15 >> 6;
                        z14 = true;
                        CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11115, str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), z11115, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111115 & 112) | (i11111115 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                        z15 = z11115;
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    if (z11) {
                        composer3.startReplaceGroup(822581450);
                        ComposerKt.sourceInformation(composer3, "149@6172L59");
                        Modifier modifierMatchParentSize111119 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                        ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                        if ((i15 & 234881024) == 67108864) {
                            z13 = z14;
                        }
                        objRememberedValue2 = composer3.rememberedValue();
                        if (z13) {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        } else {
                            function4 = function3;
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize111119, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                        composer3.endReplaceGroup();
                    } else {
                        function4 = function3;
                        composer3.startReplaceGroup(822584630);
                        composer3.endReplaceGroup();
                        modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    }
                    TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function1 = function4;
                    composer2 = composer3;
                    z9 = z11;
                    mutableInteractionSource2 = mutableInteractionSource3;
                    modifier3 = modifier4;
                    z8 = z12;
                    str3 = str5;
                    z7 = z15;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    function1 = function0;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    z7 = z4;
                    str3 = str2;
                    z8 = z5;
                    z9 = z3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 805306368;
            if ((i3 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                if (i16 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i17 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                if (i8 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i10 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i12 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                }
                stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                composerStartRestartGroup.startReplaceGroup(1903842453);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                ProvidableCompositionLocal<TextStyle> localTextStyle111119 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume111119 = composerStartRestartGroup.consume(localTextStyle111119);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                jM8877getColor0d7_KjU = ((TextStyle) objConsume111119).m8877getColor0d7_KjU();
                if (jM8877getColor0d7_KjU == 16) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                }
                long j1110 = jM8877getColor0d7_KjU;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<TextStyle> localTextStyle1111110 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1111110 = composerStartRestartGroup.consume(localTextStyle1111110);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                textStyleMerge = ((TextStyle) objConsume1111110).merge(new TextStyle(j1110, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                Modifier modifierWrapContentSize$default1110 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111118 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                function3 = function2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode111111118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap111111118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111111118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default1110);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i14 = i3;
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
                Composer composerM5689constructorimpl111111118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl111111118, measurePolicyMaybeCachedBoxMeasurePolicy111111118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl111111118, currentCompositionLocalMap111111118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl111111118, Integer.valueOf(iHashCode111111118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl111111118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl111111118, modifierMaterializeModifier111111118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                if (z11) {
                    composerStartRestartGroup.startReplaceGroup(-273079270);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy111111119 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111111119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111111119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111111119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    modifier4 = companion;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl111111119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111111119, measurePolicyMaybeCachedBoxMeasurePolicy111111119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111111119, currentCompositionLocalMap111111119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111111119, Integer.valueOf(iHashCode111111119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111111119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111111119, modifierMaterializeModifier111111119, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1111111 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                    int i11111116 = i14 >> 6;
                    z16 = z4;
                    i15 = i14;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111116 & 14) | 12610944 | (i11111116 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    composer3 = composerStartRestartGroup;
                    Modifier modifierMatchParentSize1111110 = boxScopeInstance1111111.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1111111.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                    Alignment bottomEnd1110 = Alignment.INSTANCE.getBottomEnd();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111110 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd1110, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111111110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1111111110 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111111110 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1111110);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl1111111110 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl1111111110, measurePolicyMaybeCachedBoxMeasurePolicy1111111110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111110, currentCompositionLocalMap1111111110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111111110, Integer.valueOf(iHashCode1111111110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111111110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111110, modifierMaterializeModifier1111111110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1111112 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                    Modifier modifierM2092sizeVpY3zN1113 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                    Painter painterPainterResource1110 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                    if (z16) {
                        midGrey = ColorKt.getRed();
                    } else {
                        midGrey = ColorKt.getMidGrey();
                    }
                    z13 = false;
                    IconKt.m3744Iconww6aTOc(painterPainterResource1110, label, modifierM2092sizeVpY3zN1113, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    z15 = z16;
                    z14 = true;
                } else {
                    modifier4 = companion;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    final boolean z11116 = z4;
                    i15 = i14;
                    z13 = false;
                    composerStartRestartGroup.startReplaceGroup(-271021831);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                    int i11111117 = i15 >> 6;
                    z14 = true;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11116, str5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z11116, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111117 & 112) | (i11111117 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    z15 = z11116;
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                }
                if (z11) {
                    composer3.startReplaceGroup(822581450);
                    ComposerKt.sourceInformation(composer3, "149@6172L59");
                    Modifier modifierMatchParentSize1111111 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    if ((i15 & 234881024) == 67108864) {
                        z13 = z14;
                    }
                    objRememberedValue2 = composer3.rememberedValue();
                    if (z13) {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    } else {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1111111, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                    composer3.endReplaceGroup();
                } else {
                    function4 = function3;
                    composer3.startReplaceGroup(822584630);
                    composer3.endReplaceGroup();
                    modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                }
                TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function4;
                composer2 = composer3;
                z9 = z11;
                mutableInteractionSource2 = mutableInteractionSource3;
                modifier3 = modifier4;
                z8 = z12;
                str3 = str5;
                z7 = z15;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function1 = function0;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                z7 = z4;
                str3 = str2;
                z8 = z5;
                z9 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        i12 = i2 & 512;
        if (i12 != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i13 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i13 = 268435456;
                }
                i3 |= i13;
            }
            if ((i3 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                if (i16 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i17 != 0) {
                    z4 = false;
                }
                if (i4 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    z10 = false;
                } else {
                    z10 = z5;
                }
                if (i8 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                if (i10 != 0) {
                    function2 = null;
                } else {
                    function2 = function0;
                }
                if (i12 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
                }
                stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
                composerStartRestartGroup.startReplaceGroup(1903842453);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
                ProvidableCompositionLocal<TextStyle> localTextStyle1111111 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1111111 = composerStartRestartGroup.consume(localTextStyle1111111);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                jM8877getColor0d7_KjU = ((TextStyle) objConsume1111111).m8877getColor0d7_KjU();
                if (jM8877getColor0d7_KjU == 16) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
                }
                long j1111 = jM8877getColor0d7_KjU;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<TextStyle> localTextStyle1111112 = TextKt.getLocalTextStyle();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1111112 = composerStartRestartGroup.consume(localTextStyle1111112);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                textStyleMerge = ((TextStyle) objConsume1111112).merge(new TextStyle(j1111, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
                Modifier modifierWrapContentSize$default1111 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111111 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                function3 = function2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1111111111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap1111111111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111111111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default1111);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i14 = i3;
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
                Composer composerM5689constructorimpl1111111111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl1111111111, measurePolicyMaybeCachedBoxMeasurePolicy1111111111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1111111111, currentCompositionLocalMap1111111111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1111111111, Integer.valueOf(iHashCode1111111111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1111111111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1111111111, modifierMaterializeModifier1111111111, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
                if (z11) {
                    composerStartRestartGroup.startReplaceGroup(-273079270);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111112 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111111112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap1111111112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111111112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    modifier4 = companion;
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl1111111112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl1111111112, measurePolicyMaybeCachedBoxMeasurePolicy1111111112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111112, currentCompositionLocalMap1111111112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111111112, Integer.valueOf(iHashCode1111111112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111111112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111112, modifierMaterializeModifier1111111112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1111113 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                    int i11111118 = i14 >> 6;
                    z16 = z4;
                    i15 = i14;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111118 & 14) | 12610944 | (i11111118 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    composer3 = composerStartRestartGroup;
                    Modifier modifierMatchParentSize1111112 = boxScopeInstance1111113.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1111113.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                    Alignment bottomEnd1111 = Alignment.INSTANCE.getBottomEnd();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111113 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd1111, false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode1111111113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1111111113 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111111113 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1111112);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl1111111113 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl1111111113, measurePolicyMaybeCachedBoxMeasurePolicy1111111113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111113, currentCompositionLocalMap1111111113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl1111111113, Integer.valueOf(iHashCode1111111113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl1111111113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl1111111113, modifierMaterializeModifier1111111113, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance1111114 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                    Modifier modifierM2092sizeVpY3zN1114 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                    Painter painterPainterResource1111 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                    if (z16) {
                        midGrey = ColorKt.getRed();
                    } else {
                        midGrey = ColorKt.getMidGrey();
                    }
                    z13 = false;
                    IconKt.m3744Iconww6aTOc(painterPainterResource1111, label, modifierM2092sizeVpY3zN1114, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    z15 = z16;
                    z14 = true;
                } else {
                    modifier4 = companion;
                    str5 = str4;
                    z12 = z10;
                    boxScopeInstance2 = boxScopeInstance;
                    final boolean z11117 = z4;
                    i15 = i14;
                    z13 = false;
                    composerStartRestartGroup.startReplaceGroup(-271021831);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                    int i11111119 = i15 >> 6;
                    z14 = true;
                    CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11117, str5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), z11117, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i11111119 & 112) | (i11111119 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                    z15 = z11117;
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                }
                if (z11) {
                    composer3.startReplaceGroup(822581450);
                    ComposerKt.sourceInformation(composer3, "149@6172L59");
                    Modifier modifierMatchParentSize1111113 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                    ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                    if ((i15 & 234881024) == 67108864) {
                        z13 = z14;
                    }
                    objRememberedValue2 = composer3.rememberedValue();
                    if (z13) {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    } else {
                        function4 = function3;
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1111113, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                    composer3.endReplaceGroup();
                } else {
                    function4 = function3;
                    composer3.startReplaceGroup(822584630);
                    composer3.endReplaceGroup();
                    modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                }
                TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function4;
                composer2 = composer3;
                z9 = z11;
                mutableInteractionSource2 = mutableInteractionSource3;
                modifier3 = modifier4;
                z8 = z12;
                str3 = str5;
                z7 = z15;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                function1 = function0;
                mutableInteractionSource2 = mutableInteractionSource;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier2;
                z7 = z4;
                str3 = str2;
                z8 = z5;
                z9 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 805306368;
        if ((i3 & 306783379) != 306783378) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
            if (i16 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i17 != 0) {
                z4 = false;
            }
            if (i4 != 0) {
                str4 = "";
            } else {
                str4 = str2;
            }
            if (i6 != 0) {
                z10 = false;
            } else {
                z10 = z5;
            }
            if (i8 != 0) {
                z11 = true;
            } else {
                z11 = z3;
            }
            if (i10 != 0) {
                function2 = null;
            } else {
                function2 = function0;
            }
            if (i12 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1903837254, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableInteractionSource3 = (MutableInteractionSource) objRememberedValue3;
            } else {
                mutableInteractionSource3 = mutableInteractionSource;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(270137215, i3, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView (CCCMaterialDropDownView.kt:55)");
            }
            stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(mutableInteractionSource3, composerStartRestartGroup, (i3 >> 27) & 14);
            composerStartRestartGroup.startReplaceGroup(1903842453);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*61@2558L39,58@2449L149");
            ProvidableCompositionLocal<TextStyle> localTextStyle1111113 = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume1111113 = composerStartRestartGroup.consume(localTextStyle1111113);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            jM8877getColor0d7_KjU = ((TextStyle) objConsume1111113).m8877getColor0d7_KjU();
            if (jM8877getColor0d7_KjU == 16) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1589935148, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                jM8877getColor0d7_KjU = dropDownTextColor(false, false, (MutableInteractionSource) objRememberedValue, composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE).getValue().m6597unboximpl();
            }
            long j1112 = jM8877getColor0d7_KjU;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<TextStyle> localTextStyle1111114 = TextKt.getLocalTextStyle();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume1111114 = composerStartRestartGroup.consume(localTextStyle1111114);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            textStyleMerge = ((TextStyle) objConsume1111114).merge(new TextStyle(j1112, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777214, (DefaultConstructorMarker) null));
            Modifier modifierWrapContentSize$default1112 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111114 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            function3 = function2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode1111111114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap1111111114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111111114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentSize$default1112);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            i14 = i3;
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
            Composer composerM5689constructorimpl1111111114 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl1111111114, measurePolicyMaybeCachedBoxMeasurePolicy1111111114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl1111111114, currentCompositionLocalMap1111111114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl1111111114, Integer.valueOf(iHashCode1111111114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl1111111114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl1111111114, modifierMaterializeModifier1111111114, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -273052082, "C146@6051L239:CCCMaterialDropDownView.kt#odpykx");
            if (z11) {
                composerStartRestartGroup.startReplaceGroup(-273079270);
                ComposerKt.sourceInformation(composerStartRestartGroup, "67@2786L2059");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111115 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1111111115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap1111111115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111111115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                modifier4 = companion;
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl1111111115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl1111111115, measurePolicyMaybeCachedBoxMeasurePolicy1111111115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1111111115, currentCompositionLocalMap1111111115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1111111115, Integer.valueOf(iHashCode1111111115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1111111115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1111111115, modifierMaterializeModifier1111111115, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1111115 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136450092, "C92@3947L38,73@3030L395,82@3503L330,68@2830L1278,97@4126L705:CCCMaterialDropDownView.kt#odpykx");
                int i111111110 = i14 >> 6;
                z16 = z4;
                i15 = i14;
                str5 = str4;
                z12 = z10;
                boxScopeInstance2 = boxScopeInstance;
                CCCTextFieldKt.CCCTextField(value, onTextChange, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), true, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(-698921724, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$0(label, value, stateCollectIsFocusedAsState, z10, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(394250647, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$0$1(z4, str4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), z16, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111111110 & 14) | 12610944 | (i111111110 & 112), (i14 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                composer3 = composerStartRestartGroup;
                Modifier modifierMatchParentSize1111114 = boxScopeInstance1111115.matchParentSize(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance1111115.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null), Dp.m9424constructorimpl(6.0f)));
                Alignment bottomEnd1112 = Alignment.INSTANCE.getBottomEnd();
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy1111111116 = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd1112, false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1111111116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap1111111116 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111111116 = ComposedModifierKt.materializeModifier(composer3, modifierMatchParentSize1111114);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl1111111116 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl1111111116, measurePolicyMaybeCachedBoxMeasurePolicy1111111116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1111111116, currentCompositionLocalMap1111111116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1111111116, Integer.valueOf(iHashCode1111111116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1111111116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1111111116, modifierMaterializeModifier1111111116, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance1111116 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1809097624, "C109@4636L41,105@4462L351:CCCMaterialDropDownView.kt#odpykx");
                Modifier modifierM2092sizeVpY3zN1115 = SizeKt.m2092sizeVpY3zN4(RotateKt.rotate(Modifier.INSTANCE, 270.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(12.0f));
                Painter painterPainterResource1112 = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer3, 0);
                if (z16) {
                    midGrey = ColorKt.getRed();
                } else {
                    midGrey = ColorKt.getMidGrey();
                }
                z13 = false;
                IconKt.m3744Iconww6aTOc(painterPainterResource1112, label, modifierM2092sizeVpY3zN1115, midGrey, composer3, Painter.$stable | 384 | (i15 & 112), 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
                z15 = z16;
                z14 = true;
            } else {
                modifier4 = companion;
                str5 = str4;
                z12 = z10;
                boxScopeInstance2 = boxScopeInstance;
                final boolean z11118 = z4;
                i15 = i14;
                z13 = false;
                composerStartRestartGroup.startReplaceGroup(-271021831);
                ComposerKt.sourceInformation(composerStartRestartGroup, "141@5934L38,121@5056L367,130@5493L302,116@4875L1156");
                int i111111111 = i15 >> 6;
                z14 = true;
                CCCTextFieldKt.CCCTextField(value, onTextChange, modifier4, false, true, false, textStyleMerge, ComposableLambdaKt.rememberComposableLambda(1876935943, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$1(label, value, stateCollectIsFocusedAsState, z12, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(613995418, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$2(z11118, str5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), z11118, null, null, null, true, 0, 0, false, null, null, null, RectangleShapeKt.getRectangleShape(), CCCTextFieldKt.provideCCCTextFieldDefaultColors(true, composerStartRestartGroup, 6), composerStartRestartGroup, (i111111111 & 112) | (i111111111 & 14) | 12610560 | ((i15 << 6) & 896), (i15 & 57344) | 100666368, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33267488);
                z15 = z11118;
                composer3 = composerStartRestartGroup;
                composer3.endReplaceGroup();
            }
            if (z11) {
                composer3.startReplaceGroup(822581450);
                ComposerKt.sourceInformation(composer3, "149@6172L59");
                Modifier modifierMatchParentSize1111115 = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
                ComposerKt.sourceInformationMarkerStart(composer3, 822581760, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
                if ((i15 & 234881024) == 67108864) {
                    z13 = z14;
                }
                objRememberedValue2 = composer3.rememberedValue();
                if (z13) {
                    function4 = function3;
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                } else {
                    function4 = function3;
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$3$3$0(function4);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                modifierMatchParentSize = ClickableKt.m1490clickableoSLSa3U$default(modifierMatchParentSize1111115, false, null, null, null, (Function0) objRememberedValue2, 15, null);
                composer3.endReplaceGroup();
            } else {
                function4 = function3;
                composer3.startReplaceGroup(822584630);
                composer3.endReplaceGroup();
                modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
            }
            TextKt.m4297TextNvy7gAk("", modifierMatchParentSize, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262140);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function4;
            composer2 = composer3;
            z9 = z11;
            mutableInteractionSource2 = mutableInteractionSource3;
            modifier3 = modifier4;
            z8 = z12;
            str3 = str5;
            z7 = z15;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            function1 = function0;
            mutableInteractionSource2 = mutableInteractionSource;
            composer2 = composerStartRestartGroup;
            modifier3 = modifier2;
            z7 = z4;
            str3 = str2;
            z8 = z5;
            z9 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCMaterialDropDownViewKt.CCCMaterialDropDownView$lambda$4(modifier3, label, value, onTextChange, z7, str3, z8, z9, function1, mutableInteractionSource2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCMaterialDropDownView$lambda$3$0$0(String str, String str2, State state, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:CCCMaterialDropDownView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-698921724, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView.<anonymous>.<anonymous>.<anonymous> (CCCMaterialDropDownView.kt:74)");
            }
            if (str.length() > 0) {
                composer.startReplaceGroup(424430939);
                ComposerKt.sourceInformation(composer, "75@3110L267");
                Modifier modifierM2004offsetVpY3zN4$default = OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, 0.0f, (str2.length() != 0 || CCCMaterialDropDownView$lambda$1(state)) ? Dp.m9424constructorimpl(0.0f) : CCCTextFieldKt.getLabelOffsetInY(), 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2004offsetVpY3zN4$default);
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 852503798, "C76@3241L29:CCCMaterialDropDownView.kt#odpykx");
                TextKt.m4297TextNvy7gAk(str, null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262126);
                Composer composer2 = composer;
                if (z) {
                    composer2.startReplaceGroup(-1496518113);
                    ComposerKt.sourceInformation(composer2, "77@3319L28");
                    TextKt.m4297TextNvy7gAk(" *", null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262126);
                    composer2 = composer;
                } else {
                    composer2.startReplaceGroup(852605663);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(424741342);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCMaterialDropDownView$lambda$3$0$1(boolean z, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:CCCMaterialDropDownView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(394250647, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView.<anonymous>.<anonymous>.<anonymous> (CCCMaterialDropDownView.kt:83)");
            }
            if (z && str.length() > 0) {
                composer.startReplaceGroup(917753065);
                ComposerKt.sourceInformation(composer, "84@3601L210");
                TextKt.m4297TextNvy7gAk(str, OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, CCCTextFieldKt.getSupportingTextOffsetInX(), 0.0f, 2, null), 0L, null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24624, 0, 262124);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1614224245);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCMaterialDropDownView$lambda$3$1(String str, String str2, State state, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:CCCMaterialDropDownView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1876935943, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView.<anonymous>.<anonymous> (CCCMaterialDropDownView.kt:122)");
            }
            if (str.length() > 0) {
                composer.startReplaceGroup(-380493684);
                ComposerKt.sourceInformation(composer, "123@5128L255");
                Modifier modifierM2004offsetVpY3zN4$default = OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, 0.0f, (str2.length() != 0 || CCCMaterialDropDownView$lambda$1(state)) ? Dp.m9424constructorimpl(0.0f) : CCCTextFieldKt.getLabelOffsetInY(), 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2004offsetVpY3zN4$default);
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -957110249, "C124@5255L29:CCCMaterialDropDownView.kt#odpykx");
                TextKt.m4297TextNvy7gAk(str, null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262126);
                Composer composer2 = composer;
                if (z) {
                    composer2.startReplaceGroup(246222434);
                    ComposerKt.sourceInformation(composer2, "125@5329L28");
                    TextKt.m4297TextNvy7gAk(" *", null, 0L, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262126);
                    composer2 = composer;
                } else {
                    composer2.startReplaceGroup(-957012228);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-380202501);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCMaterialDropDownView$lambda$3$2(boolean z, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:CCCMaterialDropDownView.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(613995418, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownView.<anonymous>.<anonymous> (CCCMaterialDropDownView.kt:131)");
            }
            if (z && str.length() > 0) {
                composer.startReplaceGroup(1639080220);
                ComposerKt.sourceInformation(composer, "132@5583L194");
                TextKt.m4297TextNvy7gAk(str, OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, CCCTextFieldKt.getSupportingTextOffsetInX(), 0.0f, 2, null), 0L, null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24624, 0, 262124);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-727934296);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCMaterialDropDownView$lambda$3$3$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final State<Color> dropDownTextColor(boolean z, boolean z2, InteractionSource interactionSource, Composer composer, int i) {
        long primaryText;
        Intrinsics.checkNotNullParameter(interactionSource, "interactionSource");
        ComposerKt.sourceInformationMarkerStart(composer, -1445884010, "C(dropDownTextColor)N(enabled,isError,interactionSource)163@6475L25,171@6662L33:CCCMaterialDropDownView.kt#odpykx");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1445884010, i, -1, "com.cccis.cccone.app.ui.compose.component.dropDownTextColor (CCCMaterialDropDownView.kt:162)");
        }
        State<Boolean> stateCollectIsFocusedAsState = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composer, (i >> 6) & 14);
        if (!z) {
            primaryText = ColorKt.getPrimaryText();
        } else if (z2) {
            primaryText = ColorKt.getRed();
        } else {
            primaryText = dropDownTextColor$lambda$0(stateCollectIsFocusedAsState) ? ColorKt.getPrimaryText() : ColorKt.getPrimaryText();
        }
        State<Color> stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Color.m6577boximpl(primaryText), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return stateRememberUpdatedState;
    }

    public static final void Preview_CCCMaterialDropDown(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1806548853);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CCCMaterialDropDown)177@6760L566:CCCMaterialDropDownView.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1806548853, i, -1, "com.cccis.cccone.app.ui.compose.component.Preview_CCCMaterialDropDown (CCCMaterialDropDownView.kt:176)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1008884282, "C181@6927L2,178@6822L223,187@7055L30,192@7202L2,189@7095L225:CCCMaterialDropDownView.kt#odpykx");
            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(69.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -725278451, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCMaterialDropDownViewKt.Preview_CCCMaterialDropDown$lambda$0$0$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialDropDownView(modifierM2095width3ABfNKs, "State", "", (Function1) objRememberedValue, false, null, true, false, null, null, composerStartRestartGroup, 1600950, PDF417Common.MAX_CODEWORDS_IN_BARCODE);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
            Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(69.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -725269651, "CC(remember):CCCMaterialDropDownView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCMaterialDropDownViewKt.Preview_CCCMaterialDropDown$lambda$0$1$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialDropDownView(modifierM2095width3ABfNKs2, "State", "CA", (Function1) objRememberedValue2, false, null, true, false, null, null, composerStartRestartGroup, 1600950, PDF417Common.MAX_CODEWORDS_IN_BARCODE);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCMaterialDropDownViewKt.Preview_CCCMaterialDropDown$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_CCCMaterialDropDown$lambda$0$0$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview_CCCMaterialDropDown$lambda$0$1$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final boolean CCCMaterialDropDownView$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean dropDownTextColor$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
