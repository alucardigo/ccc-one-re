package com.cccis.cccone.rfmobilex.workfilecommon.camera;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectorKind;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1", f = "WorkfileFusionAICameraViewModel.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, nl = {219}, s = {}, v = 2)
final class WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ byte[] $image;
    final /* synthetic */ List<PhotoPredictionClassification> $multiPrediction;
    final /* synthetic */ Vehicle $vehicle;
    int label;
    final /* synthetic */ WorkfileFusionAICameraViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, List<? extends PhotoPredictionClassification> list, byte[] bArr, Vehicle vehicle, Continuation<? super WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1> continuation) {
        super(2, continuation);
        this.this$0 = workfileFusionAICameraViewModel;
        this.$multiPrediction = list;
        this.$image = bArr;
        this.$vehicle = vehicle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1(this.this$0, this.$multiPrediction, this.$image, this.$vehicle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAICameraViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel$onDataDetectorFrame$detectionResult$1$1", f = "WorkfileFusionAICameraViewModel.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, nl = {218}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $image;
        final /* synthetic */ List<PhotoPredictionClassification> $multiPrediction;
        final /* synthetic */ Vehicle $vehicle;
        int label;
        final /* synthetic */ WorkfileFusionAICameraViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, List<? extends PhotoPredictionClassification> list, byte[] bArr, Vehicle vehicle, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = workfileFusionAICameraViewModel;
            this.$multiPrediction = list;
            this.$image = bArr;
            this.$vehicle = vehicle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$multiPrediction, this.$image, this.$vehicle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FusionAICameraViewModel cameraViewModel = this.this$0.getCameraViewModel();
                List<PhotoPredictionClassification> list = this.$multiPrediction;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PhotoPredictionClassification) it.next()).getAttachmentClassificationType());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    AttachmentClassificationType attachmentClassificationType = (AttachmentClassificationType) obj2;
                    EnumEntries<DetectorKind> entries = DetectorKind.getEntries();
                    if (!(entries instanceof Collection) || !entries.isEmpty()) {
                        Iterator<DetectorKind> it2 = entries.iterator();
                        while (it2.hasNext()) {
                            if (it2.next().getAttachmentClassification() == attachmentClassificationType) {
                                arrayList2.add(obj2);
                                break;
                            }
                        }
                    }
                }
                this.label = 1;
                if (cameraViewModel.detectDataForClassifications(arrayList2, this.$image, this.$vehicle, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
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
        Duration.Companion companion = Duration.INSTANCE;
        this.label = 1;
        Object objM13569withTimeoutOrNullKLykuaI = TimeoutKt.m13569withTimeoutOrNullKLykuaI(DurationKt.toDuration(3000L, DurationUnit.MILLISECONDS), new AnonymousClass1(this.this$0, this.$multiPrediction, this.$image, this.$vehicle, null), this);
        return objM13569withTimeoutOrNullKLykuaI == coroutine_suspended ? coroutine_suspended : objM13569withTimeoutOrNullKLykuaI;
    }
}
