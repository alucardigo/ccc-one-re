package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.p002domainobjects.ChecklistActions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$PartDetailViewKt {
    public static final ComposableSingletons$PartDetailViewKt INSTANCE = new ComposableSingletons$PartDetailViewKt();

    /* JADX INFO: renamed from: lambda$-1655432790, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f165lambda$1655432790 = ComposableLambdaKt.composableLambdaInstance(-1655432790, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda__1655432790$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-544298874, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f166lambda$544298874 = ComposableLambdaKt.composableLambdaInstance(-544298874, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda__544298874$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyGridItemScope, Composer, Integer, Unit> lambda$1555512616 = ComposableLambdaKt.composableLambdaInstance(1555512616, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda_1555512616$lambda$0((LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyGridItemScope, Composer, Integer, Unit> lambda$1364015135 = ComposableLambdaKt.composableLambdaInstance(1364015135, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda_1364015135$lambda$0((LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1617606778, reason: not valid java name */
    private static Function3<LazyGridItemScope, Composer, Integer, Unit> f164lambda$1617606778 = ComposableLambdaKt.composableLambdaInstance(-1617606778, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda__1617606778$lambda$0((LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1420235741, reason: not valid java name */
    private static Function3<LazyGridItemScope, Composer, Integer, Unit> f163lambda$1420235741 = ComposableLambdaKt.composableLambdaInstance(-1420235741, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda__1420235741$lambda$0((LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1222864704, reason: not valid java name */
    private static Function3<LazyGridItemScope, Composer, Integer, Unit> f162lambda$1222864704 = ComposableLambdaKt.composableLambdaInstance(-1222864704, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda__1222864704$lambda$0((LazyGridItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-590965450, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f167lambda$590965450 = ComposableLambdaKt.composableLambdaInstance(-590965450, false, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PartDetailViewKt.lambda__590965450$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1222864704$androidApp, reason: not valid java name */
    public final Function3<LazyGridItemScope, Composer, Integer, Unit> m11234getLambda$1222864704$androidApp() {
        return f162lambda$1222864704;
    }

    /* JADX INFO: renamed from: getLambda$-1420235741$androidApp, reason: not valid java name */
    public final Function3<LazyGridItemScope, Composer, Integer, Unit> m11235getLambda$1420235741$androidApp() {
        return f163lambda$1420235741;
    }

    /* JADX INFO: renamed from: getLambda$-1617606778$androidApp, reason: not valid java name */
    public final Function3<LazyGridItemScope, Composer, Integer, Unit> m11236getLambda$1617606778$androidApp() {
        return f164lambda$1617606778;
    }

    /* JADX INFO: renamed from: getLambda$-1655432790$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11237getLambda$1655432790$androidApp() {
        return f165lambda$1655432790;
    }

    /* JADX INFO: renamed from: getLambda$-544298874$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11238getLambda$544298874$androidApp() {
        return f166lambda$544298874;
    }

    /* JADX INFO: renamed from: getLambda$-590965450$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11239getLambda$590965450$androidApp() {
        return f167lambda$590965450;
    }

    public final Function3<LazyGridItemScope, Composer, Integer, Unit> getLambda$1364015135$androidApp() {
        return lambda$1364015135;
    }

    public final Function3<LazyGridItemScope, Composer, Integer, Unit> getLambda$1555512616$androidApp() {
        return lambda$1555512616;
    }

    static final Unit lambda__1655432790$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C153@7108L241:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1655432790, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$-1655432790.<anonymous> (PartDetailView.kt:153)");
            }
            TextKt.m4297TextNvy7gAk(ChecklistActions.Complete, null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__544298874$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C164@7709L267:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-544298874, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$-544298874.<anonymous> (PartDetailView.kt:164)");
            }
            androidx.compose.material.TextKt.m3238Text4IGK_g("BACK", (Modifier) null, Color.INSTANCE.m6622getTransparent0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 0, 131026);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1555512616$lambda$0(LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C260@11179L20:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1555512616, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$1555512616.<anonymous> (PartDetailView.kt:260)");
            }
            PartDetailViewKt.LabelView("List $", null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_1364015135$lambda$0(LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C329@13886L25:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1364015135, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$1364015135.<anonymous> (PartDetailView.kt:329)");
            }
            PartDetailViewKt.LabelView("Unit Cost $", null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1617606778$lambda$0(LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C345@14471L21:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1617606778, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$-1617606778.<anonymous> (PartDetailView.kt:345)");
            }
            PartDetailViewKt.LabelView("Quantity", null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1420235741$lambda$0(LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C362@15116L25:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1420235741, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$-1420235741.<anonymous> (PartDetailView.kt:362)");
            }
            PartDetailViewKt.LabelView("Ext. Cost $", null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1222864704$lambda$0(LazyGridItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C376@15614L22:PartDetailView.kt#4qprwg");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1222864704, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$-1222864704.<anonymous> (PartDetailView.kt:376)");
            }
            PartDetailViewKt.LabelView("Margin $", null, composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__590965450$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C447@17608L633:PartDetailView.kt#4qprwg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-590965450, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.ComposableSingletons$PartDetailViewKt.lambda$-590965450.<anonymous> (PartDetailView.kt:447)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1986734582, "C451@17744L51,450@17708L251,456@17976L39,457@18032L195:PartDetailView.kt#4qprwg");
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_delete_outlined, composer, 0), "Trash Icon", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), Color.INSTANCE.m6621getRed0d7_KjU(), composer, Painter.$stable | 3504, 0);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composer, 6);
            TextKt.m4297TextNvy7gAk("DELETE PART", null, Color.INSTANCE.m6621getRed0d7_KjU(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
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
