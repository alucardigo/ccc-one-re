package com.cccis.cccone.views.myPay.web.shared;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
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
import com.cccis.cccone.app.error.Exception_ExtKt;
import com.cccis.cccone.app.ui.compose.component.FullScreenLoadingCloudViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.services.payroll.PayrollManagementServiceError;
import com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt;
import com.cccis.cccone.views.myPay.util.NavPathKt;
import com.cccis.cccone.views.myPay.web.checkIntro.CheckIntroViewKt;
import com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate;
import com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.WebViewLoadingState;
import com.cccis.framework.ui.R;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MyPayCheckView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001ae\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u001e\u0010\f\u001a\u001a\u0012\b\u0012\u00060\u000ej\u0002`\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002"}, d2 = {"MyPayCheckView", "", "viewModel", "Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "delegate", "Lcom/cccis/cccone/views/myPay/web/checkIntro/CheckWebViewDelegate;", "navPath", "", LinkHeader.Parameters.Title, "statusBarHeight", "Landroidx/compose/ui/unit/Dp;", "blobDownloadScript", "onError", "Lkotlin/Function2;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "MyPayCheckView-iHT-50w", "(Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;Lcom/cccis/cccone/views/myPay/web/checkIntro/CheckWebViewDelegate;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "androidApp", "loadingState", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/WebViewLoadingState;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyPayCheckViewKt {
    static final Unit MyPayCheckView_iHT_50w$lambda$9(MyPayCheckViewModel myPayCheckViewModel, CheckWebViewDelegate checkWebViewDelegate, String str, String str2, float f, String str3, Function2 function2, int i, int i2, Composer composer, int i3) {
        m11173MyPayCheckViewiHT50w(myPayCheckViewModel, checkWebViewDelegate, str, str2, f, str3, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:103:0x0203  */
    /* JADX WARN: Code duplicated, block: B:105:0x020b  */
    /* JADX WARN: Code duplicated, block: B:108:0x029e  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:81:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x0166  */
    /* JADX WARN: Code duplicated, block: B:87:0x0188  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ef  */
    /* JADX INFO: renamed from: MyPayCheckView-iHT-50w, reason: not valid java name */
    public static final void m11173MyPayCheckViewiHT50w(final MyPayCheckViewModel viewModel, final CheckWebViewDelegate delegate, final String navPath, String str, float f, final String blobDownloadScript, final Function2<? super Exception, ? super String, Unit> onError, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        float f2;
        int i5;
        boolean z;
        Composer composer2;
        final String str3;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final String str4;
        float fM9424constructorimpl;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        Object objRememberedValue2;
        boolean z2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        Object objRememberedValue5;
        boolean z3;
        Object objRememberedValue6;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(navPath, "navPath");
        Intrinsics.checkNotNullParameter(blobDownloadScript, "blobDownloadScript");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(1788796863);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyPayCheckView)N(viewModel,delegate,navPath,title,statusBarHeight:c#ui.unit.Dp,blobDownloadScript,onError)58@2546L24,59@2602L7,60@2661L16,61@2692L31,62@2747L31,63@2800L33,64@2873L34,82@3500L72,82@3435L137,90@3665L185,98@3857L3967,88@3578L4246:MyPayCheckView.kt#e2buem");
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
        int i8 = i2 & 8;
        if (i8 == 0) {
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
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changed(blobDownloadScript)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((1572864 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(onError)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i3 |= i6;
                }
                if ((599187 & i3) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    str3 = str2;
                    f3 = f2;
                } else {
                    if (i8 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    } else {
                        fM9424constructorimpl = f2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1788796863, i3, -1, "com.cccis.cccone.views.myPay.web.shared.MyPayCheckView (MyPayCheckView.kt:57)");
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
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getLoadingStateFlow(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046880158, "CC(remember):MyPayCheckView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    z2 = false;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final MutableState mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046881918, "CC(remember):MyPayCheckView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final MutableState mutableState2 = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046883616, "CC(remember):MyPayCheckView.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final MutableState mutableState3 = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046885953, "CC(remember):MyPayCheckView.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final MutableState mutableState4 = (MutableState) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046906055, "CC(remember):MyPayCheckView.kt#9igjgp");
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((i3 & 112) != 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) {
                        z2 = true;
                    }
                    z3 = zChangedInstance | z2;
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!z3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$6$0(coroutineScope, delegate);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue6, composerStartRestartGroup, 6, 0);
                    float f4 = fM9424constructorimpl;
                    String str5 = str4;
                    ScaffoldKt.m3138Scaffold27mzLpw(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), null, ComposableLambdaKt.rememberComposableLambda(1863238660, true, new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$7(navPath, str4, delegate, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1790743171, true, new Function3() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$8(viewModel, onError, mutableState, blobDownloadScript, delegate, mutableState3, mutableState2, mutableState4, stateCollectAsState, coroutineScope, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 12582912, 131066);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = f4;
                    str3 = str5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$9(viewModel, delegate, navPath, str3, f3, blobDownloadScript, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            f2 = f;
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changed(blobDownloadScript)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((1572864 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i3 |= i6;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                str3 = str2;
                f3 = f2;
            } else {
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1788796863, i3, -1, "com.cccis.cccone.views.myPay.web.shared.MyPayCheckView (MyPayCheckView.kt:57)");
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
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getLoadingStateFlow(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046880158, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                z2 = false;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState5 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046881918, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState6 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046883616, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState mutableState7 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046885953, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final MutableState mutableState8 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046906055, "CC(remember):MyPayCheckView.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i3 & 112) != 32) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                z3 = zChangedInstance2 | z2;
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$6$0(coroutineScope, delegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$6$0(coroutineScope, delegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue6, composerStartRestartGroup, 6, 0);
                float f5 = fM9424constructorimpl;
                String str6 = str4;
                ScaffoldKt.m3138Scaffold27mzLpw(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), null, ComposableLambdaKt.rememberComposableLambda(1863238660, true, new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$7(navPath, str4, delegate, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1790743171, true, new Function3() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$8(viewModel, onError, mutableState5, blobDownloadScript, delegate, mutableState7, mutableState6, mutableState8, stateCollectAsState2, coroutineScope, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 12582912, 131066);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = f5;
                str3 = str6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$9(viewModel, delegate, navPath, str3, f3, blobDownloadScript, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changed(blobDownloadScript)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((1572864 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i3 |= i6;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                str3 = str2;
                f3 = f2;
            } else {
                if (i8 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1788796863, i3, -1, "com.cccis.cccone.views.myPay.web.shared.MyPayCheckView (MyPayCheckView.kt:57)");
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
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final State stateCollectAsState3 = SnapshotStateKt.collectAsState(viewModel.getLoadingStateFlow(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046880158, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                z2 = false;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState9 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046881918, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState10 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046883616, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState mutableState11 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046885953, "CC(remember):MyPayCheckView.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final MutableState mutableState12 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046906055, "CC(remember):MyPayCheckView.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i3 & 112) != 32) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                z3 = zChangedInstance3 | z2;
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$6$0(coroutineScope, delegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$6$0(coroutineScope, delegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue6, composerStartRestartGroup, 6, 0);
                float f6 = fM9424constructorimpl;
                String str7 = str4;
                ScaffoldKt.m3138Scaffold27mzLpw(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), null, ComposableLambdaKt.rememberComposableLambda(1863238660, true, new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$7(navPath, str4, delegate, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1790743171, true, new Function3() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$8(viewModel, onError, mutableState9, blobDownloadScript, delegate, mutableState11, mutableState10, mutableState12, stateCollectAsState3, coroutineScope, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 12582912, 131066);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = f6;
                str3 = str7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$9(viewModel, delegate, navPath, str3, f3, blobDownloadScript, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        f2 = f;
        if ((196608 & i) == 0) {
            if (composerStartRestartGroup.changed(blobDownloadScript)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        if ((1572864 & i) == 0) {
            if (composerStartRestartGroup.changedInstance(onError)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            i3 |= i6;
        }
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            str3 = str2;
            f3 = f2;
        } else {
            if (i8 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i4 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
            } else {
                fM9424constructorimpl = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1788796863, i3, -1, "com.cccis.cccone.views.myPay.web.shared.MyPayCheckView (MyPayCheckView.kt:57)");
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
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateCollectAsState4 = SnapshotStateKt.collectAsState(viewModel.getLoadingStateFlow(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046880158, "CC(remember):MyPayCheckView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            z2 = false;
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState13 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046881918, "CC(remember):MyPayCheckView.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState14 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046883616, "CC(remember):MyPayCheckView.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState15 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046885953, "CC(remember):MyPayCheckView.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState16 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1046906055, "CC(remember):MyPayCheckView.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(coroutineScope);
            if ((i3 & 112) != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            z3 = zChangedInstance4 | z2;
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$6$0(coroutineScope, delegate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$6$0(coroutineScope, delegate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue6, composerStartRestartGroup, 6, 0);
            float f7 = fM9424constructorimpl;
            String str8 = str4;
            ScaffoldKt.m3138Scaffold27mzLpw(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null), null, ComposableLambdaKt.rememberComposableLambda(1863238660, true, new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$7(navPath, str4, delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1790743171, true, new Function3() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$8(viewModel, onError, mutableState13, blobDownloadScript, delegate, mutableState15, mutableState14, mutableState16, stateCollectAsState4, coroutineScope, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 12582912, 131066);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f3 = f7;
            str3 = str8;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$9(viewModel, delegate, navPath, str3, f3, blobDownloadScript, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MyPayCheckView_iHT_50w$onGetURLError(MyPayCheckViewModel myPayCheckViewModel, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, Function2<? super Exception, ? super String, Unit> function2, Exception exc) {
        myPayCheckViewModel.setLoadingState(WebViewLoadingState.LoadingError);
        mutableState.setValue(true);
        mutableState2.setValue(Exception_ExtKt.toFriendlyErrorMessage(exc));
        if (exc instanceof PayrollManagementServiceError.MissingEmployeeProfileInfoError) {
            mutableState3.setValue(true);
            mutableState.setValue(false);
            String message = exc.getMessage();
            if (message != null) {
                mutableState2.setValue(message);
            }
        }
        function2.invoke(exc, "Failed to get component URL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckView_iHT_50w$lambda$6$0(CoroutineScope coroutineScope, CheckWebViewDelegate checkWebViewDelegate) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MyPayCheckViewKt$MyPayCheckView$1$1$1(checkWebViewDelegate, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit MyPayCheckView_iHT_50w$lambda$7(String str, String str2, final CheckWebViewDelegate checkWebViewDelegate, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@3759L23,94@3784L56,91@3679L161:MyPayCheckView.kt#e2buem");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1863238660, i, -1, "com.cccis.cccone.views.myPay.web.shared.MyPayCheckView.<anonymous> (MyPayCheckView.kt:91)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -429007141, "CC(remember):MyPayCheckView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(checkWebViewDelegate);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$7$0$0(checkWebViewDelegate);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -429006308, "CC(remember):MyPayCheckView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(checkWebViewDelegate);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$7$1$0(checkWebViewDelegate);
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
    public static final Unit MyPayCheckView_iHT_50w$lambda$7$0$0(CheckWebViewDelegate checkWebViewDelegate) {
        checkWebViewDelegate.onClosed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckView_iHT_50w$lambda$7$1$0(CheckWebViewDelegate checkWebViewDelegate) {
        checkWebViewDelegate.onInfoClicked();
        return Unit.INSTANCE;
    }

    static final Unit MyPayCheckView_iHT_50w$lambda$8(final MyPayCheckViewModel myPayCheckViewModel, Function2 function2, MutableState mutableState, String str, final CheckWebViewDelegate checkWebViewDelegate, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, State state, final CoroutineScope coroutineScope, PaddingValues it, Composer composer, int i) {
        final Function2 function3;
        String str2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer2, "CN(it)99@3867L3951:MyPayCheckView.kt#e2buem");
        if (composer2.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1790743171, i, -1, "com.cccis.cccone.views.myPay.web.shared.MyPayCheckView.<anonymous> (MyPayCheckView.kt:99)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(18.0f), 0.0f, Dp.m9424constructorimpl(18.0f), 0.0f, 10, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1173916838, "C106@4127L186,106@4102L211,118@4490L88,120@4593L176,114@4327L442:MyPayCheckView.kt#e2buem");
            ComposerKt.sourceInformationMarkerStart(composer2, 37865565, "CC(remember):MyPayCheckView.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(myPayCheckViewModel) | composer2.changed(function2);
            MyPayCheckViewKt$MyPayCheckView$3$1$1$1 myPayCheckViewKt$MyPayCheckView$3$1$1$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance || myPayCheckViewKt$MyPayCheckView$3$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                function3 = function2;
                myPayCheckViewKt$MyPayCheckView$3$1$1$1RememberedValue = new MyPayCheckViewKt$MyPayCheckView$3$1$1$1(mutableState, myPayCheckViewModel, mutableState2, mutableState3, mutableState4, function2, null);
                composer2.updateRememberedValue(myPayCheckViewKt$MyPayCheckView$3$1$1$1RememberedValue);
            } else {
                function3 = function2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.LaunchedEffect(NavPathKt.MyPayWeb, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) myPayCheckViewKt$MyPayCheckView$3$1$1$1RememberedValue, composer2, 6);
            String str3 = (String) mutableState.getValue();
            ComposerKt.sourceInformationMarkerStart(composer2, 37877083, r1);
            boolean zChangedInstance2 = composer2.changedInstance(checkWebViewDelegate);
            MyPayCheckViewKt$MyPayCheckView$3$1$2$1 myPayCheckViewKt$MyPayCheckView$3$1$2$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance2 || myPayCheckViewKt$MyPayCheckView$3$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                myPayCheckViewKt$MyPayCheckView$3$1$2$1RememberedValue = new MyPayCheckViewKt$MyPayCheckView$3$1$2$1(checkWebViewDelegate, null);
                composer2.updateRememberedValue(myPayCheckViewKt$MyPayCheckView$3$1$2$1RememberedValue);
            }
            Function2 function4 = (Function2) myPayCheckViewKt$MyPayCheckView$3$1$2$1RememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 37880467, r1);
            boolean zChanged = composer2.changed(function3);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$8$0$2$0(mutableState3, mutableState2, function3, (Exception) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            MyPayWebVewKt.MyPayCheckWebView(str3, myPayCheckViewModel, str, function4, (Function1) objRememberedValue, composer2, 0);
            if (MyPayCheckView_iHT_50w$lambda$0(state) == WebViewLoadingState.IsLoading) {
                composer2.startReplaceGroup(1174529955);
                ComposerKt.sourceInformation(composer2, "127@4852L28");
                FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer2, 0);
                composer2.endReplaceGroup();
            } else if (MyPayCheckView_iHT_50w$lambda$0(state) == WebViewLoadingState.LoadingError) {
                composer2.startReplaceGroup(1174735609);
                ComposerKt.sourceInformation(composer2, "129@4972L2822");
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center2, centerHorizontally, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default2);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -644935384, "C137@5323L46,136@5282L222,142@5526L233,149@5781L286:MyPayCheckView.kt#e2buem");
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_cloudsad_outlined, composer2, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f), Dp.m9424constructorimpl(54.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable | 432, 120);
                TextKt.m4297TextNvy7gAk("An error occurred", PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), null, TextUnitKt.getSp(22), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 25014, 0, 262120);
                TextKt.m4297TextNvy7gAk((String) mutableState3.getValue(), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null), ColorKt.getSecondaryText(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composer, 25008, 0, 261096);
                composer2 = composer;
                if (((Boolean) mutableState2.getValue()).booleanValue()) {
                    composer2.startReplaceGroup(-644155115);
                    ComposerKt.sourceInformation(composer2, "158@6158L760,158@6137L1088");
                    ComposerKt.sourceInformationMarkerStart(composer2, -1821893387, "CC(remember):MyPayCheckView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(coroutineScope) | composer2.changedInstance(myPayCheckViewModel) | composer2.changed(function3);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final Function2 function5 = function3;
                        str2 = "CC(remember):MyPayCheckView.kt#9igjgp";
                        Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$8$0$3$0$0(coroutineScope, mutableState2, mutableState4, myPayCheckViewModel, function5, mutableState3);
                            }
                        };
                        composer2.updateRememberedValue(function0);
                        objRememberedValue2 = function0;
                    } else {
                        str2 = "CC(remember):MyPayCheckView.kt#9igjgp";
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableSingletons$MyPayCheckViewKt.INSTANCE.getLambda$1710896213$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    str2 = "CC(remember):MyPayCheckView.kt#9igjgp";
                    composer2.startReplaceGroup(-643063419);
                    composer2.endReplaceGroup();
                }
                if (((Boolean) mutableState4.getValue()).booleanValue()) {
                    composer2.startReplaceGroup(-642987438);
                    ComposerKt.sourceInformation(composer2, "183@7356L86,183@7335L419");
                    ComposerKt.sourceInformationMarkerStart(composer2, -1821855725, str2);
                    boolean zChangedInstance4 = composer2.changedInstance(checkWebViewDelegate);
                    Object objRememberedValue3 = composer2.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MyPayCheckViewKt.MyPayCheckView_iHT_50w$lambda$8$0$3$1$0(checkWebViewDelegate);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ButtonKt.TextButton((Function0) objRememberedValue3, null, false, null, null, null, null, null, null, ComposableSingletons$MyPayCheckViewKt.INSTANCE.getLambda$1433463628$androidApp(), composer2, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-642538651);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1177478303);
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
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckView_iHT_50w$lambda$8$0$2$0(MutableState mutableState, MutableState mutableState2, Function2 function2, Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        mutableState.setValue(Exception_ExtKt.toFriendlyErrorMessage(error));
        mutableState2.setValue(true);
        function2.invoke(error, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckView_iHT_50w$lambda$8$0$3$0$0(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MyPayCheckViewModel myPayCheckViewModel, Function2 function2, MutableState mutableState3) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MyPayCheckViewKt$MyPayCheckView$3$1$4$1$1$1(mutableState, mutableState2, myPayCheckViewModel, function2, mutableState3, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyPayCheckView_iHT_50w$lambda$8$0$3$1$0(CheckWebViewDelegate checkWebViewDelegate) {
        checkWebViewDelegate.navigateToMyAccount();
        return Unit.INSTANCE;
    }

    private static final WebViewLoadingState MyPayCheckView_iHT_50w$lambda$0(State<? extends WebViewLoadingState> state) {
        return state.getValue();
    }
}
