package com.cccis.cccone.views.workFile.photouploader;

import com.cccis.cccone.app.async.IResult;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.DeletePhotoResult;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.PhotoUploadRequest;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.PhotoUploadResult;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.photoCapture.API.WorkfilePhotoMetaData;
import com.cccis.cccone.views.workFile.photoCapture.IWorkfilePhotoManager;
import com.cccis.cccone.views.workFile.photoViewer.presenter.WorkfileAttachmentRemovedResult;
import com.cccis.cccone.xrfmobile.app.domainObject.WorkfileAttachment_ExtKt;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;

/* JADX INFO: compiled from: PhotoUploaderImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@ViewScope
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/photouploader/PhotoUploaderImpl;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "photoManager", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "<init>", "(Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;)V", "uploadPhotoAsync", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadResult;", "request", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePhotoAsync", "existingPhotoGuid", "", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePhotoAsync", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/DeletePhotoResult;", "photoGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoUploaderImpl implements IPhotoUploader {
    public static final int $stable = 0;
    private final IWorkfilePhotoManager photoManager;
    private final IWorkfileBusinessLogic workfileBusinessLogic;

    @Inject
    public PhotoUploaderImpl(IWorkfilePhotoManager photoManager, IWorkfileBusinessLogic workfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(photoManager, "photoManager");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        this.photoManager = photoManager;
        this.workfileBusinessLogic = workfileBusinessLogic;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl$uploadPhotoAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoUploaderImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl$uploadPhotoAsync$2", f = "PhotoUploaderImpl.kt", i = {0, 1, 1}, l = {47, 64}, m = "invokeSuspend", n = {"metaData", "metaData", "attachment"}, nl = {48, 66}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C12232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PhotoUploadResult>, Object> {
        final /* synthetic */ PhotoUploadRequest $request;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ PhotoUploaderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12232(PhotoUploadRequest photoUploadRequest, PhotoUploaderImpl photoUploaderImpl, Continuation<? super C12232> continuation) {
            super(2, continuation);
            this.$request = photoUploadRequest;
            this.this$0 = photoUploaderImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12232(this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PhotoUploadResult> continuation) {
            return ((C12232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x010e A[Catch: Exception -> 0x0141, TryCatch #0 {Exception -> 0x0141, blocks: (B:7:0x0019, B:40:0x0106, B:42:0x010e, B:44:0x012b, B:12:0x002c, B:29:0x00bb, B:32:0x00cd, B:34:0x00d5, B:36:0x00eb, B:15:0x0037, B:17:0x0045, B:19:0x005b, B:21:0x0063, B:23:0x006e, B:25:0x0082, B:26:0x0085), top: B:49:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:44:0x012b A[Catch: Exception -> 0x0141, TRY_LEAVE, TryCatch #0 {Exception -> 0x0141, blocks: (B:7:0x0019, B:40:0x0106, B:42:0x010e, B:44:0x012b, B:12:0x002c, B:29:0x00bb, B:32:0x00cd, B:34:0x00d5, B:36:0x00eb, B:15:0x0037, B:17:0x0045, B:19:0x005b, B:21:0x0063, B:23:0x006e, B:25:0x0082, B:26:0x0085), top: B:49:0x000b }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WorkfilePhotoMetaData workfilePhotoMetaData;
            Object objCreateAttachmentAsync;
            Object objAddAttachment;
            WorkFileAttachment workFileAttachment;
            IResult iResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        WorkfilePhotoMetaData workfilePhotoMetaData2 = (WorkfilePhotoMetaData) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        workfilePhotoMetaData = workfilePhotoMetaData2;
                        objCreateAttachmentAsync = obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        workFileAttachment = (WorkFileAttachment) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        objAddAttachment = obj;
                    }
                    iResult = (IResult) objAddAttachment;
                    if (iResult.getError() != null) {
                        return new PhotoUploadResult(this.$request.getGuid(), false, String.valueOf(iResult.getError()), null, WorkfileAttachment_ExtKt.toSharedAttachmentHeader(workFileAttachment), 8, null);
                    }
                    return new PhotoUploadResult(this.$request.getGuid(), true, null, null, WorkfileAttachment_ExtKt.toSharedAttachmentHeader(workFileAttachment), 8, null);
                }
                ResultKt.throwOnFailure(obj);
                String guid = this.$request.getGuid();
                LocalDateTime createDateTime = this.$request.getCreateDateTime();
                Date date = createDateTime != null ? new Date(TimeZoneKt__TimeZoneJvmKt.toInstant$default(createDateTime, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null).toEpochMilliseconds()) : null;
                AttachmentClassificationType classificationType = this.$request.getClassificationType();
                com.cccis.cccone.p002domainobjects.AttachmentClassificationType attachmentClassificationTypeValueOf = classificationType != null ? com.cccis.cccone.p002domainobjects.AttachmentClassificationType.valueOf(classificationType.name()) : null;
                String internalAttachmentTypeCode = this.$request.getInternalAttachmentTypeCode();
                byte[] fullSizeImageBuffer = this.$request.getFullSizeImageBuffer();
                byte[] thumbnailImageBuffer = this.$request.getThumbnailImageBuffer();
                if (thumbnailImageBuffer == null) {
                    thumbnailImageBuffer = new byte[0];
                }
                workfilePhotoMetaData = new WorkfilePhotoMetaData(guid, date, attachmentClassificationTypeValueOf, internalAttachmentTypeCode, fullSizeImageBuffer, thumbnailImageBuffer, this.$request.getLabel(), this.$request.isPrimary(), this.$request.isVisibleInsurance(), null, 512, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                this.label = 1;
                objCreateAttachmentAsync = this.this$0.photoManager.createAttachmentAsync(workfilePhotoMetaData, this);
                if (objCreateAttachmentAsync == coroutine_suspended) {
                }
                return coroutine_suspended;
                WorkFileAttachment workFileAttachment2 = (WorkFileAttachment) objCreateAttachmentAsync;
                List<String> parts = this.$request.getParts();
                workFileAttachment2.parts = parts.isEmpty() ? null : parts;
                if (!workFileAttachment2.isChecklistPhoto()) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                    this.L$1 = workFileAttachment2;
                    this.label = 2;
                    objAddAttachment = this.this$0.photoManager.addAttachment(workFileAttachment2, this);
                    if (objAddAttachment != coroutine_suspended) {
                        workFileAttachment = workFileAttachment2;
                        iResult = (IResult) objAddAttachment;
                        if (iResult.getError() != null) {
                            return new PhotoUploadResult(this.$request.getGuid(), false, String.valueOf(iResult.getError()), null, WorkfileAttachment_ExtKt.toSharedAttachmentHeader(workFileAttachment), 8, null);
                        }
                        return new PhotoUploadResult(this.$request.getGuid(), true, null, null, WorkfileAttachment_ExtKt.toSharedAttachmentHeader(workFileAttachment), 8, null);
                    }
                    return coroutine_suspended;
                }
                return new PhotoUploadResult(this.$request.getGuid(), true, null, null, WorkfileAttachment_ExtKt.toSharedAttachmentHeader(workFileAttachment2), 8, null);
            } catch (Exception e) {
                return new PhotoUploadResult(this.$request.getGuid(), false, "Failed to upload photo", e, null, 16, null);
            }
        }
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader
    public Object uploadPhotoAsync(PhotoUploadRequest photoUploadRequest, Continuation<? super PhotoUploadResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12232(photoUploadRequest, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl$replacePhotoAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoUploaderImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl$replacePhotoAsync$2", f = "PhotoUploaderImpl.kt", i = {0, 1, 1}, l = {111, 115}, m = "invokeSuspend", n = {"metaData", "metaData", "newAttachment"}, nl = {112, 118}, s = {"L$0", "L$0", "L$1"}, v = 2)
    static final class C12222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PhotoUploadResult>, Object> {
        final /* synthetic */ String $existingPhotoGuid;
        final /* synthetic */ PhotoUploadRequest $request;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ PhotoUploaderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12222(PhotoUploadRequest photoUploadRequest, PhotoUploaderImpl photoUploaderImpl, String str, Continuation<? super C12222> continuation) {
            super(2, continuation);
            this.$request = photoUploadRequest;
            this.this$0 = photoUploaderImpl;
            this.$existingPhotoGuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12222(this.$request, this.this$0, this.$existingPhotoGuid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PhotoUploadResult> continuation) {
            return ((C12222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WorkfilePhotoMetaData workfilePhotoMetaData;
            Object objCreateAttachmentAsync;
            WorkFileAttachment workFileAttachment;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String guid = this.$request.getGuid();
                    LocalDateTime createDateTime = this.$request.getCreateDateTime();
                    Date date = createDateTime != null ? new Date(TimeZoneKt__TimeZoneJvmKt.toInstant$default(createDateTime, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null).toEpochMilliseconds()) : null;
                    AttachmentClassificationType classificationType = this.$request.getClassificationType();
                    com.cccis.cccone.p002domainobjects.AttachmentClassificationType attachmentClassificationTypeValueOf = classificationType != null ? com.cccis.cccone.p002domainobjects.AttachmentClassificationType.valueOf(classificationType.name()) : null;
                    byte[] fullSizeImageBuffer = this.$request.getFullSizeImageBuffer();
                    byte[] thumbnailImageBuffer = this.$request.getThumbnailImageBuffer();
                    if (thumbnailImageBuffer == null) {
                        thumbnailImageBuffer = new byte[0];
                    }
                    workfilePhotoMetaData = new WorkfilePhotoMetaData(guid, date, attachmentClassificationTypeValueOf, null, fullSizeImageBuffer, thumbnailImageBuffer, this.$request.getLabel(), this.$request.isPrimary(), this.$request.isVisibleInsurance(), null, 520, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                    this.label = 1;
                    objCreateAttachmentAsync = this.this$0.photoManager.createAttachmentAsync(workfilePhotoMetaData, this);
                    if (objCreateAttachmentAsync == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    WorkfilePhotoMetaData workfilePhotoMetaData2 = (WorkfilePhotoMetaData) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    workfilePhotoMetaData = workfilePhotoMetaData2;
                    objCreateAttachmentAsync = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    workFileAttachment = (WorkFileAttachment) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                return new PhotoUploadResult(this.$request.getGuid(), true, null, null, WorkfileAttachment_ExtKt.toSharedAttachmentHeader(workFileAttachment), 8, null);
                WorkFileAttachment workFileAttachment2 = (WorkFileAttachment) objCreateAttachmentAsync;
                List<String> parts = this.$request.getParts();
                workFileAttachment2.parts = parts.isEmpty() ? null : parts;
                this.L$0 = SpillingKt.nullOutSpilledVariable(workfilePhotoMetaData);
                this.L$1 = workFileAttachment2;
                this.label = 2;
                if (this.this$0.photoManager.replaceAttachment(this.$existingPhotoGuid, workFileAttachment2, this) != coroutine_suspended) {
                    workFileAttachment = workFileAttachment2;
                    return new PhotoUploadResult(this.$request.getGuid(), true, null, null, WorkfileAttachment_ExtKt.toSharedAttachmentHeader(workFileAttachment), 8, null);
                }
                return coroutine_suspended;
            } catch (Exception e) {
                return new PhotoUploadResult(this.$request.getGuid(), false, "Failed to replace photo", e, null, 16, null);
            }
        }
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader
    public Object replacePhotoAsync(String str, PhotoUploadRequest photoUploadRequest, Continuation<? super PhotoUploadResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12222(photoUploadRequest, this, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl$deletePhotoAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoUploaderImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/DeletePhotoResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photouploader.PhotoUploaderImpl$deletePhotoAsync$2", f = "PhotoUploaderImpl.kt", i = {0, 0}, l = {152}, m = "invokeSuspend", n = {"workfile", "attachment"}, nl = {154}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeletePhotoResult>, Object> {
        final /* synthetic */ String $photoGuid;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$photoGuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PhotoUploaderImpl.this.new AnonymousClass2(this.$photoGuid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeletePhotoResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            WorkFileAttachment primaryAttachment;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            AttachmentHeader sharedAttachmentHeader = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WorkFileModel value = PhotoUploaderImpl.this.workfileBusinessLogic.getWorkfileState().getValue();
                    if (value == null) {
                        return new DeletePhotoResult(this.$photoGuid, false, "Workfile not available", null, null, 24, null);
                    }
                    List<WorkFileAttachment> attachments = value.getAttachments();
                    String str = this.$photoGuid;
                    Iterator<T> it = attachments.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((WorkFileAttachment) next).guid, str));
                    WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
                    if (workFileAttachment != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
                        this.label = 1;
                        obj = PhotoUploaderImpl.this.photoManager.removeAttachment(workFileAttachment, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        String str2 = this.$photoGuid;
                        return new DeletePhotoResult(str2, false, "Photo not found with GUID: " + str2, null, null, 24, null);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                IResult iResult = (IResult) obj;
                if (iResult.getError() != null) {
                    return new DeletePhotoResult(this.$photoGuid, false, "Failed to delete photo", iResult.getError(), null, 16, null);
                }
                WorkfileAttachmentRemovedResult workfileAttachmentRemovedResult = (WorkfileAttachmentRemovedResult) iResult.getResult();
                if (workfileAttachmentRemovedResult != null && (primaryAttachment = workfileAttachmentRemovedResult.getPrimaryAttachment()) != null) {
                    sharedAttachmentHeader = WorkfileAttachment_ExtKt.toSharedAttachmentHeader(primaryAttachment);
                }
                return new DeletePhotoResult(this.$photoGuid, true, null, null, sharedAttachmentHeader, 8, null);
            } catch (Exception e) {
                return new DeletePhotoResult(this.$photoGuid, false, "Failed to delete photo", e, null, 16, null);
            }
        }
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader
    public Object deletePhotoAsync(String str, Continuation<? super DeletePhotoResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }
}
