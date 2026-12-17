package sdk.pendo.io.f6;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.JWTSessionData;
import sdk.pendo.io.models.SessionData;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0006H\u0016R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012\"\u0004\b\u0013\u0010\u0014R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\f\u0010\u0012\"\u0004\b\u0016\u0010\u0014R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0019\u0010\u0014¨\u0006\u001d"}, d2 = {"Lsdk/pendo/io/f6/g;", "Lsdk/pendo/io/f6/h;", "Lorg/json/JSONObject;", "dataJson", "Lsdk/pendo/io/models/SessionData;", "sessionData", "", "shouldSendVisitorData", "shouldSendAccountData", "", "a", "wasSent", "b", "finishedSendingPersistedAnalytics", "c", "shouldSendDeviceInfo", "Lsdk/pendo/io/j4/a;", "Lsdk/pendo/io/j4/a;", "()Lsdk/pendo/io/j4/a;", "setFinishedSendingPersistedAnalytics", "(Lsdk/pendo/io/j4/a;)V", "isFinishedSendingPersistedAnalytics", "setVisitorDataSent", "visitorDataSent", "d", "setAccountDataSent", "accountDataSent", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class g implements h {
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static sdk.pendo.io.j4.a<Boolean> isFinishedSendingPersistedAnalytics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static sdk.pendo.io.j4.a<Boolean> visitorDataSent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static sdk.pendo.io.j4.a<Boolean> accountDataSent;

    static {
        Boolean bool = Boolean.FALSE;
        sdk.pendo.io.j4.a<Boolean> aVarB = sdk.pendo.io.j4.a.b(bool);
        Intrinsics.checkNotNullExpressionValue(aVarB, "createDefault(...)");
        isFinishedSendingPersistedAnalytics = aVarB;
        sdk.pendo.io.j4.a<Boolean> aVarB2 = sdk.pendo.io.j4.a.b(bool);
        Intrinsics.checkNotNullExpressionValue(aVarB2, "createDefault(...)");
        visitorDataSent = aVarB2;
        sdk.pendo.io.j4.a<Boolean> aVarB3 = sdk.pendo.io.j4.a.b(bool);
        Intrinsics.checkNotNullExpressionValue(aVarB3, "createDefault(...)");
        accountDataSent = aVarB3;
    }

    private g() {
    }

    public final sdk.pendo.io.j4.a<Boolean> a() {
        return accountDataSent;
    }

    public final sdk.pendo.io.j4.a<Boolean> b() {
        return visitorDataSent;
    }

    public final sdk.pendo.io.j4.a<Boolean> c() {
        return isFinishedSendingPersistedAnalytics;
    }

    private final void a(JSONObject dataJson, SessionData sessionData, boolean shouldSendVisitorData, boolean shouldSendAccountData) throws JSONException {
        Map<String, Object> mapVerifyFields$pendoIO_release;
        Map<String, Object> mapVerifyFields$pendoIO_release2;
        SessionData sessionDataRemoveDuplicatesKeepingOriginalKeys = sessionData.removeDuplicatesKeepingOriginalKeys();
        if (shouldSendVisitorData && (mapVerifyFields$pendoIO_release2 = SessionData.INSTANCE.verifyFields$pendoIO_release(sessionDataRemoveDuplicatesKeepingOriginalKeys.getVisitorData())) != null && !mapVerifyFields$pendoIO_release2.isEmpty()) {
            dataJson.put("userAttr", new JSONObject(mapVerifyFields$pendoIO_release2));
        }
        if (!shouldSendAccountData || (mapVerifyFields$pendoIO_release = SessionData.INSTANCE.verifyFields$pendoIO_release(sessionDataRemoveDuplicatesKeepingOriginalKeys.getAccountData())) == null || mapVerifyFields$pendoIO_release.isEmpty()) {
            return;
        }
        dataJson.put("accountAttr", new JSONObject(mapVerifyFields$pendoIO_release));
    }

    @Override // sdk.pendo.io.f6.h
    public void b(boolean wasSent) {
        visitorDataSent.onNext(Boolean.valueOf(wasSent));
    }

    public void c(boolean finishedSendingPersistedAnalytics) {
        isFinishedSendingPersistedAnalytics.onNext(Boolean.valueOf(finishedSendingPersistedAnalytics));
    }

    @Override // sdk.pendo.io.f6.h
    public void a(SessionData sessionData) {
        h.a.a(this, sessionData);
    }

    @Override // sdk.pendo.io.f6.h
    public void a(SessionData sessionData, boolean shouldSendDeviceInfo) {
        if (sessionData == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (shouldSendDeviceInfo) {
                JSONObject jSONObject2 = new JSONObject();
                sdk.pendo.io.a6.b.INSTANCE.a().a(jSONObject2);
                JSONObject jSONObject3 = jSONObject2.getJSONObject("device_info");
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                jSONObject.put("deviceInfo", jSONObject3);
            }
            boolean z = true;
            boolean z2 = sessionData.getVisitorData() != null;
            if (sessionData.getAccountData() == null) {
                z = false;
            }
            if (sessionData instanceof JWTSessionData) {
                jSONObject.put("jwt", ((JWTSessionData) sessionData).getJwt());
                jSONObject.put("signingKeyName", ((JWTSessionData) sessionData).getSigningKeyName());
            } else {
                a(jSONObject, sessionData, z2, z);
            }
            a.e().a(sessionData, jSONObject, z, z2);
        } catch (JSONException e) {
            PendoLogger.e("SetupManager", "sendVisitorAndAccountData", e);
        }
    }

    @Override // sdk.pendo.io.f6.h
    public void a(boolean wasSent) {
        accountDataSent.onNext(Boolean.valueOf(wasSent));
    }
}
