package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.framework.core.common.caching.CacheExpirationPolicy;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IMruService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010\nJ(\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fH¦@¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H&R\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/IMruService;", "T", "", "loadAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAsync", "key", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expirationPolicy", "Lcom/cccis/framework/core/common/caching/CacheExpirationPolicy;", "(Ljava/lang/String;Ljava/lang/Object;Lcom/cccis/framework/core/common/caching/CacheExpirationPolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FirebaseAnalytics.Param.ITEMS, "", "getItems", "()Ljava/util/List;", "removeItem", "", "onLocationChanged", FirebaseAnalytics.Param.LOCATION, "Lcom/cccis/cccone/domainobjects/RepairFacility;", "locationId", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMruService<T> {
    List<T> getItems();

    Object loadAsync(Continuation<? super Unit> continuation);

    void onLocationChanged(int locationId);

    void onLocationChanged(RepairFacility location);

    boolean removeItem(String key);

    Object saveAsync(String str, T t, CacheExpirationPolicy cacheExpirationPolicy, Continuation<? super Unit> continuation);

    Object saveAsync(String str, T t, Continuation<? super Unit> continuation);
}
