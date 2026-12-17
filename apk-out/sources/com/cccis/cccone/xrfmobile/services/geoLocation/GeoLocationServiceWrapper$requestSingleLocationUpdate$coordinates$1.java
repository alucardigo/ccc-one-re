package com.cccis.cccone.xrfmobile.services.geoLocation;

import com.cccis.cccone.xrfmobile.services.location.GeoCoordinates;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1", f = "GeoLocationServiceWrapper.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeoCoordinates>, Object> {
    int label;
    final /* synthetic */ GeoLocationServiceWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1(GeoLocationServiceWrapper geoLocationServiceWrapper, Continuation<? super GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1> continuation) {
        super(2, continuation);
        this.this$0 = geoLocationServiceWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GeoCoordinates> continuation) {
        return ((GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object objAwaitCurrentLocation = this.this$0.awaitCurrentLocation(this);
        return objAwaitCurrentLocation == coroutine_suspended ? coroutine_suspended : objAwaitCurrentLocation;
    }
}
