package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import sdk.pendo.io.events.IdentificationData;

/* JADX INFO: compiled from: TimeCardBadRequestResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002?@Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBo\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\tJ\u001a\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&0(J\u000e\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u001d\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\u000bHÆ\u0003Jn\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u00102J\u0014\u00103\u001a\u00020&2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0006HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004J%\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\b>R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR0\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001fR!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u001c¨\u0006A"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimeCardBadRequestResponse;", "", "type", "", LinkHeader.Parameters.Title, NotificationCompat.CATEGORY_STATUS, "", "traceId", ProductAction.ACTION_DETAIL, "", "errors", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getTitle", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTraceId", "getDetail$annotations", "()V", "getDetail", "()Ljava/util/List;", "getErrors$annotations", "getErrors", "()Ljava/util/Map;", "allMessages", "getAllMessages", "allMessages$delegate", "Lkotlin/Lazy;", "messages", "anyMessage", "", IdentificationData.PREDICATE, "Lkotlin/Function1;", "containsError", "keyword", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimeCardBadRequestResponse;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeCardBadRequestResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimeCardBadRequestResponse$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TimeCardBadRequestResponse.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: allMessages$delegate, reason: from kotlin metadata */
    private final Lazy allMessages;
    private final List<String> detail;
    private final Map<String, List<String>> errors;
    private final Integer status;
    private final String title;
    private final String traceId;
    private final String type;

    public TimeCardBadRequestResponse() {
        this((String) null, (String) null, (Integer) null, (String) null, (List) null, (Map) null, 63, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeCardBadRequestResponse copy$default(TimeCardBadRequestResponse timeCardBadRequestResponse, String str, String str2, Integer num, String str3, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeCardBadRequestResponse.type;
        }
        if ((i & 2) != 0) {
            str2 = timeCardBadRequestResponse.title;
        }
        if ((i & 4) != 0) {
            num = timeCardBadRequestResponse.status;
        }
        if ((i & 8) != 0) {
            str3 = timeCardBadRequestResponse.traceId;
        }
        if ((i & 16) != 0) {
            list = timeCardBadRequestResponse.detail;
        }
        if ((i & 32) != 0) {
            map = timeCardBadRequestResponse.errors;
        }
        List list2 = list;
        Map map2 = map;
        return timeCardBadRequestResponse.copy(str, str2, num, str3, list2, map2);
    }

    @Serializable(with = TimeCardDetailSerializer.class)
    public static /* synthetic */ void getDetail$annotations() {
    }

    @Serializable(with = TimeCardErrorsSerializer.class)
    public static /* synthetic */ void getErrors$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    public final List<String> component5() {
        return this.detail;
    }

    public final Map<String, List<String>> component6() {
        return this.errors;
    }

    public final TimeCardBadRequestResponse copy(String type, String title, Integer status, String traceId, List<String> detail, Map<String, ? extends List<String>> errors) {
        return new TimeCardBadRequestResponse(type, title, status, traceId, detail, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeCardBadRequestResponse)) {
            return false;
        }
        TimeCardBadRequestResponse timeCardBadRequestResponse = (TimeCardBadRequestResponse) other;
        return Intrinsics.areEqual(this.type, timeCardBadRequestResponse.type) && Intrinsics.areEqual(this.title, timeCardBadRequestResponse.title) && Intrinsics.areEqual(this.status, timeCardBadRequestResponse.status) && Intrinsics.areEqual(this.traceId, timeCardBadRequestResponse.traceId) && Intrinsics.areEqual(this.detail, timeCardBadRequestResponse.detail) && Intrinsics.areEqual(this.errors, timeCardBadRequestResponse.errors);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.traceId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.detail;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, List<String>> map = this.errors;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "TimeCardBadRequestResponse(type=" + this.type + ", title=" + this.title + ", status=" + this.status + ", traceId=" + this.traceId + ", detail=" + this.detail + ", errors=" + this.errors + ")";
    }

    public /* synthetic */ TimeCardBadRequestResponse(int i, String str, String str2, Integer num, String str3, List list, Map map, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.type = null;
        } else {
            this.type = str;
        }
        if ((i & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i & 4) == 0) {
            this.status = null;
        } else {
            this.status = num;
        }
        if ((i & 8) == 0) {
            this.traceId = null;
        } else {
            this.traceId = str3;
        }
        if ((i & 16) == 0) {
            this.detail = null;
        } else {
            this.detail = list;
        }
        if ((i & 32) == 0) {
            this.errors = null;
        } else {
            this.errors = map;
        }
        this.allMessages = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimeCardBadRequestResponse$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeCardBadRequestResponse._init_$lambda$0(this.f$0);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimeCardBadRequestResponse(String str, String str2, Integer num, String str3, List<String> list, Map<String, ? extends List<String>> map) {
        this.type = str;
        this.title = str2;
        this.status = num;
        this.traceId = str3;
        this.detail = list;
        this.errors = map;
        this.allMessages = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimeCardBadRequestResponse$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeCardBadRequestResponse.allMessages_delegate$lambda$0(this.f$0);
            }
        });
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeCardBadRequestResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.title != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.status != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.traceId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.traceId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.detail != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, TimeCardDetailSerializer.INSTANCE, self.detail);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.errors == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, TimeCardErrorsSerializer.INSTANCE, self.errors);
    }

    public /* synthetic */ TimeCardBadRequestResponse(String str, String str2, Integer num, String str3, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : list, (i & 32) != 0 ? null : map);
    }

    public final String getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final List<String> getDetail() {
        return this.detail;
    }

    public final Map<String, List<String>> getErrors() {
        return this.errors;
    }

    /* JADX INFO: compiled from: TimeCardBadRequestResponse.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimeCardBadRequestResponse$Companion;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "fromJson", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimeCardBadRequestResponse;", "jsonString", "", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeCardBadRequestResponse> serializer() {
            return TimeCardBadRequestResponse$$serializer.INSTANCE;
        }

        public final TimeCardBadRequestResponse fromJson(String jsonString) {
            Object objM12054constructorimpl;
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Json json = TimeCardBadRequestResponse.json;
                json.getSerializersModule();
                objM12054constructorimpl = Result.m12054constructorimpl((TimeCardBadRequestResponse) json.decodeFromString(TimeCardBadRequestResponse.INSTANCE.serializer(), jsonString));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
            if (thM12057exceptionOrNullimpl != null) {
                TracerKt.getTracerX().traceWarning("Unable to parse timecard error response: " + thM12057exceptionOrNullimpl.getMessage());
            }
            if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
                objM12054constructorimpl = null;
            }
            return (TimeCardBadRequestResponse) objM12054constructorimpl;
        }
    }

    static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setLenient(true);
        return Unit.INSTANCE;
    }

    static final List _init_$lambda$0(TimeCardBadRequestResponse timeCardBadRequestResponse) {
        Collection<List<String>> collectionValues;
        Map<String, List<String>> map = timeCardBadRequestResponse.errors;
        List listFlatten = (map == null || (collectionValues = map.values()) == null) ? null : CollectionsKt.flatten(collectionValues);
        if (listFlatten == null) {
            listFlatten = CollectionsKt.emptyList();
        }
        List list = listFlatten;
        List<String> listEmptyList = timeCardBadRequestResponse.detail;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.plus((Collection) list, (Iterable) listEmptyList);
    }

    static final List allMessages_delegate$lambda$0(TimeCardBadRequestResponse timeCardBadRequestResponse) {
        Collection<List<String>> collectionValues;
        Map<String, List<String>> map = timeCardBadRequestResponse.errors;
        List listFlatten = (map == null || (collectionValues = map.values()) == null) ? null : CollectionsKt.flatten(collectionValues);
        if (listFlatten == null) {
            listFlatten = CollectionsKt.emptyList();
        }
        List list = listFlatten;
        List<String> listEmptyList = timeCardBadRequestResponse.detail;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.plus((Collection) list, (Iterable) listEmptyList);
    }

    private final List<String> getAllMessages() {
        return (List) this.allMessages.getValue();
    }

    public final List<String> messages() {
        return getAllMessages();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean anyMessage(Function1<? super String, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        List<String> listMessages = messages();
        if ((listMessages instanceof Collection) && listMessages.isEmpty()) {
            return false;
        }
        Iterator<T> it = listMessages.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    static final boolean containsError$lambda$0(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains((CharSequence) it, (CharSequence) str, true);
    }

    public final boolean containsError(final String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return anyMessage(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimeCardBadRequestResponse$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeCardBadRequestResponse.containsError$lambda$0(keyword, (String) obj));
            }
        });
    }
}
