package org.hildan.krossbow.stomp.heartbeats;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.config.HeartBeat;

/* JADX INFO: compiled from: HeartBeats.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0016\u0010\u0004\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u001f\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\n\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, d2 = {"NO_HEART_BEATS", "Lorg/hildan/krossbow/stomp/config/HeartBeat;", "getNO_HEART_BEATS", "()Lorg/hildan/krossbow/stomp/config/HeartBeat;", "negotiated", "serverHeartBeats", "computeNegotiatedPeriod", "", "clientPeriod", "serverPeriod", "(ILjava/lang/Integer;)I", "FrameworkStompClient"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class HeartBeatsKt {
    private static final HeartBeat NO_HEART_BEATS = new HeartBeat(0, 0);

    public static final HeartBeat getNO_HEART_BEATS() {
        return NO_HEART_BEATS;
    }

    public static final HeartBeat negotiated(HeartBeat heartBeat, HeartBeat heartBeat2) {
        Intrinsics.checkNotNullParameter(heartBeat, "<this>");
        return new HeartBeat(computeNegotiatedPeriod(heartBeat.getMinSendPeriodMillis(), heartBeat2 != null ? Integer.valueOf(heartBeat2.getExpectedPeriodMillis()) : null), computeNegotiatedPeriod(heartBeat.getExpectedPeriodMillis(), heartBeat2 != null ? Integer.valueOf(heartBeat2.getMinSendPeriodMillis()) : null));
    }

    private static final int computeNegotiatedPeriod(int i, Integer num) {
        if (num == null || num.intValue() == 0 || i == 0) {
            return 0;
        }
        return Math.max(i, num.intValue());
    }
}
