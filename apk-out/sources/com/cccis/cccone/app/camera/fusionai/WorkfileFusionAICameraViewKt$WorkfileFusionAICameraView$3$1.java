package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: WorkfileFusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1", f = "WorkfileFusionAICameraView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ MutableState<SharedWorkfilePhotoViewerModel> $photoViewerModel$delegate;
    final /* synthetic */ long $workfileId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(NavHostController navHostController, long j, MutableState<SharedWorkfilePhotoViewerModel> mutableState, Continuation<? super WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1> continuation) {
        super(2, continuation);
        this.$navController = navHostController;
        this.$workfileId = j;
        this.$photoViewerModel$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(this.$navController, this.$workfileId, this.$photoViewerModel$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$3 = WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$3(this.$photoViewerModel$delegate);
            if (sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$3 == null) {
                return Unit.INSTANCE;
            }
            NavController.navigate$default(this.$navController, new NavigationRoutes.WorkfileFusionAIPhotoViewer(this.$workfileId, JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1$invokeSuspend$$inlined$toJson$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                    invoke2(jsonBuilder);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(JsonBuilder Json) {
                    Intrinsics.checkNotNullParameter(Json, "$this$Json");
                    Json.setIgnoreUnknownKeys(true);
                }
            }, 1, null).encodeToString(SharedWorkfilePhotoViewerModel.INSTANCE.serializer(), sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$3)), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
