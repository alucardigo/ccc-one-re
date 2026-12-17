package com.cccis.cccone.app.beamer;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.compose.CompositionSource;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.RawConstraintSet;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V", "androidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
public final class BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ String $beamerScript$inlined;
    final /* synthetic */ BeamerWebModel $beamerWebModel$inlined;
    final /* synthetic */ Channel $channel;
    final /* synthetic */ Ref $compositionSource;
    final /* synthetic */ MutableState $contentTracker;
    final /* synthetic */ MutableState $end;
    final /* synthetic */ BeamerFeedViewModel $model$inlined;
    final /* synthetic */ Function0 $onClose$inlined;
    final /* synthetic */ Function1 $onError$inlined;
    final /* synthetic */ String $onLoadScript$inlined;
    final /* synthetic */ ConstraintLayoutScope $scope;
    final /* synthetic */ boolean $showCloseButton$inlined;
    final /* synthetic */ MutableState $start;
    final /* synthetic */ String $url$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$1(MutableState mutableState, Ref ref, ConstraintLayoutScope constraintLayoutScope, Channel channel, MutableState mutableState2, MutableState mutableState3, BeamerFeedViewModel beamerFeedViewModel, String str, String str2, Function1 function1, BeamerWebModel beamerWebModel, String str3, boolean z, Function0 function0) {
        super(2);
        this.$contentTracker = mutableState;
        this.$compositionSource = ref;
        this.$scope = constraintLayoutScope;
        this.$channel = channel;
        this.$start = mutableState2;
        this.$end = mutableState3;
        this.$model$inlined = beamerFeedViewModel;
        this.$beamerScript$inlined = str;
        this.$onLoadScript$inlined = str2;
        this.$onError$inlined = function1;
        this.$beamerWebModel$inlined = beamerWebModel;
        this.$url$inlined = str3;
        this.$showCloseButton$inlined = z;
        this.$onClose$inlined = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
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
        ConstraintLayoutScope constraintLayoutScope = this.$scope;
        composer2.startReplaceGroup(-1098297972);
        ComposerKt.sourceInformation(composer2, "C83@3393L181,89@3598L1131,120@4841L60,117@4752L63,82@3313L1598:BeamerFeedView.kt#jnfo9y");
        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope.createRefs();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer2, 2042783086, "CC(remember):BeamerFeedView.kt#9igjgp");
        BeamerFeedViewKt$BeamerFeedView$3$1$1 beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = composer2.rememberedValue();
        if (beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$1$1.INSTANCE;
            composer2.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        Modifier modifierConstrainAs = constraintLayoutScope.constrainAs(modifierFillMaxSize$default, constrainedLayoutReferenceComponent1, (Function1) beamerFeedViewKt$BeamerFeedView$3$1$1RememberedValue);
        ComposerKt.sourceInformationMarkerStart(composer2, 2042790596, "CC(remember):BeamerFeedView.kt#9igjgp");
        boolean zChangedInstance = composer2.changedInstance(this.$model$inlined) | composer2.changed(this.$beamerScript$inlined) | composer2.changed(this.$onLoadScript$inlined) | composer2.changed(this.$onError$inlined) | composer2.changedInstance(this.$beamerWebModel$inlined);
        BeamerFeedViewKt$BeamerFeedView$3$2$1 beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = composer2.rememberedValue();
        if (zChangedInstance || beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$2$1(this.$model$inlined, this.$beamerScript$inlined, this.$onLoadScript$inlined, this.$onError$inlined, this.$beamerWebModel$inlined);
            composer2.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue);
        }
        Function1 function1 = (Function1) beamerFeedViewKt$BeamerFeedView$3$2$1RememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerStart(composer2, 2042829301, "CC(remember):BeamerFeedView.kt#9igjgp");
        BeamerFeedViewKt$BeamerFeedView$3$3$1 beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = composer2.rememberedValue();
        if (beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$3$1.INSTANCE;
            composer2.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue);
        }
        Function1 function2 = (Function1) beamerFeedViewKt$BeamerFeedView$3$3$1RememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer2);
        ComposerKt.sourceInformationMarkerStart(composer2, 2042826456, "CC(remember):BeamerFeedView.kt#9igjgp");
        boolean zChanged = composer2.changed(this.$url$inlined);
        BeamerFeedViewKt$BeamerFeedView$3$4$1 beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = composer2.rememberedValue();
        if (zChanged || beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$4$1(this.$url$inlined);
            composer2.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        AndroidView_androidKt.AndroidView(function1, modifierConstrainAs, null, function2, (Function1) beamerFeedViewKt$BeamerFeedView$3$4$1RememberedValue, composer2, 3072, 4);
        if (this.$showCloseButton$inlined) {
            composer2.startReplaceGroup(-1096672271);
            ComposerKt.sourceInformation(composer2, "127@4989L65,129@5202L49,131@5275L105,126@4956L536");
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_close_white, composer2, 0);
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(44.0f)), Dp.m9424constructorimpl(42.0f)), 0.0f, Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f), 0.0f, 9, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 2042840842, "CC(remember):BeamerFeedView.kt#9igjgp");
            boolean zChanged2 = composer2.changed(this.$onClose$inlined);
            BeamerFeedViewKt$BeamerFeedView$3$5$1 beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = composer2.rememberedValue();
            if (zChanged2 || beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue = new BeamerFeedViewKt$BeamerFeedView$3$5$1(this.$onClose$inlined);
                composer2.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) beamerFeedViewKt$BeamerFeedView$3$5$1RememberedValue, 15, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 2042843234, "CC(remember):BeamerFeedView.kt#9igjgp");
            BeamerFeedViewKt$BeamerFeedView$3$6$1 beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = composer2.rememberedValue();
            if (beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue = BeamerFeedViewKt$BeamerFeedView$3$6$1.INSTANCE;
                composer2.updateRememberedValue(beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ImageKt.Image(painterPainterResource, (String) null, constraintLayoutScope.constrainAs(modifierM1490clickableoSLSa3U$default, constrainedLayoutReferenceComponent2, (Function1) beamerFeedViewKt$BeamerFeedView$3$6$1RememberedValue), Alignment.INSTANCE.getCenterEnd(), ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 27696, 96);
            composer2 = composer;
            composer2.endReplaceGroup();
        } else {
            composer2.startReplaceGroup(-1096147255);
            composer2.endReplaceGroup();
        }
        composer2.endReplaceGroup();
        ComposerKt.sourceInformationMarkerStart(composer2, -1730039667, "CC(remember):ConstraintLayout.kt#9igjgp");
        boolean zChangedInstance2 = composer2.changedInstance(this.$scope) | composer2.changedInstance(this.$channel);
        final ConstraintLayoutScope constraintLayoutScope2 = this.$scope;
        final MutableState mutableState = this.$start;
        final MutableState mutableState2 = this.$end;
        final Channel channel = this.$channel;
        Object objRememberedValue = composer2.rememberedValue();
        if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.app.beamer.BeamerFeedViewKt$BeamerFeedView$$inlined$ConstraintLayout$1.1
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
            composer2.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer2);
        EffectsKt.SideEffect((Function0) objRememberedValue, composer2, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
