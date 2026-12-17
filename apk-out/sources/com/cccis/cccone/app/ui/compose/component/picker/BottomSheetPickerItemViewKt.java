package com.cccis.cccone.app.ui.compose.component.picker;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BottomSheetPickerItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aj\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00072\u0006\u0010\b\u001a\u00020\t2!\b\u0002\u0010\n\u001a\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"BottomSheetPickerItemView", "", "T", "", "modifier", "Landroidx/compose/ui/Modifier;", "item", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "isSelected", "", "itemView", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "BottomSheetPickerItemViewPreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetPickerItemViewKt {
    static final Unit BottomSheetPickerItemView$lambda$3(Modifier modifier, PickerItem pickerItem, boolean z, Function3 function3, Function0 function0, int i, int i2, Composer composer, int i3) {
        BottomSheetPickerItemView(modifier, pickerItem, z, function3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit BottomSheetPickerItemViewPreview$lambda$1(int i, Composer composer, int i2) {
        BottomSheetPickerItemViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x010f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0116  */
    /* JADX WARN: Code duplicated, block: B:80:0x011e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0185  */
    /* JADX WARN: Code duplicated, block: B:86:0x0191  */
    /* JADX WARN: Code duplicated, block: B:87:0x0195  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:91:0x0208  */
    /* JADX WARN: Code duplicated, block: B:93:0x0234  */
    /* JADX WARN: Code duplicated, block: B:94:0x0239  */
    /* JADX WARN: Code duplicated, block: B:98:0x0299  */
    public static final <T> void BottomSheetPickerItemView(Modifier modifier, final PickerItem<T> item, final boolean z, Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function3, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function4;
        int i4;
        Function0<Unit> function1;
        int i5;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        final Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function5;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function6;
        final Function0<Unit> function7;
        boolean z3;
        Object objRememberedValue;
        Function0<ComposeUiNode> constructor;
        long secondaryText;
        Function0<Unit> function8;
        Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function9;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer composerStartRestartGroup = composer.startRestartGroup(-832393201);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BottomSheetPickerItemView)N(modifier,item,isSelected,itemView,onClick)32@1372L2,37@1464L53,39@1579L13,34@1383L771:BottomSheetPickerItemView.kt#3pebwr");
        int i6 = i2 & 1;
        if (i6 != 0) {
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
            i3 |= composerStartRestartGroup.changedInstance(item) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                function4 = function3;
                i3 |= composerStartRestartGroup.changedInstance(function4) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function5 = function4;
                    function2 = function1;
                } else {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i7 != 0) {
                        function6 = null;
                    } else {
                        function6 = function4;
                    }
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065942319, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        function7 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function7 = function1;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-832393201, i3, -1, "com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemView (BottomSheetPickerItemView.kt:33)");
                    }
                    Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.bottomSheetItemHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065935684, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
                    z3 = (57344 & i3) == 16384;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$1$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default, false, null, null, null, (Function0) objRememberedValue, 15, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2113774829, "C:BottomSheetPickerItemView.kt#3pebwr");
                    if (function6 != null) {
                        composerStartRestartGroup.startReplaceGroup(2113782857);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "43@1701L14");
                        function6.invoke(item, composerStartRestartGroup, Integer.valueOf((14 & (i3 >> 3)) | ((i3 >> 6) & 112)));
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        function9 = function6;
                        function8 = function7;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2113851398);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "45@1745L393");
                        String display = item.getDisplay();
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
                        if (z) {
                            secondaryText = ColorKt.getPrimaryBlue();
                        } else {
                            secondaryText = ColorKt.getSecondaryText();
                        }
                        function8 = function7;
                        function9 = function6;
                        composer2 = composerStartRestartGroup;
                        TextKt.m4297TextNvy7gAk(display, modifierM2048paddingqDBjuR0$default, secondaryText, null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9282getStarte0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24624, 28032, 232424);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    function5 = function9;
                    function2 = function8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$3(modifier3, item, z, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function5 = function4;
                function2 = function1;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i7 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065942319, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function7 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function7 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-832393201, i3, -1, "com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemView (BottomSheetPickerItemView.kt:33)");
                }
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.bottomSheetItemHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065935684, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
                if ((57344 & i3) == 16384) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$1$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$1$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM1490clickableoSLSa3U$default2 = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default2, false, null, null, null, (Function0) objRememberedValue, 15, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default2);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2113774829, "C:BottomSheetPickerItemView.kt#3pebwr");
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceGroup(2113782857);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "43@1701L14");
                    function6.invoke(item, composerStartRestartGroup, Integer.valueOf((14 & (i3 >> 3)) | ((i3 >> 6) & 112)));
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    function9 = function6;
                    function8 = function7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(2113851398);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "45@1745L393");
                    String display2 = item.getDisplay();
                    Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
                    if (z) {
                        secondaryText = ColorKt.getPrimaryBlue();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    function8 = function7;
                    function9 = function6;
                    composer2 = composerStartRestartGroup;
                    TextKt.m4297TextNvy7gAk(display2, modifierM2048paddingqDBjuR0$default2, secondaryText, null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9282getStarte0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24624, 28032, 232424);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                function5 = function9;
                function2 = function8;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$3(modifier3, item, z, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function3;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function5 = function4;
                function2 = function1;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i7 != 0) {
                    function6 = null;
                } else {
                    function6 = function4;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065942319, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function7 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function7 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-832393201, i3, -1, "com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemView (BottomSheetPickerItemView.kt:33)");
                }
                Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.bottomSheetItemHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065935684, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
                if ((57344 & i3) == 16384) {
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$1$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$1$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM1490clickableoSLSa3U$default3 = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default3, false, null, null, null, (Function0) objRememberedValue, 15, null);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default3);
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
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2113774829, "C:BottomSheetPickerItemView.kt#3pebwr");
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceGroup(2113782857);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "43@1701L14");
                    function6.invoke(item, composerStartRestartGroup, Integer.valueOf((14 & (i3 >> 3)) | ((i3 >> 6) & 112)));
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    function9 = function6;
                    function8 = function7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(2113851398);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "45@1745L393");
                    String display3 = item.getDisplay();
                    Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
                    if (z) {
                        secondaryText = ColorKt.getPrimaryBlue();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    function8 = function7;
                    function9 = function6;
                    composer2 = composerStartRestartGroup;
                    TextKt.m4297TextNvy7gAk(display3, modifierM2048paddingqDBjuR0$default3, secondaryText, null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9282getStarte0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24624, 28032, 232424);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                function5 = function9;
                function2 = function8;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$3(modifier3, item, z, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function5 = function4;
            function2 = function1;
        } else {
            if (i6 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i7 != 0) {
                function6 = null;
            } else {
                function6 = function4;
            }
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065942319, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                function7 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function7 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-832393201, i3, -1, "com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemView (BottomSheetPickerItemView.kt:33)");
            }
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), PrimitiveResources_androidKt.dimensionResource(R.dimen.bottomSheetItemHeight, composerStartRestartGroup, 0)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1065935684, "CC(remember):BottomSheetPickerItemView.kt#9igjgp");
            if ((57344 & i3) == 16384) {
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$1$0(function7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$1$0(function7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default4 = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default4, false, null, null, null, (Function0) objRememberedValue, 15, null);
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default4);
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
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2113774829, "C:BottomSheetPickerItemView.kt#3pebwr");
            if (function6 != null) {
                composerStartRestartGroup.startReplaceGroup(2113782857);
                ComposerKt.sourceInformation(composerStartRestartGroup, "43@1701L14");
                function6.invoke(item, composerStartRestartGroup, Integer.valueOf((14 & (i3 >> 3)) | ((i3 >> 6) & 112)));
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                function9 = function6;
                function8 = function7;
            } else {
                composerStartRestartGroup.startReplaceGroup(2113851398);
                ComposerKt.sourceInformation(composerStartRestartGroup, "45@1745L393");
                String display4 = item.getDisplay();
                Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
                if (z) {
                    secondaryText = ColorKt.getPrimaryBlue();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                function8 = function7;
                function9 = function6;
                composer2 = composerStartRestartGroup;
                TextKt.m4297TextNvy7gAk(display4, modifierM2048paddingqDBjuR0$default4, secondaryText, null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9282getStarte0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer2, 24624, 28032, 232424);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
            function5 = function9;
            function2 = function8;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetPickerItemViewKt.BottomSheetPickerItemView$lambda$3(modifier3, item, z, function5, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetPickerItemView$lambda$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void BottomSheetPickerItemViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1141903257);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BottomSheetPickerItemViewPreview)62@2277L454:BottomSheetPickerItemView.kt#3pebwr");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1141903257, i, -1, "com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewPreview (BottomSheetPickerItemView.kt:61)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1834410373, "C63@2294L211,69@2514L211:BottomSheetPickerItemView.kt#3pebwr");
            BottomSheetPickerItemView(null, new PickerItem("0", InvoicePaymentType.OnAccount.getDisplayName(), InvoicePaymentType.OnAccount, false), false, null, null, composerStartRestartGroup, 384, 25);
            BottomSheetPickerItemView(null, new PickerItem("0", InvoicePaymentType.CreditCard.getDisplayName(), InvoicePaymentType.CreditCard, true), true, null, null, composerStartRestartGroup, 384, 25);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerItemViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BottomSheetPickerItemViewKt.BottomSheetPickerItemViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
