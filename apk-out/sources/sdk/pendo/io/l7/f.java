package sdk.pendo.io.l7;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u001a\u001a\u00020\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018¨\u0006\u001f"}, d2 = {"Lsdk/pendo/io/l7/f;", "Lsdk/pendo/io/l7/z;", "Lorg/json/JSONObject;", "b", "a", "Lorg/json/JSONArray;", "previousChildNodesJsonArray", "c", "Lorg/json/JSONArray;", "childNodes", "Lsdk/pendo/io/l7/v;", "d", "Lsdk/pendo/io/l7/v;", "f", "()Lsdk/pendo/io/l7/v;", "displayData", "", "e", "Z", "getForceKeyframe", "()Z", "forceKeyframe", "", "J", "()J", "activityAtMs", "timestamp", "", "retroactiveScreenId", "<init>", "(JLjava/lang/String;Lorg/json/JSONArray;Lsdk/pendo/io/l7/v;ZJ)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class f extends z {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final JSONArray childNodes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final v displayData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean forceKeyframe;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long activityAtMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j, String retroactiveScreenId, JSONArray childNodes, v displayData, boolean z, long j2) {
        super(j, retroactiveScreenId);
        Intrinsics.checkNotNullParameter(retroactiveScreenId, "retroactiveScreenId");
        Intrinsics.checkNotNullParameter(childNodes, "childNodes");
        Intrinsics.checkNotNullParameter(displayData, "displayData");
        this.childNodes = childNodes;
        this.displayData = displayData;
        this.forceKeyframe = z;
        this.activityAtMs = j2;
    }

    public final JSONArray a(JSONArray previousChildNodesJsonArray) throws JSONException {
        if (this.forceKeyframe) {
            return this.childNodes;
        }
        if (previousChildNodesJsonArray != null && this.childNodes.length() == previousChildNodesJsonArray.length()) {
            int length = this.childNodes.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(this.childNodes.getJSONObject(i).toString(), previousChildNodesJsonArray.getJSONObject(i).toString())) {
                }
            }
            return null;
        }
        return this.childNodes;
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, new JSONObject());
        jSONObject.put("timestamp", getTimestamp());
        jSONObject.put("type", c0.FULL_SNAPSHOT.getValue());
        return jSONObject;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getActivityAtMs() {
        return this.activityAtMs;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final v getDisplayData() {
        return this.displayData;
    }

    public /* synthetic */ f(long j, String str, JSONArray jSONArray, v vVar, boolean z, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, jSONArray, vVar, (i & 16) != 0 ? false : z, (i & 32) != 0 ? 0L : j2);
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject a() {
        long timestamp = getTimestamp();
        int value = c0.FULL_SNAPSHOT.getValue();
        int topInset = this.displayData.getTopInset();
        int leftInset = this.displayData.getLeftInset();
        int value2 = l.DOCUMENT.getValue();
        int value3 = l.DOCUMENT_TYPE.getValue();
        l lVar = l.ELEMENT;
        return new JSONObject("{     \"timestamp\": " + timestamp + ",\n    \"type\": " + value + ",\n    \"data\": {\n      \"initialOffset\": {\n        \"top\": " + topInset + ",\n        \"left\": " + leftInset + "\n      },\n      \"node\": {\n        \"type\": " + value2 + ",\n        \"id\": 1,\n        \"childNodes\": [\n          {\n            \"type\": " + value3 + ",\n            \"id\": 2,\n            \"name\": \"html\"\n          },\n          {\n            \"type\": " + lVar.getValue() + ",\n            \"id\": 3,\n            \"tagName\": \"html\",\n            \"attributes\": {},\n            \"childNodes\": [\n              {\n                \"id\": 100,\n                \"type\": " + lVar.getValue() + ",\n                \"tagName\": \"body\",\n                \"attributes\": {},\n                \"childNodes\": " + this.childNodes + "              }\n            ]\n          }\n        ]\n      }\n    }\n}");
    }
}
