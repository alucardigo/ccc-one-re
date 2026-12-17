package com.cccis.cccone.services.attachment.tasks;

import com.google.gson.Gson;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: AttachmentPartsRequestBodyExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"PARTS_JSON_MEDIA_TYPE", "", "toPartsRequestBody", "Lokhttp3/RequestBody;", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AttachmentPartsRequestBodyExtensionsKt {
    private static final String PARTS_JSON_MEDIA_TYPE = "application/json";

    public static final RequestBody toPartsRequestBody(List<String> list) {
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String json = new Gson().toJson(list);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return companion.create(json, MediaType.INSTANCE.parse(PARTS_JSON_MEDIA_TYPE));
    }
}
