package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.cccis.cccone.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$MyAccountPhotoView-TDGSqEk$$inlined$ConstraintLayout$1, reason: invalid class name */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPhotoViewKt$MyAccountPhotoViewTDGSqEk$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ MyAccountPhotoDelegate $delegate$inlined;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;
    final /* synthetic */ State $userProfilePhotoBitmap$inlined;
    final /* synthetic */ IMyAccountPhotoViewModel $viewModel$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyAccountPhotoViewKt$MyAccountPhotoViewTDGSqEk$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, MyAccountPhotoDelegate myAccountPhotoDelegate, IMyAccountPhotoViewModel iMyAccountPhotoViewModel, State state) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$delegate$inlined = myAccountPhotoDelegate;
        this.$viewModel$inlined = iMyAccountPhotoViewModel;
        this.$userProfilePhotoBitmap$inlined = state;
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
        String str3;
        Composer composer2;
        ComposerKt.sourceInformation(composer, "C381@17480L14,383@17562L681,383@17551L692:ConstraintLayout.kt#fysre8");
        if ((i & 3) != 2 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-74958949, i, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
            }
            this.$contentTracker.setValue(Unit.INSTANCE);
            if (this.$compositionSource.getValue() == CompositionSource.Unknown) {
                this.$compositionSource.setValue(CompositionSource.Content);
            }
            this.$scope.reset();
            ConstraintLayoutScope constraintLayoutScope = this.$scope;
            composer.startReplaceGroup(-1222444940);
            ComposerKt.sourceInformation(composer, "C61@2429L152,55@2159L1185,90@3397L172,90@3354L721,115@4329L158,110@4085L908:MyAccountPhotoView.kt#34fl9f");
            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope.createRefs();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(ComposedModifierKt.composed$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), 0.0f, 1, null), null, MyAccountPhotoViewKt$MyAccountPhotoView_TDGSqEk$lambda$0$$inlined$statusBarsPadding$1.INSTANCE, 1, null), Dp.m9424constructorimpl(20.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1286351786, "CC(remember):MyAccountPhotoView.kt#9igjgp");
            MyAccountPhotoViewKt$MyAccountPhotoView$1$1$1 myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue = composer.rememberedValue();
            if (myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue = MyAccountPhotoViewKt$MyAccountPhotoView$1$1$1.INSTANCE;
                composer.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierConstrainAs = constraintLayoutScope.constrainAs(modifierM2046paddingVpY3zN4$default, constrainedLayoutReferenceComponent1, (Function1) myAccountPhotoViewKt$MyAccountPhotoView$1$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierConstrainAs);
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
            ComposerKt.sourceInformationMarkerStart(composer, -347426639, "C69@2690L46,74@2942L72,67@2606L422,79@3042L292:MyAccountPhotoView.kt#34fl9f");
            Alignment centerStart = Alignment.INSTANCE.getCenterStart();
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_back_arrow, composer, 0);
            ColorFilter colorFilterM6628tintxETnrds$default = ColorFilter.Companion.m6628tintxETnrds$default(ColorFilter.INSTANCE, Color.INSTANCE.m6613getBlack0d7_KjU(), 0, 2, null);
            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(24.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1097181442, "CC(remember):MyAccountPhotoView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$delegate$inlined);
            MyAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1 myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1(this.$delegate$inlined);
                composer.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ImageKt.Image(painterPainterResource, (String) null, ClickableKt.m1490clickableoSLSa3U$default(modifierM2090size3ABfNKs, false, null, null, null, (Function0) myAccountPhotoViewKt$MyAccountPhotoView$1$2$1$1RememberedValue, 15, null), centerStart, (ContentScale) null, 0.0f, colorFilterM6628tintxETnrds$default, composer, Painter.$stable | 1575984, 48);
            TextKt.m4297TextNvy7gAk(this.$viewModel$inlined.getUsername(), PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(24.0f), 0.0f, 0.0f, 0.0f, 14, null), 0L, null, TextUnitKt.getSp(24), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24624, 24960, 241644);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1286320790, "CC(remember):MyAccountPhotoView.kt#9igjgp");
            boolean zChanged = composer.changed(constrainedLayoutReferenceComponent1) | composer.changed(constrainedLayoutReferenceComponent3);
            MyAccountPhotoViewKt$MyAccountPhotoView$1$3$1 myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue = composer.rememberedValue();
            if (zChanged || myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$3$1(constrainedLayoutReferenceComponent1, constrainedLayoutReferenceComponent3);
                composer.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierConstrainAs2 = constraintLayoutScope.constrainAs(companion, constrainedLayoutReferenceComponent2, (Function1) myAccountPhotoViewKt$MyAccountPhotoView$1$3$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierConstrainAs2);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 804732619, "C:MyAccountPhotoView.kt#34fl9f");
            if (this.$userProfilePhotoBitmap$inlined.getValue() == null) {
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer.startReplaceGroup(805145848);
                ComposerKt.sourceInformation(composer, "106@4033L18");
                str2 = "CC(remember):MyAccountPhotoView.kt#9igjgp";
                constrainedLayoutReference = constrainedLayoutReferenceComponent3;
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                TextKt.m4297TextNvy7gAk("loading...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(804771244);
                ComposerKt.sourceInformation(composer, "97@3645L350");
                Object value = this.$userProfilePhotoBitmap$inlined.getValue();
                Intrinsics.checkNotNull(value);
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value), null, PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(65.0f), 0.0f, Dp.m9424constructorimpl(65.0f), 5, null), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composer, 25008, 232);
                composer2 = composer;
                composer2.endReplaceGroup();
                str2 = "CC(remember):MyAccountPhotoView.kt#9igjgp";
                constrainedLayoutReference = constrainedLayoutReferenceComponent3;
                str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(65.0f)), Dp.m9424constructorimpl(16.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -1286290980, str2);
            MyAccountPhotoViewKt$MyAccountPhotoView$1$5$1 myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue = composer2.rememberedValue();
            if (myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue = MyAccountPhotoViewKt$MyAccountPhotoView$1$5$1.INSTANCE;
                composer2.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierConstrainAs3 = constraintLayoutScope.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReference, (Function1) myAccountPhotoViewKt$MyAccountPhotoView$1$5$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 516389769, "C124@4631L64,121@4512L197,129@4723L49,134@4905L64,131@4786L197:MyAccountPhotoView.kt#34fl9f");
            long sp = TextUnitKt.getSp(17);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -398980861, str2);
            boolean zChangedInstance2 = composer2.changedInstance(this.$delegate$inlined);
            MyAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1 myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance2 || myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1(this.$delegate$inlined);
                composer2.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            TextKt.m4297TextNvy7gAk("Retake", ClickableKt.m1490clickableoSLSa3U$default(companion2, false, null, null, null, (Function0) myAccountPhotoViewKt$MyAccountPhotoView$1$6$1$1RememberedValue, 15, null), 0L, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262124);
            SpacerKt.Spacer(rowScopeInstance2.weight(Modifier.INSTANCE, 1.0f, true), composer, 0);
            long sp2 = TextUnitKt.getSp(17);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -398972093, str2);
            boolean zChangedInstance3 = composer.changedInstance(this.$delegate$inlined);
            MyAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1 myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance3 || myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue = new MyAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1(this.$delegate$inlined);
                composer.updateRememberedValue(myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m4297TextNvy7gAk("Delete", ClickableKt.m1490clickableoSLSa3U$default(companion3, false, null, null, null, (Function0) myAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1RememberedValue, 15, null), 0L, null, sp2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24582, 0, 262124);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
            final ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
            final MutableState mutableState = this.$start;
            final MutableState mutableState2 = this.$end;
            final Channel channel = this.$channel;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewKt$MyAccountPhotoView-TDGSqEk$$inlined$ConstraintLayout$1.1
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
                        RawConstraintSet rawConstraintSet = new RawConstraintSet(constraintLayoutScope2.getContainerObject().mo9905clone());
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
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }
}
