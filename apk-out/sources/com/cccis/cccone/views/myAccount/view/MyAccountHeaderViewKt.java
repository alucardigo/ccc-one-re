package com.cccis.cccone.views.myAccount.view;

import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.PainterModifierKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.FixedScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountHeaderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\nX\u008a\u0084\u0002"}, d2 = {"MyAccountHeader", "", "vm", "Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;", "delegate", "Lcom/cccis/cccone/views/myAccount/view/MyAccountViewDelegate;", "(Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;Lcom/cccis/cccone/views/myAccount/view/MyAccountViewDelegate;Landroidx/compose/runtime/Composer;I)V", "ProfilePictureWithCameraIcon", "androidApp", "displayName", "", "repairFacilityName", "jobTitle"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyAccountHeaderViewKt {
    static final Unit MyAccountHeader$lambda$4(IMyAccountViewModel iMyAccountViewModel, MyAccountViewDelegate myAccountViewDelegate, int i, Composer composer, int i2) {
        MyAccountHeader(iMyAccountViewModel, myAccountViewDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ProfilePictureWithCameraIcon$lambda$1(IMyAccountViewModel iMyAccountViewModel, MyAccountViewDelegate myAccountViewDelegate, int i, Composer composer, int i2) {
        ProfilePictureWithCameraIcon(iMyAccountViewModel, myAccountViewDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MyAccountHeader(final IMyAccountViewModel vm, final MyAccountViewDelegate delegate, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(1873875119);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyAccountHeader)N(vm,delegate)47@2049L16,48@2122L16,49@2175L16,51@2197L1508:MyAccountHeaderView.kt#qsb34h");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(vm) : composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1873875119, i2, -1, "com.cccis.cccone.views.myAccount.view.MyAccountHeader (MyAccountHeaderView.kt:46)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getDisplayNameFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getRepairFacilityNameFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.getJobTitleFlow(), null, composerStartRestartGroup, 0, 1);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBlue(), null, 2, null), 0.0f, Dp.m9424constructorimpl(38.0f), 0.0f, Dp.m9424constructorimpl(38.0f), 5, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795277297, "C58@2424L42,60@2476L275,68@2760L201,74@2970L137:MyAccountHeaderView.kt#qsb34h");
            int i3 = i2 & 112;
            ProfilePictureWithCameraIcon(vm, delegate, composerStartRestartGroup, i2 & 126);
            boolean z = true;
            int i4 = i2;
            TextKt.m4297TextNvy7gAk(MyAccountHeader$lambda$0(stateCollectAsState), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(28.0f), Dp.m9424constructorimpl(6.0f), 0.0f, 8, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(34), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 261032);
            TextKt.m4297TextNvy7gAk(MyAccountHeader$lambda$1(stateCollectAsState2), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 0.0f, 13, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
            TextKt.m4297TextNvy7gAk(MyAccountHeader$lambda$2(stateCollectAsState3), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 262058);
            composerStartRestartGroup = composerStartRestartGroup;
            if (vm.getIsEditAllowed()) {
                composerStartRestartGroup.startReplaceGroup(-1794590183);
                ComposerKt.sourceInformation(composerStartRestartGroup, "81@3153L41,84@3319L148,83@3249L28,82@3207L482");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(25.0f)), composerStartRestartGroup, 6);
                ButtonColors buttonColorsM3359outlinedButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3359outlinedButtonColorsro_MJ88(Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                BorderStroke borderStrokeM1481BorderStrokecXLIe8U = BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(1.0f), Color.INSTANCE.m6624getWhite0d7_KjU());
                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(35.0f)), Dp.m9424constructorimpl(100.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1166265675, "CC(remember):MyAccountHeaderView.kt#9igjgp");
                if (i3 != 32 && ((i4 & 64) == 0 || !composerStartRestartGroup.changedInstance(delegate))) {
                    z = false;
                }
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountHeaderViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyAccountHeaderViewKt.MyAccountHeader$lambda$3$0$0(delegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.OutlinedButton((Function0) objRememberedValue, modifierM2095width3ABfNKs, false, null, buttonColorsM3359outlinedButtonColorsro_MJ88, null, borderStrokeM1481BorderStrokecXLIe8U, null, null, ComposableSingletons$MyAccountHeaderViewKt.INSTANCE.m11093getLambda$896394868$androidApp(), composerStartRestartGroup, 806879280, 428);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1794052023);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountHeaderViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountHeaderViewKt.MyAccountHeader$lambda$4(vm, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyAccountHeader$lambda$3$0$0(MyAccountViewDelegate myAccountViewDelegate) {
        myAccountViewDelegate.onEditClicked();
        return Unit.INSTANCE;
    }

    public static final void ProfilePictureWithCameraIcon(final IMyAccountViewModel vm, final MyAccountViewDelegate delegate, Composer composer, final int i) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(-893872984);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ProfilePictureWithCameraIcon)N(vm,delegate)100@3845L16,102@3867L1967:MyAccountHeaderView.kt#qsb34h");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(vm) : composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-893872984, i2, -1, "com.cccis.cccone.views.myAccount.view.ProfilePictureWithCameraIcon (MyAccountHeaderView.kt:99)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getPhotoFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(100.0f));
            Alignment bottomEnd = Alignment.INSTANCE.getBottomEnd();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(bottomEnd, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1930932700, "C:MyAccountHeaderView.kt#qsb34h");
            if (stateCollectAsState.getValue() != null) {
                composerStartRestartGroup.startReplaceGroup(-1930952107);
                ComposerKt.sourceInformation(composerStartRestartGroup, "104@3995L391");
                Object value = stateCollectAsState.getValue();
                Intrinsics.checkNotNull(value);
                z = true;
                i3 = i2;
                z2 = false;
                ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value), null, BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(100.0f)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getPrimaryBg(), null, 2, null), Dp.m9424constructorimpl(3.0f), Color.INSTANCE.m6624getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i3 = i2;
                z = true;
                z2 = false;
                composerStartRestartGroup.startReplaceGroup(-1930528864);
                ComposerKt.sourceInformation(composerStartRestartGroup, "124@4796L48,115@4416L572");
                ImageKt.m1512Image5hnEew(ImageBitmapKt.m6823ImageBitmapx__hDU$default(100, 100, 0, false, null, 28, null), null, PainterModifierKt.paint$default(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(100.0f)), RoundedCornerShapeKt.getCircleShape()), ColorKt.getPrimaryBg(), null, 2, null), Dp.m9424constructorimpl(3.0f), Color.INSTANCE.m6624getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), PainterResources_androidKt.painterResource(R.drawable.ic_user_outline, composerStartRestartGroup, 0), false, null, new FixedScale(0.35f), 0.0f, null, 54, null), null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (vm.getIsEditAllowed()) {
                composerStartRestartGroup.startReplaceGroup(-1929899626);
                ComposerKt.sourceInformation(composerStartRestartGroup, "135@5172L30,132@5044L774");
                Modifier modifierM6168shadows4CzXII$default = ShadowKt.m6168shadows4CzXII$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), Dp.m9424constructorimpl(10.0f), RoundedCornerShapeKt.getCircleShape(), false, 0L, 0L, 28, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1447724372, "CC(remember):MyAccountHeaderView.kt#9igjgp");
                boolean z3 = ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) ? z : z2;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountHeaderViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MyAccountHeaderViewKt.ProfilePictureWithCameraIcon$lambda$0$0$0(delegate);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SurfaceKt.m4154SurfaceT9BRK9s(ClickableKt.m1490clickableoSLSa3U$default(modifierM6168shadows4CzXII$default, false, null, null, null, (Function0) objRememberedValue, 15, null), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$MyAccountHeaderViewKt.INSTANCE.m11092getLambda$640108069$androidApp(), composerStartRestartGroup, 12582912, 126);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1929132748);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountHeaderViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountHeaderViewKt.ProfilePictureWithCameraIcon$lambda$1(vm, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProfilePictureWithCameraIcon$lambda$0$0$0(MyAccountViewDelegate myAccountViewDelegate) {
        myAccountViewDelegate.onCameraClicked();
        return Unit.INSTANCE;
    }

    private static final String MyAccountHeader$lambda$0(State<String> state) {
        return state.getValue();
    }

    private static final String MyAccountHeader$lambda$1(State<String> state) {
        return state.getValue();
    }

    private static final String MyAccountHeader$lambda$2(State<String> state) {
        return state.getValue();
    }
}
