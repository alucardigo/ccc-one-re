package org.hildan.krossbow.stomp.headers;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: AckMode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/AckMode;", "", "headerValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getHeaderValue", "()Ljava/lang/String;", "AUTO", "CLIENT", "CLIENT_INDIVIDUAL", "Companion", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AckMode {
    AUTO(DebugKt.DEBUG_PROPERTY_VALUE_AUTO),
    CLIENT("client"),
    CLIENT_INDIVIDUAL("client-individual");

    private static final Map<String, AckMode> valuesByText;
    private final String headerValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<AckMode> getEntries() {
        return $ENTRIES;
    }

    AckMode(String str) {
        this.headerValue = str;
    }

    public final String getHeaderValue() {
        return this.headerValue;
    }

    static {
        AckMode[] ackModeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(ackModeArrValues.length), 16));
        for (AckMode ackMode : ackModeArrValues) {
            linkedHashMap.put(ackMode.headerValue, ackMode);
        }
        valuesByText = linkedHashMap;
    }

    /* JADX INFO: compiled from: AckMode.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/AckMode$Companion;", "", "<init>", "()V", "valuesByText", "", "", "Lorg/hildan/krossbow/stomp/headers/AckMode;", "fromHeader", "text", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AckMode fromHeader(String text) throws InvalidAckHeaderException {
            Intrinsics.checkNotNullParameter(text, "text");
            AckMode ackMode = (AckMode) AckMode.valuesByText.get(text);
            if (ackMode != null) {
                return ackMode;
            }
            throw new InvalidAckHeaderException(text);
        }
    }
}
