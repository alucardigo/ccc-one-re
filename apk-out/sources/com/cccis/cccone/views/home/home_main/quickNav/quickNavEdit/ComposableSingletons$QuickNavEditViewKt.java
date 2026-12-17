package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavEditView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$QuickNavEditViewKt {
    public static final ComposableSingletons$QuickNavEditViewKt INSTANCE = new ComposableSingletons$QuickNavEditViewKt();

    /* JADX INFO: renamed from: lambda$-152458606, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f133lambda$152458606 = ComposableLambdaKt.composableLambdaInstance(-152458606, false, new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.ComposableSingletons$QuickNavEditViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$QuickNavEditViewKt.lambda__152458606$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1813973889, reason: not valid java name */
    private static Function4<LazyItemScope, QuickNavEditItemViewModel, Composer, Integer, Unit> f134lambda$1813973889 = ComposableLambdaKt.composableLambdaInstance(-1813973889, false, new Function4() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.ComposableSingletons$QuickNavEditViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return ComposableSingletons$QuickNavEditViewKt.lambda__1813973889$lambda$0((LazyItemScope) obj, (QuickNavEditItemViewModel) obj2, (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-152458606$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10993getLambda$152458606$androidApp() {
        return f133lambda$152458606;
    }

    /* JADX INFO: renamed from: getLambda$-1813973889$androidApp, reason: not valid java name */
    public final Function4<LazyItemScope, QuickNavEditItemViewModel, Composer, Integer, Unit> m10994getLambda$1813973889$androidApp() {
        return f134lambda$1813973889;
    }

    static final Unit lambda__152458606$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C45@1958L1066:QuickNavEditView.kt#798cup");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-152458606, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.ComposableSingletons$QuickNavEditViewKt.lambda$-152458606.<anonymous> (QuickNavEditView.kt:45)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 997705524, "C51@2171L30,54@2254L406,66@2678L332:QuickNavEditView.kt#798cup");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composer, 6);
            BoxKt.Box(BorderKt.border(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(4.0f)), Dp.m9424constructorimpl(40.0f)), ColorKt.getSecondaryText(), null, 2, null), BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(0.0f), Color.INSTANCE.m6622getTransparent0d7_KjU()), RoundedCornerShapeKt.getCircleShape()), composer, 0);
            TextKt.m4297TextNvy7gAk("Edit Quick Actions", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(11.0f), 0.0f, Dp.m9424constructorimpl(11.0f), 5, null), ColorKt.getSecondaryText(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 1597878, 0, 261032);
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

    static final Unit lambda__1813973889$lambda$0(LazyItemScope CCCReorderableListView, QuickNavEditItemViewModel item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCReorderableListView, "$this$CCCReorderableListView");
        Intrinsics.checkNotNullParameter(item, "item");
        ComposerKt.sourceInformation(composer, "CN(item)96@3780L26:QuickNavEditView.kt#798cup");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1813973889, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.ComposableSingletons$QuickNavEditViewKt.lambda$-1813973889.<anonymous> (QuickNavEditView.kt:96)");
        }
        QuickNavEditItemViewKt.QuickNavEditItemView(item, null, composer, (i >> 3) & 14, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
