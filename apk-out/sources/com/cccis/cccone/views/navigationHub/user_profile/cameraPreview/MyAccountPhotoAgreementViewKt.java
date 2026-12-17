package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountPhotoAgreementView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"RELEASE_DOC_URL", "", "MyAccountPhotoAgreementView", "", "model", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/PhotoAgreementViewModel;", "delegate", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/PhotoAgreementDelegate;", "statusBarHeight", "Landroidx/compose/ui/unit/Dp;", "MyAccountPhotoAgreementView-6a0pyJM", "(Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/PhotoAgreementViewModel;Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/PhotoAgreementDelegate;FLandroidx/compose/runtime/Composer;II)V", "Preview_MyAccountPhotoAgreementView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPhotoAgreementViewKt {
    public static final String RELEASE_DOC_URL = "file:///android_asset/shopemployeerelease.html";

    static final Unit MyAccountPhotoAgreementView_6a0pyJM$lambda$1(PhotoAgreementViewModel photoAgreementViewModel, PhotoAgreementDelegate photoAgreementDelegate, float f, int i, int i2, Composer composer, int i3) {
        m11186MyAccountPhotoAgreementView6a0pyJM(photoAgreementViewModel, photoAgreementDelegate, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_MyAccountPhotoAgreementView$lambda$0(int i, Composer composer, int i2) {
        Preview_MyAccountPhotoAgreementView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x0170  */
    /* JADX WARN: Code duplicated, block: B:67:0x0193  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0200  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: MyAccountPhotoAgreementView-6a0pyJM, reason: not valid java name */
    public static final void m11186MyAccountPhotoAgreementView6a0pyJM(final PhotoAgreementViewModel model, final PhotoAgreementDelegate delegate, float f, Composer composer, final int i, final int i2) {
        int i3;
        float f2;
        boolean z;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float fM9424constructorimpl;
        Function0<ComposeUiNode> constructor;
        boolean z2;
        Object objRememberedValue;
        Object objRememberedValue2;
        boolean z3;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(-811826871);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyAccountPhotoAgreementView)N(model,delegate,statusBarHeight:c#ui.unit.Dp)26@951L497:MyAccountPhotoAgreementView.kt#31ghbg");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                f2 = f;
                i3 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-811826871, i3, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementView (MyAccountPhotoAgreementView.kt:25)");
                }
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1515656042, "C27@1055L44,27@1020L79,32@1144L155,38@1369L63,31@1109L333:MyAccountPhotoAgreementView.kt#31ghbg");
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1336580449, "CC(remember):MyAccountPhotoAgreementView.kt#9igjgp");
                if ((i3 & 112) != 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$0$0(delegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                MyAccountPhotoHeaderKt.MyAccountPhotoHeaderView(companion, (Function0) objRememberedValue, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1336577490, "CC(remember):MyAccountPhotoAgreementView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$1$0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function1 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1336570382, "CC(remember):MyAccountPhotoAgreementView.kt#9igjgp");
                z3 = (i3 & 14) == 4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$2$0(model, (WebView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidView_androidKt.AndroidView(function1, modifierFillMaxSize$default, (Function1) objRememberedValue3, composerStartRestartGroup, 54, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = fM9424constructorimpl;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                f3 = f2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$1(model, delegate, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        f2 = f;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i4 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
            } else {
                fM9424constructorimpl = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-811826871, i3, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementView (MyAccountPhotoAgreementView.kt:25)");
            }
            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default2);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1515656042, "C27@1055L44,27@1020L79,32@1144L155,38@1369L63,31@1109L333:MyAccountPhotoAgreementView.kt#31ghbg");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1336580449, "CC(remember):MyAccountPhotoAgreementView.kt#9igjgp");
            if ((i3 & 112) != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$0$0(delegate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$0$0(delegate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            MyAccountPhotoHeaderKt.MyAccountPhotoHeaderView(companion2, (Function0) objRememberedValue, composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1336577490, "CC(remember):MyAccountPhotoAgreementView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$1$0((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function2 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1336570382, "CC(remember):MyAccountPhotoAgreementView.kt#9igjgp");
            if ((i3 & 14) == 4) {
            }
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$2$0(model, (WebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$0$2$0(model, (WebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidView_androidKt.AndroidView(function2, modifierFillMaxSize$default2, (Function1) objRememberedValue3, composerStartRestartGroup, 54, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f3 = fM9424constructorimpl;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            f3 = f2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPhotoAgreementViewKt.MyAccountPhotoAgreementView_6a0pyJM$lambda$1(model, delegate, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyAccountPhotoAgreementView_6a0pyJM$lambda$0$0$0(PhotoAgreementDelegate photoAgreementDelegate) {
        photoAgreementDelegate.onNavBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView MyAccountPhotoAgreementView_6a0pyJM$lambda$0$1$0(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyAccountPhotoAgreementView_6a0pyJM$lambda$0$2$0(PhotoAgreementViewModel photoAgreementViewModel, WebView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.loadUrl(photoAgreementViewModel.getReleaseDocUrl());
        return Unit.INSTANCE;
    }

    public static final void Preview_MyAccountPhotoAgreementView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1631245315);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_MyAccountPhotoAgreementView)48@1552L89:MyAccountPhotoAgreementView.kt#31ghbg");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1631245315, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.Preview_MyAccountPhotoAgreementView (MyAccountPhotoAgreementView.kt:47)");
            }
            m11186MyAccountPhotoAgreementView6a0pyJM(new PhotoAgreementViewModel(), new PhotoAgreementDelegate() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt.Preview_MyAccountPhotoAgreementView.1
                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.PhotoAgreementDelegate
                public /* bridge */ void onNavBack() {
                    super.onNavBack();
                }
            }, 0.0f, composerStartRestartGroup, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPhotoAgreementViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPhotoAgreementViewKt.Preview_MyAccountPhotoAgreementView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
