package sdk.pendo.io.l7;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u001a\u0010\u0013\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0019"}, d2 = {"Lsdk/pendo/io/l7/i;", "Lsdk/pendo/io/l7/z;", "Lorg/json/JSONObject;", "b", "a", "", "c", "I", "type", "", "d", "F", "x", "e", "y", "", "f", "J", "()J", "activityAtMs", "timestamp", "", "retroactiveScreenId", "<init>", "(JLjava/lang/String;IFFJ)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class i extends z {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float x;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float y;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long activityAtMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j, String retroactiveScreenId, int i, float f, float f2, long j2) {
        super(j, retroactiveScreenId);
        Intrinsics.checkNotNullParameter(retroactiveScreenId, "retroactiveScreenId");
        this.type = i;
        this.x = f;
        this.y = f2;
        this.activityAtMs = j2;
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("source", b0.MOUSE_INTERACTION.getValue());
        jSONObject2.put("id", 100);
        jSONObject2.put("pointerType", a0.TOUCH.getValue());
        jSONObject2.put("type", this.type);
        jSONObject2.put("x", Float.valueOf(this.x));
        jSONObject2.put("y", Float.valueOf(this.y));
        jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONObject2);
        jSONObject.put("timestamp", getTimestamp());
        jSONObject.put("type", c0.INCREMENTAL_SNAPSHOT.getValue());
        return jSONObject;
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject b() {
        return a();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getActivityAtMs() {
        return this.activityAtMs;
    }
}
