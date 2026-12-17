package sdk.pendo.io.l7;

import external.sdk.pendo.io.gson.Gson;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0080\b\u0018\u0000 72\u00020\u0001:\u0001\u000bJ\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002J\t\u0010\u0005\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010 \u001a\u00020\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b!\u0010\u0016R\u001a\u0010%\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016R\u001a\u0010&\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u001a\u0010(\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0014\u001a\u0004\b'\u0010\u0016R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b\u000b\u0010+R\u0016\u00100\u001a\u0004\u0018\u00010-8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0011R\u0011\u00103\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0016R\u0011\u00105\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b\u0018\u00104R\u0011\u00106\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016¨\u00068"}, d2 = {"Lsdk/pendo/io/l7/p;", "", "", "", "j", "toString", "", "hashCode", "other", "", "equals", "a", "Z", "b", "()Z", "enable", "", "Ljava/lang/Long;", "_inactivityDuration", "c", "J", "getKeyframeEventFrequency", "()J", "keyframeEventFrequency", "d", "getKeyframeTimeFrequency", "keyframeTimeFrequency", "Lsdk/pendo/io/l7/o;", "e", "Lsdk/pendo/io/l7/o;", "f", "()Lsdk/pendo/io/l7/o;", "privacyMode", "i", "recordingSizeLimit", "g", "h", "recordingPayloadSendingFrequencyTimeMS", "recordingPayloadSendingFrequencyEvents", "getSessionReplayScanDebouncerDelay", "sessionReplayScanDebouncerDelay", "", "Ljava/util/List;", "()Ljava/util/List;", "blockedSelectors", "Lsdk/pendo/io/l7/k;", "k", "Lsdk/pendo/io/l7/k;", "_networkTransportMode", "l", "_offlineStorageLimit", "inactivityDuration", "()Lsdk/pendo/io/l7/k;", "networkTransportMode", "offlineStorageLimit", "m", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final /* data */ class p {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("enable")
    private final boolean enable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("inactivityDuration")
    private final Long _inactivityDuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("keyframeEventFrequency")
    private final long keyframeEventFrequency;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("keyframeTimeFrequency")
    private final long keyframeTimeFrequency;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("privacyMode")
    private final o privacyMode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("recordingSizeLimit")
    private final long recordingSizeLimit;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("recordingPayloadSendingFrequencyTime")
    private final long recordingPayloadSendingFrequencyTimeMS;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("recordingPayloadSendingFrequencyEvents")
    private final long recordingPayloadSendingFrequencyEvents;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("sessionReplayScanDebouncerDelay")
    private final long sessionReplayScanDebouncerDelay;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("blockedSelectors")
    private final List<String> blockedSelectors;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("networkTransportMode")
    private final k _networkTransportMode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @sdk.pendo.io.b0.c("offlineStorageLimit")
    private final Long _offlineStorageLimit;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"sdk/pendo/io/l7/p$b", "Lsdk/pendo/io/g0/a;", "", "", "", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class b extends sdk.pendo.io.g0.a<Map<String, ? extends Object>> {
        b() {
        }
    }

    public final List<String> a() {
        return this.blockedSelectors;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final long c() {
        Long l = this._inactivityDuration;
        if (l == null) {
            return 1800000L;
        }
        if (l.longValue() <= 0) {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 1800000L;
    }

    public final k d() {
        k kVar = this._networkTransportMode;
        return kVar == null ? k.WIFI_AND_CELLULAR : kVar;
    }

    public final long e() {
        Long l = this._offlineStorageLimit;
        if (l != null) {
            return l.longValue();
        }
        return 262144000L;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof p)) {
            return false;
        }
        p pVar = (p) other;
        return this.enable == pVar.enable && Intrinsics.areEqual(this._inactivityDuration, pVar._inactivityDuration) && this.keyframeEventFrequency == pVar.keyframeEventFrequency && this.keyframeTimeFrequency == pVar.keyframeTimeFrequency && this.privacyMode == pVar.privacyMode && this.recordingSizeLimit == pVar.recordingSizeLimit && this.recordingPayloadSendingFrequencyTimeMS == pVar.recordingPayloadSendingFrequencyTimeMS && this.recordingPayloadSendingFrequencyEvents == pVar.recordingPayloadSendingFrequencyEvents && this.sessionReplayScanDebouncerDelay == pVar.sessionReplayScanDebouncerDelay && Intrinsics.areEqual(this.blockedSelectors, pVar.blockedSelectors) && this._networkTransportMode == pVar._networkTransportMode && Intrinsics.areEqual(this._offlineStorageLimit, pVar._offlineStorageLimit);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final o getPrivacyMode() {
        return this.privacyMode;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getRecordingPayloadSendingFrequencyEvents() {
        return this.recordingPayloadSendingFrequencyEvents;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getRecordingPayloadSendingFrequencyTimeMS() {
        return this.recordingPayloadSendingFrequencyTimeMS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    public int hashCode() {
        boolean z = this.enable;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Long l = this._inactivityDuration;
        int iHashCode = (((((((((((((((((i + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.keyframeEventFrequency)) * 31) + Long.hashCode(this.keyframeTimeFrequency)) * 31) + this.privacyMode.hashCode()) * 31) + Long.hashCode(this.recordingSizeLimit)) * 31) + Long.hashCode(this.recordingPayloadSendingFrequencyTimeMS)) * 31) + Long.hashCode(this.recordingPayloadSendingFrequencyEvents)) * 31) + Long.hashCode(this.sessionReplayScanDebouncerDelay)) * 31) + this.blockedSelectors.hashCode()) * 31;
        k kVar = this._networkTransportMode;
        int iHashCode2 = (iHashCode + (kVar == null ? 0 : kVar.hashCode())) * 31;
        Long l2 = this._offlineStorageLimit;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getRecordingSizeLimit() {
        return this.recordingSizeLimit;
    }

    public final Map<String, Object> j() {
        Gson gson = new Gson();
        Object objA = gson.a(gson.a(this), new b().b());
        Intrinsics.checkNotNullExpressionValue(objA, "fromJson(...)");
        return (Map) objA;
    }

    public String toString() {
        return "RecordingConfigurations(enable=" + this.enable + ", _inactivityDuration=" + this._inactivityDuration + ", keyframeEventFrequency=" + this.keyframeEventFrequency + ", keyframeTimeFrequency=" + this.keyframeTimeFrequency + ", privacyMode=" + this.privacyMode + ", recordingSizeLimit=" + this.recordingSizeLimit + ", recordingPayloadSendingFrequencyTimeMS=" + this.recordingPayloadSendingFrequencyTimeMS + ", recordingPayloadSendingFrequencyEvents=" + this.recordingPayloadSendingFrequencyEvents + ", sessionReplayScanDebouncerDelay=" + this.sessionReplayScanDebouncerDelay + ", blockedSelectors=" + this.blockedSelectors + ", _networkTransportMode=" + this._networkTransportMode + ", _offlineStorageLimit=" + this._offlineStorageLimit + ")";
    }
}
