package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.unit.Dp;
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
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$JumpstartPoiSelectViewKt$lambda_1285898660$lambda$0$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ Function2 $innerTextField$inlined;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ MutableState $start;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposableSingletons$JumpstartPoiSelectViewKt$lambda_1285898660$lambda$0$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, Function2 function2) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$innerTextField$inlined = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) throws XmlPullParserException {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) throws XmlPullParserException {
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
            composer.startReplaceGroup(-1596167059);
            ComposerKt.sourceInformation(composer, "C252@10372L147,256@10560L513,249@10210L937,271@11286L53,275@11533L218,269@11173L604:JumpstartPoiSelectView.kt#embway");
            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope.createRefs();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(28.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -2129693618, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$1$1 composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$1$1RememberedValue = composer.rememberedValue();
            if (composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$1$1RememberedValue = ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$1$1.INSTANCE;
                composer.updateRememberedValue(composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierConstrainAs = constraintLayoutScope.constrainAs(modifierM2076height3ABfNKs, constrainedLayoutReferenceComponent1, (Function1) composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -2129687236, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1 composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1RememberedValue = composer.rememberedValue();
            if (composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1RememberedValue = ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1.INSTANCE;
                composer.updateRememberedValue(composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierDrawBehind = DrawModifierKt.drawBehind(modifierConstrainAs, (Function1) composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$2$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierDrawBehind);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1170320274, "C266@11105L16:JumpstartPoiSelectView.kt#embway");
            this.$innerTextField$inlined.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ImageVector imageVectorVectorResource = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, R.drawable.ic_chevron_down_black, composer, 6);
            Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), Dp.m9424constructorimpl(28.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -2129656395, "CC(remember):JumpstartPoiSelectView.kt#9igjgp");
            ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$4$1 composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$4$1RememberedValue = composer.rememberedValue();
            if (composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$4$1RememberedValue = ComposableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$4$1.INSTANCE;
                composer.updateRememberedValue(composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.m3745Iconww6aTOc(imageVectorVectorResource, "", constraintLayoutScope.constrainAs(modifierM2076height3ABfNKs2, constrainedLayoutReferenceComponent2, (Function1) composableSingletons$JumpstartPoiSelectViewKt$lambda$1285898660$1$1$4$1RememberedValue), 0L, composer, 48, 8);
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$channel);
            final ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
            final MutableState mutableState = this.$start;
            final MutableState mutableState2 = this.$end;
            final Channel channel = this.$channel;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.ComposableSingletons$JumpstartPoiSelectViewKt$lambda_1285898660$lambda$0$$inlined$ConstraintLayout$1.1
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
