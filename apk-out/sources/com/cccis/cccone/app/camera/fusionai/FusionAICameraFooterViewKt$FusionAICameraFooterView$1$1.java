package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraFooterView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1", f = "FusionAICameraFooterView.kt", i = {0, 0, 0, 0, 0, 0}, l = {95}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "thumbnailGuid", "inMemoryThumbnail", "$this$invokeSuspend_u24lambda_u240", "shouldReload", "$i$a$-runCatching-FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1$1"}, nl = {96}, s = {"L$0", "L$1", "L$2", "L$4", "I$0", "I$1"}, v = 2)
final class FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FusionAICameraViewModel $cameraViewModel;
    final /* synthetic */ MutableState<String> $lastLoadedGuid;
    final /* synthetic */ MutableState<Bitmap> $loadedThumbnail;
    final /* synthetic */ State<FusionAICameraModel> $model$delegate;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(MutableState<Bitmap> mutableState, MutableState<String> mutableState2, State<FusionAICameraModel> state, FusionAICameraViewModel fusionAICameraViewModel, Continuation<? super FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1> continuation) {
        super(2, continuation);
        this.$loadedThumbnail = mutableState;
        this.$lastLoadedGuid = mutableState2;
        this.$model$delegate = state;
        this.$cameraViewModel = fusionAICameraViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(this.$loadedThumbnail, this.$lastLoadedGuid, this.$model$delegate, this.$cameraViewModel, continuation);
        fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1.L$0 = obj;
        return fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM12054constructorimpl;
        MutableState<Bitmap> mutableState;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String lastThumbnailImageGuid = FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$0(this.$model$delegate).getLastThumbnailImageGuid();
                byte[] lastCapturedImageThumbnail = FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$0(this.$model$delegate).getLastCapturedImageThumbnail();
                if (lastCapturedImageThumbnail != null) {
                    this.$loadedThumbnail.setValue(BitmapFactory.decodeByteArray(lastCapturedImageThumbnail, 0, lastCapturedImageThumbnail.length));
                    this.$lastLoadedGuid.setValue(lastThumbnailImageGuid);
                    return Unit.INSTANCE;
                }
                if (lastThumbnailImageGuid == null) {
                    this.$loadedThumbnail.setValue(null);
                    this.$lastLoadedGuid.setValue(null);
                    return Unit.INSTANCE;
                }
                int i2 = (!Intrinsics.areEqual(lastThumbnailImageGuid, this.$lastLoadedGuid.getValue()) || this.$loadedThumbnail.getValue() == null) ? 1 : 0;
                if (i2 != 0) {
                    this.$lastLoadedGuid.setValue(lastThumbnailImageGuid);
                    FusionAICameraViewModel fusionAICameraViewModel = this.$cameraViewModel;
                    MutableState<Bitmap> mutableState2 = this.$loadedThumbnail;
                    Result.Companion companion = Result.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(lastThumbnailImageGuid);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(lastCapturedImageThumbnail);
                    this.L$3 = mutableState2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = i2;
                    this.I$1 = 0;
                    this.label = 1;
                    obj = fusionAICameraViewModel.downloadPhotoThumbnail(lastThumbnailImageGuid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState = mutableState2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState = (MutableState) this.L$3;
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) obj;
            mutableState.setValue(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        MutableState<Bitmap> mutableState3 = this.$loadedThumbnail;
        if (Result.m12057exceptionOrNullimpl(objM12054constructorimpl) != null) {
            mutableState3.setValue(null);
        }
        return Unit.INSTANCE;
    }
}
