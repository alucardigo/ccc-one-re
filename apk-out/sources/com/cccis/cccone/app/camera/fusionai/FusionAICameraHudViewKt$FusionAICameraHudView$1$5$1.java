package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.State;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.ClassifiedPhotoCaptureState;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraHudView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1", f = "FusionAICameraHudView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionAICameraViewModel $cameraViewModel;
    final /* synthetic */ State<FusionAICameraHUDModel> $hudModel$delegate;
    final /* synthetic */ List<ClassifiedPhotoCaptureState> $pagerItems;
    final /* synthetic */ PagerState $pagerState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1(List<ClassifiedPhotoCaptureState> list, PagerState pagerState, FusionAICameraViewModel fusionAICameraViewModel, State<FusionAICameraHUDModel> state, Continuation<? super FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1> continuation) {
        super(2, continuation);
        this.$pagerItems = list;
        this.$pagerState = pagerState;
        this.$cameraViewModel = fusionAICameraViewModel;
        this.$hudModel$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1(this.$pagerItems, this.$pagerState, this.$cameraViewModel, this.$hudModel$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$pagerItems.isEmpty()) {
            int size = this.$pagerItems.size();
            int currentPage = this.$pagerState.getCurrentPage();
            if (currentPage >= 0 && currentPage < size) {
                AttachmentClassificationType classificationType = this.$pagerItems.get(this.$pagerState.getCurrentPage()).getClassificationType();
                ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$1(this.$hudModel$delegate).getActiveClassifiedPhotoCaptureItem();
                AttachmentClassificationType classificationType2 = activeClassifiedPhotoCaptureItem != null ? activeClassifiedPhotoCaptureItem.getClassificationType() : null;
                if (classificationType2 == null || classificationType == classificationType2) {
                    ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem2 = FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$1(this.$hudModel$delegate).getActiveClassifiedPhotoCaptureItem();
                    if ((activeClassifiedPhotoCaptureItem2 != null ? activeClassifiedPhotoCaptureItem2.getClassificationType() : null) != classificationType) {
                        this.$cameraViewModel.onPhotoCaptureItemClassificationSelected(classificationType);
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
