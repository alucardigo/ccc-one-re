package com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.estimating.EstimatingWorkFileAttachment;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.FileSystemCache;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VERViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010 \u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010!J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u001e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0019X\u0082D¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VERViewModel;", "Landroidx/lifecycle/ViewModel;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/estimating/IEstimatingService;Lcom/cccis/framework/core/common/caching/FileSystemCache;)V", "_isReportAvailableFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isReportAvailableFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "isReportAvailable", "setReportAvailable", "(Z)V", "pdfCacheKey", "", "getPdfCacheKey", "()Ljava/lang/String;", "setPdfCacheKey", "(Ljava/lang/String;)V", "pdfGuid", "CACHE_KEY_BASE", "getPDFData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReportAvailability", "", "isVehicleEquipmentReport", "attachment", "Lcom/cccis/cccone/domainobjects/estimating/EstimatingWorkFileAttachment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VERViewModel extends ViewModel {
    public static final int $stable = 8;
    private final String CACHE_KEY_BASE;
    private MutableStateFlow<Boolean> _isReportAvailableFlow;
    private final IAnalyticsService analyticsService;
    private final AttachmentService attachmentService;
    private final IEstimatingService estimatingService;
    private final FileSystemCache<?> fileSystemCache;
    private boolean isReportAvailable;
    private String pdfCacheKey;
    private String pdfGuid;
    private final WorkFile workfile;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VERViewModel$getPDFData$1, reason: invalid class name */
    /* JADX INFO: compiled from: VERViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VERViewModel", f = "VERViewModel.kt", i = {0}, l = {42}, m = "getPDFData", n = {"key"}, nl = {43}, s = {"L$0"}, v = 2)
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
            return VERViewModel.this.getPDFData(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VERViewModel$getReportAvailability$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VERViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VERViewModel", f = "VERViewModel.kt", i = {}, l = {68}, m = "getReportAvailability", n = {}, nl = {69}, s = {}, v = 2)
    static final class C11891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11891(Continuation<? super C11891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VERViewModel.this.getReportAvailability(this);
        }
    }

    public VERViewModel(WorkFile workfile, AttachmentService attachmentService, IAnalyticsService analyticsService, IEstimatingService estimatingService, FileSystemCache<?> fileSystemCache) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        this.workfile = workfile;
        this.attachmentService = attachmentService;
        this.analyticsService = analyticsService;
        this.estimatingService = estimatingService;
        this.fileSystemCache = fileSystemCache;
        this._isReportAvailableFlow = StateFlowKt.MutableStateFlow(false);
        this.CACHE_KEY_BASE = "VER_PDF_DATA";
    }

    public final StateFlow<Boolean> isReportAvailableFlow() {
        return this._isReportAvailableFlow;
    }

    private final void setReportAvailable(boolean z) {
        this.isReportAvailable = z;
        this._isReportAvailableFlow.setValue(Boolean.valueOf(z));
    }

    public final String getPdfCacheKey() {
        return this.pdfCacheKey;
    }

    public final void setPdfCacheKey(String str) {
        this.pdfCacheKey = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getPDFData(Continuation<? super Boolean> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str;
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
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = this.pdfGuid;
                WorkFile workFile = this.workfile;
                if (str2 != null) {
                    Tracer.traceDebug("Downloading Vehicle Equipment Report on workfile " + workFile.id + ", guid = " + this.pdfGuid, new Object[0]);
                    String str3 = this.CACHE_KEY_BASE + this.pdfGuid;
                    this.pdfCacheKey = str3;
                    AttachmentService attachmentService = this.attachmentService;
                    String str4 = this.pdfGuid;
                    Intrinsics.checkNotNull(str4);
                    anonymousClass1.L$0 = str3;
                    anonymousClass1.label = 1;
                    Object objDownloadPDFDocument = attachmentService.downloadPDFDocument(str4, anonymousClass1);
                    if (objDownloadPDFDocument == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = str3;
                    obj = objDownloadPDFDocument;
                } else {
                    Tracer.traceDebug("Vehicle Equipment Report not found on workfile " + workFile.id, new Object[0]);
                    return Boxing.boxBoolean(false);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            byte[] bArr = (byte[]) obj;
            if (bArr != null) {
                FileSystemCache<?> fileSystemCache = this.fileSystemCache;
                Intrinsics.checkNotNull(fileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.FileSystemCache<kotlin.ByteArray>");
                Boxing.boxBoolean(fileSystemCache.put(str, bArr));
            }
            return Boxing.boxBoolean(true);
        } catch (Exception e) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, EventNames.EVENT_NAME_VEHICLE_OPTION_ERROR_VER, null);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getReportAvailability(Continuation<? super Unit> continuation) {
        C11891 c11891;
        Object next;
        if (continuation instanceof C11891) {
            c11891 = (C11891) continuation;
            if ((c11891.label & Integer.MIN_VALUE) != 0) {
                c11891.label -= Integer.MIN_VALUE;
            } else {
                c11891 = new C11891(continuation);
            }
        } else {
            c11891 = new C11891(continuation);
        }
        Object workfileAttachments = c11891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11891.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(workfileAttachments);
                IEstimatingService iEstimatingService = this.estimatingService;
                c11891.label = 1;
                workfileAttachments = iEstimatingService.getWorkfileAttachments(c11891);
                if (workfileAttachments == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(workfileAttachments);
            }
            List list = (List) workfileAttachments;
            List list2 = list;
            String guid = null;
            if (list2 != null && !list2.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!isVehicleEquipmentReport((EstimatingWorkFileAttachment) next));
                EstimatingWorkFileAttachment estimatingWorkFileAttachment = (EstimatingWorkFileAttachment) next;
                if (estimatingWorkFileAttachment != null) {
                    guid = estimatingWorkFileAttachment.getGuid();
                }
            }
            this.pdfGuid = guid;
            if (guid == null) {
                z = false;
            }
            setReportAvailable(z);
        } catch (CancellationException unused) {
            setReportAvailable(false);
            Tracer.traceDebug("Failed to download workfile attachments for VER report.  Task was cancelled", new Object[0]);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to download workfile attachments for VER report", new Object[0]);
            setReportAvailable(false);
        }
        return Unit.INSTANCE;
    }

    private final boolean isVehicleEquipmentReport(EstimatingWorkFileAttachment attachment) {
        String lowerCase;
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"vehicleequipmentreport", "vehicle equipment report"});
        String description = attachment.getDescription();
        if (description != null) {
            lowerCase = description.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (attachment.isPdfDocument()) {
            return CollectionsKt.contains(listListOf, lowerCase);
        }
        return false;
    }
}
