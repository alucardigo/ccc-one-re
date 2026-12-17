package com.cccis.cccone.services.workfile;

import android.content.Context;
import com.cccis.cccone.events.MruSearchTermsUpdatedEvent;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MruSearchTermService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0014B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/services/workfile/MruSearchTermService;", "Lcom/cccis/cccone/services/workfile/MruService;", "Lcom/cccis/cccone/services/workfile/SearchTerm;", "Lcom/cccis/cccone/services/workfile/IMruSearchTermService;", "context", "Landroid/content/Context;", "userId", "", "locationId", "", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Landroid/content/Context;JILcom/squareup/otto/Bus;)V", "saveAsync", "", "searchTerm", "(Lcom/cccis/cccone/services/workfile/SearchTerm;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fireMruWorkfilesUpdatedEvent", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MruSearchTermService extends MruService<SearchTerm> implements IMruSearchTermService {
    private static final String MRU_SEARCHTERMS_CACHE_ID = "MRUSearchTerms";
    private final Bus eventBus;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MruSearchTermService$saveAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: MruSearchTermService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MruSearchTermService", f = "MruSearchTermService.kt", i = {0, 1}, l = {23, 25}, m = "saveAsync", n = {"searchTerm", "searchTerm"}, nl = {24, 26}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MruSearchTermService.this.saveAsync(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MruSearchTermService(Context context, long j, int i, Bus eventBus) {
        super(context, MRU_SEARCHTERMS_CACHE_ID, String.valueOf(j), String.valueOf(i));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.eventBus = eventBus;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (saveToDiskAsync(r0) == r1) goto L26;
     */
    @Override // com.cccis.cccone.services.workfile.IMruSearchTermService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveAsync(com.cccis.cccone.services.workfile.SearchTerm r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.cccis.cccone.services.workfile.MruSearchTermService.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.services.workfile.MruSearchTermService$saveAsync$1 r0 = (com.cccis.cccone.services.workfile.MruSearchTermService.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.services.workfile.MruSearchTermService$saveAsync$1 r0 = new com.cccis.cccone.services.workfile.MruSearchTermService$saveAsync$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            com.cccis.cccone.services.workfile.SearchTerm r5 = (com.cccis.cccone.services.workfile.SearchTerm) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L6d
            goto L6e
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r6 = r0.L$0
            com.cccis.cccone.services.workfile.SearchTerm r6 = (com.cccis.cccone.services.workfile.SearchTerm) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L6d
            goto L5b
        L41:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = r6.term     // Catch: java.lang.Exception -> L6d
            java.lang.String r2 = "term"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)     // Catch: java.lang.Exception -> L6d
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L6d
            r0.L$0 = r2     // Catch: java.lang.Exception -> L6d
            r0.label = r4     // Catch: java.lang.Exception -> L6d
            java.lang.Object r7 = r5.saveAsync(r7, r6, r0)     // Catch: java.lang.Exception -> L6d
            if (r7 != r1) goto L5b
            goto L6c
        L5b:
            r5.fireMruWorkfilesUpdatedEvent()     // Catch: java.lang.Exception -> L6d
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L6d
            r0.L$0 = r6     // Catch: java.lang.Exception -> L6d
            r0.label = r3     // Catch: java.lang.Exception -> L6d
            java.lang.Object r5 = r5.saveToDiskAsync(r0)     // Catch: java.lang.Exception -> L6d
            if (r5 != r1) goto L6e
        L6c:
            return r1
        L6d:
            r4 = 0
        L6e:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.workfile.MruSearchTermService.saveAsync(com.cccis.cccone.services.workfile.SearchTerm, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.cccis.cccone.services.workfile.IMruSearchTermService
    public void fireMruWorkfilesUpdatedEvent() {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.services.workfile.MruSearchTermService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.eventBus.post(new MruSearchTermsUpdatedEvent());
            }
        });
    }
}
