package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel;

import android.graphics.Bitmap;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCapture;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoRetake;
import com.cccis.cccone.views.workFile.photoCapture.PlaceholderLabel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: FastPhotoCaptureItemModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0010\u0010%\u001a\u0004\u0018\u00010&H\u0086@¢\u0006\u0002\u0010'R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "label", "", "attachmentType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "setAttachment", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;)V", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "getAttachmentType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "analytics", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytics", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytics", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "trackCaptureEvent", "", "isPrimary", "", "trackRetakeEvent", "loadImage", "Landroid/graphics/Bitmap;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCaptureItemModel {
    public static final int $stable = 8;

    @Inject
    public IAnalyticsService analytics;
    private WorkFileAttachment attachment;

    @Inject
    public AttachmentService attachmentService;
    private final AttachmentClassificationType attachmentType;
    private String label;

    /* JADX INFO: compiled from: FastPhotoCaptureItemModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.RightQuarterPanel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentClassificationType.LeftQuarterPanel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel$loadImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: FastPhotoCaptureItemModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel", f = "FastPhotoCaptureItemModel.kt", i = {}, l = {41, 41}, m = "loadImage", n = {}, nl = {41, -1}, s = {}, v = 2)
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
            return FastPhotoCaptureItemModel.this.loadImage(this);
        }
    }

    public FastPhotoCaptureItemModel(WorkFileAttachment workFileAttachment, String str, AttachmentClassificationType attachmentType) {
        Intrinsics.checkNotNullParameter(attachmentType, "attachmentType");
        this.attachment = workFileAttachment;
        this.label = str;
        this.attachmentType = attachmentType;
        int i = WhenMappings.$EnumSwitchMapping$0[attachmentType.ordinal()];
        if (i == 1) {
            this.label = "Right Quarter Panel";
        } else {
            if (i != 2) {
                return;
            }
            this.label = "Left Quarter Panel";
        }
    }

    public /* synthetic */ FastPhotoCaptureItemModel(WorkFileAttachment workFileAttachment, String str, AttachmentClassificationType attachmentClassificationType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : workFileAttachment, (i & 2) != 0 ? null : str, attachmentClassificationType);
    }

    public final WorkFileAttachment getAttachment() {
        return this.attachment;
    }

    public final void setAttachment(WorkFileAttachment workFileAttachment) {
        this.attachment = workFileAttachment;
    }

    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final AttachmentClassificationType getAttachmentType() {
        return this.attachmentType;
    }

    public final AttachmentService getAttachmentService() {
        AttachmentService attachmentService = this.attachmentService;
        if (attachmentService != null) {
            return attachmentService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentService");
        return null;
    }

    public final void setAttachmentService(AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(attachmentService, "<set-?>");
        this.attachmentService = attachmentService;
    }

    public final IAnalyticsService getAnalytics() {
        IAnalyticsService iAnalyticsService = this.analytics;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analytics = iAnalyticsService;
    }

    public final void trackCaptureEvent(boolean isPrimary) {
        getAnalytics().mo11316track(new FastPhotoCapture(new PlaceholderLabel(this.attachmentType, Boolean.valueOf(isPrimary))));
    }

    public final void trackRetakeEvent(boolean isPrimary) {
        getAnalytics().mo11316track(new FastPhotoRetake(new PlaceholderLabel(this.attachmentType, Boolean.valueOf(isPrimary))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadImage(Continuation<? super Bitmap> continuation) {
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
        Object objDownloadBitmapAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDownloadBitmapAsync);
            if (this.attachment == null) {
                return null;
            }
            AttachmentService attachmentService = getAttachmentService();
            WorkFileAttachment workFileAttachment = this.attachment;
            Intrinsics.checkNotNull(workFileAttachment);
            String guid = workFileAttachment.guid;
            Intrinsics.checkNotNullExpressionValue(guid, "guid");
            anonymousClass1.label = 1;
            objDownloadBitmapAsync = attachmentService.downloadBitmapAsync(guid, anonymousClass1);
            if (objDownloadBitmapAsync != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDownloadBitmapAsync);
            return objDownloadBitmapAsync;
        }
        ResultKt.throwOnFailure(objDownloadBitmapAsync);
        anonymousClass1.label = 2;
        Object objAwait = ((Deferred) objDownloadBitmapAsync).await(anonymousClass1);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }
}
