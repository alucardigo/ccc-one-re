package com.cccis.cccone.services.attachment;

import com.cccis.cccone.p002domainobjects.AttachmentBatchAddHeadersResponse;
import com.cccis.cccone.p002domainobjects.AttachmentDeleteRequest;
import com.cccis.cccone.p002domainobjects.AttachmentRequests;
import com.cccis.cccone.p002domainobjects.AttachmentRetakeRequest;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: compiled from: AttachmentRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\n2\b\b\u0001\u0010\f\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\n2\b\b\u0001\u0010\f\u001a\u00020\u0013H§@¢\u0006\u0002\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/attachment/AttachmentRestApi;", "", "getPDFDocumentAsync", "Lokhttp3/ResponseBody;", "guid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadImageAsync", "downloadThumbnailAsync", "batchAddAttachmentHeaders", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AttachmentBatchAddHeadersResponse;", "request", "Lcom/cccis/cccone/domainobjects/AttachmentRequests;", "(Lcom/cccis/cccone/domainobjects/AttachmentRequests;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePhotoAsync", "Lcom/cccis/cccone/domainobjects/AttachmentDeleteRequest;", "(Lcom/cccis/cccone/domainobjects/AttachmentDeleteRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retakePhotoAsync", "Lcom/cccis/cccone/domainobjects/AttachmentRetakeRequest;", "(Lcom/cccis/cccone/domainobjects/AttachmentRetakeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttachmentRestApi {
    @POST("api/rfmobile/attachment/batchAddHeaders")
    Object batchAddAttachmentHeaders(@Body AttachmentRequests attachmentRequests, Continuation<? super ApiResult<AttachmentBatchAddHeadersResponse>> continuation);

    @POST("api/rfmobile/attachment/deletePhoto")
    Object deletePhotoAsync(@Body AttachmentDeleteRequest attachmentDeleteRequest, Continuation<? super ApiResult<?>> continuation);

    @Headers({"Content-Type: image/jpeg"})
    @GET("api/rfmobile/attachment/image/{guid}")
    Object downloadImageAsync(@Path("guid") String str, Continuation<? super ResponseBody> continuation);

    @Headers({"Content-Type: image/jpeg"})
    @GET("api/rfmobile/attachment/thumbnail/{guid}")
    Object downloadThumbnailAsync(@Path("guid") String str, Continuation<? super ResponseBody> continuation);

    @Headers({"Content-Type: application/pdf"})
    @GET("api/rfmobile/attachment/document/{guid}")
    Object getPDFDocumentAsync(@Path("guid") String str, Continuation<? super ResponseBody> continuation);

    @POST("api/rfmobile/attachment/retakePhoto")
    Object retakePhotoAsync(@Body AttachmentRetakeRequest attachmentRetakeRequest, Continuation<? super ApiResult<?>> continuation);
}
