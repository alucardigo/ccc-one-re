package com.cccis.cccone.services.notification;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: Notifications.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/services/notification/InvoiceScanNotification;", "Lcom/cccis/cccone/services/notification/Notification;", "invoiceExtractId", "", "result", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "userName", "id", "source", "createdDateTimeUTC", "modifiedDateTimeUTC", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInvoiceExtractId", "()J", "getResult", "()Ljava/lang/String;", "getErrorMessage", "getUserName", "getId", "getSource", "getCreatedDateTimeUTC", "getModifiedDateTimeUTC", "isSuccess", "", "()Z", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceScanNotification extends Notification {
    private final String createdDateTimeUTC;
    private final String errorMessage;
    private final String id;
    private final long invoiceExtractId;
    private final String modifiedDateTimeUTC;
    private final String result;
    private final String source;
    private final String userName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvoiceScanNotification(long j, String result, String str, String str2, String str3, String str4, String str5, String str6) {
        super(false, 1, null);
        Intrinsics.checkNotNullParameter(result, "result");
        this.invoiceExtractId = j;
        this.result = result;
        this.errorMessage = str;
        this.userName = str2;
        this.id = str3;
        this.source = str4;
        this.createdDateTimeUTC = str5;
        this.modifiedDateTimeUTC = str6;
    }

    public /* synthetic */ InvoiceScanNotification(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
    }

    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    public final String getResult() {
        return this.result;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getCreatedDateTimeUTC() {
        return this.createdDateTimeUTC;
    }

    public final String getModifiedDateTimeUTC() {
        return this.modifiedDateTimeUTC;
    }

    public final boolean isSuccess() {
        String lowerCase = this.result.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, FirebaseAnalytics.Param.SUCCESS);
    }

    /* JADX INFO: compiled from: Notifications.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/notification/InvoiceScanNotification$Companion;", "", "<init>", "()V", "from", "Lcom/cccis/cccone/services/notification/InvoiceScanNotification;", "bundle", "Landroid/os/Bundle;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvoiceScanNotification from(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Set<String> setKeySet = bundle.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            Set<String> set = setKeySet;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
            for (Object obj : set) {
                linkedHashMap.put(obj, bundle.get((String) obj));
            }
            return from(linkedHashMap);
        }

        public final InvoiceScanNotification from(Map<?, ?> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Object obj = data.get("invoiceExtractId");
            String str = obj instanceof String ? (String) obj : null;
            Long longOrNull = str != null ? StringsKt.toLongOrNull(str) : null;
            Object obj2 = data.get("result");
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (longOrNull == null || str2 == null) {
                return null;
            }
            Object obj3 = data.get(AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE);
            String str3 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = data.get("userName");
            String str4 = obj4 instanceof String ? (String) obj4 : null;
            Object obj5 = data.get("id");
            String str5 = obj5 instanceof String ? (String) obj5 : null;
            Object obj6 = data.get("source");
            String str6 = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = data.get("createdDateTimeUTC");
            String str7 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = data.get("modifiedDateTimeUTC");
            return new InvoiceScanNotification(longOrNull.longValue(), str2, str3, str4, str5, str6, str7, obj8 instanceof String ? (String) obj8 : null);
        }
    }
}
