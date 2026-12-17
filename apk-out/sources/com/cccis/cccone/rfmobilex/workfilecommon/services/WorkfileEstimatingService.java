package com.cccis.cccone.rfmobilex.workfilecommon.services;

import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
import io.ktor.client.HttpClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: WorkfileEstimatingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0004J\u000e\u0010\u0010\u001a\u00020\u000bH\u0084@¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/services/WorkfileEstimatingService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "eaasService", "Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "getEaasService", "()Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "baseUrl", "", "getBaseUrl", "()Ljava/lang/String;", "newHttpClient", "Lio/ktor/client/HttpClient;", "openEaasSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileEstimatingService extends DataServiceBase {
    private final String baseUrl;
    private final IEaasService eaasService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileEstimatingService$openEaasSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileEstimatingService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileEstimatingService", f = "WorkfileEstimatingService.kt", i = {0, 1, 2}, l = {33, 34, 38}, m = "openEaasSession", n = {"appViewModel", "appViewModel", "appViewModel"}, nl = {34, 35, -1}, s = {"L$0", "L$0", "L$0"}, v = 2)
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
            return WorkfileEstimatingService.this.openEaasSession(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileEstimatingService(IEaasService eaasService, IEnvironmentSettingsService environmentSettingsService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(eaasService, "eaasService");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.eaasService = eaasService;
        this.baseUrl = environmentSettingsService.getSelectedEnvironment().getEaasConfig().getBaseUrl();
    }

    protected final IEaasService getEaasService() {
        return this.eaasService;
    }

    protected final String getBaseUrl() {
        return this.baseUrl;
    }

    protected final HttpClient newHttpClient() {
        Scope rootScope;
        WorkfileEstimatingService workfileEstimatingService = this;
        StringQualifier stringQualifierQualifier = QualifierKt.qualifier("EaaS");
        if (workfileEstimatingService instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) workfileEstimatingService).getScope();
        } else {
            rootScope = workfileEstimatingService.getKoin().getScopeRegistry().getRootScope();
        }
        return (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(HttpClient.class), stringQualifierQualifier, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
    
        if (r10.openSession(r4, false, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cc, code lost:
    
        if (r10 == r1) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final java.lang.Object openEaasSession(kotlin.coroutines.Continuation<? super java.lang.String> r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.workfilecommon.services.WorkfileEstimatingService.openEaasSession(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
