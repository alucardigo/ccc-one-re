package com.cccis.cccone.services.attachment.tasks;

import android.text.TextUtils;
import androidx.webkit.internal.AssetHelper;
import com.cccis.cccone.modules.authentication.AuthKt;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.attachment.AttachmentUploadRestApi;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import com.cccis.core.android.tasks.BackgroundTaskProcessor;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCAttachmentUploadException;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import io.ktor.http.ContentType;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: AttachmentImportBackgroundTaskProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u0001:\u0001\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/services/attachment/tasks/AttachmentImportBackgroundTaskProcessor;", "Lcom/cccis/core/android/tasks/BackgroundTaskProcessor;", "Lcom/cccis/cccone/services/attachment/tasks/AttachmentImportBackgroundTask;", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "attachmentRestApi", "Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;)V", "onExecute", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentImportBackgroundTaskProcessor extends BackgroundTaskProcessor<AttachmentImportBackgroundTask, ApiResult<?>> {
    private static final String FILE_NAME = "image1.jpg";
    public static final String MIME_TYPE = "image/jpeg";
    private final AttachmentUploadRestApi attachmentRestApi;
    private final AttachmentService attachmentService;
    public static final int $stable = 8;

    @Inject
    public AttachmentImportBackgroundTaskProcessor(AttachmentService attachmentService, AttachmentUploadRestApi attachmentRestApi) {
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(attachmentRestApi, "attachmentRestApi");
        Object objRequireNotNull = ContractUtils.requireNotNull(attachmentService, "attachmentService is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
        this.attachmentService = (AttachmentService) objRequireNotNull;
        Object objRequireNotNull2 = ContractUtils.requireNotNull(attachmentRestApi, "attachmentRestApi is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull2, "requireNotNull(...)");
        this.attachmentRestApi = (AttachmentUploadRestApi) objRequireNotNull2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.core.android.tasks.BackgroundTaskProcessor
    public ApiResult<?> onExecute() throws Exception {
        AttachmentImportBackgroundTask attachmentImportBackgroundTaskRequireBackgroundTask = requireBackgroundTask();
        Intrinsics.checkNotNullExpressionValue(attachmentImportBackgroundTaskRequireBackgroundTask, "requireBackgroundTask(...)");
        AttachmentImportBackgroundTask attachmentImportBackgroundTask = attachmentImportBackgroundTaskRequireBackgroundTask;
        ContractUtils.requireFalse(TextUtils.isEmpty(attachmentImportBackgroundTask.attachmentId), "attachmentId is empty");
        AttachmentService attachmentService = this.attachmentService;
        String attachmentId = attachmentImportBackgroundTask.attachmentId;
        Intrinsics.checkNotNullExpressionValue(attachmentId, "attachmentId");
        byte[] cachedJpegImageBuffer = attachmentService.getCachedJpegImageBuffer(attachmentId, true);
        AttachmentService attachmentService2 = this.attachmentService;
        String attachmentId2 = attachmentImportBackgroundTask.attachmentId;
        Intrinsics.checkNotNullExpressionValue(attachmentId2, "attachmentId");
        byte[] cachedJpegImageBuffer2 = attachmentService2.getCachedJpegImageBuffer(attachmentId2, false);
        MultipartBody.Part partCreateFormData = cachedJpegImageBuffer2 != null ? MultipartBody.Part.INSTANCE.createFormData(ContentType.Image.TYPE, FILE_NAME, RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse(MIME_TYPE), cachedJpegImageBuffer2, 0, 0, 12, (Object) null)) : null;
        MultipartBody.Part partCreateFormData2 = cachedJpegImageBuffer != null ? MultipartBody.Part.INSTANCE.createFormData("thumbnailImage", FILE_NAME, RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse(MIME_TYPE), cachedJpegImageBuffer, 0, 0, 12, (Object) null)) : null;
        if (partCreateFormData != null) {
            return (ApiResult) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(attachmentImportBackgroundTask, this, partCreateFormData, partCreateFormData2, partCreateFormData.body().contentLength(), null), 1, null);
        }
        Tracer.traceDebug("Bitmap was not found in cache, most likely it failed to process the bitmap", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor$onExecute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentImportBackgroundTaskProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.tasks.AttachmentImportBackgroundTaskProcessor$onExecute$1", f = "AttachmentImportBackgroundTaskProcessor.kt", i = {0, 0}, l = {65}, m = "invokeSuspend", n = {"$this$runBlocking", "authorization"}, nl = {74}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResult<?>>, Object> {
        final /* synthetic */ MultipartBody.Part $image;
        final /* synthetic */ long $imageLength;
        final /* synthetic */ MultipartBody.Part $imageThumbnail;
        final /* synthetic */ AttachmentImportBackgroundTask $task;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AttachmentImportBackgroundTaskProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AttachmentImportBackgroundTask attachmentImportBackgroundTask, AttachmentImportBackgroundTaskProcessor attachmentImportBackgroundTaskProcessor, MultipartBody.Part part, MultipartBody.Part part2, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$task = attachmentImportBackgroundTask;
            this.this$0 = attachmentImportBackgroundTaskProcessor;
            this.$image = part;
            this.$imageThumbnail = part2;
            this.$imageLength = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$task, this.this$0, this.$image, this.$imageThumbnail, this.$imageLength, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResult<?>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCAttachmentUploadException {
            Object objImportAttachmentAsync;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String strEncodeCredentialsBasic = this.$task.userID != null ? AuthKt.encodeCredentialsBasic(this.$task.userID.longValue(), "") : null;
                    AttachmentUploadRestApi attachmentUploadRestApi = this.this$0.attachmentRestApi;
                    MultipartBody.Part part = this.$image;
                    MultipartBody.Part part2 = this.$imageThumbnail;
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    String attachmentId = this.$task.attachmentId;
                    Intrinsics.checkNotNullExpressionValue(attachmentId, "attachmentId");
                    this.L$0 = coroutineScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(strEncodeCredentialsBasic);
                    this.label = 1;
                    objImportAttachmentAsync = attachmentUploadRestApi.importAttachmentAsync(strEncodeCredentialsBasic, part, part2, companion.create(attachmentId, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), RequestBody.INSTANCE.create(String.valueOf(this.$task.workFileID), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), RequestBody.INSTANCE.create("3", MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), AttachmentPartsRequestBodyExtensionsKt.toPartsRequestBody(this.$task.parts), this);
                    if (objImportAttachmentAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objImportAttachmentAsync = obj;
                }
                ApiResult apiResult = (ApiResult) objImportAttachmentAsync;
                if (this.$imageLength >= 1024000) {
                    String attachmentId2 = this.$task.attachmentId;
                    Intrinsics.checkNotNullExpressionValue(attachmentId2, "attachmentId");
                    Tracer.traceError(new CCCAttachmentUploadException(AttachmentProcessorKt.PhotoUploadSizeExceededExceptionReason, attachmentId2, this.$task.workFileID, this.$imageLength, null), "Photo upload exceeds max size", new Object[0]);
                }
                if (!apiResult.hasError()) {
                    Tracer.traceDebug("successfully executed " + coroutineScope.getClass().getSimpleName() + " for attachmentId '" + this.$task.attachmentId + "', priority = " + this.$task.priority.name(), new Object[0]);
                    return apiResult;
                }
                String attachmentId3 = this.$task.attachmentId;
                Intrinsics.checkNotNullExpressionValue(attachmentId3, "attachmentId");
                throw new CCCAttachmentUploadException("An error occurred while importing an attachment", attachmentId3, this.$task.workFileID, this.$imageLength, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()));
            } catch (Exception e) {
                String attachmentId4 = this.$task.attachmentId;
                Intrinsics.checkNotNullExpressionValue(attachmentId4, "attachmentId");
                throw new CCCAttachmentUploadException("An error occurred while importing an attachment", attachmentId4, this.$task.workFileID, this.$imageLength, e);
            }
        }
    }
}
