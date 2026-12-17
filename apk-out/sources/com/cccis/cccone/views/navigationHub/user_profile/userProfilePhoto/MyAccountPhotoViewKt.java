package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MyAccountPhotoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"MyAccountPhotoView", "", "viewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/IMyAccountPhotoViewModel;", "delegate", "Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoDelegate;", "statusBarHeight", "Landroidx/compose/ui/unit/Dp;", "MyAccountPhotoView-TDGSqEk", "(Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/IMyAccountPhotoViewModel;Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoDelegate;FLandroidx/compose/runtime/Composer;I)V", "Preview_MyAccountPhotoView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPhotoViewKt {
    static final Unit MyAccountPhotoView_TDGSqEk$lambda$1(IMyAccountPhotoViewModel iMyAccountPhotoViewModel, MyAccountPhotoDelegate myAccountPhotoDelegate, float f, int i, Composer composer, int i2) {
        m11194MyAccountPhotoViewTDGSqEk(iMyAccountPhotoViewModel, myAccountPhotoDelegate, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_MyAccountPhotoView$lambda$2(int i, Composer composer, int i2) {
        Preview_MyAccountPhotoView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MyAccountPhotoView-TDGSqEk, reason: not valid java name */
    public static final void m11194MyAccountPhotoViewTDGSqEk(final IMyAccountPhotoViewModel viewModel, final MyAccountPhotoDelegate delegate, final float f, Composer composer, final int i) {
        int i2;
        final MyAccountPhotoDelegate myAccountPhotoDelegate;
        final IMyAccountPhotoViewModel iMyAccountPhotoViewModel;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(2020311253);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyAccountPhotoView)N(viewModel,delegate,statusBarHeight:c#ui.unit.Dp)45@1904L16,47@1926L3073:MyAccountPhotoView.kt#34fl9f");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020311253, i2, -1, "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoView (MyAccountPhotoView.kt:44)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getPhotoFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, f, 0.0f, 0.0f, 13, null), ColorKt.getSecondaryBg(), null, 2, null);
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
            composerStartRestartGroup.startReplaceGroup(212064437);
            ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Density density = (Density) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Measurer2(density);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final Measurer2 measurer2 = (Measurer2) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final ConstraintSetForInlineDsl constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            final int i3 = 257;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            MeasurePolicy measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$MyAccountPhotoView-TDGSqEk$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                        final LinkedHashMap linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i3);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$MyAccountPhotoView-TDGSqEk$$inlined$ConstraintLayout$2.1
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
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$MyAccountPhotoView-TDGSqEk$$inlined$ConstraintLayout$3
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
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final Function0 function0 = (Function0) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$MyAccountPhotoView-TDGSqEk$$inlined$ConstraintLayout$4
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
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM1455backgroundbw27NRU$default, false, (Function1) objRememberedValue7, 1, null);
            Function2<Composer, Integer, Unit> function2 = new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$MyAccountPhotoView-TDGSqEk$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i4) {
                    String str;
                    String str2;
                    ConstrainedLayoutReference constrainedLayoutReference;
                    String str3;
                    Composer composer4;
                    ComposerKt.sourceInformation(composer3, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i4 & 3) != 2 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i4, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer3.startReplaceGroup(-1222444940);
                        ComposerKt.sourceInformation(composer3, "C61@2429L152,55@2159L1185,90@3397L172,90@3354L721,115@4329L158,110@4085L908:MyAccountPhotoView.kt#34fl9f");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(ComposedModifierKt.composed$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), 0.0f, 1, null), null, MyAccountPhotoViewKt$MyAccountPhotoView_TDGSqEk$lambda$0$$inlined$statusBarsPadding$1.INSTANCE, 1, null), Dp.m9424constructorimpl(20.0f), 0.0f, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1286351786, "CC(remember):MyAccountPhotoView.kt#9igjgp");
                        MyAccountPhotoViewKt$MyAccountPhotoView$1$1$1 myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue = composer3.rememberedValue();
                        if (myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue = MyAccountPhotoViewKt$MyAccountPhotoView$1$1$1.INSTANCE;
                            composer3.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM2046paddingVpY3zN4$default, constrainedLayoutReferenceComponent1, (Function1) myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer3, 48);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierConstrainAs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -347426639, "C69@2690L46,74@2942L72,67@2606L422,79@3042L292:MyAccountPhotoView.kt#34fl9f");
                        Alignment centerStart = Alignment.INSTANCE.getCenterStart();
                        Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composer3, 0);
                        ColorFilter colorFilterM6628tintxETnrds$default = ColorFilter.Companion.m6628tintxETnrds$default(ColorFilter.INSTANCE, Color.INSTANCE.m6613getBlack0d7_KjU(), 0, 2, null);
                        Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(24.0f));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1097181442, "CC(remember):MyAccountPhotoView.kt#9igjgp");
                        boolean zChangedInstance3 = composer3.changedInstance(delegate);
                        MyAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1 myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue = composer3.rememberedValue();
                        if (zChangedInstance3 || myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1(delegate);
                            composer3.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ImageKt.Image(painterPainterResource, (String) null, ClickableKt.m1490clickableoSLSa3U$default(modifierM2090size3ABfNKs, false, null, null, null, (Function0) myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue, 15, null), centerStart, (ContentScale) null, 0.0f, colorFilterM6628tintxETnrds$default, composer3, Painter.$stable | 1575984, 48);
                        TextKt.m4297TextNvy7gAk(viewModel.getUsername(), PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(24.0f), 0.0f, 0.0f, 0.0f, 14, null), 0L, null, TextUnitKt.getSp(24), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 24624, 24960, 241644);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1286320790, "CC(remember):MyAccountPhotoView.kt#9igjgp");
                        boolean zChanged = composer3.changed(constrainedLayoutReferenceComponent1) | composer3.changed(constrainedLayoutReferenceComponent3);
                        MyAccountPhotoViewKt$MyAccountPhotoView$1$3$1 myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue = composer3.rememberedValue();
                        if (zChanged || myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                            composer3.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent2, (Function1) myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierConstrainAs2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 804732619, "C:MyAccountPhotoView.kt#34fl9f");
                        if (stateCollectAsState.getValue() == null) {
                            str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            composer3.startReplaceGroup(805145848);
                            ComposerKt.sourceInformation(composer3, "106@4033L18");
                            str2 = "CC(remember):MyAccountPhotoView.kt#9igjgp";
                            constrainedLayoutReference = constrainedLayoutReferenceComponent3;
                            str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                            TextKt.m4297TextNvy7gAk("loading...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262142);
                            composer4 = composer3;
                            composer4.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(804771244);
                            ComposerKt.sourceInformation(composer3, "97@3645L350");
                            Object value = stateCollectAsState.getValue();
                            Intrinsics.checkNotNull(value);
                            str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value), null, PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(65.0f), 0.0f, Dp.m9424constructorimpl(65.0f), 5, null), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composer3, 25008, 232);
                            composer4 = composer3;
                            composer4.endReplaceGroup();
                            str2 = "CC(remember):MyAccountPhotoView.kt#9igjgp";
                            constrainedLayoutReference = constrainedLayoutReferenceComponent3;
                            str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(65.0f)), Dp.m9424constructorimpl(16.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1286290980, str2);
                        MyAccountPhotoViewKt$MyAccountPhotoView$1$5$1 myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue = composer4.rememberedValue();
                        if (myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue = MyAccountPhotoViewKt$MyAccountPhotoView$1$5$1.INSTANCE;
                            composer4.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierConstrainAs3 = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReference, (Function1) myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer4, 48);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str3);
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str);
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor3);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer4);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 516389769, "C124@4631L64,121@4512L197,129@4723L49,134@4905L64,131@4786L197:MyAccountPhotoView.kt#34fl9f");
                        long sp = TextUnitKt.getSp(17);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, -398980861, str2);
                        boolean zChangedInstance4 = composer4.changedInstance(delegate);
                        MyAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1 myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue = composer4.rememberedValue();
                        if (zChangedInstance4 || myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1(delegate);
                            composer4.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        TextKt.m4297TextNvy7gAk("Retake", ClickableKt.m1490clickableoSLSa3U$default(companion2, false, null, null, null, (Function0) myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue, 15, null), 0L, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
                        SpacerKt.Spacer(rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, true), composer3, 0);
                        long sp2 = TextUnitKt.getSp(17);
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -398972093, str2);
                        boolean zChangedInstance5 = composer3.changedInstance(delegate);
                        MyAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1 myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue = composer3.rememberedValue();
                        if (zChangedInstance5 || myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1(delegate);
                            composer3.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        TextKt.m4297TextNvy7gAk("Delete", ClickableKt.m1490clickableoSLSa3U$default(companion3, false, null, null, null, (Function0) myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue, 15, null), 0L, null, sp2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function0, composer3, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            };
            myAccountPhotoDelegate = delegate;
            iMyAccountPhotoViewModel = viewModel;
            composer2 = composerStartRestartGroup;
            LayoutKt.MultiMeasureLayout(modifierSemantics$default, ComposableLambdaKt.rememberComposableLambda(1200550679, true, function2, composerStartRestartGroup, 54), measurePolicy, composer2, 48, 0);
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            myAccountPhotoDelegate = delegate;
            iMyAccountPhotoViewModel = viewModel;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPhotoViewKt.MyAccountPhotoView_TDGSqEk$lambda$1(iMyAccountPhotoViewModel, myAccountPhotoDelegate, f, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$Preview_MyAccountPhotoView$delegate$1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$Preview_MyAccountPhotoView$viewModel$1] */
    public static final void Preview_MyAccountPhotoView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1948240716);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_MyAccountPhotoView)146@5158L7,161@5603L62,161@5583L82:MyAccountPhotoView.kt#34fl9f");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1948240716, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.Preview_MyAccountPhotoView (MyAccountPhotoView.kt:144)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Resources resources = ((Context) objConsume).getResources();
            int i2 = R.drawable.ic_launcher;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Unit unit = Unit.INSTANCE;
            final Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i2, options);
            final ?? r1 = new IMyAccountPhotoViewModel() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$Preview_MyAccountPhotoView$viewModel$1
                private final String username = "User Name 1";

                @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.IMyAccountPhotoViewModel
                public /* bridge */ Object loadUserProfilePhoto(Continuation<? super Unit> continuation) {
                    return super.loadUserProfilePhoto(continuation);
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.IMyAccountPhotoViewModel
                public String getUsername() {
                    return this.username;
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.IMyAccountPhotoViewModel
                public StateFlow<Bitmap> getPhotoFlow() {
                    return StateFlowKt.MutableStateFlow(bitmapDecodeResource);
                }
            };
            final ?? r0 = new MyAccountPhotoDelegate() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$Preview_MyAccountPhotoView$delegate$1
                @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoDelegate
                public /* bridge */ void onBackPressed() {
                    super.onBackPressed();
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoDelegate
                public /* bridge */ void onDeletePhoto() {
                    super.onDeletePhoto();
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoDelegate
                public /* bridge */ void onRetakePhoto() {
                    super.onRetakePhoto();
                }
            };
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-241847118, true, new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPhotoViewKt.Preview_MyAccountPhotoView$lambda$1(r1, r0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPhotoViewKt.Preview_MyAccountPhotoView$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Preview_MyAccountPhotoView$lambda$1(MyAccountPhotoViewKt$Preview_MyAccountPhotoView$viewModel$1 myAccountPhotoViewKt$Preview_MyAccountPhotoView$viewModel$1, MyAccountPhotoViewKt$Preview_MyAccountPhotoView$delegate$1 myAccountPhotoViewKt$Preview_MyAccountPhotoView$delegate$1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C162@5613L46:MyAccountPhotoView.kt#34fl9f");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-241847118, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.Preview_MyAccountPhotoView.<anonymous> (MyAccountPhotoView.kt:162)");
            }
            m11194MyAccountPhotoViewTDGSqEk(myAccountPhotoViewKt$Preview_MyAccountPhotoView$viewModel$1, myAccountPhotoViewKt$Preview_MyAccountPhotoView$delegate$1, Dp.m9424constructorimpl(38.0f), composer, 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
