package com.cccis.framework.core.common.serialization;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.ZonedDateTime;
import org.threeten.bp.format.DateTimeFormatter;
import org.threeten.bp.format.DateTimeParseException;

/* JADX INFO: compiled from: ZonedDateTimeSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J$\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/framework/core/common/serialization/ZonedDateTimeSerializer;", "Lcom/google/gson/JsonDeserializer;", "Lorg/threeten/bp/ZonedDateTime;", "Lcom/google/gson/JsonSerializer;", "<init>", "()V", "deserialize", "jsonElement", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "serializeFormat", "", "serializeFormatter", "Lorg/threeten/bp/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "serialize", "src", "typeOfSrc", "Lcom/google/gson/JsonSerializationContext;", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ZonedDateTimeSerializer implements JsonDeserializer<ZonedDateTime>, com.google.gson.JsonSerializer<ZonedDateTime> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> dateFormats;
    private static final List<DateTimeFormatter> dateFormattersMutable;
    private final String serializeFormat = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSZZZZZ";
    private final DateTimeFormatter serializeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSSZZZZZ");

    /* JADX INFO: compiled from: ZonedDateTimeSerializer.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/common/serialization/ZonedDateTimeSerializer$Companion;", "", "<init>", "()V", "dateFormats", "", "", "dateFormattersMutable", "", "Lorg/threeten/bp/format/DateTimeFormatter;", "dateFormatters", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<DateTimeFormatter> dateFormatters() {
            return ZonedDateTimeSerializer.dateFormattersMutable;
        }
    }

    static {
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"yyyy-MM-dd'T'HH:mm:ssVV", "yyyy-MM-dd'T'HH:mm:ssz", "yyyy-MM-dd'T'HH:mm:ssZ", "yyyy-MM-dd'T'HH:mm:ssX", "yyyy-MM-dd'T'HH:mm:ssx", "yyyy-MM-dd'T'HH:mm:ss'Z'"});
        dateFormats = listListOf;
        dateFormattersMutable = new ArrayList();
        for (String str : listListOf) {
            List<DateTimeFormatter> list = dateFormattersMutable;
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(str);
            Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
            list.add(dateTimeFormatterOfPattern);
        }
    }

    @Override // com.google.gson.JsonDeserializer
    public ZonedDateTime deserialize(JsonElement jsonElement, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(jsonElement, "jsonElement");
        String asString = jsonElement.getAsString();
        Iterator<DateTimeFormatter> it = INSTANCE.dateFormatters().iterator();
        while (it.hasNext()) {
            try {
                ZonedDateTime zonedDateTime = ZonedDateTime.parse(asString, it.next());
                Intrinsics.checkNotNullExpressionValue(zonedDateTime, "parse(...)");
                return zonedDateTime;
            } catch (DateTimeParseException unused) {
            }
        }
        throw new JsonParseException("ZonedDateTimeSerializer unparseable date <" + asString + ">");
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(ZonedDateTime src, Type typeOfSrc, JsonSerializationContext context) {
        Intrinsics.checkNotNullParameter(src, "src");
        return new JsonPrimitive(this.serializeFormatter.format(src));
    }
}
