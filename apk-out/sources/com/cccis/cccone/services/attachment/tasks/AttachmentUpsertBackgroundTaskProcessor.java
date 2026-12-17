package com.cccis.cccone.services.attachment.tasks;

import androidx.webkit.internal.AssetHelper;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.attachment.AttachmentUploadRestApi;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import com.cccis.core.android.tasks.BackgroundTaskProcessor;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCAttachmentUploadException;
import com.cccis.framework.core.common.exceptions.CCCAttachmentUpsertException;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: AttachmentUpsertBackgroundTaskProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u0001:\u0001\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/services/attachment/tasks/AttachmentUpsertBackgroundTaskProcessor;", "Lcom/cccis/core/android/tasks/BackgroundTaskProcessor;", "Lcom/cccis/cccone/services/attachment/tasks/AttachmentUpsertBackgroundTask;", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "attachmentUploadRestApi", "Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;)V", "onExecute", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentUpsertBackgroundTaskProcessor extends BackgroundTaskProcessor<AttachmentUpsertBackgroundTask, ApiResult<?>> {
    private static final String FILE_NAME = "image1.jpg";
    private static final String MIME_TYPE = "image/jpeg";
    private final AttachmentService attachmentService;
    private final AttachmentUploadRestApi attachmentUploadRestApi;
    public static final int $stable = 8;

    @Inject
    public AttachmentUpsertBackgroundTaskProcessor(AttachmentService attachmentService, AttachmentUploadRestApi attachmentUploadRestApi) {
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(attachmentUploadRestApi, "attachmentUploadRestApi");
        Object objRequireNotNull = ContractUtils.requireNotNull(attachmentService, "attachmentService is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
        this.attachmentService = (AttachmentService) objRequireNotNull;
        Object objRequireNotNull2 = ContractUtils.requireNotNull(attachmentUploadRestApi, "attachmentRestApi is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull2, "requireNotNull(...)");
        this.attachmentUploadRestApi = (AttachmentUploadRestApi) objRequireNotNull2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.core.android.tasks.BackgroundTaskProcessor
    public ApiResult<?> onExecute() throws Exception {
        AttachmentUpsertBackgroundTask attachmentUpsertBackgroundTaskRequireBackgroundTask = requireBackgroundTask();
        Intrinsics.checkNotNullExpressionValue(attachmentUpsertBackgroundTaskRequireBackgroundTask, "requireBackgroundTask(...)");
        AttachmentUpsertBackgroundTask attachmentUpsertBackgroundTask = attachmentUpsertBackgroundTaskRequireBackgroundTask;
        AttachmentService attachmentService = this.attachmentService;
        String attachmentID = attachmentUpsertBackgroundTask.attachmentID;
        Intrinsics.checkNotNullExpressionValue(attachmentID, "attachmentID");
        byte[] cachedJpegImageBuffer = attachmentService.getCachedJpegImageBuffer(attachmentID, true);
        AttachmentService attachmentService2 = this.attachmentService;
        String attachmentID2 = attachmentUpsertBackgroundTask.attachmentID;
        Intrinsics.checkNotNullExpressionValue(attachmentID2, "attachmentID");
        byte[] cachedJpegImageBuffer2 = attachmentService2.getCachedJpegImageBuffer(attachmentID2, false);
        MultipartBody.Part partCreateFormData = cachedJpegImageBuffer2 != null ? MultipartBody.Part.INSTANCE.createFormData(ContentType.Image.TYPE, FILE_NAME, RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse("image/jpeg"), cachedJpegImageBuffer2, 0, 0, 12, (Object) null)) : null;
        MultipartBody.Part partCreateFormData2 = cachedJpegImageBuffer != null ? MultipartBody.Part.INSTANCE.createFormData("thumbnailImage", FILE_NAME, RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse("image/jpeg"), cachedJpegImageBuffer, 0, 0, 12, (Object) null)) : null;
        if (partCreateFormData != null && partCreateFormData2 != null) {
            return (ApiResult) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(partCreateFormData, partCreateFormData2, attachmentUpsertBackgroundTask, partCreateFormData.body().contentLength(), null), 1, null);
        }
        Tracer.traceDebug("Bitmap was not found in cache, most likely it failed to process the bitmap or the image was deleted by user before uploading", new Object[0]);
        return null;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTaskProcessor$onExecute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentUpsertBackgroundTaskProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.tasks.AttachmentUpsertBackgroundTaskProcessor$onExecute$1", f = "AttachmentUpsertBackgroundTaskProcessor.kt", i = {0}, l = {50}, m = "invokeSuspend", n = {"$this$runBlocking"}, nl = {59}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResult<?>>, Object> {
        final /* synthetic */ MultipartBody.Part $image;
        final /* synthetic */ long $imageLength;
        final /* synthetic */ MultipartBody.Part $imageThumbnail;
        final /* synthetic */ AttachmentUpsertBackgroundTask $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MultipartBody.Part part, MultipartBody.Part part2, AttachmentUpsertBackgroundTask attachmentUpsertBackgroundTask, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$image = part;
            this.$imageThumbnail = part2;
            this.$task = attachmentUpsertBackgroundTask;
            this.$imageLength = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AttachmentUpsertBackgroundTaskProcessor.this.new AnonymousClass1(this.$image, this.$imageThumbnail, this.$task, this.$imageLength, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResult<?>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCAttachmentUpsertException {
            Object objUploadAttachmentAsync;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AttachmentUploadRestApi attachmentUploadRestApi = AttachmentUpsertBackgroundTaskProcessor.this.attachmentUploadRestApi;
                    MultipartBody.Part part = this.$image;
                    MultipartBody.Part part2 = this.$imageThumbnail;
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    String attachmentID = this.$task.attachmentID;
                    Intrinsics.checkNotNullExpressionValue(attachmentID, "attachmentID");
                    RequestBody requestBodyCreate = companion.create(attachmentID, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                    RequestBody.Companion companion2 = RequestBody.INSTANCE;
                    String extension = this.$task.extension;
                    Intrinsics.checkNotNullExpressionValue(extension, "extension");
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objUploadAttachmentAsync = attachmentUploadRestApi.uploadAttachmentAsync(part, part2, requestBodyCreate, companion2.create(extension, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), RequestBody.INSTANCE.create(String.valueOf(this.$task.attachmentType.getValue().intValue()), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), RequestBody.INSTANCE.create("3", MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), AttachmentPartsRequestBodyExtensionsKt.toPartsRequestBody(this.$task.parts), this);
                    if (objUploadAttachmentAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objUploadAttachmentAsync = obj;
                }
                ApiResult apiResult = (ApiResult) objUploadAttachmentAsync;
                if (this.$imageLength >= 1024000) {
                    String attachmentID2 = this.$task.attachmentID;
                    Intrinsics.checkNotNullExpressionValue(attachmentID2, "attachmentID");
                    Tracer.traceError(new CCCAttachmentUploadException(AttachmentProcessorKt.PhotoUploadSizeExceededExceptionReason, attachmentID2, 0L, this.$imageLength, null), "Photo upload exceeds max size", new Object[0]);
                }
                if (!apiResult.hasError()) {
                    Tracer.traceDebug("successfully executed " + coroutineScope.getClass().getSimpleName() + " for attachmentId '" + this.$task.attachmentID + "'", new Object[0]);
                    return apiResult;
                }
                String attachmentID3 = this.$task.attachmentID;
                Intrinsics.checkNotNullExpressionValue(attachmentID3, "attachmentID");
                throw new CCCAttachmentUpsertException("An error occurred while upserting an attachment", attachmentID3, -1L, this.$imageLength, this.$task.attachmentType.getValue().intValue(), new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()));
            } catch (Exception e) {
                String attachmentID4 = this.$task.attachmentID;
                Intrinsics.checkNotNullExpressionValue(attachmentID4, "attachmentID");
                throw new CCCAttachmentUpsertException("An error occurred while upserting an attachment", attachmentID4, -1L, this.$imageLength, this.$task.attachmentType.getValue().intValue(), e);
            }
        }
    }
}
