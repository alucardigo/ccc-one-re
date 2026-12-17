package com.cccis.cccone.rfmobilex.workfilecommon.photoservice;

import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.BuildConfig;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.IPhotoProcessor;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.PhotoProcessorRequest;
import com.cccis.cccone.rfmobilex.workfilecommon.photoprocessor.PhotoProcessorResult;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.DeletePhotoResult;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.IPhotoUploader;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.PhotoUploadRequest;
import com.cccis.cccone.rfmobilex.workfilecommon.photouploader.PhotoUploadResult;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: WorkfilePhotoService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ`\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u0010\u0019J8\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u001cJ\\\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u0010!JX\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoservice/WorkfilePhotoService;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoservice/IWorkfilePhotoService;", "photoProcessor", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;", "photoUploader", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;", "appViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoprocessor/IPhotoProcessor;Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/IPhotoUploader;Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;)V", "processAndUploadPhoto", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/PhotoUploadResult;", "imageBuffer", "", "classificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "label", "", "isPrimary", "", "shouldTimeStamp", "shouldSaveToGallery", "parts", "", "internalAttachmentTypeCode", "([BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processPhoto", "Lkotlin/Pair;", "([BLjava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadPhoto", "guid", "fullSizeImageBuffer", "thumbnailImageBuffer", "(Ljava/lang/String;[B[BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "replacePhoto", "existingPhotoGuid", "createDateTime", "Lkotlinx/datetime/LocalDateTime;", "(Ljava/lang/String;[BLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/lang/String;ZLkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePhoto", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/DeletePhotoResult;", "photoGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoService implements IWorkfilePhotoService {
    private final SharedAppViewModel appViewModel;
    private final IPhotoProcessor photoProcessor;
    private final IPhotoUploader photoUploader;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService$deletePhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfilePhotoService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService", f = "WorkfilePhotoService.kt", i = {0}, l = {BuildConfig.VERSION_CODE}, m = "deletePhoto", n = {"photoGuid"}, nl = {226}, s = {"L$0"}, v = 2)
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
            return WorkfilePhotoService.this.deletePhoto(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService$processAndUploadPhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService", f = "WorkfilePhotoService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {60, 79}, m = "processAndUploadPhoto", n = {"imageBuffer", "classificationType", "label", "isPrimary", "shouldTimeStamp", "shouldSaveToGallery", "parts", "internalAttachmentTypeCode", "guid", "processRequest", "imageBuffer", "classificationType", "label", "isPrimary", "shouldTimeStamp", "shouldSaveToGallery", "parts", "internalAttachmentTypeCode", "guid", "processRequest", "processResult", "uploadRequest", "isChecklistPhoto", "isVisibleInsurance"}, nl = {61, 81}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "Z$0", "I$0"}, v = 2)
    static final class C09551 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09551(Continuation<? super C09551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotoService.this.processAndUploadPhoto(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService$processPhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService", f = "WorkfilePhotoService.kt", i = {0, 0, 0, 0}, l = {112}, m = "processPhoto", n = {"imageBuffer", "shouldTimeStamp", "shouldSaveToGallery", "request"}, nl = {114}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C09561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C09561(Continuation<? super C09561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotoService.this.processPhoto(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService$replacePhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfilePhotoService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.workfilecommon.photoservice.WorkfilePhotoService", f = "WorkfilePhotoService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {189, 205}, m = "replacePhoto", n = {"existingPhotoGuid", "imageBuffer", "classificationType", "label", "createDateTime", "shouldTimeStamp", "shouldSaveToGallery", "guid", "processRequest", "isPrimary", "existingPhotoGuid", "imageBuffer", "classificationType", "label", "createDateTime", "shouldTimeStamp", "shouldSaveToGallery", "guid", "processRequest", "processResult", "uploadRequest", "isPrimary"}, nl = {192, ComposerKt.reuseKey}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0"}, v = 2)
    static final class C09571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09571(Continuation<? super C09571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfilePhotoService.this.replacePhoto(null, null, null, null, false, null, null, null, this);
        }
    }

    public WorkfilePhotoService(IPhotoProcessor photoProcessor, IPhotoUploader photoUploader, SharedAppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(photoProcessor, "photoProcessor");
        Intrinsics.checkNotNullParameter(photoUploader, "photoUploader");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.photoProcessor = photoProcessor;
        this.photoUploader = photoUploader;
        this.appViewModel = appViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0119  */
    /* JADX WARN: Code duplicated, block: B:38:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService
    public Object processAndUploadPhoto(byte[] bArr, AttachmentClassificationType attachmentClassificationType, String str, Boolean bool, Boolean bool2, Boolean bool3, List<String> list, String str2, Continuation<? super PhotoUploadResult> continuation) {
        C09551 c09551;
        String str3;
        byte[] bArr2;
        AttachmentClassificationType attachmentClassificationType2;
        PhotoProcessorRequest photoProcessorRequest;
        String str4;
        String str5;
        Boolean bool4;
        List<String> list2;
        String str6;
        Boolean bool5;
        Boolean bool6;
        boolean zAreEqual;
        boolean z;
        Object objUploadPhotoAsync;
        String message;
        if (continuation instanceof C09551) {
            c09551 = (C09551) continuation;
            if ((c09551.label & Integer.MIN_VALUE) != 0) {
                c09551.label -= Integer.MIN_VALUE;
            } else {
                c09551 = new C09551(continuation);
            }
        } else {
            c09551 = new C09551(continuation);
        }
        Object objProcessPhotoAsync = c09551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09551.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProcessPhotoAsync);
            String string = Uuid.INSTANCE.random().toString();
            try {
                PhotoProcessorRequest photoProcessorRequest2 = new PhotoProcessorRequest(string, bArr, bool2, bool3, true);
                IPhotoProcessor iPhotoProcessor = this.photoProcessor;
                c09551.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
                c09551.L$1 = attachmentClassificationType;
                c09551.L$2 = str;
                c09551.L$3 = bool;
                c09551.L$4 = SpillingKt.nullOutSpilledVariable(bool2);
                c09551.L$5 = SpillingKt.nullOutSpilledVariable(bool3);
                c09551.L$6 = list;
                c09551.L$7 = str2;
                c09551.L$8 = string;
                c09551.L$9 = SpillingKt.nullOutSpilledVariable(photoProcessorRequest2);
                c09551.label = 1;
                objProcessPhotoAsync = iPhotoProcessor.processPhotoAsync(photoProcessorRequest2, c09551);
                if (objProcessPhotoAsync != coroutine_suspended) {
                    bArr2 = bArr;
                    attachmentClassificationType2 = attachmentClassificationType;
                    photoProcessorRequest = photoProcessorRequest2;
                    str4 = string;
                    str5 = str;
                    bool4 = bool;
                    list2 = list;
                    str6 = str2;
                    bool5 = bool2;
                    bool6 = bool3;
                    PhotoProcessorResult photoProcessorResult = (PhotoProcessorResult) objProcessPhotoAsync;
                    zAreEqual = Intrinsics.areEqual(str6, "S");
                    if (zAreEqual) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String str7 = str6;
                    PhotoUploadRequest photoUploadRequest = new PhotoUploadRequest(photoProcessorResult.getGuid(), photoProcessorResult.getFullSizeImageBuffer(), photoProcessorResult.getThumbnailImageBuffer(), photoProcessorResult.getExifData(), null, attachmentClassificationType2, str5, bool4, z, false, str7, list2, 16, null);
                    IPhotoUploader iPhotoUploader = this.photoUploader;
                    c09551.L$0 = SpillingKt.nullOutSpilledVariable(bArr2);
                    c09551.L$1 = SpillingKt.nullOutSpilledVariable(attachmentClassificationType2);
                    c09551.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                    c09551.L$3 = SpillingKt.nullOutSpilledVariable(bool4);
                    c09551.L$4 = SpillingKt.nullOutSpilledVariable(bool5);
                    c09551.L$5 = SpillingKt.nullOutSpilledVariable(bool6);
                    c09551.L$6 = SpillingKt.nullOutSpilledVariable(list2);
                    c09551.L$7 = SpillingKt.nullOutSpilledVariable(str7);
                    c09551.L$8 = str4;
                    c09551.L$9 = SpillingKt.nullOutSpilledVariable(photoProcessorRequest);
                    c09551.L$10 = SpillingKt.nullOutSpilledVariable(photoProcessorResult);
                    c09551.L$11 = SpillingKt.nullOutSpilledVariable(photoUploadRequest);
                    c09551.Z$0 = zAreEqual;
                    c09551.I$0 = z ? 1 : 0;
                    c09551.label = 2;
                    objUploadPhotoAsync = iPhotoUploader.uploadPhotoAsync(photoUploadRequest, c09551);
                    if (objUploadPhotoAsync == coroutine_suspended) {
                        return objUploadPhotoAsync;
                    }
                }
            } catch (Exception e) {
                e = e;
                str3 = string;
                message = e.getMessage();
                if (message == null) {
                    message = "Process and upload failed";
                }
                return new PhotoUploadResult(str3, false, message, null, null, 8, null);
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i2 = c09551.I$0;
                boolean z2 = c09551.Z$0;
                str3 = (String) c09551.L$8;
                try {
                    ResultKt.throwOnFailure(objProcessPhotoAsync);
                    return objProcessPhotoAsync;
                } catch (Exception e2) {
                    e = e2;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Process and upload failed";
                    }
                    return new PhotoUploadResult(str3, false, message, null, null, 8, null);
                }
            }
            photoProcessorRequest = (PhotoProcessorRequest) c09551.L$9;
            str4 = (String) c09551.L$8;
            str6 = (String) c09551.L$7;
            List<String> list3 = (List) c09551.L$6;
            bool6 = (Boolean) c09551.L$5;
            bool5 = (Boolean) c09551.L$4;
            Boolean bool7 = (Boolean) c09551.L$3;
            String str8 = (String) c09551.L$2;
            AttachmentClassificationType attachmentClassificationType3 = (AttachmentClassificationType) c09551.L$1;
            bArr2 = (byte[]) c09551.L$0;
            try {
                ResultKt.throwOnFailure(objProcessPhotoAsync);
                list2 = list3;
                bool4 = bool7;
                str5 = str8;
                attachmentClassificationType2 = attachmentClassificationType3;
                PhotoProcessorResult photoProcessorResult2 = (PhotoProcessorResult) objProcessPhotoAsync;
                zAreEqual = Intrinsics.areEqual(str6, "S");
                if (zAreEqual && !this.appViewModel.getIsTech()) {
                    z = true;
                } else {
                    z = false;
                }
                String str9 = str6;
                PhotoUploadRequest photoUploadRequest2 = new PhotoUploadRequest(photoProcessorResult2.getGuid(), photoProcessorResult2.getFullSizeImageBuffer(), photoProcessorResult2.getThumbnailImageBuffer(), photoProcessorResult2.getExifData(), null, attachmentClassificationType2, str5, bool4, z, false, str9, list2, 16, null);
                IPhotoUploader iPhotoUploader2 = this.photoUploader;
                c09551.L$0 = SpillingKt.nullOutSpilledVariable(bArr2);
                c09551.L$1 = SpillingKt.nullOutSpilledVariable(attachmentClassificationType2);
                c09551.L$2 = SpillingKt.nullOutSpilledVariable(str5);
                c09551.L$3 = SpillingKt.nullOutSpilledVariable(bool4);
                c09551.L$4 = SpillingKt.nullOutSpilledVariable(bool5);
                c09551.L$5 = SpillingKt.nullOutSpilledVariable(bool6);
                c09551.L$6 = SpillingKt.nullOutSpilledVariable(list2);
                c09551.L$7 = SpillingKt.nullOutSpilledVariable(str9);
                c09551.L$8 = str4;
                c09551.L$9 = SpillingKt.nullOutSpilledVariable(photoProcessorRequest);
                c09551.L$10 = SpillingKt.nullOutSpilledVariable(photoProcessorResult2);
                c09551.L$11 = SpillingKt.nullOutSpilledVariable(photoUploadRequest2);
                c09551.Z$0 = zAreEqual;
                c09551.I$0 = z ? 1 : 0;
                c09551.label = 2;
                objUploadPhotoAsync = iPhotoUploader2.uploadPhotoAsync(photoUploadRequest2, c09551);
                if (objUploadPhotoAsync == coroutine_suspended) {
                    return objUploadPhotoAsync;
                }
            } catch (Exception e3) {
                e = e3;
                str3 = str4;
                message = e.getMessage();
                if (message == null) {
                    message = "Process and upload failed";
                }
                return new PhotoUploadResult(str3, false, message, null, null, 8, null);
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService
    public Object processPhoto(byte[] bArr, Boolean bool, Boolean bool2, Continuation<? super Pair<byte[], byte[]>> continuation) {
        C09561 c09561;
        if (continuation instanceof C09561) {
            c09561 = (C09561) continuation;
            if ((c09561.label & Integer.MIN_VALUE) != 0) {
                c09561.label -= Integer.MIN_VALUE;
            } else {
                c09561 = new C09561(continuation);
            }
        } else {
            c09561 = new C09561(continuation);
        }
        Object objProcessPhotoAsync = c09561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09561.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProcessPhotoAsync);
            PhotoProcessorRequest photoProcessorRequest = new PhotoProcessorRequest(Uuid.INSTANCE.random().toString(), bArr, bool, bool2, true);
            IPhotoProcessor iPhotoProcessor = this.photoProcessor;
            c09561.L$0 = SpillingKt.nullOutSpilledVariable(bArr);
            c09561.L$1 = SpillingKt.nullOutSpilledVariable(bool);
            c09561.L$2 = SpillingKt.nullOutSpilledVariable(bool2);
            c09561.L$3 = SpillingKt.nullOutSpilledVariable(photoProcessorRequest);
            c09561.label = 1;
            objProcessPhotoAsync = iPhotoProcessor.processPhotoAsync(photoProcessorRequest, c09561);
            if (objProcessPhotoAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objProcessPhotoAsync);
        }
        PhotoProcessorResult photoProcessorResult = (PhotoProcessorResult) objProcessPhotoAsync;
        return new Pair(photoProcessorResult.getFullSizeImageBuffer(), photoProcessorResult.getThumbnailImageBuffer());
    }

    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService
    public Object uploadPhoto(String str, byte[] bArr, byte[] bArr2, AttachmentClassificationType attachmentClassificationType, String str2, boolean z, List<String> list, String str3, Continuation<? super PhotoUploadResult> continuation) {
        return this.photoUploader.uploadPhotoAsync(new PhotoUploadRequest(str, bArr, bArr2, null, null, attachmentClassificationType, str2, Boxing.boxBoolean(z), true, false, str3, list, 16, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0180  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService
    public Object replacePhoto(String str, byte[] bArr, AttachmentClassificationType attachmentClassificationType, String str2, boolean z, LocalDateTime localDateTime, Boolean bool, Boolean bool2, Continuation<? super PhotoUploadResult> continuation) {
        C09571 c09571;
        String str3;
        boolean z2;
        byte[] bArr2;
        String str4;
        PhotoProcessorRequest photoProcessorRequest;
        String str5;
        AttachmentClassificationType attachmentClassificationType2;
        String str6;
        LocalDateTime localDateTime2;
        Boolean bool3;
        Boolean bool4;
        Object objReplacePhotoAsync;
        String message;
        if (continuation instanceof C09571) {
            c09571 = (C09571) continuation;
            if ((c09571.label & Integer.MIN_VALUE) != 0) {
                c09571.label -= Integer.MIN_VALUE;
            } else {
                c09571 = new C09571(continuation);
            }
        } else {
            c09571 = new C09571(continuation);
        }
        Object objProcessPhotoAsync = c09571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09571.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objProcessPhotoAsync);
            String string = Uuid.INSTANCE.random().toString();
            try {
                PhotoProcessorRequest photoProcessorRequest2 = new PhotoProcessorRequest(string, bArr, bool, bool2, true);
                IPhotoProcessor iPhotoProcessor = this.photoProcessor;
                c09571.L$0 = str;
                c09571.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                c09571.L$2 = attachmentClassificationType;
                c09571.L$3 = str2;
                c09571.L$4 = localDateTime;
                c09571.L$5 = SpillingKt.nullOutSpilledVariable(bool);
                c09571.L$6 = SpillingKt.nullOutSpilledVariable(bool2);
                c09571.L$7 = string;
                c09571.L$8 = SpillingKt.nullOutSpilledVariable(photoProcessorRequest2);
                z2 = z;
                c09571.Z$0 = z2;
                c09571.label = 1;
                objProcessPhotoAsync = iPhotoProcessor.processPhotoAsync(photoProcessorRequest2, c09571);
                if (objProcessPhotoAsync != coroutine_suspended) {
                    bArr2 = bArr;
                    str4 = str;
                    photoProcessorRequest = photoProcessorRequest2;
                    str5 = string;
                    attachmentClassificationType2 = attachmentClassificationType;
                    str6 = str2;
                    localDateTime2 = localDateTime;
                    bool3 = bool;
                    bool4 = bool2;
                    PhotoProcessorResult photoProcessorResult = (PhotoProcessorResult) objProcessPhotoAsync;
                    PhotoUploadRequest photoUploadRequest = new PhotoUploadRequest(photoProcessorResult.getGuid(), photoProcessorResult.getFullSizeImageBuffer(), photoProcessorResult.getThumbnailImageBuffer(), photoProcessorResult.getExifData(), localDateTime2, attachmentClassificationType2, str6, Boxing.boxBoolean(z2), true, false, null, null, 3072, null);
                    IPhotoUploader iPhotoUploader = this.photoUploader;
                    c09571.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                    c09571.L$1 = SpillingKt.nullOutSpilledVariable(bArr2);
                    c09571.L$2 = SpillingKt.nullOutSpilledVariable(attachmentClassificationType2);
                    c09571.L$3 = SpillingKt.nullOutSpilledVariable(str6);
                    c09571.L$4 = SpillingKt.nullOutSpilledVariable(localDateTime2);
                    c09571.L$5 = SpillingKt.nullOutSpilledVariable(bool3);
                    c09571.L$6 = SpillingKt.nullOutSpilledVariable(bool4);
                    c09571.L$7 = str5;
                    c09571.L$8 = SpillingKt.nullOutSpilledVariable(photoProcessorRequest);
                    c09571.L$9 = SpillingKt.nullOutSpilledVariable(photoProcessorResult);
                    c09571.L$10 = SpillingKt.nullOutSpilledVariable(photoUploadRequest);
                    c09571.Z$0 = z2;
                    c09571.label = 2;
                    objReplacePhotoAsync = iPhotoUploader.replacePhotoAsync(str4, photoUploadRequest, c09571);
                    if (objReplacePhotoAsync == coroutine_suspended) {
                        return objReplacePhotoAsync;
                    }
                }
            } catch (Exception e) {
                e = e;
                str3 = string;
                message = e.getMessage();
                if (message == null) {
                    message = "Replace photo failed";
                }
                return new PhotoUploadResult(str3, false, message, e, null);
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z3 = c09571.Z$0;
                str3 = (String) c09571.L$7;
                try {
                    ResultKt.throwOnFailure(objProcessPhotoAsync);
                    return objProcessPhotoAsync;
                } catch (Exception e2) {
                    e = e2;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Replace photo failed";
                    }
                    return new PhotoUploadResult(str3, false, message, e, null);
                }
            }
            boolean z4 = c09571.Z$0;
            photoProcessorRequest = (PhotoProcessorRequest) c09571.L$8;
            str5 = (String) c09571.L$7;
            bool4 = (Boolean) c09571.L$6;
            bool3 = (Boolean) c09571.L$5;
            LocalDateTime localDateTime3 = (LocalDateTime) c09571.L$4;
            String str7 = (String) c09571.L$3;
            AttachmentClassificationType attachmentClassificationType3 = (AttachmentClassificationType) c09571.L$2;
            bArr2 = (byte[]) c09571.L$1;
            str4 = (String) c09571.L$0;
            try {
                ResultKt.throwOnFailure(objProcessPhotoAsync);
                localDateTime2 = localDateTime3;
                str6 = str7;
                attachmentClassificationType2 = attachmentClassificationType3;
                z2 = z4;
                PhotoProcessorResult photoProcessorResult2 = (PhotoProcessorResult) objProcessPhotoAsync;
                PhotoUploadRequest photoUploadRequest2 = new PhotoUploadRequest(photoProcessorResult2.getGuid(), photoProcessorResult2.getFullSizeImageBuffer(), photoProcessorResult2.getThumbnailImageBuffer(), photoProcessorResult2.getExifData(), localDateTime2, attachmentClassificationType2, str6, Boxing.boxBoolean(z2), true, false, null, null, 3072, null);
                IPhotoUploader iPhotoUploader2 = this.photoUploader;
                c09571.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                c09571.L$1 = SpillingKt.nullOutSpilledVariable(bArr2);
                c09571.L$2 = SpillingKt.nullOutSpilledVariable(attachmentClassificationType2);
                c09571.L$3 = SpillingKt.nullOutSpilledVariable(str6);
                c09571.L$4 = SpillingKt.nullOutSpilledVariable(localDateTime2);
                c09571.L$5 = SpillingKt.nullOutSpilledVariable(bool3);
                c09571.L$6 = SpillingKt.nullOutSpilledVariable(bool4);
                c09571.L$7 = str5;
                c09571.L$8 = SpillingKt.nullOutSpilledVariable(photoProcessorRequest);
                c09571.L$9 = SpillingKt.nullOutSpilledVariable(photoProcessorResult2);
                c09571.L$10 = SpillingKt.nullOutSpilledVariable(photoUploadRequest2);
                c09571.Z$0 = z2;
                c09571.label = 2;
                objReplacePhotoAsync = iPhotoUploader2.replacePhotoAsync(str4, photoUploadRequest2, c09571);
                if (objReplacePhotoAsync == coroutine_suspended) {
                    return objReplacePhotoAsync;
                }
            } catch (Exception e3) {
                e = e3;
                str3 = str5;
                message = e.getMessage();
                if (message == null) {
                    message = "Replace photo failed";
                }
                return new PhotoUploadResult(str3, false, message, e, null);
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.workfilecommon.photoservice.IWorkfilePhotoService
    public Object deletePhoto(String str, Continuation<? super DeletePhotoResult> continuation) {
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
        Object objDeletePhotoAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objDeletePhotoAsync);
                IPhotoUploader iPhotoUploader = this.photoUploader;
                anonymousClass1.L$0 = str;
                anonymousClass1.label = 1;
                objDeletePhotoAsync = iPhotoUploader.deletePhotoAsync(str, anonymousClass1);
                if (objDeletePhotoAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objDeletePhotoAsync);
            }
            return (DeletePhotoResult) objDeletePhotoAsync;
        } catch (Exception e) {
            String str2 = str;
            String message = e.getMessage();
            if (message == null) {
                message = "Delete photo failed";
            }
            return new DeletePhotoResult(str2, false, message, e, null, 16, null);
        }
    }
}
