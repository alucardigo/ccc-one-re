package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DataDetectorResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel$detectDataForClassifications$2$1$1", f = "FusionAICameraViewModel.kt", i = {}, l = {640}, m = "invokeSuspend", n = {}, nl = {646}, s = {}, v = 2)
final class FusionAICameraViewModel$detectDataForClassifications$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DataDetectorResult>, Object> {
    final /* synthetic */ AttachmentClassificationType $classification;
    final /* synthetic */ boolean $clearOnFailure;
    final /* synthetic */ int $epochAtStart;
    final /* synthetic */ byte[] $image;
    final /* synthetic */ Vehicle $vehicle;
    int label;
    final /* synthetic */ FusionAICameraViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraViewModel$detectDataForClassifications$2$1$1(FusionAICameraViewModel fusionAICameraViewModel, AttachmentClassificationType attachmentClassificationType, byte[] bArr, Vehicle vehicle, boolean z, int i, Continuation<? super FusionAICameraViewModel$detectDataForClassifications$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = fusionAICameraViewModel;
        this.$classification = attachmentClassificationType;
        this.$image = bArr;
        this.$vehicle = vehicle;
        this.$clearOnFailure = z;
        this.$epochAtStart = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionAICameraViewModel$detectDataForClassifications$2$1$1(this.this$0, this.$classification, this.$image, this.$vehicle, this.$clearOnFailure, this.$epochAtStart, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DataDetectorResult> continuation) {
        return ((FusionAICameraViewModel$detectDataForClassifications$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        Object objDetectDataForClassification = this.this$0.detectDataForClassification(this.$classification, this.$image, this.$vehicle, this.$clearOnFailure, this.$epochAtStart, this);
        return objDetectDataForClassification == coroutine_suspended ? coroutine_suspended : objDetectDataForClassification;
    }
}
