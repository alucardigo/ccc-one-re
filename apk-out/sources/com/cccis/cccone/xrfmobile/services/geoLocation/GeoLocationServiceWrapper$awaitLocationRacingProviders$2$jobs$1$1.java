package com.cccis.cccone.xrfmobile.services.geoLocation;

import com.cccis.cccone.xrfmobile.services.location.GeoCoordinates;
import com.cccis.cccone.xrfmobile.services.location.GeoLocationException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$awaitLocationRacingProviders$2$jobs$1$1", f = "GeoLocationServiceWrapper.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, nl = {191}, s = {}, v = 2)
final class GeoLocationServiceWrapper$awaitLocationRacingProviders$2$jobs$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AtomicReference<Throwable> $lastError;
    final /* synthetic */ AtomicInteger $outstanding;
    final /* synthetic */ String $provider;
    final /* synthetic */ CompletableDeferred<GeoCoordinates> $winner;
    Object L$0;
    int label;
    final /* synthetic */ GeoLocationServiceWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GeoLocationServiceWrapper$awaitLocationRacingProviders$2$jobs$1$1(CompletableDeferred<GeoCoordinates> completableDeferred, GeoLocationServiceWrapper geoLocationServiceWrapper, String str, AtomicReference<Throwable> atomicReference, AtomicInteger atomicInteger, Continuation<? super GeoLocationServiceWrapper$awaitLocationRacingProviders$2$jobs$1$1> continuation) {
        super(2, continuation);
        this.$winner = completableDeferred;
        this.this$0 = geoLocationServiceWrapper;
        this.$provider = str;
        this.$lastError = atomicReference;
        this.$outstanding = atomicInteger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeoLocationServiceWrapper$awaitLocationRacingProviders$2$jobs$1$1(this.$winner, this.this$0, this.$provider, this.$lastError, this.$outstanding, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GeoLocationServiceWrapper$awaitLocationRacingProviders$2$jobs$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CompletableDeferred completableDeferred;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CompletableDeferred<GeoCoordinates> completableDeferred2 = this.$winner;
                this.L$0 = completableDeferred2;
                this.label = 1;
                Object objAwaitLocationFromProvider = this.this$0.awaitLocationFromProvider(this.$provider, this);
                if (objAwaitLocationFromProvider == coroutine_suspended) {
                    return coroutine_suspended;
                }
                completableDeferred = completableDeferred2;
                obj = objAwaitLocationFromProvider;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                completableDeferred = (CompletableDeferred) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            completableDeferred.complete(obj);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.$lastError.set(e2);
            if (this.$outstanding.decrementAndGet() == 0) {
                CompletableDeferred<GeoCoordinates> completableDeferred3 = this.$winner;
                GeoLocationException geoLocationException = this.$lastError.get();
                if (geoLocationException == null) {
                    geoLocationException = new GeoLocationException("No location provider produced a location", null, 2, null);
                }
                completableDeferred3.completeExceptionally(geoLocationException);
            }
        }
        return Unit.INSTANCE;
    }
}
