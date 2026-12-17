package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsPageModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: HorizontalPagerWithDotsIndicatorScreen.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"HorizontalPagerWithDotsIndicatorScreen", "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsPageModel;", "modifier", "Landroidx/compose/ui/Modifier;", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsPageModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "HorizontalPagerWithDotsIndicatorScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "initialPage", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HorizontalPagerWithDotsIndicatorScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int HorizontalPagerWithDotsIndicatorScreen$lambda$1$0(int i) {
        return i;
    }

    static final Unit HorizontalPagerWithDotsIndicatorScreen$lambda$5(GraphicsPageModel graphicsPageModel, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        HorizontalPagerWithDotsIndicatorScreen(graphicsPageModel, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit HorizontalPagerWithDotsIndicatorScreenPreview$lambda$1(int i, Composer composer, int i2) {
        HorizontalPagerWithDotsIndicatorScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0173  */
    /* JADX WARN: Code duplicated, block: B:60:0x017f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0183  */
    /* JADX WARN: Code duplicated, block: B:64:0x024c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0250  */
    /* JADX WARN: Code duplicated, block: B:68:0x025a  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void HorizontalPagerWithDotsIndicatorScreen(final GraphicsPageModel viewModel, Modifier modifier, final Function1<? super Exception, Unit> onError, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        State stateCollectAsState;
        final int size;
        boolean zChanged;
        Object objRememberedValue;
        PagerState pagerStateRememberPagerState;
        boolean zChanged2;
        HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1 horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue;
        boolean zChanged3;
        HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1 horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue;
        Function0<ComposeUiNode> constructor;
        int i4;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1930816754);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HorizontalPagerWithDotsIndicatorScreen)N(viewModel,modifier,onError)25@1179L16,27@1320L13,27@1262L72,29@1368L59,29@1340L87,33@1460L127,33@1433L154,39@1593L498:HorizontalPagerWithDotsIndicatorScreen.kt#kj1k6r");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i5 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1930816754, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreen (HorizontalPagerWithDotsIndicatorScreen.kt:24)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectedIndexFlow(), null, composerStartRestartGroup, 0, 1);
                size = viewModel.getSvgModels().size();
                int iHorizontalPagerWithDotsIndicatorScreen$lambda$0 = HorizontalPagerWithDotsIndicatorScreen$lambda$0(stateCollectAsState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -89017765, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(size);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$1$0(size));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iHorizontalPagerWithDotsIndicatorScreen$lambda$0, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 0, 2);
                Integer numValueOf = Integer.valueOf(HorizontalPagerWithDotsIndicatorScreen$lambda$0(stateCollectAsState));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -89016183, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changed(stateCollectAsState);
                horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue = new HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1(pagerStateRememberPagerState, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -89013171, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changedInstance(viewModel);
                horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue = new HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1(pagerStateRememberPagerState, viewModel, null);
                    composerStartRestartGroup.updateRememberedValue(horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(pagerStateRememberPagerState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 928618425, "C40@1706L147,40@1631L222,46@1863L222:HorizontalPagerWithDotsIndicatorScreen.kt#kj1k6r");
                modifier3 = modifier4;
                PagerKt.m2298HorizontalPager8jOkeI(pagerStateRememberPagerState, columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), null, null, 0, 0.0f, null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(536169477, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$4$0(viewModel, onError, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 0, 24576, 16380);
                composerStartRestartGroup = composerStartRestartGroup;
                ViewPagerDotsIndicatorKt.ViewPagerDotsIndicator(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(48.0f)), 0.0f, 1, null), size, pagerStateRememberPagerState.getCurrentPage(), composerStartRestartGroup, 6, 0);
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
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$5(viewModel, modifier3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(onError)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i5 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1930816754, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreen (HorizontalPagerWithDotsIndicatorScreen.kt:24)");
            }
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectedIndexFlow(), null, composerStartRestartGroup, 0, 1);
            size = viewModel.getSvgModels().size();
            int iHorizontalPagerWithDotsIndicatorScreen$lambda$1 = HorizontalPagerWithDotsIndicatorScreen$lambda$0(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -89017765, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(size);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$1$0(size));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$1$0(size));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iHorizontalPagerWithDotsIndicatorScreen$lambda$1, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 0, 2);
            Integer numValueOf2 = Integer.valueOf(HorizontalPagerWithDotsIndicatorScreen$lambda$0(stateCollectAsState));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -89016183, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changed(stateCollectAsState);
            horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue = new HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1(pagerStateRememberPagerState, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue);
            } else {
                horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue = new HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1(pagerStateRememberPagerState, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -89013171, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changedInstance(viewModel);
            horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue = new HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1(pagerStateRememberPagerState, viewModel, null);
                composerStartRestartGroup.updateRememberedValue(horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue);
            } else {
                horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue = new HorizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1(pagerStateRememberPagerState, viewModel, null);
                composerStartRestartGroup.updateRememberedValue(horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(pagerStateRememberPagerState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) horizontalPagerWithDotsIndicatorScreenKt$HorizontalPagerWithDotsIndicatorScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 928618425, "C40@1706L147,40@1631L222,46@1863L222:HorizontalPagerWithDotsIndicatorScreen.kt#kj1k6r");
            modifier3 = modifier4;
            PagerKt.m2298HorizontalPager8jOkeI(pagerStateRememberPagerState, columnScopeInstance2.weight(Modifier.INSTANCE, 1.0f, false), null, null, 0, 0.0f, null, null, false, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(536169477, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$4$0(viewModel, onError, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 0, 24576, 16380);
            composerStartRestartGroup = composerStartRestartGroup;
            ViewPagerDotsIndicatorKt.ViewPagerDotsIndicator(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(48.0f)), 0.0f, 1, null), size, pagerStateRememberPagerState.getCurrentPage(), composerStartRestartGroup, 6, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$5(viewModel, modifier3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalPagerWithDotsIndicatorScreen$lambda$4$0(GraphicsPageModel graphicsPageModel, final Function1 function1, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(page)41@1781L62,41@1728L115:HorizontalPagerWithDotsIndicatorScreen.kt#kj1k6r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(536169477, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreen.<anonymous>.<anonymous> (HorizontalPagerWithDotsIndicatorScreen.kt:41)");
        }
        SVGModel sVGModel = graphicsPageModel.getSvgModels().get(i);
        Color colorM6577boximpl = Color.m6577boximpl(Color.INSTANCE.m6617getGray0d7_KjU());
        ComposerKt.sourceInformationMarkerStart(composer, -137205661, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
        boolean zChanged = composer.changed(function1);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen$lambda$4$0$0$0(function1, (Exception) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ViewPagerItemKt.m11349ViewPagerItemBAq54LU(sVGModel, colorM6577boximpl, (Function1) objRememberedValue, composer, 48, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalPagerWithDotsIndicatorScreen$lambda$4$0$0$0(Function1 function1, Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        function1.invoke(error);
        return Unit.INSTANCE;
    }

    private static final void HorizontalPagerWithDotsIndicatorScreenPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(367875641);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(HorizontalPagerWithDotsIndicatorScreenPreview)68@2511L7,71@2656L2,71@2606L52:HorizontalPagerWithDotsIndicatorScreen.kt#kj1k6r");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(367875641, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenPreview (HorizontalPagerWithDotsIndicatorScreen.kt:58)");
            }
            List listListOf = CollectionsKt.listOf((Object[]) new SVGModel[]{new SVGModel("0", 0, null, false, null, "0", 28, null), new SVGModel("1", 1, null, false, null, "1", 28, null), new SVGModel("2", 2, null, false, null, "2", 28, null), new SVGModel("3", 3, null, false, null, "3", 28, null), new SVGModel("4", 4, null, false, null, "4", 28, null)});
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SVGCache sVGCache = new SVGCache((Context) objConsume);
            Object objCreate = new Retrofit.Builder().build().create(SVGRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            GraphicsPageModel graphicsPageModel = new GraphicsPageModel(listListOf, sVGCache, null, (SVGRestApi) objCreate, 4, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341189755, "CC(remember):HorizontalPagerWithDotsIndicatorScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreenPreview$lambda$0$0((Exception) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            HorizontalPagerWithDotsIndicatorScreen(graphicsPageModel, null, (Function1) objRememberedValue, composerStartRestartGroup, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.HorizontalPagerWithDotsIndicatorScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreenPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalPagerWithDotsIndicatorScreenPreview$lambda$0$0(Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int HorizontalPagerWithDotsIndicatorScreen$lambda$0(State<Integer> state) {
        return state.getValue().intValue();
    }
}
