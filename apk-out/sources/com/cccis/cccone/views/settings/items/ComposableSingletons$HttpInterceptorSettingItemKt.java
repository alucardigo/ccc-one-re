package com.cccis.cccone.views.settings.items;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpInterceptorSettingItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$HttpInterceptorSettingItemKt {
    public static final ComposableSingletons$HttpInterceptorSettingItemKt INSTANCE = new ComposableSingletons$HttpInterceptorSettingItemKt();

    /* JADX INFO: renamed from: lambda$-193853776, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f170lambda$193853776 = ComposableLambdaKt.composableLambdaInstance(-193853776, false, new Function3() { // from class: com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HttpInterceptorSettingItemKt.lambda__193853776$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1278221257 = ComposableLambdaKt.composableLambdaInstance(1278221257, false, new Function2() { // from class: com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HttpInterceptorSettingItemKt.lambda_1278221257$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-314739111, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f171lambda$314739111 = ComposableLambdaKt.composableLambdaInstance(-314739111, false, new Function2() { // from class: com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HttpInterceptorSettingItemKt.lambda__314739111$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$256600770 = ComposableLambdaKt.composableLambdaInstance(256600770, false, new Function2() { // from class: com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HttpInterceptorSettingItemKt.lambda_256600770$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-193853776$androidApp, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m11287getLambda$193853776$androidApp() {
        return f170lambda$193853776;
    }

    /* JADX INFO: renamed from: getLambda$-314739111$androidApp, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11288getLambda$314739111$androidApp() {
        return f171lambda$314739111;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1278221257$androidApp() {
        return lambda$1278221257;
    }

    public final Function2<Composer, Integer, Unit> getLambda$256600770$androidApp() {
        return lambda$256600770;
    }

    static final Unit lambda_1278221257$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@2217L697:HttpInterceptorSettingItem.kt#hwz2lq");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1278221257, i, -1, "com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt.lambda$1278221257.<anonymous> (HttpInterceptorSettingItem.kt:51)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2016420602, "C54@2342L34,52@2246L248,61@2685L10,63@2796L36,58@2515L381:HttpInterceptorSettingItem.kt#hwz2lq");
            TextKt.m4297TextNvy7gAk("Http Interceptor Config", null, ColorResources_androidKt.colorResource(R.color.primaryText, composer, 0), null, TextUnitKt.getSp(17), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597446, 0, 262058);
            TextKt.m4297TextNvy7gAk("Enter server info", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R.color.secondaryText, composer, 0), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 1597494, 0, 130984);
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

    static final Unit lambda__314739111$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3398L18:HttpInterceptorSettingItem.kt#hwz2lq");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-314739111, i, -1, "com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt.lambda$-314739111.<anonymous> (HttpInterceptorSettingItem.kt:78)");
            }
            TextKt.m4297TextNvy7gAk("IP Address", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda_256600770$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@3952L12:HttpInterceptorSettingItem.kt#hwz2lq");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(256600770, i, -1, "com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt.lambda$256600770.<anonymous> (HttpInterceptorSettingItem.kt:89)");
            }
            TextKt.m4297TextNvy7gAk("Port", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__193853776$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C112@5085L10:HttpInterceptorSettingItem.kt#hwz2lq");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-193853776, i, -1, "com.cccis.cccone.views.settings.items.ComposableSingletons$HttpInterceptorSettingItemKt.lambda$-193853776.<anonymous> (HttpInterceptorSettingItem.kt:112)");
            }
            TextKt.m4297TextNvy7gAk("OK", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
