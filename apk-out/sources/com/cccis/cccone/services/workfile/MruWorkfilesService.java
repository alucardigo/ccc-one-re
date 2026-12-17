package com.cccis.cccone.services.workfile;

import android.content.Context;
import com.cccis.cccone.events.MruWorkfilesUpdatedEvent;
import com.cccis.cccone.views.workFile.areas.photos.events.PhotoDeletedEvent;
import com.cccis.cccone.views.workFile.areas.photos.events.WorkFileAttachmentUpdatedEvent;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.CacheExpirationPolicy;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MruWorkfilesService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001+B1\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0014J\u000e\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u001aJ\u001e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u001dJ(\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096@¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\u0011H\u0016J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0007J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020&H\u0007J(\u0010'\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u00182\b\u0010)\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u0010*R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/cccis/cccone/services/workfile/MruWorkfilesService;", "Lcom/cccis/cccone/services/workfile/MruService;", "Lcom/cccis/cccone/services/workfile/WorkfileMetaData;", "Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "context", "Landroid/content/Context;", "eventBus", "Lcom/squareup/otto/Bus;", "userId", "", "locationId", "", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/WorkfileSearchService;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/Bus;JILcom/cccis/cccone/services/workfile/WorkfileSearchService;)V", "onCacheReloadedFromDisk", "", "removeInaccessibleItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAsync", "workfileMetaData", "(Lcom/cccis/cccone/services/workfile/WorkfileMetaData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAsync", "", "workfileId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "", "(Ljava/lang/String;Lcom/cccis/cccone/services/workfile/WorkfileMetaData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expirationPolicy", "Lcom/cccis/framework/core/common/caching/CacheExpirationPolicy;", "(Ljava/lang/String;Lcom/cccis/cccone/services/workfile/WorkfileMetaData;Lcom/cccis/framework/core/common/caching/CacheExpirationPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fireMruWorkfilesUpdatedEvent", "onWorkfileAttachmentDeleted", "event", "Lcom/cccis/cccone/views/workFile/areas/photos/events/PhotoDeletedEvent;", "onWorkfileAttachmentUpdated", "Lcom/cccis/cccone/views/workFile/areas/photos/events/WorkFileAttachmentUpdatedEvent;", "updatePrimaryPhoto", "isPrimary", "primaryGuid", "(JZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MruWorkfilesService extends MruService<WorkfileMetaData> implements IMruWorkfilesService {
    private static final String MRU_WF_CACHE_ID = "MruWorkfile";
    private final Bus eventBus;
    private final WorkfileSearchService workfileSearchService;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruWorkfilesService$removeInaccessibleItems$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MruWorkfilesService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruWorkfilesService", f = "MruWorkfilesService.kt", i = {0, 1, 1, 1, 1, 1, 1, 1}, l = {44, 48}, m = "removeInaccessibleItems", n = {"repairFacilityId", "results", "$this$forEach$iv", "element$iv", "item", "repairFacilityId", "$i$f$forEach", "$i$a$-forEach-MruWorkfilesService$removeInaccessibleItems$2"}, nl = {46, 50}, s = {"I$0", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "I$2"}, v = 2)
    static final class C10321 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C10321(Continuation<? super C10321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MruWorkfilesService.this.removeInaccessibleItems(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruWorkfilesService$saveAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MruWorkfilesService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruWorkfilesService", f = "MruWorkfilesService.kt", i = {0, 0, 1, 1}, l = {55, 56}, m = "saveAsync", n = {"workfileMetaData", "workFileKey", "workfileMetaData", "workFileKey"}, nl = {56, 57}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C10331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10331(Continuation<? super C10331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MruWorkfilesService.this.saveAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruWorkfilesService$saveAsync$3, reason: invalid class name */
    /* JADX INFO: compiled from: MruWorkfilesService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruWorkfilesService", f = "MruWorkfilesService.kt", i = {0, 0, 0}, l = {88}, m = "saveAsync", n = {"key", "workfileMetaData", "expirationPolicy"}, nl = {89}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass3 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MruWorkfilesService.this.saveAsync2((String) null, (WorkfileMetaData) null, (CacheExpirationPolicy) null, (Continuation<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruWorkfilesService$updatePrimaryPhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MruWorkfilesService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruWorkfilesService", f = "MruWorkfilesService.kt", i = {0, 0, 0, 0}, l = {147}, m = "updatePrimaryPhoto", n = {"primaryGuid", "workfileMetaData", "workfileId", "isPrimary"}, nl = {148}, s = {"L$0", "L$1", "J$0", "Z$0"}, v = 2)
    static final class C10341 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C10341(Continuation<? super C10341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MruWorkfilesService.this.updatePrimaryPhoto(0L, false, null, this);
        }
    }

    @Override // com.cccis.cccone.services.workfile.MruService, com.cccis.cccone.services.workfile.IMruService
    public /* bridge */ /* synthetic */ Object saveAsync(String str, WorkfileMetaData workfileMetaData, CacheExpirationPolicy cacheExpirationPolicy, Continuation continuation) {
        return saveAsync2(str, workfileMetaData, cacheExpirationPolicy, (Continuation<? super Unit>) continuation);
    }

    @Override // com.cccis.cccone.services.workfile.MruService, com.cccis.cccone.services.workfile.IMruService
    public /* bridge */ /* synthetic */ Object saveAsync(String str, WorkfileMetaData workfileMetaData, Continuation continuation) {
        return saveAsync2(str, workfileMetaData, (Continuation<? super Unit>) continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MruWorkfilesService(Context context, Bus eventBus, long j, int i, WorkfileSearchService workfileSearchService) {
        super(context, MRU_WF_CACHE_ID, String.valueOf(j), String.valueOf(i));
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNull(context);
        this.eventBus = eventBus;
        this.workfileSearchService = workfileSearchService;
        eventBus.register(this);
    }

    @Override // com.cccis.cccone.services.workfile.MruService
    protected void onCacheReloadedFromDisk() {
        super.onCacheReloadedFromDisk();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruWorkfilesService$onCacheReloadedFromDisk$1, reason: invalid class name */
    /* JADX INFO: compiled from: MruWorkfilesService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruWorkfilesService$onCacheReloadedFromDisk$1", f = "MruWorkfilesService.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, nl = {37}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MruWorkfilesService.this.new AnonymousClass1(continuation);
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
                this.label = 1;
                if (MruWorkfilesService.this.removeInaccessibleItems(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MruWorkfilesService.this.eventBus.post(new MruWorkfilesLoadedFromDisk());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[LOOP:1: B:34:0x00aa->B:55:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r1 == r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeInaccessibleItems(kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws com.cccis.framework.core.common.exceptions.CCCBusinessLogicException {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.workfile.MruWorkfilesService.removeInaccessibleItems(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
    
        if (saveToDiskAsync(r0) == r1) goto L21;
     */
    @Override // com.cccis.cccone.services.workfile.IMruWorkfilesService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveAsync(com.cccis.cccone.services.workfile.WorkfileMetaData r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.cccis.cccone.services.workfile.MruWorkfilesService.C10331
            if (r0 == 0) goto L14
            r0 = r9
            com.cccis.cccone.services.workfile.MruWorkfilesService$saveAsync$1 r0 = (com.cccis.cccone.services.workfile.MruWorkfilesService.C10331) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.cccis.cccone.services.workfile.MruWorkfilesService$saveAsync$1 r0 = new com.cccis.cccone.services.workfile.MruWorkfilesService$saveAsync$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$0
            com.cccis.cccone.services.workfile.WorkfileMetaData r7 = (com.cccis.cccone.services.workfile.WorkfileMetaData) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L88
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r2 = r0.L$0
            com.cccis.cccone.services.workfile.WorkfileMetaData r2 = (com.cccis.cccone.services.workfile.WorkfileMetaData) r2
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            r8 = r2
            goto L73
        L4b:
            kotlin.ResultKt.throwOnFailure(r9)
            long r5 = r8.getWorkfileId()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r5)
            java.lang.String r9 = r9.toString()
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r2
            r0.label = r4
            java.lang.Object r2 = r7.saveAsync2(r9, r8, r0)
            if (r2 != r1) goto L73
            goto L87
        L73:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r7 = r7.saveToDiskAsync(r0)
            if (r7 != r1) goto L88
        L87:
            return r1
        L88:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.workfile.MruWorkfilesService.saveAsync(com.cccis.cccone.services.workfile.WorkfileMetaData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.cccis.cccone.services.workfile.IMruWorkfilesService
    public Object removeAsync(final long j, Continuation<? super Boolean> continuation) {
        WorkfileMetaData workfileMetaData = (WorkfileMetaData) CollectionUtil.single(getItems(), new Predicate() { // from class: com.cccis.cccone.services.workfile.MruWorkfilesService$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return MruWorkfilesService.removeAsync$lambda$0(j, (WorkfileMetaData) obj);
            }
        });
        if (workfileMetaData != null) {
            long workfileId = workfileMetaData.getWorkfileId();
            StringBuilder sb = new StringBuilder();
            sb.append(workfileId);
            boolean zRemoveItem = removeItem(sb.toString());
            fireMruWorkfilesUpdatedEvent();
            return Boxing.boxBoolean(zRemoveItem);
        }
        return Boxing.boxBoolean(false);
    }

    static final boolean removeAsync$lambda$0(long j, WorkfileMetaData workfileMetaData) {
        return workfileMetaData != null && workfileMetaData.getWorkfileId() == j;
    }

    /* JADX INFO: renamed from: saveAsync, reason: avoid collision after fix types in other method */
    public Object saveAsync2(String str, WorkfileMetaData workfileMetaData, Continuation<? super Unit> continuation) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(11, 72);
        Object objSaveAsync2 = saveAsync2(str, workfileMetaData, (CacheExpirationPolicy) new CacheExpirationPolicy.Absolute(calendar.getTime()), continuation);
        return objSaveAsync2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveAsync2 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: saveAsync, reason: avoid collision after fix types in other method */
    public Object saveAsync2(String str, WorkfileMetaData workfileMetaData, CacheExpirationPolicy cacheExpirationPolicy, Continuation<? super Unit> continuation) {
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            if ((anonymousClass3.label & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object obj = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass3.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass3.L$1 = SpillingKt.nullOutSpilledVariable(workfileMetaData);
            anonymousClass3.L$2 = SpillingKt.nullOutSpilledVariable(cacheExpirationPolicy);
            anonymousClass3.label = 1;
            if (super.saveAsync(str, workfileMetaData, cacheExpirationPolicy, (Continuation<? super Unit>) anonymousClass3) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        fireMruWorkfilesUpdatedEvent();
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.workfile.IMruWorkfilesService
    public void fireMruWorkfilesUpdatedEvent() {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.services.workfile.MruWorkfilesService$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.eventBus.post(new MruWorkfilesUpdatedEvent());
            }
        });
    }

    @Subscribe
    public final void onWorkfileAttachmentDeleted(PhotoDeletedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Tracer.traceDebug("WorkfileAttachment Deleted Event: %s %s", event.deletedAttachment.guid, event.deletedAttachment.isPrimaryPhoto() ? "Primary" : "Not Primary");
        if (!event.deletedAttachment.isPrimaryPhoto() || event.deletedAttachment.workFileID == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new C10301(event, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruWorkfilesService$onWorkfileAttachmentDeleted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MruWorkfilesService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruWorkfilesService$onWorkfileAttachmentDeleted$1", f = "MruWorkfilesService.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, nl = {110}, s = {}, v = 2)
    static final class C10301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoDeletedEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10301(PhotoDeletedEvent photoDeletedEvent, Continuation<? super C10301> continuation) {
            super(2, continuation);
            this.$event = photoDeletedEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MruWorkfilesService.this.new C10301(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MruWorkfilesService mruWorkfilesService = MruWorkfilesService.this;
                Long workFileID = this.$event.deletedAttachment.workFileID;
                Intrinsics.checkNotNullExpressionValue(workFileID, "workFileID");
                this.label = 1;
                if (mruWorkfilesService.updatePrimaryPhoto(workFileID.longValue(), true, null, this) == coroutine_suspended) {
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

    @Subscribe
    public final void onWorkfileAttachmentUpdated(WorkFileAttachmentUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Tracer.traceDebug("WorkfileAttachment Updated Event: %s %s", event.workFileAttachment.guid, event.workFileAttachment.isPrimaryPhoto() ? "Primary" : "Not Primary");
        Long l = event.workFileAttachment.workFileID;
        boolean zIsPrimaryPhoto = event.workFileAttachment.isPrimaryPhoto();
        String guid = event.workFileAttachment.guid;
        Intrinsics.checkNotNullExpressionValue(guid, "guid");
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new C10311(l, zIsPrimaryPhoto, guid, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruWorkfilesService$onWorkfileAttachmentUpdated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MruWorkfilesService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruWorkfilesService$onWorkfileAttachmentUpdated$1", f = "MruWorkfilesService.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, nl = {127}, s = {}, v = 2)
    static final class C10311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isPrimary;
        final /* synthetic */ String $primaryGuid;
        final /* synthetic */ Long $workfileId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10311(Long l, boolean z, String str, Continuation<? super C10311> continuation) {
            super(2, continuation);
            this.$workfileId = l;
            this.$isPrimary = z;
            this.$primaryGuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MruWorkfilesService.this.new C10311(this.$workfileId, this.$isPrimary, this.$primaryGuid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MruWorkfilesService mruWorkfilesService = MruWorkfilesService.this;
                Long l = this.$workfileId;
                Intrinsics.checkNotNull(l);
                this.label = 1;
                if (mruWorkfilesService.updatePrimaryPhoto(l.longValue(), this.$isPrimary, this.$primaryGuid, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object updatePrimaryPhoto(final long j, boolean z, String str, Continuation<? super Unit> continuation) {
        C10341 c10341;
        if (continuation instanceof C10341) {
            c10341 = (C10341) continuation;
            if ((c10341.label & Integer.MIN_VALUE) != 0) {
                c10341.label -= Integer.MIN_VALUE;
            } else {
                c10341 = new C10341(continuation);
            }
        } else {
            c10341 = new C10341(continuation);
        }
        Object obj = c10341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10341.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WorkfileMetaData workfileMetaData = (WorkfileMetaData) CollectionUtil.single(getItems(), new Predicate() { // from class: com.cccis.cccone.services.workfile.MruWorkfilesService$$ExternalSyntheticLambda2
                    @Override // com.cccis.framework.core.common.collections.Predicate
                    public final boolean filter(Object obj2) {
                        return MruWorkfilesService.updatePrimaryPhoto$lambda$0(j, (WorkfileMetaData) obj2);
                    }
                });
                if (workfileMetaData != null) {
                    if (z) {
                        Tracer.traceDebug("WorkfileAttachment Updated Primary Guid from %s to %s", workfileMetaData.getPrimaryPhotoGuid(), str);
                        workfileMetaData.setPrimaryPhotoGuid(str);
                    }
                    fireMruWorkfilesUpdatedEvent();
                    c10341.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    c10341.L$1 = SpillingKt.nullOutSpilledVariable(workfileMetaData);
                    c10341.J$0 = j;
                    c10341.Z$0 = z;
                    c10341.label = 1;
                    if (saveToDiskAsync(c10341) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z2 = c10341.Z$0;
            long j2 = c10341.J$0;
            ResultKt.throwOnFailure(obj);
        } catch (Exception e) {
            Tracer.traceError(e, "MruWorkfilesService:onPrimaryAttachmentUpdate.  Unable to save to disk.", new Object[0]);
        }
        return Unit.INSTANCE;
    }

    static final boolean updatePrimaryPhoto$lambda$0(long j, WorkfileMetaData workfileMetaData) {
        return workfileMetaData != null && workfileMetaData.getWorkfileId() == j;
    }
}
