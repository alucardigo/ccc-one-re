package sdk.pendo.io.l7;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/l7/j;", "Lsdk/pendo/io/l7/z;", "Lorg/json/JSONObject;", "b", "a", "Lsdk/pendo/io/l7/v;", "c", "Lsdk/pendo/io/l7/v;", "displayData", "", "timestamp", "", "retroactiveScreenId", "<init>", "(JLjava/lang/String;Lsdk/pendo/io/l7/v;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class j extends z {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final v displayData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j, String retroactiveScreenId, v displayData) {
        super(j, retroactiveScreenId);
        Intrinsics.checkNotNullParameter(retroactiveScreenId, "retroactiveScreenId");
        Intrinsics.checkNotNullParameter(displayData, "displayData");
        this.displayData = displayData;
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("href", getRetroactiveScreenId());
        jSONObject2.put("width", this.displayData.getWidth());
        jSONObject2.put("height", this.displayData.getHeight());
        jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, jSONObject2);
        jSONObject.put("timestamp", getTimestamp());
        jSONObject.put("type", c0.META_DATA.getValue());
        return jSONObject;
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject b() {
        return a();
    }
}
