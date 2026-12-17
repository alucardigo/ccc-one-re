package com.cccis.cccone.services.attachment;

import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

/* JADX INFO: compiled from: AttachmentUploadRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001Jt\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\t2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0002\u0010\u0010Jb\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\t2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0002\u0010\u0014J^\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0016\u001a\u00020\t2\b\b\u0001\u0010\u0017\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\t2\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\tH§@¢\u0006\u0002\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;", "", "insertAttachmentAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "photo", "Lokhttp3/MultipartBody$Part;", "photoThumbnail", "attachmentID", "Lokhttp3/RequestBody;", "workFileId", "classification", "label", "captureSource", "imageTagType", "parts", "(Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importAttachmentAsync", "authorization", "", "(Ljava/lang/String;Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadAttachmentAsync", "extension", "attachmentType", "(Lokhttp3/MultipartBody$Part;Lokhttp3/MultipartBody$Part;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttachmentUploadRestApi {
    @POST("RFMobileMVCAttachment/importPhoto/")
    @Multipart
    Object importAttachmentAsync(@Header("Authorization") String str, @Part MultipartBody.Part part, @Part MultipartBody.Part part2, @Part("attachmentID") RequestBody requestBody, @Part("workFileID") RequestBody requestBody2, @Part("captureSource") RequestBody requestBody3, @Part("parts") RequestBody requestBody4, Continuation<? super ApiResult<WorkFile>> continuation);

    @POST("RFMobileMVCAttachment/addPhoto2/")
    @Multipart
    Object insertAttachmentAsync(@Part MultipartBody.Part part, @Part MultipartBody.Part part2, @Part("attachmentID") RequestBody requestBody, @Part("workFileID") RequestBody requestBody2, @Part("classification") RequestBody requestBody3, @Part("label") RequestBody requestBody4, @Part("captureSource") RequestBody requestBody5, @Part("imageTagType") RequestBody requestBody6, @Part("parts") RequestBody requestBody7, Continuation<? super ApiResult<WorkFile>> continuation);

    @POST("RFMobileMvcAttachment/upload")
    @Multipart
    Object uploadAttachmentAsync(@Part MultipartBody.Part part, @Part MultipartBody.Part part2, @Part("attachmentGuid") RequestBody requestBody, @Part("extension") RequestBody requestBody2, @Part("attachmentType") RequestBody requestBody3, @Part("captureSource") RequestBody requestBody4, @Part("parts") RequestBody requestBody5, Continuation<? super ApiResult<?>> continuation);

    /* JADX INFO: compiled from: AttachmentUploadRestApi.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object importAttachmentAsync$default(AttachmentUploadRestApi attachmentUploadRestApi, String str, MultipartBody.Part part, MultipartBody.Part part2, RequestBody requestBody, RequestBody requestBody2, RequestBody requestBody3, RequestBody requestBody4, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: importAttachmentAsync");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return attachmentUploadRestApi.importAttachmentAsync(str, part, part2, requestBody, requestBody2, requestBody3, requestBody4, continuation);
    }
}
