package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg;

import android.content.Context;
import com.cccis.framework.core.android.async.AsyncFuncExecutor;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.async.AsyncFunction;
import com.cccis.framework.core.common.async.AsyncResultCallback;
import com.cccis.framework.core.common.caching.CacheFileDescriptor;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.caching.IFileSystemCache;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SVGCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\nJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u001aR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/IFileSystemCache;", "", "isCleaningCache", "", "lastCleanAttemptDate", "Ljava/util/Date;", "tryInitialize", "getCachedSVG", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheSVG", "svgString", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performCleanAsync", "", "filter", "Lcom/cccis/framework/core/common/collections/Predicate;", "Lcom/cccis/framework/core/common/caching/CacheFileDescriptor;", "callback", "Lcom/cccis/framework/core/common/async/AsyncResultCallback;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SVGCache {
    public static final int $stable = 8;
    private final IFileSystemCache<String> fileSystemCache;
    private boolean isCleaningCache;
    private Date lastCleanAttemptDate;

    public SVGCache(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.fileSystemCache = new FileSystemCache(context, "SVGCache");
    }

    public final boolean tryInitialize() {
        return this.fileSystemCache.tryInitialize();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache$getCachedSVG$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SVGCache.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache$getCachedSVG$2", f = "SVGCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11612 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11612(String str, Continuation<? super C11612> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SVGCache.this.new C11612(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C11612) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return SVGCache.this.fileSystemCache.get(String.class, this.$id);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object getCachedSVG(String str, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11612(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache$cacheSVG$2, reason: invalid class name */
    /* JADX INFO: compiled from: SVGCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache$cacheSVG$2", f = "SVGCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $id;
        final /* synthetic */ String $svgString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$svgString = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SVGCache.this.new AnonymousClass2(this.$id, this.$svgString, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (((String) SVGCache.this.fileSystemCache.get(String.class, this.$id)) == null) {
                    return Boxing.boxBoolean(SVGCache.this.fileSystemCache.put(this.$id, this.$svgString));
                }
                return Boxing.boxBoolean(true);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object cacheSVG(String str, String str2, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, null), continuation);
    }

    public final void performCleanAsync(final Predicate<CacheFileDescriptor> filter, final AsyncResultCallback<Boolean> callback) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.isCleaningCache) {
            return;
        }
        Date date = this.lastCleanAttemptDate;
        if (date != null && DateTimeUtil.millisBetween(date, new Date()) < 14400000) {
            Tracer.traceInfo("skipping cleanup because it has not been 4 hrs since last attempt (%s).  Next cleanup should occur sometime after (%s)", date, new Date(System.currentTimeMillis() + 14400000));
        } else {
            this.isCleaningCache = true;
            AsyncFuncExecutor.invoke(true, new AsyncFunction<Object, Boolean>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache.performCleanAsync.2
                @Override // com.cccis.framework.core.common.async.AsyncFunction
                public /* bridge */ /* synthetic */ void onSuccess(Boolean bool) {
                    onSuccess(bool.booleanValue());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.cccis.framework.core.common.async.AsyncFunction
                public Boolean onExecute(Object input) throws Throwable {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Collection collectionWhere = CollectionUtil.where(SVGCache.this.fileSystemCache.getAllCacheFileDescriptors(), filter);
                    Intrinsics.checkNotNullExpressionValue(collectionWhere, "where(...)");
                    List list = CollectionsKt.toList(collectionWhere);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        SVGCache.this.fileSystemCache.remove(((CacheFileDescriptor) it.next()).getKey());
                    }
                    return Boolean.valueOf(!list.isEmpty());
                }

                public void onSuccess(boolean result) {
                    SVGCache.this.isCleaningCache = false;
                    SVGCache.this.lastCleanAttemptDate = new Date();
                    callback.onSuccess(Boolean.valueOf(result));
                }

                @Override // com.cccis.framework.core.common.async.AsyncFunction
                public void onError(Throwable error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    SVGCache.this.isCleaningCache = false;
                    SVGCache.this.lastCleanAttemptDate = new Date();
                    callback.onFailure(error);
                }
            });
        }
    }
}
