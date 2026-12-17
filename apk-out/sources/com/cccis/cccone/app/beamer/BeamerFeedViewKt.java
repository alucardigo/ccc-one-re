package com.cccis.cccone.app.beamer;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.ui.compose.component.FullScreenLoadingCloudViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.framework.ui.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: BeamerFeedView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aK\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"BeamerFeedView", "", "model", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "onClose", "Lkotlin/Function0;", "onLoadScript", "", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "androidApp", "loadingState", "Lcom/cccis/cccone/app/beamer/BeamerLoadingState;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BeamerFeedViewKt {
    static final Unit BeamerFeedView$lambda$6(BeamerFeedViewModel beamerFeedViewModel, Function0 function0, String str, Function1 function1, int i, int i2, Composer composer, int i3) {
        BeamerFeedView(beamerFeedViewModel, function0, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BeamerFeedView$lambda$1$0(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:109:0x0319  */
    /* JADX WARN: Code duplicated, block: B:110:0x032e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0337  */
    /* JADX WARN: Code duplicated, block: B:114:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:118:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:121:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:124:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:126:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:128:0x0525  */
    /* JADX WARN: Code duplicated, block: B:131:0x0535  */
    /* JADX WARN: Code duplicated, block: B:133:0x053f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0549  */
    /* JADX WARN: Code duplicated, block: B:137:0x0554  */
    /* JADX WARN: Code duplicated, block: B:140:0x0564  */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x0107  */
    /* JADX WARN: Code duplicated, block: B:75:0x0123  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0217  */
    /* JADX WARN: Code duplicated, block: B:91:0x0238  */
    /* JADX WARN: Code duplicated, block: B:94:0x0263  */
    /* JADX WARN: Code duplicated, block: B:98:0x0271  */
    public static final void BeamerFeedView(final BeamerFeedViewModel model, Function0<Unit> function0, String str, Function1<? super Exception, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function2;
        int i4;
        String str2;
        int i5;
        int i6;
        Function1<? super Exception, Unit> function3;
        int i7;
        int i8;
        boolean z;
        Composer composer2;
        final Function0<Unit> function4;
        final String str3;
        final Function1<? super Exception, Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<Unit> function6;
        final String str4;
        final Function1<? super Exception, Unit> function7;
        Object value;
        final String str5;
        final String beamerScript;
        final BeamerWebModel beamerWebModel;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        State stateCollectAsState;
        State stateCollectAsState2;
        Density density;
        Object objRememberedValue2;
        final Measurer2 measurer2;
        Object objRememberedValue3;
        final ConstraintLayoutScope constraintLayoutScope;
        Object objRememberedValue4;
        final MutableState mutableState;
        Object objRememberedValue5;
        final ConstraintSetForInlineDsl constraintSetForInlineDsl;
        Object objRememberedValue6;
        final MutableState mutableState2;
        final int i9;
        boolean zChangedInstance;
        MeasurePolicy measurePolicyRememberedValue;
        Object objRememberedValue7;
        boolean zChangedInstance2;
        Object objRememberedValue8;
        Composer composer3;
        final Function1<? super Exception, Unit> function8;
        Function0<ComposeUiNode> constructor;
        boolean z2;
        boolean z3;
        Object objRememberedValue9;
        Object objRememberedValue10;
        Object objRememberedValue11;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1674994046);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BeamerFeedView)N(model,onClose,onLoadScript,onError)63@2701L2,65@2774L2,68@2829L16,74@2992L24,75@3065L16,76@3131L16,77@3191L16,79@3213L2295:BeamerFeedView.kt#jnfo9y");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                function2 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    str2 = str;
                    if (composerStartRestartGroup.changed(str2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function3 = function1;
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i3;
                    if ((i8 & 1171) != 1170) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
                        if (i10 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                            objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                            }
                            function6 = (Function0) objRememberedValue11;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function6 = function2;
                        }
                        if (i4 != 0) {
                            str4 = null;
                        } else {
                            str4 = str2;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                            objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                            }
                            function7 = (Function1) objRememberedValue10;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function7 = function3;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
                        }
                        value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
                        if (value != null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        str5 = (String) value;
                        beamerScript = model.getBeamerScript();
                        beamerWebModel = model.getBeamerWebModel();
                        if (beamerWebModel != null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final boolean zBooleanValue = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                        stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
                        stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        composerStartRestartGroup.startReplaceGroup(-1003410150);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                        composerStartRestartGroup.startReplaceGroup(212064437);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                        composerStartRestartGroup.endReplaceGroup();
                        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localDensity);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (Density) objConsume;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Measurer2(density);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        measurer2 = (Measurer2) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new ConstraintLayoutScope();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        mutableState = (MutableState) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        mutableState2 = (MutableState) objRememberedValue6;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                        i9 = 257;
                        zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                        measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                            measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                                @Override // androidx.compose.ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: measure-3p2s80s */
                                public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    mutableState2.getValue();
                                    long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                                    mutableState.getValue();
                                    int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                    int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                    final Measurer2 measurer3 = measurer2;
                                    return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                            invoke2(placementScope);
                                            return Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(Placeable.PlacementScope placementScope) {
                                            measurer3.performLayout(placementScope, list, linkedHashMap);
                                        }
                                    }, 4, null);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                        }
                        MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    MutableState mutableState3 = mutableState;
                                    mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                                    constraintSetForInlineDsl.setKnownDirty(true);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        final Function0 function9 = (Function0) objRememberedValue7;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final Function0<Unit> function10 = function6;
                        String str6 = str4;
                        composer3 = composerStartRestartGroup;
                        LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                invoke(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i11) {
                                Composer composer5 = composer4;
                                ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                                if ((i11 & 3) == 2 && composer5.getSkipping()) {
                                    composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                                }
                                mutableState2.setValue(Unit.INSTANCE);
                                int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                                constraintLayoutScope.reset();
                                ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                                composer5.startReplaceGroup(-1098297972);
                                ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                                ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                                ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                                ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                                BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                                if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default2, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                                boolean zChangedInstance3 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                                BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                                if (zChangedInstance3 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                                }
                                Function1 function11 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                                BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                                if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                                }
                                Function1 function12 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                                boolean zChanged = composer5.changed(str5);
                                BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                                if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                AndroidView_androidKt.AndroidView(function11, modifierConstrainAs, null, function12, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                                if (zBooleanValue) {
                                    composer5.startReplaceGroup(-1096672271);
                                    ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                                    Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                                    Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                                    ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                                    boolean zChanged2 = composer5.changed(function10);
                                    BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                                    if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function10);
                                        composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                                    ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                                    BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                                    if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                                        composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer5);
                                    ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                                    composer5 = composer4;
                                    composer5.endReplaceGroup();
                                } else {
                                    composer5.startReplaceGroup(-1096147255);
                                    composer5.endReplaceGroup();
                                }
                                composer5.endReplaceGroup();
                                if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                    EffectsKt.SideEffect(function9, composer5, 6);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54), measurePolicy, composer3, 48, 0);
                        composer3.endReplaceGroup();
                        if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                            composer3.startReplaceGroup(-814660620);
                            ComposerKt.sourceInformation(composer3, "142@5574L28");
                            FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                            composer3.endReplaceGroup();
                            function8 = function7;
                        } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                            composer3.startReplaceGroup(-814513401);
                            ComposerKt.sourceInformation(composer3, "144@5677L1481");
                            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer3, 54);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                            function8 = function7;
                            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                            z2 = false;
                            TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                            TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                            composer3 = composer3;
                            ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChangedInstance3 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                            if ((i8 & 7168) == 2048) {
                                z2 = true;
                            }
                            z3 = zChangedInstance3 | z2;
                            objRememberedValue9 = composer3.rememberedValue();
                            if (z3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                                    }
                                };
                                composer3.updateRememberedValue(objRememberedValue9);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            function8 = function7;
                            composer3.startReplaceGroup(-813074784);
                            composer3.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        composer2 = composer3;
                        function4 = function10;
                        function5 = function8;
                        str3 = str6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composer2 = composerStartRestartGroup;
                        function4 = function2;
                        str3 = str2;
                        function5 = function3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function3 = function1;
                i8 = i3;
                if ((i8 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
                    if (i10 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        function6 = (Function0) objRememberedValue11;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        function7 = (Function1) objRememberedValue10;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
                    }
                    value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
                    if (value != null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    str5 = (String) value;
                    beamerScript = model.getBeamerScript();
                    beamerWebModel = model.getBeamerWebModel();
                    if (beamerWebModel != null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final boolean zBooleanValue2 = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                    stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(-1003410150);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                    composerStartRestartGroup.startReplaceGroup(212064437);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (Density) objConsume2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Measurer2(density);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    measurer2 = (Measurer2) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new ConstraintLayoutScope();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState2 = (MutableState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                    i9 = 257;
                    zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                    measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                                final Map linkedHashMap = new LinkedHashMap();
                                mutableState2.getValue();
                                long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                                mutableState.getValue();
                                int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                final Measurer2 measurer3 = measurer2;
                                return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Placeable.PlacementScope placementScope) {
                                        measurer3.performLayout(placementScope, list, linkedHashMap);
                                    }
                                }, 4, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                    } else {
                        measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                                final Map linkedHashMap = new LinkedHashMap();
                                mutableState2.getValue();
                                long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                                mutableState.getValue();
                                int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                final Measurer2 measurer3 = measurer2;
                                return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Placeable.PlacementScope placementScope) {
                                        measurer3.performLayout(placementScope, list, linkedHashMap);
                                    }
                                }, 4, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                    }
                    MeasurePolicy measurePolicy2 = (MeasurePolicy) measurePolicyRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                MutableState mutableState3 = mutableState;
                                mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                                constraintSetForInlineDsl.setKnownDirty(true);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    final Function0 function11 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function0 function12 = function6;
                    String str7 = str4;
                    composer3 = composerStartRestartGroup;
                    LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default2, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i11) {
                            Composer composer5 = composer4;
                            ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                            if ((i11 & 3) == 2 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer5.startReplaceGroup(-1098297972);
                            ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default3, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChangedInstance4 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                            BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                            if (zChangedInstance4 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                            }
                            Function1 function13 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                            }
                            Function1 function14 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChanged = composer5.changed(str5);
                            BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                            if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            AndroidView_androidKt.AndroidView(function13, modifierConstrainAs, null, function14, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                            if (zBooleanValue2) {
                                composer5.startReplaceGroup(-1096672271);
                                ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                                Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                                boolean zChanged2 = composer5.changed(function12);
                                BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                                if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function12);
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                                BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                                if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                                composer5 = composer4;
                                composer5.endReplaceGroup();
                            } else {
                                composer5.startReplaceGroup(-1096147255);
                                composer5.endReplaceGroup();
                            }
                            composer5.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function11, composer5, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), measurePolicy2, composer3, 48, 0);
                    composer3.endReplaceGroup();
                    if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                        composer3.startReplaceGroup(-814660620);
                        ComposerKt.sourceInformation(composer3, "142@5574L28");
                        FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                        composer3.endReplaceGroup();
                        function8 = function7;
                    } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                        composer3.startReplaceGroup(-814513401);
                        ComposerKt.sourceInformation(composer3, "144@5677L1481");
                        Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                        Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, composer3, 54);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                        function8 = function7;
                        ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                        z2 = false;
                        TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                        TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                        composer3 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChangedInstance4 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                        if ((i8 & 7168) == 2048) {
                            z2 = true;
                        }
                        z3 = zChangedInstance4 | z2;
                        objRememberedValue9 = composer3.rememberedValue();
                        if (z3) {
                            objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        } else {
                            objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        function8 = function7;
                        composer3.startReplaceGroup(-813074784);
                        composer3.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2 = composer3;
                    function4 = function12;
                    function5 = function8;
                    str3 = str7;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    function4 = function2;
                    str3 = str2;
                    function5 = function3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            str2 = str;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
                    if (i10 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        function6 = (Function0) objRememberedValue11;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        function7 = (Function1) objRememberedValue10;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
                    }
                    value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
                    if (value != null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    str5 = (String) value;
                    beamerScript = model.getBeamerScript();
                    beamerWebModel = model.getBeamerWebModel();
                    if (beamerWebModel != null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final boolean zBooleanValue3 = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                    stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(-1003410150);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                    composerStartRestartGroup.startReplaceGroup(212064437);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (Density) objConsume3;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Measurer2(density);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    measurer2 = (Measurer2) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new ConstraintLayoutScope();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState2 = (MutableState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                    i9 = 257;
                    zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                    measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                                final Map linkedHashMap = new LinkedHashMap();
                                mutableState2.getValue();
                                long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                                mutableState.getValue();
                                int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                final Measurer2 measurer3 = measurer2;
                                return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Placeable.PlacementScope placementScope) {
                                        measurer3.performLayout(placementScope, list, linkedHashMap);
                                    }
                                }, 4, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                    } else {
                        measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                                final Map linkedHashMap = new LinkedHashMap();
                                mutableState2.getValue();
                                long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                                mutableState.getValue();
                                int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                final Measurer2 measurer3 = measurer2;
                                return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Placeable.PlacementScope placementScope) {
                                        measurer3.performLayout(placementScope, list, linkedHashMap);
                                    }
                                }, 4, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                    }
                    MeasurePolicy measurePolicy3 = (MeasurePolicy) measurePolicyRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                MutableState mutableState3 = mutableState;
                                mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                                constraintSetForInlineDsl.setKnownDirty(true);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    final Function0 function13 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function0 function14 = function6;
                    String str8 = str4;
                    composer3 = composerStartRestartGroup;
                    LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default3, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i11) {
                            Composer composer5 = composer4;
                            ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                            if ((i11 & 3) == 2 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer5.startReplaceGroup(-1098297972);
                            ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default4, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChangedInstance5 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                            BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                            if (zChangedInstance5 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                            }
                            Function1 function15 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                            }
                            Function1 function16 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChanged = composer5.changed(str5);
                            BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                            if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            AndroidView_androidKt.AndroidView(function15, modifierConstrainAs, null, function16, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                            if (zBooleanValue3) {
                                composer5.startReplaceGroup(-1096672271);
                                ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                                Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                                boolean zChanged2 = composer5.changed(function14);
                                BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                                if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function14);
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                                BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                                if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                                composer5 = composer4;
                                composer5.endReplaceGroup();
                            } else {
                                composer5.startReplaceGroup(-1096147255);
                                composer5.endReplaceGroup();
                            }
                            composer5.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function13, composer5, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), measurePolicy3, composer3, 48, 0);
                    composer3.endReplaceGroup();
                    if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                        composer3.startReplaceGroup(-814660620);
                        ComposerKt.sourceInformation(composer3, "142@5574L28");
                        FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                        composer3.endReplaceGroup();
                        function8 = function7;
                    } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                        composer3.startReplaceGroup(-814513401);
                        ComposerKt.sourceInformation(composer3, "144@5677L1481");
                        Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                        Arrangement.HorizontalOrVertical center3 = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(center3, centerHorizontally3, composer3, 54);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                        function8 = function7;
                        ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                        z2 = false;
                        TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                        TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                        composer3 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChangedInstance5 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                        if ((i8 & 7168) == 2048) {
                            z2 = true;
                        }
                        z3 = zChangedInstance5 | z2;
                        objRememberedValue9 = composer3.rememberedValue();
                        if (z3) {
                            objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        } else {
                            objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        function8 = function7;
                        composer3.startReplaceGroup(-813074784);
                        composer3.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2 = composer3;
                    function4 = function14;
                    function5 = function8;
                    str3 = str8;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    function4 = function2;
                    str3 = str2;
                    function5 = function3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function1;
            i8 = i3;
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
                if (i10 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    function6 = (Function0) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    function7 = (Function1) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
                }
                value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
                if (value != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                str5 = (String) value;
                beamerScript = model.getBeamerScript();
                beamerWebModel = model.getBeamerWebModel();
                if (beamerWebModel != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean zBooleanValue4 = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                measurer2 = (Measurer2) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState2 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                i9 = 257;
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                } else {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                }
                MeasurePolicy measurePolicy4 = (MeasurePolicy) measurePolicyRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            MutableState mutableState3 = mutableState;
                            mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final Function0 function15 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function16 = function6;
                String str9 = str4;
                composer3 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default4, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i11) {
                        Composer composer5 = composer4;
                        ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i11 & 3) == 2 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer5.startReplaceGroup(-1098297972);
                        ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                        BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                        if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default5, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChangedInstance6 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                        BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                        if (zChangedInstance6 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                        }
                        Function1 function17 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                        BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                        if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                        }
                        Function1 function18 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChanged = composer5.changed(str5);
                        BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                        if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        AndroidView_androidKt.AndroidView(function17, modifierConstrainAs, null, function18, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                        if (zBooleanValue4) {
                            composer5.startReplaceGroup(-1096672271);
                            ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChanged2 = composer5.changed(function16);
                            BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                            if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function16);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                            composer5 = composer4;
                            composer5.endReplaceGroup();
                        } else {
                            composer5.startReplaceGroup(-1096147255);
                            composer5.endReplaceGroup();
                        }
                        composer5.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function15, composer5, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), measurePolicy4, composer3, 48, 0);
                composer3.endReplaceGroup();
                if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                    composer3.startReplaceGroup(-814660620);
                    ComposerKt.sourceInformation(composer3, "142@5574L28");
                    FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                    composer3.endReplaceGroup();
                    function8 = function7;
                } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                    composer3.startReplaceGroup(-814513401);
                    ComposerKt.sourceInformation(composer3, "144@5677L1481");
                    Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                    Arrangement.HorizontalOrVertical center4 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(center4, centerHorizontally4, composer3, 54);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                    function8 = function7;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                    z2 = false;
                    TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                    TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                    composer3 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                    boolean zChangedInstance6 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                    if ((i8 & 7168) == 2048) {
                        z2 = true;
                    }
                    z3 = zChangedInstance6 | z2;
                    objRememberedValue9 = composer3.rememberedValue();
                    if (z3) {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    function8 = function7;
                    composer3.startReplaceGroup(-813074784);
                    composer3.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = composer3;
                function4 = function16;
                function5 = function8;
                str3 = str9;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                function4 = function2;
                str3 = str2;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function0;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                str2 = str;
                if (composerStartRestartGroup.changed(str2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
                    if (i10 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        function6 = (Function0) objRememberedValue11;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        function7 = (Function1) objRememberedValue10;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
                    }
                    value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
                    if (value != null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    str5 = (String) value;
                    beamerScript = model.getBeamerScript();
                    beamerWebModel = model.getBeamerWebModel();
                    if (beamerWebModel != null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final boolean zBooleanValue5 = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                    stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
                    Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceGroup(-1003410150);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                    composerStartRestartGroup.startReplaceGroup(212064437);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                    composerStartRestartGroup.endReplaceGroup();
                    ProvidableCompositionLocal<Density> localDensity5 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (Density) objConsume5;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Measurer2(density);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    measurer2 = (Measurer2) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new ConstraintLayoutScope();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState2 = (MutableState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                    i9 = 257;
                    zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                    measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                                final Map linkedHashMap = new LinkedHashMap();
                                mutableState2.getValue();
                                long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                                mutableState.getValue();
                                int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                final Measurer2 measurer3 = measurer2;
                                return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Placeable.PlacementScope placementScope) {
                                        measurer3.performLayout(placementScope, list, linkedHashMap);
                                    }
                                }, 4, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                    } else {
                        measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                                final Map linkedHashMap = new LinkedHashMap();
                                mutableState2.getValue();
                                long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                                mutableState.getValue();
                                int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                                int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                                final Measurer2 measurer3 = measurer2;
                                return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Placeable.PlacementScope placementScope) {
                                        measurer3.performLayout(placementScope, list, linkedHashMap);
                                    }
                                }, 4, null);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                    }
                    MeasurePolicy measurePolicy5 = (MeasurePolicy) measurePolicyRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                MutableState mutableState3 = mutableState;
                                mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                                constraintSetForInlineDsl.setKnownDirty(true);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    final Function0 function17 = (Function0) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2) {
                        objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function0 function18 = function6;
                    String str10 = str4;
                    composer3 = composerStartRestartGroup;
                    LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default5, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                            invoke(composer4, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer4, int i11) {
                            Composer composer5 = composer4;
                            ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                            if ((i11 & 3) == 2 && composer5.getSkipping()) {
                                composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer5.startReplaceGroup(-1098297972);
                            ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default6, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChangedInstance7 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                            BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                            if (zChangedInstance7 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                            }
                            Function1 function19 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                            }
                            Function1 function110 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChanged = composer5.changed(str5);
                            BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                            if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            AndroidView_androidKt.AndroidView(function19, modifierConstrainAs, null, function110, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                            if (zBooleanValue5) {
                                composer5.startReplaceGroup(-1096672271);
                                ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                                Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                                boolean zChanged2 = composer5.changed(function18);
                                BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                                if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function18);
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                                ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                                BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                                if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                                    composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer5);
                                ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                                composer5 = composer4;
                                composer5.endReplaceGroup();
                            } else {
                                composer5.startReplaceGroup(-1096147255);
                                composer5.endReplaceGroup();
                            }
                            composer5.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function17, composer5, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54), measurePolicy5, composer3, 48, 0);
                    composer3.endReplaceGroup();
                    if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                        composer3.startReplaceGroup(-814660620);
                        ComposerKt.sourceInformation(composer3, "142@5574L28");
                        FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                        composer3.endReplaceGroup();
                        function8 = function7;
                    } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                        composer3.startReplaceGroup(-814513401);
                        ComposerKt.sourceInformation(composer3, "144@5677L1481");
                        Modifier modifierM1455backgroundbw27NRU$default5 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                        Arrangement.HorizontalOrVertical center5 = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal centerHorizontally5 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(center5, centerHorizontally5, composer3, 54);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                        function8 = function7;
                        ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                        z2 = false;
                        TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                        TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                        composer3 = composer3;
                        ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChangedInstance7 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                        if ((i8 & 7168) == 2048) {
                            z2 = true;
                        }
                        z3 = zChangedInstance7 | z2;
                        objRememberedValue9 = composer3.rememberedValue();
                        if (z3) {
                            objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        } else {
                            objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        function8 = function7;
                        composer3.startReplaceGroup(-813074784);
                        composer3.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2 = composer3;
                    function4 = function18;
                    function5 = function8;
                    str3 = str10;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    function4 = function2;
                    str3 = str2;
                    function5 = function3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function1;
            i8 = i3;
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
                if (i10 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    function6 = (Function0) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    function7 = (Function1) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
                }
                value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
                if (value != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                str5 = (String) value;
                beamerScript = model.getBeamerScript();
                beamerWebModel = model.getBeamerWebModel();
                if (beamerWebModel != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean zBooleanValue6 = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
                Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity6 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                measurer2 = (Measurer2) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState2 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                i9 = 257;
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                } else {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                }
                MeasurePolicy measurePolicy6 = (MeasurePolicy) measurePolicyRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            MutableState mutableState3 = mutableState;
                            mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final Function0 function19 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function110 = function6;
                String str11 = str4;
                composer3 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default6, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i11) {
                        Composer composer5 = composer4;
                        ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i11 & 3) == 2 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer5.startReplaceGroup(-1098297972);
                        ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                        BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                        if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default7, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChangedInstance8 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                        BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                        if (zChangedInstance8 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                        }
                        Function1 function111 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                        BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                        if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                        }
                        Function1 function112 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChanged = composer5.changed(str5);
                        BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                        if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        AndroidView_androidKt.AndroidView(function111, modifierConstrainAs, null, function112, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                        if (zBooleanValue6) {
                            composer5.startReplaceGroup(-1096672271);
                            ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChanged2 = composer5.changed(function110);
                            BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                            if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function110);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                            composer5 = composer4;
                            composer5.endReplaceGroup();
                        } else {
                            composer5.startReplaceGroup(-1096147255);
                            composer5.endReplaceGroup();
                        }
                        composer5.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function19, composer5, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), measurePolicy6, composer3, 48, 0);
                composer3.endReplaceGroup();
                if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                    composer3.startReplaceGroup(-814660620);
                    ComposerKt.sourceInformation(composer3, "142@5574L28");
                    FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                    composer3.endReplaceGroup();
                    function8 = function7;
                } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                    composer3.startReplaceGroup(-814513401);
                    ComposerKt.sourceInformation(composer3, "144@5677L1481");
                    Modifier modifierM1455backgroundbw27NRU$default6 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                    Arrangement.HorizontalOrVertical center6 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally6 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(center6, centerHorizontally6, composer3, 54);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default6);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                    function8 = function7;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                    z2 = false;
                    TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                    TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                    composer3 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                    boolean zChangedInstance8 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                    if ((i8 & 7168) == 2048) {
                        z2 = true;
                    }
                    z3 = zChangedInstance8 | z2;
                    objRememberedValue9 = composer3.rememberedValue();
                    if (z3) {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    function8 = function7;
                    composer3.startReplaceGroup(-813074784);
                    composer3.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = composer3;
                function4 = function110;
                function5 = function8;
                str3 = str11;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                function4 = function2;
                str3 = str2;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function3 = function1;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
                if (i10 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    function6 = (Function0) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    function7 = (Function1) objRememberedValue10;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
                }
                value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
                if (value != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                str5 = (String) value;
                beamerScript = model.getBeamerScript();
                beamerWebModel = model.getBeamerWebModel();
                if (beamerWebModel != null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean zBooleanValue7 = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
                stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
                Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity7 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume7;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                measurer2 = (Measurer2) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState2 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                i9 = 257;
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                } else {
                    measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                            final Map linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
                }
                MeasurePolicy measurePolicy7 = (MeasurePolicy) measurePolicyRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            MutableState mutableState3 = mutableState;
                            mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                final Function0 function111 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function112 = function6;
                String str12 = str4;
                composer3 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default7, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                        invoke(composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer4, int i11) {
                        Composer composer5 = composer4;
                        ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i11 & 3) == 2 && composer5.getSkipping()) {
                            composer5.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer5.startReplaceGroup(-1098297972);
                        ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                        BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                        if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default8, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChangedInstance9 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                        BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                        if (zChangedInstance9 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                        }
                        Function1 function113 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                        BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                        if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                        }
                        Function1 function114 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChanged = composer5.changed(str5);
                        BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                        if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        AndroidView_androidKt.AndroidView(function113, modifierConstrainAs, null, function114, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                        if (zBooleanValue7) {
                            composer5.startReplaceGroup(-1096672271);
                            ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                            boolean zChanged2 = composer5.changed(function112);
                            BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                            if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function112);
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                            ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                            BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                            if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                                composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer5);
                            ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                            composer5 = composer4;
                            composer5.endReplaceGroup();
                        } else {
                            composer5.startReplaceGroup(-1096147255);
                            composer5.endReplaceGroup();
                        }
                        composer5.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function111, composer5, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), measurePolicy7, composer3, 48, 0);
                composer3.endReplaceGroup();
                if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                    composer3.startReplaceGroup(-814660620);
                    ComposerKt.sourceInformation(composer3, "142@5574L28");
                    FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                    composer3.endReplaceGroup();
                    function8 = function7;
                } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                    composer3.startReplaceGroup(-814513401);
                    ComposerKt.sourceInformation(composer3, "144@5677L1481");
                    Modifier modifierM1455backgroundbw27NRU$default7 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                    Arrangement.HorizontalOrVertical center7 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally7 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(center7, centerHorizontally7, composer3, 54);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                    function8 = function7;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                    z2 = false;
                    TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                    TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                    composer3 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                    boolean zChangedInstance9 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                    if ((i8 & 7168) == 2048) {
                        z2 = true;
                    }
                    z3 = zChangedInstance9 | z2;
                    objRememberedValue9 = composer3.rememberedValue();
                    if (z3) {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    function8 = function7;
                    composer3.startReplaceGroup(-813074784);
                    composer3.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = composer3;
                function4 = function112;
                function5 = function8;
                str3 = str12;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                function4 = function2;
                str3 = str2;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function1;
        i8 = i3;
        if ((i8 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i8 & 1)) {
            if (i10 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943460292, "CC(remember):BeamerFeedView.kt#9igjgp");
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                function6 = (Function0) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function6 = function2;
            }
            if (i4 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i6 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 943462628, "CC(remember):BeamerFeedView.kt#9igjgp");
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BeamerFeedViewKt.BeamerFeedView$lambda$1$0((Exception) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                function7 = (Function1) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1674994046, i8, -1, "com.cccis.cccone.app.beamer.BeamerFeedView (BeamerFeedView.kt:66)");
            }
            value = SnapshotStateKt.collectAsState(model.getUrl(), null, composerStartRestartGroup, 0, 1).getValue();
            if (value != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            str5 = (String) value;
            beamerScript = model.getBeamerScript();
            beamerWebModel = model.getBeamerWebModel();
            if (beamerWebModel != null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final boolean zBooleanValue8 = ((Boolean) SnapshotStateKt.collectAsState(model.getShowCloseButton(), null, composerStartRestartGroup, 0, 1).getValue()).booleanValue();
            stateCollectAsState = SnapshotStateKt.collectAsState(model.getLoadingState(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getErrorMessage(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
            composerStartRestartGroup.startReplaceGroup(212064437);
            ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity8 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localDensity8);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume8;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Measurer2(density);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            measurer2 = (Measurer2) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState2 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            i9 = 257;
            zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope placementScope) {
                                measurer3.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            } else {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i9);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope placementScope) {
                                measurer3.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            MeasurePolicy measurePolicy8 = (MeasurePolicy) measurePolicyRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        MutableState mutableState3 = mutableState;
                        mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                        constraintSetForInlineDsl.setKnownDirty(true);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final Function0 function113 = (Function0) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Function0 function114 = function6;
            String str13 = str4;
            composer3 = composerStartRestartGroup;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierFillMaxSize$default8, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                    invoke(composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer4, int i11) {
                    Composer composer5 = composer4;
                    ComposerKt.sourceInformation(composer5, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i11 & 3) == 2 && composer5.getSkipping()) {
                        composer5.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1200550679, i11, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                    }
                    mutableState2.setValue(Unit.INSTANCE);
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    composer5.startReplaceGroup(-1098297972);
                    ComposerKt.sourceInformation(composer5, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    Modifier modifierFillMaxSize$default9 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer5, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
                    BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer5.rememberedValue();
                    if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
                        composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierFillMaxSize$default9, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer5, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
                    boolean zChangedInstance10 = composer5.changedInstance(model) | composer5.changed(beamerScript) | composer5.changed(str4) | composer5.changed(function7) | composer5.changedInstance(beamerWebModel);
                    BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer5.rememberedValue();
                    if (zChangedInstance10 || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(model, beamerScript, str4, function7, beamerWebModel);
                        composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
                    }
                    Function1 function115 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerStart(composer5, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
                    BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer5.rememberedValue();
                    if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
                        composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
                    }
                    Function1 function116 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerStart(composer5, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
                    boolean zChanged = composer5.changed(str5);
                    BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer5.rememberedValue();
                    if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(str5);
                        composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    AndroidView_androidKt.AndroidView(function115, modifierConstrainAs, null, function116, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer5, 3072, 4);
                    if (zBooleanValue8) {
                        composer5.startReplaceGroup(-1096672271);
                        ComposerKt.sourceInformation(composer5, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
                        Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer5, 0);
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
                        boolean zChanged2 = composer5.changed(function114);
                        BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer5.rememberedValue();
                        if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(function114);
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
                        ComposerKt.sourceInformationMarkerStart(composer5, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
                        BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer5.rememberedValue();
                        if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                            composer5.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer5);
                        ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope2.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer4, Painter.$stable | 27696, 96);
                        composer5 = composer4;
                        composer5.endReplaceGroup();
                    } else {
                        composer5.startReplaceGroup(-1096147255);
                        composer5.endReplaceGroup();
                    }
                    composer5.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        EffectsKt.SideEffect(function113, composer5, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), measurePolicy8, composer3, 48, 0);
            composer3.endReplaceGroup();
            if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.IsLoading) {
                composer3.startReplaceGroup(-814660620);
                ComposerKt.sourceInformation(composer3, "142@5574L28");
                FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer3, 0);
                composer3.endReplaceGroup();
                function8 = function7;
            } else if (BeamerFeedView$lambda$2(stateCollectAsState) == BeamerLoadingState.LoadingError) {
                composer3.startReplaceGroup(-814513401);
                ComposerKt.sourceInformation(composer3, "144@5677L1481");
                Modifier modifierM1455backgroundbw27NRU$default8 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                Arrangement.HorizontalOrVertical center8 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally8 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(center8, centerHorizontally8, composer3, 54);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer3, modifierM1455backgroundbw27NRU$default8);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 576991940, "C150@5930L71,149@5897L215,155@6126L193,162@6333L232,170@6600L325,170@6579L569:BeamerFeedView.kt#jnfo9y");
                function8 = function7;
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer3, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                z2 = false;
                TextKt.m3238Text4IGK_g("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(22), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3510, 0, 131056);
                TextKt.m3238Text4IGK_g(BeamerFeedView$lambda$3(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3504, 0, 130544);
                composer3 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer3, -119913119, "CC(remember):BeamerFeedView.kt#9igjgp");
                boolean zChangedInstance10 = composer3.changedInstance(coroutineScope) | composer3.changedInstance(model);
                if ((i8 & 7168) == 2048) {
                    z2 = true;
                }
                z3 = zChangedInstance10 | z2;
                objRememberedValue9 = composer3.rememberedValue();
                if (z3) {
                    objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BeamerFeedViewKt.BeamerFeedView$lambda$5$0$0(coroutineScope, model, function8);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ButtonKt.TextButton((Function0) objRememberedValue9, null, false, null, null, null, null, null, null, ComposableSingletons$BeamerFeedViewKt.INSTANCE.m10597getLambda$505217607$androidApp(), composer3, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            } else {
                function8 = function7;
                composer3.startReplaceGroup(-813074784);
                composer3.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composer3;
            function4 = function114;
            function5 = function8;
            str3 = str13;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            function4 = function2;
            str3 = str2;
            function5 = function3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BeamerFeedViewKt.BeamerFeedView$lambda$6(model, function4, str3, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BeamerFeedView$lambda$5$0$0(CoroutineScope coroutineScope, BeamerFeedViewModel beamerFeedViewModel, Function1 function1) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BeamerFeedViewKt$BeamerFeedView$4$1$1$1(beamerFeedViewModel, function1, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final BeamerLoadingState BeamerFeedView$lambda$2(State<? extends BeamerLoadingState> state) {
        return state.getValue();
    }

    private static final String BeamerFeedView$lambda$3(State<String> state) {
        return state.getValue();
    }
}
