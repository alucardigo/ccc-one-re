package com.cccis.cccone.xrfmobile.common.services;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ISharedBitmapCacheProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ&\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/services/ISharedBitmapCacheProvider;", "", "downloadBitmap", "", "guid", "", "isThumbnail", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeToCache", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "(Ljava/lang/String;[BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISharedBitmapCacheProvider {
    Object downloadBitmap(String str, boolean z, Continuation<? super byte[]> continuation) throws Exception;

    Object writeToCache(String str, byte[] bArr, boolean z, Continuation<? super Unit> continuation) throws Exception;
}
