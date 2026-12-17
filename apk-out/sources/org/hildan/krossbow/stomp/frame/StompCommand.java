package org.hildan.krossbow.stomp.frame;

import com.google.firebase.perf.FirebasePerformance;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StompCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\u0081\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB\u001b\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001c"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompCommand;", "", "text", "", "supportsHeaderEscapes", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getText$FrameworkStompClient", "()Ljava/lang/String;", "getSupportsHeaderEscapes$FrameworkStompClient", "()Z", "STOMP", FirebasePerformance.HttpMethod.CONNECT, "CONNECTED", "SEND", "SUBSCRIBE", "UNSUBSCRIBE", "ACK", "NACK", "BEGIN", "COMMIT", "ABORT", "DISCONNECT", "MESSAGE", "RECEIPT", "ERROR", "Companion", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum StompCommand {
    STOMP("STOMP", false, 2, null),
    CONNECT(FirebasePerformance.HttpMethod.CONNECT, false),
    CONNECTED("CONNECTED", false),
    SEND("SEND", false, 2, null),
    SUBSCRIBE("SUBSCRIBE", false, 2, null),
    UNSUBSCRIBE("UNSUBSCRIBE", false, 2, null),
    ACK("ACK", false, 2, null),
    NACK("NACK", false, 2, null),
    BEGIN("BEGIN", false, 2, null),
    COMMIT("COMMIT", false, 2, null),
    ABORT("ABORT", false, 2, null),
    DISCONNECT("DISCONNECT", false, 2, null),
    MESSAGE("MESSAGE", false, 2, null),
    RECEIPT("RECEIPT", false, 2, null),
    ERROR("ERROR", false, 2, null);

    private static final Map<String, StompCommand> valuesByText;
    private final boolean supportsHeaderEscapes;
    private final String text;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<StompCommand> getEntries() {
        return $ENTRIES;
    }

    StompCommand(String str, boolean z) {
        this.text = str;
        this.supportsHeaderEscapes = z;
    }

    /* synthetic */ StompCommand(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: renamed from: getText$FrameworkStompClient, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: getSupportsHeaderEscapes$FrameworkStompClient, reason: from getter */
    public final boolean getSupportsHeaderEscapes() {
        return this.supportsHeaderEscapes;
    }

    static {
        StompCommand[] stompCommandArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(stompCommandArrValues.length), 16));
        for (StompCommand stompCommand : stompCommandArrValues) {
            linkedHashMap.put(stompCommand.text, stompCommand);
        }
        valuesByText = linkedHashMap;
    }

    /* JADX INFO: compiled from: StompCommand.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\nR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompCommand$Companion;", "", "<init>", "()V", "valuesByText", "", "", "Lorg/hildan/krossbow/stomp/frame/StompCommand;", "parse", "text", "parse$FrameworkStompClient", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StompCommand parse$FrameworkStompClient(String text) throws InvalidStompCommandException {
            Intrinsics.checkNotNullParameter(text, "text");
            StompCommand stompCommand = (StompCommand) StompCommand.valuesByText.get(text);
            if (stompCommand != null) {
                return stompCommand;
            }
            throw new InvalidStompCommandException(text);
        }
    }
}
