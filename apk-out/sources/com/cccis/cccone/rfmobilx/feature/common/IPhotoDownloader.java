package com.cccis.cccone.rfmobilx.feature.common;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IPhotoDownloader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilx/feature/common/IPhotoDownloader;", "", "downloadPhoto", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPhotoDownloader {
    Object downloadPhoto(String str, Continuation<? super byte[]> continuation) throws Exception;

    Object downloadPhoto(Continuation<? super byte[]> continuation) throws Exception;
}
