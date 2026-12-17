package com.cccis.cccone.services.workfile;

import android.content.Context;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.CacheExpirationPolicy;
import com.cccis.framework.core.common.caching.MruCache;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: MruService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0018H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0016\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010!J(\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00028\u00002\b\u0010\"\u001a\u0004\u0018\u00010#H\u0096@¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\u0017H\u0084@¢\u0006\u0002\u0010\u001dJ\u0010\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016J\b\u0010(\u001a\u00020\u0017H\u0014J\u0018\u0010)\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0002R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006+"}, d2 = {"Lcom/cccis/cccone/services/workfile/MruService;", "T", "Lcom/cccis/cccone/services/workfile/IMruService;", "context", "Landroid/content/Context;", "cacheName", "", "userId", "locationId", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLocationId", "()Ljava/lang/String;", "setLocationId", "(Ljava/lang/String;)V", "mruCache", "Lcom/cccis/framework/core/common/caching/MruCache;", "generateKey", FirebaseAnalytics.Param.ITEMS, "", "getItems", "()Ljava/util/List;", "onLocationChanged", "", "", FirebaseAnalytics.Param.LOCATION, "Lcom/cccis/cccone/domainobjects/RepairFacility;", "onKeyChanged", "loadAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAsync", "key", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expirationPolicy", "Lcom/cccis/framework/core/common/caching/CacheExpirationPolicy;", "(Ljava/lang/String;Ljava/lang/Object;Lcom/cccis/framework/core/common/caching/CacheExpirationPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToDiskAsync", "removeItem", "", "onCacheReloadedFromDisk", "updateKey", "newLocationId", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MruService<T> implements IMruService<T> {
    public static final int $stable = 8;
    private String locationId;
    private final MruCache<T> mruCache;
    private String userId;

    @Override // com.cccis.cccone.services.workfile.IMruService
    public Object loadAsync(Continuation<? super Unit> continuation) {
        return loadAsync$suspendImpl(this, continuation);
    }

    protected void onCacheReloadedFromDisk() {
    }

    @Override // com.cccis.cccone.services.workfile.IMruService
    public Object saveAsync(String str, T t, CacheExpirationPolicy cacheExpirationPolicy, Continuation<? super Unit> continuation) {
        return saveAsync$suspendImpl(this, str, t, cacheExpirationPolicy, continuation);
    }

    @Override // com.cccis.cccone.services.workfile.IMruService
    public Object saveAsync(String str, T t, Continuation<? super Unit> continuation) {
        return saveAsync$suspendImpl(this, str, t, continuation);
    }

    public MruService(Context context, String cacheName, String userId, String locationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheName, "cacheName");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        this.userId = userId;
        this.locationId = locationId;
        this.mruCache = new MruCache<>(context, cacheName, generateKey(this.userId, this.locationId));
    }

    protected final String getLocationId() {
        return this.locationId;
    }

    protected final void setLocationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locationId = str;
    }

    private final String generateKey(String userId, String locationId) {
        return userId + "_" + locationId;
    }

    @Override // com.cccis.cccone.services.workfile.IMruService
    public List<T> getItems() {
        List<T> cachedItems = this.mruCache.getCachedItems();
        Intrinsics.checkNotNullExpressionValue(cachedItems, "getCachedItems(...)");
        return cachedItems;
    }

    @Override // com.cccis.cccone.services.workfile.IMruService
    public void onLocationChanged(int locationId) {
        String str = this.userId;
        StringBuilder sb = new StringBuilder();
        sb.append(locationId);
        updateKey(str, sb.toString());
    }

    @Override // com.cccis.cccone.services.workfile.IMruService
    public void onLocationChanged(RepairFacility location) {
        Intrinsics.checkNotNullParameter(location, "location");
        String str = this.userId;
        int i = location.id;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        updateKey(str, sb.toString());
    }

    public final void onKeyChanged(String userId, String locationId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        if (Intrinsics.areEqual(this.userId, userId) && Intrinsics.areEqual(this.locationId, locationId)) {
            return;
        }
        updateKey(userId, locationId);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruService$loadAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: MruService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruService$loadAsync$2", f = "MruService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MruService<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MruService<T> mruService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = mruService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((MruService) this.this$0).mruCache.loadFromDisk();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ <T> Object loadAsync$suspendImpl(MruService<T> mruService, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(mruService, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    static /* synthetic */ <T> Object saveAsync$suspendImpl(MruService<T> mruService, String str, T t, Continuation<? super Unit> continuation) {
        Object objSaveAsync = mruService.saveAsync(str, t, CacheExpirationPolicy.NEVER, continuation);
        return objSaveAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveAsync : Unit.INSTANCE;
    }

    static /* synthetic */ <T> Object saveAsync$suspendImpl(MruService<T> mruService, String str, T t, CacheExpirationPolicy cacheExpirationPolicy, Continuation<? super Unit> continuation) {
        ((MruService) mruService).mruCache.put(str, t, cacheExpirationPolicy);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruService$saveToDiskAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MruService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruService$saveToDiskAsync$2", f = "MruService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C10292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ MruService<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10292(MruService<T> mruService, Continuation<? super C10292> continuation) {
            super(2, continuation);
            this.this$0 = mruService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10292(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10292) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((MruService) this.this$0).mruCache.saveToDisk();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    protected final Object saveToDiskAsync(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C10292(this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.workfile.IMruService
    public boolean removeItem(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mruCache.remove(key);
    }

    private final void updateKey(String userId, String newLocationId) {
        this.userId = userId;
        this.locationId = newLocationId;
        this.mruCache.fileSystemCacheKey = generateKey(userId, newLocationId);
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruService$updateKey$1, reason: invalid class name */
    /* JADX INFO: compiled from: MruService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruService$updateKey$1", f = "MruService.kt", i = {0}, l = {72}, m = "invokeSuspend", n = {"$this$launch"}, nl = {73}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MruService<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MruService<T> mruService, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = mruService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (this.this$0.loadAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.onCacheReloadedFromDisk();
            } catch (Exception e) {
                Tracer.traceError(e, "failed to reload MRU-cache from disk " + coroutineScope, new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }
}
