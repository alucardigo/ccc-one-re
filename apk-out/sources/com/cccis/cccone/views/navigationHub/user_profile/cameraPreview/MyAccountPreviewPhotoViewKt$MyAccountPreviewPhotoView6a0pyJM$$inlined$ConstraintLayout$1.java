package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.graphics.Bitmap;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$1, reason: invalid class name */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView6a0pyJM$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ State $checkAccepted$inlined;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ MyAccountPreviewPhotoDelegate $delegate$inlined;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ IMyAccountPreviewPhotoViewModel $model$inlined;
    final /* synthetic */ State $previewPhotoBitmap$inlined;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView6a0pyJM$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate, State state, State state2, IMyAccountPreviewPhotoViewModel iMyAccountPreviewPhotoViewModel) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$delegate$inlined = myAccountPreviewPhotoDelegate;
        this.$previewPhotoBitmap$inlined = state;
        this.$checkAccepted$inlined = state2;
        this.$model$inlined = iMyAccountPreviewPhotoViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        String str;
        String str2;
        ConstrainedLayoutReference constrainedLayoutReference;
        ConstrainedLayoutReference constrainedLayoutReference2;
        String str3;
        ConstraintLayoutScope constraintLayoutScope;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C381@17480L14,383@17562L681,383@17551L692:ConstraintLayout.kt#fysre8");
        if ((i & 3) == 2 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-74958949, i, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
        }
        this.$contentTracker.setValue(Unit.INSTANCE);
        if (this.$compositionSource.getValue() == CompositionSource.Unknown) {
            this.$compositionSource.setValue(CompositionSource.Content);
        }
        this.$scope.reset();
        ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
        composer2.startReplaceGroup(-2037519421);
        ComposerKt.sourceInformation(composer2, "C43@2051L120,47@2173L43,43@1997L219,51@2269L168,51@2226L660,71@3051L146,69@2904L878,96@3947L142,94@3792L789:MyAccountPreviewPhotoView.kt#31ghbg");
        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
        Modifier.Companion companion = Modifier.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, 1042653937, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue = composer2.rememberedValue();
        if (myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue = MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1.INSTANCE;
            composer2.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent1, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$1$1RememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer2, 1042657764, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
        boolean zChangedInstance = composer2.changedInstance(this.$delegate$inlined);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue = composer2.rememberedValue();
        if (zChangedInstance || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1(this.$delegate$inlined);
            composer2.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        MyAccountPhotoHeaderKt.MyAccountPhotoHeaderView(modifierConstrainAs, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$2$1RememberedValue, composer2, 0);
        Modifier.Companion companion2 = Modifier.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, 1042660961, "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp");
        boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent1) | composer2.changed(constrainedLayoutReferenceComponent4);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue = composer2.rememberedValue();
        if (zChanged || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent4);
            composer2.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(companion2, constrainedLayoutReferenceComponent2, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1RememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs2);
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
        ComposerKt.sourceInformationMarkerStart(composer2, 1873113917, "C:MyAccountPreviewPhotoView.kt#31ghbg");
        if (this.$previewPhotoBitmap$inlined.getValue() != null) {
            composer2.startReplaceGroup(1873148698);
            ComposerKt.sourceInformation(composer2, "58@2509L297");
            Object value = this.$previewPhotoBitmap$inlined.getValue();
            Intrinsics.checkNotNull(value);
            str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value), null, PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(65.0f), 0.0f, Dp.m9424constructorimpl(150.0f), 5, null), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composer2, 25008, 232);
            composer2.endReplaceGroup();
            constraintLayoutScope = constraintLayoutScope2;
            constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
            constrainedLayoutReference = constrainedLayoutReferenceComponent4;
            str3 = "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp";
        } else {
            str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            composer2.startReplaceGroup(1873472369);
            ComposerKt.sourceInformation(composer2, "65@2844L18");
            constrainedLayoutReference = constrainedLayoutReferenceComponent4;
            constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
            str3 = "CC(remember):MyAccountPreviewPhotoView.kt#9igjgp";
            constraintLayoutScope = constraintLayoutScope2;
            TextKt.m4297TextNvy7gAk("loading...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            composer2 = composer;
            composer2.endReplaceGroup();
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        composer2.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(88.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
        ComposerKt.sourceInformationMarkerStart(composer2, 1042685963, str3);
        ConstrainedLayoutReference constrainedLayoutReference3 = constrainedLayoutReference;
        boolean zChanged2 = composer2.changed(constrainedLayoutReference3);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue = composer2.rememberedValue();
        if (zChanged2 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1(constrainedLayoutReference3);
            composer2.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
        Modifier modifierConstrainAs3 = constraintLayoutScope3.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReference2, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$5$1RememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
        String str4 = str;
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str4);
        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs3);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        String str5 = str2;
        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str5);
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
        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, 404464768, "C80@3383L29,77@3222L204,88@3689L69,83@3440L332:MyAccountPreviewPhotoView.kt#31ghbg");
        boolean zBooleanValue = ((Boolean) this.$checkAccepted$inlined.getValue()).booleanValue();
        Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), 0.0f, Dp.m9424constructorimpl(40.0f), 0.0f, 0.0f, 13, null);
        ComposerKt.sourceInformationMarkerStart(composer2, 567241210, str3);
        boolean zChangedInstance2 = composer2.changedInstance(this.$delegate$inlined);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue = composer2.rememberedValue();
        if (zChangedInstance2 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1(this.$delegate$inlined);
            composer2.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        CheckboxKt.Checkbox(zBooleanValue, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1RememberedValue, modifierM2048paddingqDBjuR0$default2, false, null, null, composer, 384, 56);
        AnnotatedString annotatedAgreementText = this.$model$inlined.getAnnotatedAgreementText();
        int iM9335getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8();
        Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, 0.0f, 0.0f, 14, null);
        ComposerKt.sourceInformationMarkerStart(composer, 567251042, str3);
        boolean zChangedInstance3 = composer.changedInstance(this.$delegate$inlined);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue = composer.rememberedValue();
        if (zChangedInstance3 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1(this.$delegate$inlined);
            composer.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ClickableTextKt.m2388ClickableText4YKlhWE(annotatedAgreementText, modifierM2048paddingqDBjuR0$default3, null, false, iM9335getEllipsisgIe3tQ8, 5, null, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$2$1RememberedValue, composer, 221232, 76);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(52.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(16.0f), 0.0f, 8, null);
        ComposerKt.sourceInformationMarkerStart(composer, 1042714631, str3);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue = composer.rememberedValue();
        if (myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue = MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1.INSTANCE;
            composer.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierConstrainAs4 = constraintLayoutScope3.constrainAs(modifierM2048paddingqDBjuR0$default4, constrainedLayoutReference3, (Function1) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$7$1RememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str4);
        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierConstrainAs4);
        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -553112988, str5);
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor3);
        } else {
            composer.useNode();
        }
        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer);
        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 494273318, "C105@4233L59,102@4114L192,110@4320L49,115@4498L59,112@4383L188:MyAccountPreviewPhotoView.kt#31ghbg");
        long sp = TextUnitKt.getSp(17);
        Modifier.Companion companion3 = Modifier.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 570137039, str3);
        boolean zChangedInstance4 = composer.changedInstance(this.$delegate$inlined);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue = composer.rememberedValue();
        if (zChangedInstance4 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1(this.$delegate$inlined);
            composer.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TextKt.m4297TextNvy7gAk("Cancel", ClickableKt.m1490clickableoSLSa3U$default(companion3, false, null, null, null, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1RememberedValue, 15, null), 0L, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262124);
        SpacerKt.Spacer(rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, true), composer, 0);
        long sp2 = TextUnitKt.getSp(17);
        Modifier.Companion companion4 = Modifier.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, 570145519, str3);
        boolean zChangedInstance5 = composer.changedInstance(this.$delegate$inlined);
        MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1 myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue = composer.rememberedValue();
        if (zChangedInstance5 || myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue = new MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1(this.$delegate$inlined);
            composer.updateRememberedValue(myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        TextKt.m4297TextNvy7gAk("OK", ClickableKt.m1490clickableoSLSa3U$default(companion4, false, null, null, null, (Function0) myAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$2$1RememberedValue, 15, null), 0L, null, sp2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262124);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
        boolean zChangedInstance6 = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
        final ConstraintLayoutScope constraintLayoutScope4 = this.$scope;
        final MutableState mutableState = this.$start;
        final MutableState mutableState2 = this.$end;
        final Channel channel = this.$channel;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance6 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView-6a0pyJM$$inlined$ConstraintLayout$1.1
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
                    RawConstraintSet rawConstraintSet = new RawConstraintSet(constraintLayoutScope4.getContainerObject().mo9905clone());
                    if (mutableState.getValue() == null || mutableState2.getValue() == null) {
                        mutableState.setValue(rawConstraintSet);
                        mutableState2.setValue(mutableState.getValue());
                    } else {
                        channel.mo11935trySendJP2dKIU(rawConstraintSet);
                    }
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.SideEffect((Function0) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
