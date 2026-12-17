package com.cccis.cccone.services.authorization;

import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AuthenticationResponsePendoExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"getPermissionsString", "", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "getFeaturesString", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationResponsePendoExtKt {
    public static final String getPermissionsString(AuthenticationResponse authenticationResponse) {
        Intrinsics.checkNotNullParameter(authenticationResponse, "<this>");
        ArrayList arrayList = new ArrayList();
        List<Integer> list = authenticationResponse.permissionIDs;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String string = StringsKt.trim((CharSequence) String.valueOf((Integer) it.next())).toString();
                if (string.length() > 0) {
                    arrayList.add(string);
                }
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public static final String getFeaturesString(AuthenticationResponse authenticationResponse) {
        ArrayList arrayList;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(authenticationResponse, "<this>");
        List<Integer> list = authenticationResponse.featureIDs;
        if (list != null) {
            List<Integer> list2 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(String.valueOf((Integer) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return (arrayList == null || (strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null)) == null) ? "" : strJoinToString$default;
    }
}
