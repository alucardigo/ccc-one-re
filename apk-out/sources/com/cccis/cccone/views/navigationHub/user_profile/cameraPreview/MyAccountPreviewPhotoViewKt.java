package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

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
import androidx.compose.foundation.text.ClickableTextKt;
import androidx.compose.material3.CheckboxKt;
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
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MyAccountPreviewPhotoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"MyAccountPreviewPhotoView", "", "model", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/IMyAccountPreviewPhotoViewModel;", "delegate", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoDelegate;", "statusBarHeight", "Landroidx/compose/ui/unit/Dp;", "MyAccountPreviewPhotoView-6a0pyJM", "(Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/IMyAccountPreviewPhotoViewModel;Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoDelegate;FLandroidx/compose/runtime/Composer;II)V", "Preview_MyAccountPreviewPhotoView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPreviewPhotoViewKt {
    static final Unit MyAccountPreviewPhotoView_6a0pyJM$lambda$1(IMyAccountPreviewPhotoViewModel iMyAccountPreviewPhotoViewModel, MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate, float f, int i, int i2, Composer composer, int i3) {
        m11191MyAccountPreviewPhotoView6a0pyJM(iMyAccountPreviewPhotoViewModel, myAccountPreviewPhotoDelegate, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_MyAccountPreviewPhotoView$lambda$1(int i, Composer composer, int i2) {
        Preview_MyAccountPreviewPhotoView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:55:0x014c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0170  */
    /* JADX WARN: Code duplicated, block: B:61:0x0191  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x021d  */
    /* JADX WARN: Code duplicated, block: B:79:0x025d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0262  */
    /* JADX WARN: Code duplicated, block: B:84:0x026d  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: MyAccountPreviewPhotoView-6a0pyJM, reason: not valid java name */
    public static final void m11191MyAccountPreviewPhotoView6a0pyJM(final IMyAccountPreviewPhotoViewModel model, final MyAccountPreviewPhotoDelegate delegate, float f, Composer composer, final int i, final int i2) {
        int i3;
        float f2;
        boolean z;
        Composer composer2;
        final float f3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float fM9424constructorimpl;
        Density density;
        Object objRememberedValue;
        final Measurer2 measurer2;
        Object objRememberedValue2;
        final ConstraintLayoutScope constraintLayoutScope;
        Object objRememberedValue3;
        final MutableState mutableState;
        Object objRememberedValue4;
        final ConstraintSetForInlineDsl constraintSetForInlineDsl;
        Object objRememberedValue5;
        final MutableState mutableState2;
        final int i4;
        boolean zChangedInstance;
        MeasurePolicy measurePolicy;
        Object objRememberedValue6;
        boolean zChangedInstance2;
        Object objRememberedValue7;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(1916816962);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyAccountPreviewPhotoView)N(model,delegate,statusBarHeight:c#ui.unit.Dp)37@1714L16,38@1779L16,40@1801L2786:MyAccountPreviewPhotoView.kt#31ghbg");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(model) : composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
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
                if (i5 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                } else {
                    fM9424constructorimpl = f2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1916816962, i3, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoView (MyAccountPreviewPhotoView.kt:36)");
                }
                final State stateCollectAsState = SnapshotStateKt.collectAsState(model.getPhotoFlow(), null, composerStartRestartGroup, 0, 1);
                final State stateCollectAsState2 = SnapshotStateKt.collectAsState(model.getCheckAcceptedFlow(), null, composerStartRestartGroup, 0, 1);
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getSecondaryBg(), null, 2, null), 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null);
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
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                measurer2 = (Measurer2) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState2 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                i4 = 257;
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i4);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$2.1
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
                    composerStartRestartGroup.updateRememberedValue(measurePolicy);
                } else {
                    measurePolicy = objRememberedValue8;
                }
                MeasurePolicy measurePolicy2 = (MeasurePolicy) measurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$3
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
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$4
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
                composer2 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM2048paddingqDBjuR0$default, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i6) {
                        String str;
                        String str2;
                        ConstraintLayoutScope constraintLayoutScope2;
                        ConstrainedLayoutReference constrainedLayoutReference;
                        ConstrainedLayoutReference constrainedLayoutReference2;
                        String str3;
                        Composer composer4 = composer3;
                        ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i6 & 3) == 2 && composer4.getSkipping()) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
                        composer4.startReplaceGroup(-2037519421);
                        ComposerKt.sourceInformation(composer4, "C43@2051L120,47@2173L43,43@1997L219,51@2269L168,51@2226L660,71@3051L146,69@2904L878,96@3947L142,94@3792L789:MyAccountPreviewPhotoView.kt#31ghbg");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1042653937, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue = composer4.rememberedValue();
                        if (myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue = MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1.INSTANCE;
                            composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(companion, constrainedLayoutReferenceComponent1, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer4, 1042657764, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
                        boolean zChangedInstance3 = composer4.changedInstance(delegate);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue = composer4.rememberedValue();
                        if (zChangedInstance3 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1(delegate);
                            composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        MyAccountPhotoHeaderKt.MyAccountPhotoHeaderView(modifierConstrainAs, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue, composer4, 0);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1042660961, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
                        boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1) | composer4.changed(constrainedLayoutReferenceComponent4);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue = composer4.rememberedValue();
                        if (zChanged || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent4);
                            composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierConstrainAs2 = constraintLayoutScope3.constrainAs(companion2, constrainedLayoutReferenceComponent2, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs2);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer4);
                        Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1873113917, "C:MyAccountPreviewPhotoView.kt#31ghbg");
                        if (stateCollectAsState.getValue() != null) {
                            composer4.startReplaceGroup(1873148698);
                            ComposerKt.sourceInformation(composer4, "58@2509L297");
                            Object value = stateCollectAsState.getValue();
                            Intrinsics.checkNotNull(value);
                            str = "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp";
                            str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                            ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value), null, PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(65.0f), 0.0f, Dp.m9424constructorimpl(150.0f), 5, null), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composer4, 25008, 232);
                            composer4.endReplaceGroup();
                            str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            constraintLayoutScope2 = constraintLayoutScope3;
                            constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
                            constrainedLayoutReference = constrainedLayoutReferenceComponent4;
                        } else {
                            str = "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp";
                            str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                            composer4.startReplaceGroup(1873472369);
                            ComposerKt.sourceInformation(composer4, "65@2844L18");
                            constraintLayoutScope2 = constraintLayoutScope3;
                            constrainedLayoutReference = constrainedLayoutReferenceComponent4;
                            constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
                            str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            TextKt.m4297TextNvy7gAk("loading...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262142);
                            composer4 = composer3;
                            composer4.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(88.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
                        String str4 = str;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1042685963, str4);
                        boolean zChanged2 = composer4.changed(constrainedLayoutReference);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue = composer4.rememberedValue();
                        if (zChanged2 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1(constrainedLayoutReference);
                            composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ConstraintLayoutScope constraintLayoutScope4 = constraintLayoutScope2;
                        Modifier modifierConstrainAs3 = constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReference2, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer4, 0);
                        String str5 = str2;
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str5);
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs3);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        String str6 = str3;
                        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str6);
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor2);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer4);
                        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 404464768, "C80@3383L29,77@3222L204,88@3689L69,83@3440L332:MyAccountPreviewPhotoView.kt#31ghbg");
                        boolean zBooleanValue = ((Boolean) stateCollectAsState2.getValue()).booleanValue();
                        Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), 0.0f, Dp.m9424constructorimpl(40.0f), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(composer4, 567241210, str4);
                        boolean zChangedInstance4 = composer4.changedInstance(delegate);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue = composer4.rememberedValue();
                        if (zChangedInstance4 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1(delegate);
                            composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        CheckboxKt.Checkbox(zBooleanValue, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue, modifierM2048paddingqDBjuR0$default3, false, null, null, composer3, 384, 56);
                        AnnotatedString annotatedAgreementText = model.getAnnotatedAgreementText();
                        int iM9335getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8();
                        Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, 0.0f, 0.0f, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 567251042, str4);
                        boolean zChangedInstance5 = composer3.changedInstance(delegate);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue = composer3.rememberedValue();
                        if (zChangedInstance5 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1(delegate);
                            composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ClickableTextKt.m2388ClickableText4YKlhWE(annotatedAgreementText, modifierM2048paddingqDBjuR0$default4, null, false, iM9335getEllipsisgIe3tQ8, 5, null, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue, composer3, 221232, 76);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM2048paddingqDBjuR0$default5 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(52.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(16.0f), 0.0f, 8, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042714631, str4);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue = composer3.rememberedValue();
                        if (myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue = MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1.INSTANCE;
                            composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierConstrainAs4 = constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default5, constrainedLayoutReference, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str5);
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierConstrainAs4);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str6);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 494273318, "C105@4233L59,102@4114L192,110@4320L49,115@4498L59,112@4383L188:MyAccountPreviewPhotoView.kt#31ghbg");
                        long sp = TextUnitKt.getSp(17);
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 570137039, str4);
                        boolean zChangedInstance6 = composer3.changedInstance(delegate);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue = composer3.rememberedValue();
                        if (zChangedInstance6 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1(delegate);
                            composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        TextKt.m4297TextNvy7gAk("Cancel", ClickableKt.m1490clickableoSLSa3U$default(companion3, false, null, null, null, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue, 15, null), 0L, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
                        SpacerKt.Spacer(rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, true), composer3, 0);
                        long sp2 = TextUnitKt.getSp(17);
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 570145519, str4);
                        boolean zChangedInstance7 = composer3.changedInstance(delegate);
                        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue = composer3.rememberedValue();
                        if (zChangedInstance7 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1(delegate);
                            composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        TextKt.m4297TextNvy7gAk("OK", ClickableKt.m1490clickableoSLSa3U$default(companion4, false, null, null, null, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue, 15, null), 0L, null, sp2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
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
                        }
                    }
                }, composerStartRestartGroup, 54), measurePolicy2, composer2, 48, 0);
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = fM9424constructorimpl;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                f3 = f2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyAccountPreviewPhotoViewKt.MyAccountPreviewPhotoView_6a0pyJM$lambda$1(model, delegate, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (i5 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
            } else {
                fM9424constructorimpl = f2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1916816962, i3, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoView (MyAccountPreviewPhotoView.kt:36)");
            }
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(model.getPhotoFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState4 = SnapshotStateKt.collectAsState(model.getCheckAcceptedFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getSecondaryBg(), null, 2, null), 0.0f, fM9424constructorimpl, 0.0f, 0.0f, 13, null);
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
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Measurer2(density);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            measurer2 = (Measurer2) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            i4 = 257;
            zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i4);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$2.1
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
                composerStartRestartGroup.updateRememberedValue(measurePolicy);
            } else {
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i4);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$2.1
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
                composerStartRestartGroup.updateRememberedValue(measurePolicy);
            }
            MeasurePolicy measurePolicy3 = (MeasurePolicy) measurePolicy;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$3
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
            final Function0 function1 = (Function0) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$4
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
            } else {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$4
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
            composer2 = composerStartRestartGroup;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM2048paddingqDBjuR0$default2, false, (Function1) objRememberedValue7, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i6) {
                    String str;
                    String str2;
                    ConstraintLayoutScope constraintLayoutScope2;
                    ConstrainedLayoutReference constrainedLayoutReference;
                    ConstrainedLayoutReference constrainedLayoutReference2;
                    String str3;
                    Composer composer4 = composer3;
                    ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i6 & 3) == 2 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                    }
                    mutableState2.setValue(Unit.INSTANCE);
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.reset();
                    ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
                    composer4.startReplaceGroup(-2037519421);
                    ComposerKt.sourceInformation(composer4, "C43@2051L120,47@2173L43,43@1997L219,51@2269L168,51@2226L660,71@3051L146,69@2904L878,96@3947L142,94@3792L789:MyAccountPreviewPhotoView.kt#31ghbg");
                    ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                    ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1042653937, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue = composer4.rememberedValue();
                    if (myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue = MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1.INSTANCE;
                        composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(companion, constrainedLayoutReferenceComponent1, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer4, 1042657764, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
                    boolean zChangedInstance3 = composer4.changedInstance(delegate);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue = composer4.rememberedValue();
                    if (zChangedInstance3 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1(delegate);
                        composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    MyAccountPhotoHeaderKt.MyAccountPhotoHeaderView(modifierConstrainAs, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue, composer4, 0);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1042660961, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
                    boolean zChanged = composer4.changed(constrainedLayoutReferenceComponent1) | composer4.changed(constrainedLayoutReferenceComponent4);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue = composer4.rememberedValue();
                    if (zChanged || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent4);
                        composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierConstrainAs2 = constraintLayoutScope3.constrainAs(companion2, constrainedLayoutReferenceComponent2, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs2);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        composer4.createNode(constructor);
                    } else {
                        composer4.useNode();
                    }
                    Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer4);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1873113917, "C:MyAccountPreviewPhotoView.kt#31ghbg");
                    if (stateCollectAsState3.getValue() != null) {
                        composer4.startReplaceGroup(1873148698);
                        ComposerKt.sourceInformation(composer4, "58@2509L297");
                        Object value = stateCollectAsState3.getValue();
                        Intrinsics.checkNotNull(value);
                        str = "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp";
                        str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                        ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value), null, PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(65.0f), 0.0f, Dp.m9424constructorimpl(150.0f), 5, null), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composer4, 25008, 232);
                        composer4.endReplaceGroup();
                        str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        constraintLayoutScope2 = constraintLayoutScope3;
                        constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
                        constrainedLayoutReference = constrainedLayoutReferenceComponent4;
                    } else {
                        str = "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp";
                        str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                        composer4.startReplaceGroup(1873472369);
                        ComposerKt.sourceInformation(composer4, "65@2844L18");
                        constraintLayoutScope2 = constraintLayoutScope3;
                        constrainedLayoutReference = constrainedLayoutReferenceComponent4;
                        constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
                        str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        TextKt.m4297TextNvy7gAk("loading...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 6, 0, 262142);
                        composer4 = composer3;
                        composer4.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(88.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
                    String str4 = str;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1042685963, str4);
                    boolean zChanged2 = composer4.changed(constrainedLayoutReference);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue = composer4.rememberedValue();
                    if (zChanged2 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1(constrainedLayoutReference);
                        composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ConstraintLayoutScope constraintLayoutScope4 = constraintLayoutScope2;
                    Modifier modifierConstrainAs3 = constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default3, constrainedLayoutReference2, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer4, 0);
                    String str5 = str2;
                    ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str5);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs3);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    String str6 = str3;
                    ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str6);
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        composer4.createNode(constructor2);
                    } else {
                        composer4.useNode();
                    }
                    Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer4);
                    Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, 404464768, "C80@3383L29,77@3222L204,88@3689L69,83@3440L332:MyAccountPreviewPhotoView.kt#31ghbg");
                    boolean zBooleanValue = ((Boolean) stateCollectAsState4.getValue()).booleanValue();
                    Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), 0.0f, Dp.m9424constructorimpl(40.0f), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer4, 567241210, str4);
                    boolean zChangedInstance4 = composer4.changedInstance(delegate);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue = composer4.rememberedValue();
                    if (zChangedInstance4 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1(delegate);
                        composer4.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    CheckboxKt.Checkbox(zBooleanValue, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue, modifierM2048paddingqDBjuR0$default4, false, null, null, composer3, 384, 56);
                    AnnotatedString annotatedAgreementText = model.getAnnotatedAgreementText();
                    int iM9335getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8();
                    Modifier modifierM2048paddingqDBjuR0$default5 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, 0.0f, 0.0f, 14, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 567251042, str4);
                    boolean zChangedInstance5 = composer3.changedInstance(delegate);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue = composer3.rememberedValue();
                    if (zChangedInstance5 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1(delegate);
                        composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ClickableTextKt.m2388ClickableText4YKlhWE(annotatedAgreementText, modifierM2048paddingqDBjuR0$default5, null, false, iM9335getEllipsisgIe3tQ8, 5, null, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue, composer3, 221232, 76);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierM2048paddingqDBjuR0$default6 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(52.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(16.0f), 0.0f, 8, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042714631, str4);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue = composer3.rememberedValue();
                    if (myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue = MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1.INSTANCE;
                        composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierConstrainAs4 = constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default6, constrainedLayoutReference, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str5);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierConstrainAs4);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str6);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 494273318, "C105@4233L59,102@4114L192,110@4320L49,115@4498L59,112@4383L188:MyAccountPreviewPhotoView.kt#31ghbg");
                    long sp = TextUnitKt.getSp(17);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 570137039, str4);
                    boolean zChangedInstance6 = composer3.changedInstance(delegate);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue = composer3.rememberedValue();
                    if (zChangedInstance6 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1(delegate);
                        composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    TextKt.m4297TextNvy7gAk("Cancel", ClickableKt.m1490clickableoSLSa3U$default(companion3, false, null, null, null, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue, 15, null), 0L, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
                    SpacerKt.Spacer(rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, true), composer3, 0);
                    long sp2 = TextUnitKt.getSp(17);
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 570145519, str4);
                    boolean zChangedInstance7 = composer3.changedInstance(delegate);
                    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue = composer3.rememberedValue();
                    if (zChangedInstance7 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1(delegate);
                        composer3.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    TextKt.m4297TextNvy7gAk("OK", ClickableKt.m1490clickableoSLSa3U$default(companion4, false, null, null, null, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue, 15, null), 0L, null, sp2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24582, 0, 262124);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        EffectsKt.SideEffect(function1, composer3, 6);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), measurePolicy3, composer2, 48, 0);
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f3 = fM9424constructorimpl;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            f3 = f2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPreviewPhotoViewKt.MyAccountPreviewPhotoView_6a0pyJM$lambda$1(model, delegate, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_MyAccountPreviewPhotoView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(752984957);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_MyAccountPreviewPhotoView)127@4753L7,141@5246L46:MyAccountPreviewPhotoView.kt#31ghbg");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(752984957, i, -1, "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.Preview_MyAccountPreviewPhotoView (MyAccountPreviewPhotoView.kt:125)");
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
            m11191MyAccountPreviewPhotoView6a0pyJM(new IMyAccountPreviewPhotoViewModel() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$Preview_MyAccountPreviewPhotoView$viewModel$1
                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
                public /* bridge */ AnnotatedString getAnnotatedAgreementText() {
                    return super.getAnnotatedAgreementText();
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
                public /* bridge */ Object loadPreviewPhoto(Continuation<? super Unit> continuation) {
                    return super.loadPreviewPhoto(continuation);
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
                public /* bridge */ void toggleCheckAccepted() {
                    super.toggleCheckAccepted();
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
                public StateFlow<Bitmap> getPhotoFlow() {
                    return StateFlowKt.MutableStateFlow(bitmapDecodeResource);
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
                public StateFlow<Boolean> getCheckAcceptedFlow() {
                    return StateFlowKt.MutableStateFlow(true);
                }
            }, new MyAccountPreviewPhotoDelegate() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$Preview_MyAccountPreviewPhotoView$delegate$1
                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
                public /* bridge */ void onAccept() {
                    super.onAccept();
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
                public /* bridge */ void onCancel() {
                    super.onCancel();
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
                public /* bridge */ void onCheckChanged() {
                    super.onCheckChanged();
                }

                @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoDelegate
                public /* bridge */ void onViewReleaseTerms() {
                    super.onViewReleaseTerms();
                }
            }, 0.0f, composerStartRestartGroup, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountPreviewPhotoViewKt.Preview_MyAccountPreviewPhotoView$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
