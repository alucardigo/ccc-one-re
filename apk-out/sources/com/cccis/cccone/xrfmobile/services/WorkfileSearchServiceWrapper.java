package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileSearchServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/WorkfileSearchServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "<init>", "(Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;)V", FirebaseAnalytics.Event.SEARCH, "", "Lcom/cccis/cccone/domainObjects/rfcloud/workfileSearch/WorkfileSearchResult;", "repairFacilityId", "", "useCache", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchServiceWrapper implements IWorkfileSearchService {
    public static final int $stable = 8;
    private final com.cccis.cccone.services.workfile.IWorkfileSearchService workfileSearchService;

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapper$search$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileSearchServiceWrapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapper", f = "WorkfileSearchServiceWrapper.kt", i = {0, 0, 0, 1, 1}, l = {23, 30}, m = FirebaseAnalytics.Event.SEARCH, n = {"results", "repairFacilityId", "useCache", "repairFacilityId", "useCache"}, nl = {113, 117}, s = {"L$0", "I$0", "Z$0", "I$0", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileSearchServiceWrapper.this.search(0, false, this);
        }
    }

    public WorkfileSearchServiceWrapper(com.cccis.cccone.services.workfile.IWorkfileSearchService workfileSearchService) {
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        this.workfileSearchService = workfileSearchService;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        if (r9 == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e4, code lost:
    
        if (r9 == r1) goto L48;
     */
    @Override // com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object search(int r7, boolean r8, kotlin.coroutines.Continuation<? super java.util.List<com.cccis.cccone.domainObjects.rfcloud.workfileSearch.WorkfileSearchResult>> r9) throws com.cccis.framework.core.common.exceptions.CCCBusinessLogicException {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapper.search(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
