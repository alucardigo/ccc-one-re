package com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.myAccount.MyAccountViewController;
import com.cccis.cccone.views.myPay.web.checkIntro.CheckIntroViewKt;
import com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ContractorPayHistoryView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a=\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"ContractorPayStatementItemView", "", "item", "Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayStatementItemViewModel;", "onDownloadPaystub", "Lkotlin/Function0;", "(Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayStatementItemViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ContractorPayHistoryView", "viewModel", "Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayHistoryViewModel;", "delegate", "Lcom/cccis/cccone/views/myPay/web/checkIntro/CheckWebViewDelegate;", "navPath", "", LinkHeader.Parameters.Title, "statusBarHeight", "Landroidx/compose/ui/unit/Dp;", "ContractorPayHistoryView-FJfuzF0", "(Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayHistoryViewModel;Lcom/cccis/cccone/views/myPay/web/checkIntro/CheckWebViewDelegate;Ljava/lang/String;Ljava/lang/String;FLandroidx/compose/runtime/Composer;II)V", "ContentNavButton", "isActive", "", "isNext", "onClick", "(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", FirebaseAnalytics.Param.ITEMS, "", "hasNext", "hasPrevious"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContractorPayHistoryViewKt {
    static final Unit ContentNavButton$lambda$2(boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        ContentNavButton(z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ContractorPayHistoryView_FJfuzF0$lambda$7(ContractorPayHistoryViewModel contractorPayHistoryViewModel, CheckWebViewDelegate checkWebViewDelegate, String str, String str2, float f, int i, int i2, Composer composer, int i3) {
        m11130ContractorPayHistoryViewFJfuzF0(contractorPayHistoryViewModel, checkWebViewDelegate, str, str2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ContractorPayStatementItemView$lambda$1(ContractorPayStatementItemViewModel contractorPayStatementItemViewModel, Function0 function0, int i, Composer composer, int i2) {
        ContractorPayStatementItemView(contractorPayStatementItemViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ContractorPayStatementItemView(final ContractorPayStatementItemViewModel item, final Function0<Unit> onDownloadPaystub, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onDownloadPaystub, "onDownloadPaystub");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1323177587);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContractorPayStatementItemView)N(item,onDownloadPaystub)53@2283L1270:ContractorPayHistoryView.kt#iddts0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDownloadPaystub) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1323177587, i2, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayStatementItemView (ContractorPayHistoryView.kt:52)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1321419953, "C54@2336L1137,91@3483L64:ContractorPayHistoryView.kt#iddts0");
            Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1978872385, "C61@2614L125,67@2753L167,75@2972L66,74@2934L529:ContractorPayHistoryView.kt#iddts0");
            String date = item.getDate();
            if (date == null) {
                date = "";
            }
            int i3 = i2;
            TextKt.m4297TextNvy7gAk(date, null, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24960, 0, 262122);
            TextKt.m4297TextNvy7gAk(item.getAmount(), null, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24960, 0, 261098);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1183102069, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
            boolean z = (i3 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContractorPayHistoryViewKt.ContractorPayStatementItemView$lambda$0$0$0$0(onDownloadPaystub);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            IconButtonKt.IconButton((Function0) objRememberedValue, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), false, null, null, null, ComposableSingletons$ContractorPayHistoryViewKt.INSTANCE.getLambda$1607170581$androidApp(), composer2, 1572912, 60);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), ColorKt.getChatBotDisconnected(), composer2, 432, 1);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContractorPayHistoryViewKt.ContractorPayStatementItemView$lambda$1(item, onDownloadPaystub, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContractorPayStatementItemView$lambda$0$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0154  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x01db  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ContractorPayHistoryView-FJfuzF0, reason: not valid java name */
    public static final void m11130ContractorPayHistoryViewFJfuzF0(final ContractorPayHistoryViewModel viewModel, final CheckWebViewDelegate delegate, final String navPath, String str, float f, Composer composer, final int i, final int i2) {
        int i3;
        final String str2;
        int i4;
        float f2;
        int i5;
        boolean z;
        Composer composer2;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final String str3;
        float fM9424constructorimpl;
        Object objRememberedValue;
        final LoadingViewController loadingViewControllerCreate;
        boolean zChangedInstance;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(navPath, "navPath");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1784952809);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContractorPayHistoryView)N(viewModel,delegate,navPath,title,statusBarHeight:c#ui.unit.Dp)103@3780L24,104@3836L7,106@3972L16,107@4035L16,108@4101L16,110@4146L71,110@4123L94,118@4310L185,126@4517L2051,175@6575L2404,116@4223L4756:ContractorPayHistoryView.kt#iddts0");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(navPath) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                i3 |= composerStartRestartGroup.changed(str2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    f2 = f;
                    if (composerStartRestartGroup.changed(f2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    f3 = f2;
                } else {
                    if (i6 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1784952809, i3, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryView (ContractorPayHistoryView.kt:102)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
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
                    final Context context = (Context) objConsume;
                    LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    loadingViewControllerCreate = companion.create((Activity) context, MyAccountViewController.loadingTitle);
                    final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getItemsStateFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getHasNextStateFlow(), null, composerStartRestartGroup, 0, 1);
                    final State stateCollectAsState3 = SnapshotStateKt.collectAsState(viewModel.getHasPreStateFlow(), null, composerStartRestartGroup, 0, 1);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1647679810, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewControllerCreate);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$3$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 6);
                    float f4 = fM9424constructorimpl;
                    str2 = str3;
                    composer2 = composerStartRestartGroup;
                    ScaffoldKt.m3990ScaffoldTvnljyQ(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1480757549, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$4(navPath, str3, delegate, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(638293426, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$5(stateCollectAsState2, stateCollectAsState3, loadingViewControllerCreate, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1106625112, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$6(stateCollectAsState, coroutineScope, loadingViewControllerCreate, viewModel, context, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composer2, 805306800, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$7(viewModel, delegate, navPath, str2, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                f3 = f2;
            } else {
                if (i6 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1784952809, i3, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryView (ContractorPayHistoryView.kt:102)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Context context2 = (Context) objConsume2;
                LoadingViewController.Companion companion2 = LoadingViewController.INSTANCE;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                loadingViewControllerCreate = companion2.create((Activity) context2, MyAccountViewController.loadingTitle);
                final State stateCollectAsState4 = SnapshotStateKt.collectAsState(viewModel.getItemsStateFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState5 = SnapshotStateKt.collectAsState(viewModel.getHasNextStateFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState6 = SnapshotStateKt.collectAsState(viewModel.getHasPreStateFlow(), null, composerStartRestartGroup, 0, 1);
                Unit unit2 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1647679810, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewControllerCreate);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$3$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$3$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 6);
                float f5 = fM9424constructorimpl;
                str2 = str3;
                composer2 = composerStartRestartGroup;
                ScaffoldKt.m3990ScaffoldTvnljyQ(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1480757549, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$4(navPath, str3, delegate, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(638293426, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$5(stateCollectAsState5, stateCollectAsState6, loadingViewControllerCreate, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1106625112, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$6(stateCollectAsState4, coroutineScope2, loadingViewControllerCreate, viewModel, context2, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 805306800, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = f5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$7(viewModel, delegate, navPath, str2, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        str2 = str;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                f2 = f;
                if (composerStartRestartGroup.changed(f2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                f3 = f2;
            } else {
                if (i6 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1784952809, i3, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryView (ContractorPayHistoryView.kt:102)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Context context3 = (Context) objConsume3;
                LoadingViewController.Companion companion3 = LoadingViewController.INSTANCE;
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                loadingViewControllerCreate = companion3.create((Activity) context3, MyAccountViewController.loadingTitle);
                final State stateCollectAsState7 = SnapshotStateKt.collectAsState(viewModel.getItemsStateFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState8 = SnapshotStateKt.collectAsState(viewModel.getHasNextStateFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState9 = SnapshotStateKt.collectAsState(viewModel.getHasPreStateFlow(), null, composerStartRestartGroup, 0, 1);
                Unit unit3 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1647679810, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewControllerCreate);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$3$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$3$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(unit3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 6);
                float f6 = fM9424constructorimpl;
                str2 = str3;
                composer2 = composerStartRestartGroup;
                ScaffoldKt.m3990ScaffoldTvnljyQ(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1480757549, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$4(navPath, str3, delegate, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(638293426, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$5(stateCollectAsState8, stateCollectAsState9, loadingViewControllerCreate, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1106625112, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$6(stateCollectAsState7, coroutineScope3, loadingViewControllerCreate, viewModel, context3, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 805306800, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = f6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$7(viewModel, delegate, navPath, str2, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        f2 = f;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            f3 = f2;
        } else {
            if (i6 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i4 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
            } else {
                fM9424constructorimpl = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1784952809, i3, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryView (ContractorPayHistoryView.kt:102)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope4 = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context4 = (Context) objConsume4;
            LoadingViewController.Companion companion4 = LoadingViewController.INSTANCE;
            Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
            loadingViewControllerCreate = companion4.create((Activity) context4, MyAccountViewController.loadingTitle);
            final State stateCollectAsState10 = SnapshotStateKt.collectAsState(viewModel.getItemsStateFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState11 = SnapshotStateKt.collectAsState(viewModel.getHasNextStateFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState12 = SnapshotStateKt.collectAsState(viewModel.getHasPreStateFlow(), null, composerStartRestartGroup, 0, 1);
            Unit unit4 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1647679810, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewControllerCreate);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$3$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$3$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(unit4, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 6);
            float f7 = fM9424constructorimpl;
            str2 = str3;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), ComposableLambdaKt.rememberComposableLambda(-1480757549, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$4(navPath, str3, delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(638293426, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$5(stateCollectAsState11, stateCollectAsState12, loadingViewControllerCreate, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, 0, 0L, 0L, null, ComposableLambdaKt.rememberComposableLambda(-1106625112, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$6(stateCollectAsState10, coroutineScope4, loadingViewControllerCreate, viewModel, context4, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 805306800, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f3 = f7;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$7(viewModel, delegate, navPath, str2, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ContractorPayHistoryView_FJfuzF0$lambda$4(String str, String str2, final CheckWebViewDelegate checkWebViewDelegate, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C122@4404L23,122@4429L56,119@4324L161:ContractorPayHistoryView.kt#iddts0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1480757549, i, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryView.<anonymous> (ContractorPayHistoryView.kt:119)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1373826582, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(checkWebViewDelegate);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$4$0$0(checkWebViewDelegate);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1373825749, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(checkWebViewDelegate);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$4$1$0(checkWebViewDelegate);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CheckIntroViewKt.MyPayWebTopBar(str, str2, function0, (Function0) objRememberedValue2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContractorPayHistoryView_FJfuzF0$lambda$4$0$0(CheckWebViewDelegate checkWebViewDelegate) {
        checkWebViewDelegate.onClosed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContractorPayHistoryView_FJfuzF0$lambda$4$1$0(CheckWebViewDelegate checkWebViewDelegate) {
        checkWebViewDelegate.onInfoClicked();
        return Unit.INSTANCE;
    }

    static final Unit ContractorPayHistoryView_FJfuzF0$lambda$5(State state, State state2, final LoadingViewController loadingViewController, final ContractorPayHistoryViewModel contractorPayHistoryViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:ContractorPayHistoryView.kt#iddts0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(638293426, i, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryView.<anonymous> (ContractorPayHistoryView.kt:127)");
            }
            if (ContractorPayHistoryView_FJfuzF0$lambda$1(state) || ContractorPayHistoryView_FJfuzF0$lambda$2(state2)) {
                composer.startReplaceGroup(1579338209);
                ComposerKt.sourceInformation(composer, "128@4577L1967");
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(80.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1768536659, "C131@4687L64,133@4773L1753:ContractorPayHistoryView.kt#iddts0");
                DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), ColorKt.getChatBotDisconnected(), composer, 432, 1);
                Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(79.0f)), Dp.m9424constructorimpl(50.0f), Dp.m9424constructorimpl(12.0f));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM2045paddingVpY3zN4);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -443762515, "C145@5383L452,142@5231L630,160@6034L444,157@5887L617:ContractorPayHistoryView.kt#iddts0");
                boolean zContractorPayHistoryView_FJfuzF0$lambda$2 = ContractorPayHistoryView_FJfuzF0$lambda$2(state2);
                ComposerKt.sourceInformationMarkerStart(composer, 2063899105, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(loadingViewController) | composer.changedInstance(contractorPayHistoryViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$5$0$0$0$0(loadingViewController, contractorPayHistoryViewModel);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ContentNavButton(zContractorPayHistoryView_FJfuzF0$lambda$2, false, (Function0) objRememberedValue, composer, 48);
                boolean zContractorPayHistoryView_FJfuzF0$lambda$1 = ContractorPayHistoryView_FJfuzF0$lambda$1(state);
                ComposerKt.sourceInformationMarkerStart(composer, 2063919929, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(loadingViewController) | composer.changedInstance(contractorPayHistoryViewModel);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$5$0$0$1$0(loadingViewController, contractorPayHistoryViewModel);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ContentNavButton(zContractorPayHistoryView_FJfuzF0$lambda$1, true, (Function0) objRememberedValue2, composer, 48);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1581259248);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContractorPayHistoryView_FJfuzF0$lambda$5$0$0$0$0(LoadingViewController loadingViewController, ContractorPayHistoryViewModel contractorPayHistoryViewModel) {
        LoadingViewController.show$default(loadingViewController, "Loading previous...", null, 2, null);
        try {
            try {
                contractorPayHistoryViewModel.onPrevious();
            } catch (Exception e) {
                contractorPayHistoryViewModel.onNavError(e);
            }
            return Unit.INSTANCE;
        } finally {
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContractorPayHistoryView_FJfuzF0$lambda$5$0$0$1$0(LoadingViewController loadingViewController, ContractorPayHistoryViewModel contractorPayHistoryViewModel) {
        LoadingViewController.show$default(loadingViewController, "Loading next...", null, 2, null);
        try {
            try {
                contractorPayHistoryViewModel.onNext();
            } catch (Exception e) {
                contractorPayHistoryViewModel.onNavError(e);
            }
            return Unit.INSTANCE;
        } finally {
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
        }
    }

    static final Unit ContractorPayHistoryView_FJfuzF0$lambda$6(final State state, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final ContractorPayHistoryViewModel contractorPayHistoryViewModel, final Context context, PaddingValues paddingValues, Composer composer, int i) {
        int i2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        ComposerKt.sourceInformation(composer2, "CN(paddingValues)177@6603L2370:ContractorPayHistoryView.kt#iddts0");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changed(paddingValues) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1106625112, i2, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryView.<anonymous> (ContractorPayHistoryView.kt:177)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxSize$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), paddingValues);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -192498851, "C:ContractorPayHistoryView.kt#iddts0");
            if (!ContractorPayHistoryView_FJfuzF0$lambda$0(state).isEmpty()) {
                composer2.startReplaceGroup(-192505982);
                ComposerKt.sourceInformation(composer2, "184@6821L64,186@6946L1029,186@6903L1072");
                DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), ColorKt.getChatBotDisconnected(), composer2, 432, 1);
                Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -1668773437, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
                boolean zChanged = composer2.changed(state) | composer2.changedInstance(coroutineScope) | composer2.changedInstance(loadingViewController) | composer2.changedInstance(contractorPayHistoryViewModel) | composer2.changedInstance(context);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ContractorPayHistoryViewKt.ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0(state, coroutineScope, loadingViewController, contractorPayHistoryViewModel, context, (LazyListScope) obj);
                        }
                    };
                    composer2.updateRememberedValue(function1);
                    objRememberedValue = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LazyDslKt.LazyColumn(modifierWeight$default, null, null, false, null, null, null, false, null, (Function1) objRememberedValue, composer2, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-191330276);
                ComposerKt.sourceInformation(composer2, "208@8013L936");
                Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f));
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer2, 48);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM2044padding3ABfNKs);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 197426521, "C212@8177L27,215@8267L42,214@8226L285,221@8532L351,230@8904L27:ContractorPayHistoryView.kt#iddts0");
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_pay_history, composer2, 0), "", AspectRatioKt.aspectRatio$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(52.0f)), 1.0f, false, 2, null), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer2, Painter.$stable | 432, 120);
                TextKt.m4297TextNvy7gAk("No pay history", PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(25.0f), 0.0f, 0.0f, 13, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 25014, 0, 261096);
                composer2 = composer;
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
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
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0(State state, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final ContractorPayHistoryViewModel contractorPayHistoryViewModel, final Context context, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<ContractorPayStatementItemViewModel> listContractorPayHistoryView_FJfuzF0$lambda$0 = ContractorPayHistoryView_FJfuzF0$lambda$0(state);
        final ContractorPayHistoryViewKt$ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0$$inlined$items$default$1 contractorPayHistoryViewKt$ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0$$inlined$items$default$1 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ContractorPayStatementItemViewModel contractorPayStatementItemViewModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ContractorPayStatementItemViewModel) obj);
            }
        };
        LazyColumn.items(listContractorPayHistoryView_FJfuzF0$lambda$0.size(), null, new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return contractorPayHistoryViewKt$ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0$$inlined$items$default$1.invoke(listContractorPayHistoryView_FJfuzF0$lambda$0.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView_FJfuzF0$lambda$6$0$0$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final ContractorPayStatementItemViewModel contractorPayStatementItemViewModel = (ContractorPayStatementItemViewModel) listContractorPayHistoryView_FJfuzF0$lambda$0.get(i);
                composer.startReplaceGroup(738306638);
                ComposerKt.sourceInformation(composer, "CN(item)*188@7052L883,188@7015L920:ContractorPayHistoryView.kt#iddts0");
                ComposerKt.sourceInformationMarkerStart(composer, 2102027472, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(loadingViewController) | composer.changedInstance(contractorPayHistoryViewModel) | composer.changed(contractorPayStatementItemViewModel) | composer.changedInstance(context);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final CoroutineScope coroutineScope2 = coroutineScope;
                    final LoadingViewController loadingViewController2 = loadingViewController;
                    final ContractorPayHistoryViewModel contractorPayHistoryViewModel2 = contractorPayHistoryViewModel;
                    final Context context2 = context;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView$4$1$1$1$1$1$1

                        /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView$4$1$1$1$1$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: ContractorPayHistoryView.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
                        @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView$4$1$1$1$1$1$1$1", f = "ContractorPayHistoryView.kt", i = {}, l = {194, ComposerKt.compositionLocalMapKey, ComposerKt.compositionLocalMapKey, ComposerKt.compositionLocalMapKey}, m = "invokeSuspend", n = {}, nl = {195, ComposerKt.providerValuesKey, ComposerKt.providerValuesKey, 204}, s = {}, v = 2)
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ ContractorPayStatementItemViewModel $item;
                            final /* synthetic */ LoadingViewController $loadingView;
                            final /* synthetic */ ContractorPayHistoryViewModel $viewModel;
                            Object L$0;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(LoadingViewController loadingViewController, ContractorPayHistoryViewModel contractorPayHistoryViewModel, ContractorPayStatementItemViewModel contractorPayStatementItemViewModel, Context context, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$loadingView = loadingViewController;
                                this.$viewModel = contractorPayHistoryViewModel;
                                this.$item = contractorPayStatementItemViewModel;
                                this.$context = context;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$loadingView, this.$viewModel, this.$item, this.$context, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
                            
                                if (r7.$loadingView.hideAsync(r7) == r0) goto L36;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
                            
                                if (r7.$loadingView.hideAsync(r7) == r0) goto L36;
                             */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
                                /*
                                    r7 = this;
                                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                    int r1 = r7.label
                                    r2 = 4
                                    r3 = 3
                                    r4 = 1
                                    r5 = 2
                                    if (r1 == 0) goto L31
                                    if (r1 == r4) goto L29
                                    if (r1 == r5) goto L25
                                    if (r1 == r3) goto L25
                                    if (r1 == r2) goto L1c
                                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                                    r7.<init>(r8)
                                    throw r7
                                L1c:
                                    java.lang.Object r7 = r7.L$0
                                    java.lang.Throwable r7 = (java.lang.Throwable) r7
                                    kotlin.ResultKt.throwOnFailure(r8)
                                    goto La1
                                L25:
                                    kotlin.ResultKt.throwOnFailure(r8)
                                    goto L8d
                                L29:
                                    kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    goto L4c
                                L2d:
                                    r8 = move-exception
                                    goto L90
                                L2f:
                                    r8 = move-exception
                                    goto L7a
                                L31:
                                    kotlin.ResultKt.throwOnFailure(r8)
                                    com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r8 = r7.$loadingView     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    java.lang.String r1 = "Downloading paystub..."
                                    r6 = 0
                                    com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController.show$default(r8, r1, r6, r5, r6)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewModel r8 = r7.$viewModel     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayStatementItemViewModel r1 = r7.$item     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    r6 = r7
                                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    r7.label = r4     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    java.lang.Object r8 = r8.downloadPayStub(r1, r6)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    if (r8 != r0) goto L4c
                                    goto L9f
                                L4c:
                                    java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    if (r8 == 0) goto L6c
                                    com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayStatementItemViewModel r1 = r7.$item     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    java.lang.String r1 = r1.getDate()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    r4.<init>()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    r4.append(r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    java.lang.String r1 = " Paystub"
                                    r4.append(r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    android.content.Context r4 = r7.$context     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                    com.cccis.cccone.app.ui.pdf.PDFViewerActivityKt.launchPDFViewer(r8, r1, r4)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
                                L6c:
                                    com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r8 = r7.$loadingView
                                    r1 = r7
                                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                                    r7.label = r5
                                    java.lang.Object r7 = r8.hideAsync(r1)
                                    if (r7 != r0) goto L8d
                                    goto L9f
                                L7a:
                                    com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewModel r1 = r7.$viewModel     // Catch: java.lang.Throwable -> L2d
                                    r1.onDownloadPaystubError(r8)     // Catch: java.lang.Throwable -> L2d
                                    com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r8 = r7.$loadingView
                                    r1 = r7
                                    kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                                    r7.label = r3
                                    java.lang.Object r7 = r8.hideAsync(r1)
                                    if (r7 != r0) goto L8d
                                    goto L9f
                                L8d:
                                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                                    return r7
                                L90:
                                    com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r1 = r7.$loadingView
                                    r3 = r7
                                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                                    r7.L$0 = r8
                                    r7.label = r2
                                    java.lang.Object r7 = r1.hideAsync(r3)
                                    if (r7 != r0) goto La0
                                L9f:
                                    return r0
                                La0:
                                    r7 = r8
                                La1:
                                    throw r7
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView$4$1$1$1$1$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new AnonymousClass1(loadingViewController2, contractorPayHistoryViewModel2, contractorPayStatementItemViewModel, context2, null), 3, null);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ContractorPayHistoryViewKt.ContractorPayStatementItemView(contractorPayStatementItemViewModel, (Function0) objRememberedValue, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    public static final void ContentNavButton(final boolean z, final boolean z2, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        final boolean z3;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1578030076);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContentNavButton)N(isActive,isNext,onClick)240@9109L27,248@9369L354,239@9079L644:ContractorPayHistoryView.kt#iddts0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            z3 = z;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578030076, i2, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContentNavButton (ContractorPayHistoryView.kt:238)");
            }
            Modifier modifierM1454backgroundbw27NRU = BackgroundKt.m1454backgroundbw27NRU(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), z ? ColorsKt.getPrimaryBlue() : Color.INSTANCE.m6622getTransparent0d7_KjU(), RectangleShapeKt.getRectangleShape());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -363443873, "CC(remember):ContractorPayHistoryView.kt#9igjgp");
            boolean z4 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContractorPayHistoryViewKt.ContentNavButton$lambda$0$0(z, onClick);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            z3 = z;
            IconButtonKt.IconButton((Function0) objRememberedValue, modifierM1454backgroundbw27NRU, z3, null, null, null, ComposableLambdaKt.rememberComposableLambda(-775974746, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContractorPayHistoryViewKt.ContentNavButton$lambda$1(z2, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 6) & 896) | 1572864, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContractorPayHistoryViewKt.ContentNavButton$lambda$2(z3, z2, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContentNavButton$lambda$0$0(boolean z, Function0 function0) {
        if (z) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit ContentNavButton$lambda$1(boolean z, boolean z2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C250@9407L101,249@9379L338:ContractorPayHistoryView.kt#iddts0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-775974746, i, -1, "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContentNavButton.<anonymous> (ContractorPayHistoryView.kt:249)");
            }
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(z ? R.drawable.ic_swipe_arrow_right : R.drawable.ic_swipe_arrow_left, composer, 0), z ? "Next" : "Previous", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f), Dp.m9424constructorimpl(20.0f)), z2 ? Color.INSTANCE.m6624getWhite0d7_KjU() : Color.m6586copywmQWz5c$default(ColorKt.getMidGrey(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), composer, Painter.$stable | 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ContractorPayHistoryView_FJfuzF0$lambda$3$0(final LoadingViewController loadingViewController, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewKt$ContractorPayHistoryView_FJfuzF0$lambda$3$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                loadingViewController.dispose();
            }
        };
    }

    private static final List<ContractorPayStatementItemViewModel> ContractorPayHistoryView_FJfuzF0$lambda$0(State<? extends List<ContractorPayStatementItemViewModel>> state) {
        return state.getValue();
    }

    private static final boolean ContractorPayHistoryView_FJfuzF0$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final boolean ContractorPayHistoryView_FJfuzF0$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
