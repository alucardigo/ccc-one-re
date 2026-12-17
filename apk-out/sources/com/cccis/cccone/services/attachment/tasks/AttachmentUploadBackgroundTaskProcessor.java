package com.cccis.cccone.services.attachment.tasks;

import androidx.webkit.internal.AssetHelper;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.attachment.AttachmentUploadRestApi;
import com.cccis.cccone.views.workFile.areas.photos.events.WorkFileAttachmentUpdatedEvent;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessorKt;
import com.cccis.core.android.tasks.BackgroundTaskProcessor;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCAttachmentUploadException;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.squareup.otto.Bus;
import io.ktor.http.ContentType;
import java.util.Iterator;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: AttachmentUploadBackgroundTaskProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001:\u0001\u0011B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0014J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/services/attachment/tasks/AttachmentUploadBackgroundTaskProcessor;", "Lcom/cccis/core/android/tasks/BackgroundTaskProcessor;", "Lcom/cccis/cccone/services/attachment/tasks/AttachmentUploadBackgroundTask;", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "attachmentUploadRestApi", "Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;Lcom/squareup/otto/Bus;)V", "onExecute", "handlePrimaryImageUpdated", "", "workFile", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentUploadBackgroundTaskProcessor extends BackgroundTaskProcessor<AttachmentUploadBackgroundTask, ApiResult<WorkFile>> {
    private static final String FILE_NAME = "image1.jpg";
    private static final String MIME_TYPE = "image/jpeg";
    private final AttachmentService attachmentService;
    private final AttachmentUploadRestApi attachmentUploadRestApi;
    private final Bus eventBus;
    public static final int $stable = 8;

    @Inject
    public AttachmentUploadBackgroundTaskProcessor(AttachmentService attachmentService, AttachmentUploadRestApi attachmentUploadRestApi, Bus eventBus) {
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(attachmentUploadRestApi, "attachmentUploadRestApi");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Object objRequireNotNull = ContractUtils.requireNotNull(attachmentService, "attachmentService is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
        this.attachmentService = (AttachmentService) objRequireNotNull;
        Object objRequireNotNull2 = ContractUtils.requireNotNull(attachmentUploadRestApi, "attachmentRestApi is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull2, "requireNotNull(...)");
        this.attachmentUploadRestApi = (AttachmentUploadRestApi) objRequireNotNull2;
        Object objRequireNotNull3 = ContractUtils.requireNotNull(eventBus, "eventBus is null");
        Intrinsics.checkNotNullExpressionValue(objRequireNotNull3, "requireNotNull(...)");
        this.eventBus = (Bus) objRequireNotNull3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.core.android.tasks.BackgroundTaskProcessor
    public ApiResult<WorkFile> onExecute() throws CCCException {
        RequestBody requestBodyBody;
        AttachmentUploadBackgroundTask attachmentUploadBackgroundTaskRequireBackgroundTask = requireBackgroundTask();
        Intrinsics.checkNotNullExpressionValue(attachmentUploadBackgroundTaskRequireBackgroundTask, "requireBackgroundTask(...)");
        AttachmentUploadBackgroundTask attachmentUploadBackgroundTask = attachmentUploadBackgroundTaskRequireBackgroundTask;
        WorkFileAttachment workFileAttachment = attachmentUploadBackgroundTask.workFileAttachment;
        Intrinsics.checkNotNullExpressionValue(workFileAttachment, "workFileAttachment");
        AttachmentService attachmentService = this.attachmentService;
        String attachmentId = attachmentUploadBackgroundTask.attachmentId;
        Intrinsics.checkNotNullExpressionValue(attachmentId, "attachmentId");
        byte[] cachedJpegImageBuffer = attachmentService.getCachedJpegImageBuffer(attachmentId, true);
        AttachmentService attachmentService2 = this.attachmentService;
        String attachmentId2 = attachmentUploadBackgroundTask.attachmentId;
        Intrinsics.checkNotNullExpressionValue(attachmentId2, "attachmentId");
        byte[] cachedJpegImageBuffer2 = attachmentService2.getCachedJpegImageBuffer(attachmentId2, false);
        if (cachedJpegImageBuffer2 == null && attachmentUploadBackgroundTask.isImageBufferDirty) {
            throw new CCCException("Cannot perform insertAttachment because the Bitmap was not found in cache for guid(" + workFileAttachment.guid + "), most likely it failed to process the bitmap or the item was deleted by user before uploading", null, 2, null);
        }
        MultipartBody.Part partCreateFormData = cachedJpegImageBuffer2 != null ? MultipartBody.Part.INSTANCE.createFormData(ContentType.Image.TYPE, FILE_NAME, RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse("image/jpeg"), cachedJpegImageBuffer2, 0, 0, 12, (Object) null)) : null;
        return (ApiResult) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(partCreateFormData, cachedJpegImageBuffer != null ? MultipartBody.Part.INSTANCE.createFormData("thumbnailImage", FILE_NAME, RequestBody.Companion.create$default(RequestBody.INSTANCE, MediaType.INSTANCE.parse("image/jpeg"), cachedJpegImageBuffer, 0, 0, 12, (Object) null)) : null, workFileAttachment, attachmentUploadBackgroundTask, (partCreateFormData == null || (requestBodyBody = partCreateFormData.body()) == null) ? 0L : requestBodyBody.contentLength(), null), 1, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTaskProcessor$onExecute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentUploadBackgroundTaskProcessor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTaskProcessor$onExecute$1", f = "AttachmentUploadBackgroundTaskProcessor.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"$this$runBlocking"}, nl = {76}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ApiResult<WorkFile>>, Object> {
        final /* synthetic */ MultipartBody.Part $image;
        final /* synthetic */ long $imageLength;
        final /* synthetic */ MultipartBody.Part $imageThumbnail;
        final /* synthetic */ AttachmentUploadBackgroundTask $task;
        final /* synthetic */ WorkFileAttachment $workFileAttachment;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MultipartBody.Part part, MultipartBody.Part part2, WorkFileAttachment workFileAttachment, AttachmentUploadBackgroundTask attachmentUploadBackgroundTask, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$image = part;
            this.$imageThumbnail = part2;
            this.$workFileAttachment = workFileAttachment;
            this.$task = attachmentUploadBackgroundTask;
            this.$imageLength = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = AttachmentUploadBackgroundTaskProcessor.this.new AnonymousClass1(this.$image, this.$imageThumbnail, this.$workFileAttachment, this.$task, this.$imageLength, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ApiResult<WorkFile>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCAttachmentUploadException {
            Object objInsertAttachmentAsync;
            String displayLabel;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AttachmentUploadRestApi attachmentUploadRestApi = AttachmentUploadBackgroundTaskProcessor.this.attachmentUploadRestApi;
                    MultipartBody.Part part = this.$image;
                    MultipartBody.Part part2 = this.$imageThumbnail;
                    RequestBody.Companion companion = RequestBody.INSTANCE;
                    String guid = this.$workFileAttachment.guid;
                    Intrinsics.checkNotNullExpressionValue(guid, "guid");
                    RequestBody requestBodyCreate = companion.create(guid, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                    RequestBody requestBodyCreate2 = RequestBody.INSTANCE.create(String.valueOf(this.$workFileAttachment.workFileID), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                    RequestBody requestBodyCreate3 = RequestBody.INSTANCE.create(String.valueOf(this.$workFileAttachment.requireClassification().getValue().intValue()), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE));
                    RequestBody.Companion companion2 = RequestBody.INSTANCE;
                    String strRequireLabel = this.$workFileAttachment.requireLabel();
                    Intrinsics.checkNotNullExpressionValue(strRequireLabel, "requireLabel(...)");
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objInsertAttachmentAsync = attachmentUploadRestApi.insertAttachmentAsync(part, part2, requestBodyCreate, requestBodyCreate2, requestBodyCreate3, companion2.create(strRequireLabel, MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), RequestBody.INSTANCE.create("3", MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), RequestBody.INSTANCE.create(String.valueOf(this.$workFileAttachment.tagType.getValue().intValue()), MediaType.INSTANCE.parse(AssetHelper.DEFAULT_MIME_TYPE)), AttachmentPartsRequestBodyExtensionsKt.toPartsRequestBody(this.$task.parts), this);
                    if (objInsertAttachmentAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objInsertAttachmentAsync = obj;
                }
                ApiResult apiResult = (ApiResult) objInsertAttachmentAsync;
                if (this.$imageLength >= 1024000) {
                    String attachmentId = this.$task.attachmentId;
                    Intrinsics.checkNotNullExpressionValue(attachmentId, "attachmentId");
                    Tracer.traceError(new CCCAttachmentUploadException(AttachmentProcessorKt.PhotoUploadSizeExceededExceptionReason, attachmentId, this.$task.workFileID, this.$imageLength, null), "Photo upload exceeds max size", new Object[0]);
                }
                if (!apiResult.hasError()) {
                    String simpleName = coroutineScope.getClass().getSimpleName();
                    String str = this.$task.attachmentId;
                    String str2 = this.$workFileAttachment.label;
                    String str3 = this.$workFileAttachment.guid;
                    Long l = this.$workFileAttachment.workFileID;
                    AttachmentClassificationType attachmentClassificationType = this.$workFileAttachment.classification;
                    if (attachmentClassificationType == null || (displayLabel = attachmentClassificationType.getDisplayLabel()) == null) {
                        displayLabel = "<none>";
                    }
                    Tracer.traceDebugC("PhotoUploadFinish", "successfully executed " + simpleName + " for attachmentId '" + str + "' label='" + str2 + "', guid='" + str3 + "', workfileId=" + l + ", classification=" + displayLabel, new Object[0]);
                    AttachmentUploadBackgroundTaskProcessor attachmentUploadBackgroundTaskProcessor = AttachmentUploadBackgroundTaskProcessor.this;
                    Object objRequireNotNull = ContractUtils.requireNotNull(apiResult.response);
                    Intrinsics.checkNotNullExpressionValue(objRequireNotNull, "requireNotNull(...)");
                    attachmentUploadBackgroundTaskProcessor.handlePrimaryImageUpdated((WorkFile) objRequireNotNull);
                    return apiResult;
                }
                String guid2 = this.$workFileAttachment.guid;
                Intrinsics.checkNotNullExpressionValue(guid2, "guid");
                Long workFileID = this.$workFileAttachment.workFileID;
                Intrinsics.checkNotNullExpressionValue(workFileID, "workFileID");
                throw new CCCAttachmentUploadException("An error occurred while uploading attachment", guid2, workFileID.longValue(), this.$imageLength, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()));
            } catch (Exception e) {
                String guid3 = this.$workFileAttachment.guid;
                Intrinsics.checkNotNullExpressionValue(guid3, "guid");
                Long workFileID2 = this.$workFileAttachment.workFileID;
                Intrinsics.checkNotNullExpressionValue(workFileID2, "workFileID");
                throw new CCCAttachmentUploadException("An error occurred while uploading attachment", guid3, workFileID2.longValue(), this.$imageLength, e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePrimaryImageUpdated(WorkFile workFile) {
        WorkFileAttachment next;
        Iterator<WorkFileAttachment> it = workFile.attachments.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                next.workFileID = workFile.id;
            }
        } while (!StringsKt.equals(next.guid, requireBackgroundTask().attachmentId, true));
        if (next != null) {
            final WorkFileAttachmentUpdatedEvent workFileAttachmentUpdatedEvent = new WorkFileAttachmentUpdatedEvent(next, WorkFileModel.INSTANCE.fromWorkfile(workFile));
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTaskProcessor$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.eventBus.post(workFileAttachmentUpdatedEvent);
                }
            });
        }
    }
}
