package com.cccis.cccone.services.user_profile_service;

import com.cccis.cccone.p002domainobjects.ServiceWriterPhotoUpsertRequest;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UserProfileServiceImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/services/user_profile_service/UserProfileServiceImpl;", "Lcom/cccis/cccone/services/user_profile_service/UserProfileService;", "updatePhotoRestApi", "Lcom/cccis/cccone/services/user_profile_service/UpdatePhotoRestApi;", "<init>", "(Lcom/cccis/cccone/services/user_profile_service/UpdatePhotoRestApi;)V", "upsertImageAsync", "", "request", "Lcom/cccis/cccone/domainobjects/ServiceWriterPhotoUpsertRequest;", "(Lcom/cccis/cccone/domainobjects/ServiceWriterPhotoUpsertRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProfileServiceImpl implements UserProfileService {
    public static final int $stable = 8;
    private final UpdatePhotoRestApi updatePhotoRestApi;

    public UserProfileServiceImpl(UpdatePhotoRestApi updatePhotoRestApi) {
        Intrinsics.checkNotNullParameter(updatePhotoRestApi, "updatePhotoRestApi");
        this.updatePhotoRestApi = updatePhotoRestApi;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.user_profile_service.UserProfileServiceImpl$upsertImageAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserProfileServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.user_profile_service.UserProfileServiceImpl$upsertImageAsync$2", f = "UserProfileServiceImpl.kt", i = {}, l = {13}, m = "invokeSuspend", n = {}, nl = {14}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ServiceWriterPhotoUpsertRequest $request;
        int label;
        final /* synthetic */ UserProfileServiceImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ServiceWriterPhotoUpsertRequest serviceWriterPhotoUpsertRequest, UserProfileServiceImpl userProfileServiceImpl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = serviceWriterPhotoUpsertRequest;
            this.this$0 = userProfileServiceImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Tracer.traceInfo("Upserting Service Writer photo for serviceWriter: " + this.$request.workerId + " with guid: " + this.$request.attachmentGuid, new Object[0]);
                this.label = 1;
                if (this.this$0.updatePhotoRestApi.upsertImageAsync(this.$request, this) == coroutine_suspended) {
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

    @Override // com.cccis.cccone.services.user_profile_service.UserProfileService
    public Object upsertImageAsync(ServiceWriterPhotoUpsertRequest serviceWriterPhotoUpsertRequest, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(serviceWriterPhotoUpsertRequest, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
