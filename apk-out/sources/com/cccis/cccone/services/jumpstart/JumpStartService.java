package com.cccis.cccone.services.jumpstart;

import com.cccis.cccone.app.error.ErrorAnalyticsLabelKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.jumpstart.CentralReviewRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.services.estimating.AspDotNetErrorResponse;
import com.cccis.cccone.services.estimating.EaaSError;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.views.custom.PendoAbstractRadioButton;

/* JADX INFO: compiled from: JumpStartService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016JN\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001aH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010)J\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0+2\n\u0010,\u001a\u00060-j\u0002`.H\u0002J\"\u0010/\u001a\u0002002\n\u0010,\u001a\u00060-j\u0002`.2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0+H\u0002J\u000e\u00102\u001a\u000200H\u0082@¢\u0006\u0002\u0010)J$\u00103\u001a\u0002002\u0010\b\u0002\u0010,\u001a\n\u0018\u00010-j\u0004\u0018\u0001`.2\b\b\u0002\u00104\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/cccis/cccone/services/jumpstart/JumpStartService;", "Lcom/cccis/cccone/services/jumpstart/IJumpStartService;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "jsPerfTracer", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/services/estimating/IEstimatingService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/framework/core/common/analytics/IPerfTrace;)V", "getEstimatingService", "()Lcom/cccis/cccone/services/estimating/IEstimatingService;", "workfileIdString", "", "currentVin", "jumpStartBegin", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "userId", "", "repairerId", "", "repairFacilityId", "vin", "onBeforeJumpStartBegin", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "(JIILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEmptyPredictionsAnalyticsLabel", "getDisambiguationQuestions", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "request", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEstimate", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyCentralReviewAndShouldSkipSave", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServerErrorCodes", "", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackCentralReviewError", "", "errorCodes", "closeSessionBypassingSave", "trackEstimateBuildError", "label", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartService implements IJumpStartService {
    private final IAnalyticsService analyticsService;
    private String currentVin;
    private final IEstimatingService estimatingService;
    private final IPerfTrace jsPerfTracer;
    private final WorkFile workfile;
    public static final int $stable = 8;
    private static final Set<String> featureDisabledErrorCodes = SetsKt.setOf((Object[]) new String[]{"ERR-1333", "ERR-1334", "ERR-1343"});
    private static final Set<String> skipSaveErrorCodes = SetsKt.setOf((Object[]) new String[]{"ERR-1337", "ERR-1338", "ERR-1339", "ERR-1340", "ERR-1342"});

    /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.JumpStartService$applyCentralReviewAndShouldSkipSave$1, reason: invalid class name */
    /* JADX INFO: compiled from: JumpStartService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.JumpStartService", f = "JumpStartService.kt", i = {}, l = {Token.METHOD}, m = "applyCentralReviewAndShouldSkipSave", n = {}, nl = {Token.ARROW}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartService.this.applyCentralReviewAndShouldSkipSave(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.JumpStartService$buildEstimate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.JumpStartService", f = "JumpStartService.kt", i = {0, 1, 2, 3}, l = {110, 122, 123, 134}, m = "buildEstimate", n = {"request", "request", "request", "request"}, nl = {111, 123, 124, 135}, s = {"L$0", "L$0", "L$0", "L$0"}, v = 2)
    static final class C09871 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09871(Continuation<? super C09871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartService.this.buildEstimate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.JumpStartService$closeSessionBypassingSave$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.JumpStartService", f = "JumpStartService.kt", i = {}, l = {212}, m = "closeSessionBypassingSave", n = {}, nl = {214}, s = {}, v = 2)
    static final class C09881 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09881(Continuation<? super C09881> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartService.this.closeSessionBypassingSave(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.jumpstart.JumpStartService$jumpStartBegin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.jumpstart.JumpStartService", f = "JumpStartService.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {51, 59, 62}, m = "jumpStartBegin", n = {"vin", "onBeforeJumpStartBegin", "userId", "repairerId", "repairFacilityId", "vin", "onBeforeJumpStartBegin", "userId", "repairerId", "repairFacilityId", "result", "vin", "onBeforeJumpStartBegin", "userId", "repairerId", "repairFacilityId", "result"}, nl = {54, 62, 64}, s = {"L$0", "L$1", "J$0", "I$0", "I$1", "L$0", "L$1", "J$0", "I$0", "I$1", "Z$0", "L$0", "L$1", "J$0", "I$0", "I$1", "Z$0"}, v = 2)
    static final class C09891 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09891(Continuation<? super C09891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartService.this.jumpStartBegin(0L, 0, 0, null, null, this);
        }
    }

    public JumpStartService(WorkFile workfile, IEstimatingService estimatingService, IAnalyticsService analyticsService, IPerfTrace jsPerfTracer) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(jsPerfTracer, "jsPerfTracer");
        this.workfile = workfile;
        this.estimatingService = estimatingService;
        this.analyticsService = analyticsService;
        this.jsPerfTracer = jsPerfTracer;
        this.currentVin = "[not-set]";
    }

    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public IEstimatingService getEstimatingService() {
        return this.estimatingService;
    }

    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public String workfileIdString() {
        return "WF=" + this.workfile + ".id";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0104, code lost:
    
        if (r1 == r3) goto L34;
     */
    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object jumpStartBegin(long r19, int r21, int r22, java.lang.String r23, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r24, kotlin.coroutines.Continuation<? super com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse> r25) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.jumpstart.JumpStartService.jumpStartBegin(long, int, int, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final String getEmptyPredictionsAnalyticsLabel(WorkFile workfile) {
        Object next;
        List<WorkFileAttachment> attachments = workfile.attachments;
        Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        List<AttachmentClassificationType> listListOf = CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.RightFront, AttachmentClassificationType.RightRear, AttachmentClassificationType.LeftFront, AttachmentClassificationType.LeftRear, AttachmentClassificationType.DamageLeft, AttachmentClassificationType.DamageRight, AttachmentClassificationType.DamageCenter});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return "photos_taken";
        }
        for (AttachmentClassificationType attachmentClassificationType : listListOf) {
            Iterator<T> it = attachments.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((WorkFileAttachment) next).classification != attachmentClassificationType);
            if (next == null) {
                return "missing_photos";
            }
        }
        return "photos_taken";
    }

    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    public Object getDisambiguationQuestions(DisambiguationRequest disambiguationRequest, String str, Continuation<? super DisambiguationResponse> continuation) {
        return getEstimatingService().getDisambiguationQuestions(disambiguationRequest, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7 A[Catch: Exception -> 0x0040, TRY_ENTER, TryCatch #0 {Exception -> 0x0040, blocks: (B:15:0x003b, B:45:0x00ca, B:42:0x00b7), top: B:61:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a5, code lost:
    
        if (closeSessionBypassingSave(r1) == r2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:
    
        if (r14 == r2) goto L44;
     */
    @Override // com.cccis.cccone.services.jumpstart.IJumpStartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object buildEstimate(com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateRequest r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) throws com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError, com.cccis.cccone.services.jumpstart.JumpStartBuildEstimateError {
        /*
            Method dump skipped, instruction units count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.jumpstart.JumpStartService.buildEstimate(com.cccis.cccone.domainobjects.jumpstart.BuildEstimateRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4 A[EDGE_INSN: B:40:0x00a4->B:41:0x00a5 BREAK  A[LOOP:0: B:35:0x008f->B:48:?]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object applyCentralReviewAndShouldSkipSave(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        boolean z = true;
        boolean z2 = false;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IEstimatingService estimatingService = getEstimatingService();
                CentralReviewRequest centralReviewRequest = new CentralReviewRequest(CentralReviewRequest.Source.Manual);
                anonymousClass1.label = 1;
                if (estimatingService.applyCentralReview(centralReviewRequest, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Tracer.traceDebug("Jumpstart central review success", new Object[0]);
        } catch (Exception e) {
            if (ExceptionUtilExtensions.INSTANCE.isCancellationError(e)) {
                Tracer.traceDebug("Jumpstart central review cancelled", new Object[0]);
                return Boxing.boxBoolean(false);
            }
            Set<String> serverErrorCodes = getServerErrorCodes(e);
            trackCentralReviewError(e, serverErrorCodes);
            if (!serverErrorCodes.isEmpty()) {
                Set<String> set = serverErrorCodes;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (!skipSaveErrorCodes.contains((String) it.next()));
                } else {
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            z2 = z;
        }
        return Boxing.boxBoolean(z2);
    }

    private final Set<String> getServerErrorCodes(Exception ex) {
        String errorBody;
        Map<String, String[]> errors;
        Set<String> setKeySet;
        EaaSError eaaSError = ex instanceof EaaSError ? (EaaSError) ex : null;
        if (eaaSError == null || (errorBody = eaaSError.getErrorBody()) == null) {
            return SetsKt.emptySet();
        }
        try {
            AspDotNetErrorResponse aspDotNetErrorResponse = (AspDotNetErrorResponse) new JsonSerializer().deserialize(errorBody, AspDotNetErrorResponse.class);
            return (aspDotNetErrorResponse == null || (errors = aspDotNetErrorResponse.getErrors()) == null || (setKeySet = errors.keySet()) == null) ? SetsKt.emptySet() : setKeySet;
        } catch (Exception unused) {
            return SetsKt.emptySet();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    private final void trackCentralReviewError(Exception ex, Set<String> errorCodes) {
        Set<String> of = errorCodes;
        if (of.isEmpty()) {
            Exception exc = ex;
            String strWorkfileIdString = workfileIdString();
            if (of.isEmpty()) {
                of = SetsKt.setOf(PendoAbstractRadioButton.ICON_NONE);
            }
            Tracer.traceError(exc, "Jumpstart central review failed " + strWorkfileIdString + ". Codes: " + of, new Object[0]);
        } else {
            Set<String> set = errorCodes;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!featureDisabledErrorCodes.contains((String) it.next())) {
                            Exception exc2 = ex;
                            String strWorkfileIdString2 = workfileIdString();
                            if (of.isEmpty()) {
                                of = SetsKt.setOf(PendoAbstractRadioButton.ICON_NONE);
                            }
                            Tracer.traceError(exc2, "Jumpstart central review failed " + strWorkfileIdString2 + ". Codes: " + of, new Object[0]);
                        }
                    }
                }
            }
            Tracer.traceDebug("Jumpstart central review skipped, feature disabled. Codes: " + errorCodes + ". Workfile Id: " + workfileIdString(), new Object[0]);
        }
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_ERROR_CENTRAL_REVIEW, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(ex));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final Object closeSessionBypassingSave(Continuation<? super Unit> continuation) {
        C09881 c09881;
        Object objCloseSession;
        if (continuation instanceof C09881) {
            c09881 = (C09881) continuation;
            if ((c09881.label & Integer.MIN_VALUE) != 0) {
                c09881.label -= Integer.MIN_VALUE;
            } else {
                c09881 = new C09881(continuation);
            }
        } else {
            c09881 = new C09881(continuation);
        }
        Object obj = c09881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09881.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zIsSessionOpen = getEstimatingService().getIsSessionOpen();
                this = this;
                if (zIsSessionOpen) {
                    IEstimatingService estimatingService = getEstimatingService();
                    c09881.label = 1;
                    objCloseSession = estimatingService.closeSession(c09881);
                    if (objCloseSession == coroutine_suspended) {
                        this = objCloseSession;
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
            this = objCloseSession;
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to close session after central review skip-save error. Workfile Id: " + this.workfileIdString(), new Object[0]);
        }
        return Unit.INSTANCE;
    }

    private final void trackEstimateBuildError(Exception ex, String label) {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        String errorAnalyticsLabel = label;
        if (errorAnalyticsLabel.length() == 0) {
            errorAnalyticsLabel = ex != null ? ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(ex) : null;
        }
        iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_ERROR_BUILD_ESTIMATE, errorAnalyticsLabel);
    }

    static /* synthetic */ void trackEstimateBuildError$default(JumpStartService jumpStartService, Exception exc, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            exc = null;
        }
        if ((i & 2) != 0) {
            str = "";
        }
        jumpStartService.trackEstimateBuildError(exc, str);
    }
}
