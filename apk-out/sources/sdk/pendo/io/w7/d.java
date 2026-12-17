package sdk.pendo.io.w7;

import android.os.Build;
import android.text.TextUtils;
import external.sdk.pendo.io.gson.JsonParser;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import sdk.pendo.io.PendoInternal;
import sdk.pendo.io.actions.GuidesActionsManager;
import sdk.pendo.io.actions.GuidesManager;
import sdk.pendo.io.actions.PendoCommandAction;
import sdk.pendo.io.actions.VisualGuideBase;
import sdk.pendo.io.analytics.data.IdentifyData;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.GuideModel;
import sdk.pendo.io.models.StepContentModel;
import sdk.pendo.io.network.interfaces.GetAuthToken;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;
import sdk.pendo.io.utilities.script.PendoNativeBridge;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    private static JSONObject a;

    static String a(Throwable th) {
        String message = th.getMessage();
        if (message != null && message.length() > 256) {
            String name = th.getClass().getName();
            if (!name.startsWith("sdk.pendo.io") && !name.startsWith("external.sdk.pendo.io")) {
                return message.substring(0, 256) + "... [truncated]";
            }
        }
        return message;
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("\\u0000", "");
    }

    public static void c() throws JSONException {
        if (sdk.pendo.io.o6.a.d().g()) {
            PendoLogger.d("Device is in Capture/Test/Preview mode, no need to send AppSessionStart", new Object[0]);
            sdk.pendo.io.f6.g.a.c(true);
        } else {
            sdk.pendo.io.r5.j.e().d().onNext(new sdk.pendo.io.r5.i().a(System.currentTimeMillis()).a(sdk.pendo.io.r5.e.APP_SESSION_START).d(PendoInternal.G()).a(PendoInternal.l()).c(PendoNativeBridge.getOrientation()).a());
        }
    }

    public static void d() {
        if (sdk.pendo.io.o6.a.d().g()) {
            PendoLogger.d("Device is in Capture/Test/Preview mode, no need to send Identify event", new Object[0]);
            return;
        }
        try {
            IdentifyData identifyData = PendoInternal.A().getIdentifyData();
            if (identifyData == null) {
                return;
            }
            sdk.pendo.io.r5.j.e().d().onNext(identifyData.b());
        } catch (Exception e) {
            PendoLogger.w(e, "Error creating identify data", new Object[0]);
        }
    }

    private static JSONObject a(sdk.pendo.io.r5.e eVar, sdk.pendo.io.r5.h.b bVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("event", eVar.b());
            jSONObject2.put("device_time", System.currentTimeMillis());
            if (bVar != null) {
                jSONObject2.put("reason", bVar.b());
            }
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
            return jSONObject2;
        } catch (Exception e) {
            PendoLogger.e("Error while generating / sending error event: " + e.getMessage(), new Object[0]);
            return jSONObject2;
        }
    }

    public static void b() throws JSONException {
        if (sdk.pendo.io.w6.a.a.f()) {
            sdk.pendo.io.r5.j.e().d().onNext(new sdk.pendo.io.r5.i().a(sdk.pendo.io.r5.e.APP_OFFLINE_LIMIT_REACHED).a(System.currentTimeMillis()).d(PendoInternal.G()).a(PendoInternal.l()).a());
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strB = b(str);
        if (!strB.startsWith("}|{")) {
            int iIndexOf = strB.indexOf("}|{");
            if (iIndexOf == -1) {
                return "";
            }
            strB = strB.substring(iIndexOf);
        }
        String str2 = strB;
        if (str2.length() <= 3) {
            return "";
        }
        int iLastIndexOf = str2.lastIndexOf("}|{");
        boolean zJ = false;
        if (str2.endsWith("}")) {
            try {
                zJ = JsonParser.a(str2.substring(iLastIndexOf + 3)).j();
            } catch (sdk.pendo.io.a0.q e) {
                PendoLogger.w(e, "Cannot parse trailing object", new Object[0]);
            }
        }
        boolean z = zJ;
        return (iLastIndexOf != 0 || z) ? a(str2, 3, iLastIndexOf, "}|{", ",", z) : "";
    }

    private static synchronized JSONObject a() {
        if (a == null) {
            JSONObject jSONObject = new JSONObject();
            a = jSONObject;
            try {
                jSONObject.put("SDK", Build.VERSION.RELEASE);
                a.put("OsSdkVersion", String.valueOf(Build.VERSION.SDK_INT));
                a.put("Brand", Build.BRAND);
                a.put("Manufacturer", Build.MANUFACTURER);
                a.put("Model", Build.MODEL);
                a.put("Board", Build.BOARD);
                a.put("Bootloader", Build.BOOTLOADER);
                a.put("DeviceProductName", Build.PRODUCT);
                a.put("IndustrialDesignName", Build.DEVICE);
            } catch (JSONException unused) {
                a = null;
            }
        }
        return a;
    }

    public static void b(String str, String str2) {
        StepContentModel stepContentModel;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            GuideModel guide = GuidesManager.INSTANCE.getGuide(str);
            if (guide != null && (stepContentModel = guide.getStepContentModel(0)) != null) {
                jSONObject2.put(VisualGuideBase.GUIDE_STEP_ID_PARAMETER_NAME, stepContentModel.getGuideStepId());
            }
            jSONObject2.put("orientation", m.g()).put("language", u0.b()).put("guideId", str).put(PendoCommandAction.PendoCommandGlobalAction.SendPendoGenericAnalyticsConsts.DISMISSED_REASON, sdk.pendo.io.r5.h.a.APP_TERMINATION.b());
            jSONObject.put("props", jSONObject2).put("guideId", str).put("displayDuration", str2).put("type", sdk.pendo.io.r5.e.GUIDE_DISMISSED.b());
        } catch (JSONException e) {
            PendoLogger.e(e, "Can't generate additional info json", new Object[0]);
        }
        sdk.pendo.io.r5.j.f().a(sdk.pendo.io.r5.e.GUIDE_DISMISSED, jSONObject, null);
    }

    public static boolean a(String str) {
        String strB = b(str);
        if (!TextUtils.isEmpty(strB) && strB.endsWith("}")) {
            try {
                return JsonParser.a(strB).j();
            } catch (sdk.pendo.io.a0.q e) {
                PendoLogger.w(e, "Cannot parse trailing object", new Object[0]);
            }
        }
        return false;
    }

    public static void b(JSONObject jSONObject) {
        sdk.pendo.io.w6.a.a.a(jSONObject, (JSONObject) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(String str, String str2, GetAuthToken.GetAuthTokenResponse getAuthTokenResponse) throws JSONException {
        long jW = PendoInternal.w();
        if (jW <= 0) {
            jW = System.currentTimeMillis();
        }
        sdk.pendo.io.r5.j.e().d().onNext(new sdk.pendo.io.r5.i().a(jW + 1).a(sdk.pendo.io.r5.e.APP_SESSION_END).d(str).a(str2).c(PendoNativeBridge.getOrientation()).a());
        sdk.pendo.io.f6.g.a.c(true);
    }

    public static void a(boolean z) {
        if (sdk.pendo.io.w6.a.a.f()) {
            sdk.pendo.io.r5.j.e().d().onNext(new sdk.pendo.io.r5.i().a(z ? sdk.pendo.io.r5.e.APP_ONLINE : sdk.pendo.io.r5.e.APP_OFFLINE).a(System.currentTimeMillis()).d(PendoInternal.G()).a(PendoInternal.l()).a());
        }
    }

    public static void a(sdk.pendo.io.w6.b.c cVar) {
        if (sdk.pendo.io.w6.a.a.f()) {
            sdk.pendo.io.r5.j.e().d().onNext(new sdk.pendo.io.r5.i().a(cVar.event).a(System.currentTimeMillis()).d(PendoInternal.G()).a(PendoInternal.l()).c(PendoNativeBridge.getOrientation()).a());
        }
    }

    public static void a(final String str, final String str2) {
        if (sdk.pendo.io.o6.a.d().g() || str == null) {
            return;
        }
        sdk.pendo.io.network.interfaces.a.c().a(sdk.pendo.io.i4.a.d()).f().a(sdk.pendo.io.t6.c.a(new sdk.pendo.io.q3.e() { // from class: sdk.pendo.io.w7.d$$ExternalSyntheticLambda0
            @Override // sdk.pendo.io.q3.e
            public final void accept(Object obj) throws JSONException {
                d.a(str, str2, (GetAuthToken.GetAuthTokenResponse) obj);
            }
        }, "Observer for sending app session ended"));
    }

    public static void a(sdk.pendo.io.r5.h.b bVar, String str, Object... objArr) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, str);
            if (objArr != null && objArr.length > 0) {
                jSONObject.put("errorInfo", objArr[0].toString());
            }
            a(bVar, jSONObject);
        } catch (Exception e) {
            PendoLogger.e(e, e.getMessage(), new Object[0]);
        }
    }

    public static void a(sdk.pendo.io.r5.h.b bVar, JSONObject jSONObject) {
        sdk.pendo.io.f6.a.e().b(a(sdk.pendo.io.r5.e.SDK_ERROR, bVar, jSONObject).toString());
    }

    public static void a(String str, List<String> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i));
                if (i != list.size() - 1) {
                    sb.append(",");
                }
            }
            jSONObject.put("guideId", str);
            jSONObject.put("device_time", System.currentTimeMillis());
            jSONObject.put("reason", sdk.pendo.io.r5.h.b.ERROR_REASON_IMAGE);
            jSONObject.put("sourcesList", sb.toString());
            sdk.pendo.io.f6.a.e().b(jSONObject.toString());
        } catch (Exception e) {
            PendoLogger.e("Error while generating / sending error event: " + e.getMessage(), new Object[0]);
        }
    }

    public static void a(Throwable th, String str) {
        a(th, str, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:3:0x000b, B:8:0x001e, B:10:0x0024, B:11:0x0034, B:17:0x005f, B:19:0x0069, B:20:0x006e, B:22:0x0074, B:23:0x0079, B:25:0x00a7, B:27:0x00b3, B:13:0x003d, B:15:0x0043, B:16:0x0056), top: B:32:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0074 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:3:0x000b, B:8:0x001e, B:10:0x0024, B:11:0x0034, B:17:0x005f, B:19:0x0069, B:20:0x006e, B:22:0x0074, B:23:0x0079, B:25:0x00a7, B:27:0x00b3, B:13:0x003d, B:15:0x0043, B:16:0x0056), top: B:32:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a7 A[Catch: Exception -> 0x00bf, TryCatch #0 {Exception -> 0x00bf, blocks: (B:3:0x000b, B:8:0x001e, B:10:0x0024, B:11:0x0034, B:17:0x005f, B:19:0x0069, B:20:0x006e, B:22:0x0074, B:23:0x0079, B:25:0x00a7, B:27:0x00b3, B:13:0x003d, B:15:0x0043, B:16:0x0056), top: B:32:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3 A[Catch: Exception -> 0x00bf, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bf, blocks: (B:3:0x000b, B:8:0x001e, B:10:0x0024, B:11:0x0034, B:17:0x005f, B:19:0x0069, B:20:0x006e, B:22:0x0074, B:23:0x0079, B:25:0x00a7, B:27:0x00b3, B:13:0x003d, B:15:0x0043, B:16:0x0056), top: B:32:0x000b }] */
    public static void a(Throwable th, String str, String str2) {
        StringBuilder sb;
        JSONObject jSONObjectA;
        JSONObject jSONObjectA2;
        JSONObject jSONObject = new JSONObject();
        try {
            String strA = a(th);
            String message = th.getMessage();
            if (a1.a(th)) {
                if (str2 == null || str2.equals(message)) {
                    if (str == null || str.equals(message)) {
                        sb = new StringBuilder();
                        sb.append("Stacktrace message = '");
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(" = 'Stacktrace message = '");
                        sb2.append(strA);
                        sb2.append("'.");
                        sb = sb2;
                    }
                    String string = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put("errorInfo", str);
                    }
                    jSONObjectA = a();
                    if (jSONObjectA != null) {
                        jSONObject.put("device_info", jSONObjectA);
                    }
                    jSONObject.put("exceptionType", th.getClass().getCanonicalName());
                    jSONObject.put(AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, string);
                    jSONObject.put("stackTrace", a1.a(th.getStackTrace()));
                    jSONObjectA2 = a(sdk.pendo.io.r5.e.SDK_EXCEPTION, (sdk.pendo.io.r5.h.b) null, jSONObject);
                    if ("PossibleCrash_androidX".equals(str2)) {
                        sdk.pendo.io.y5.a.a(PendoInternal.o(), jSONObjectA2.toString());
                    } else {
                        sdk.pendo.io.f6.a.e().b(jSONObjectA2.toString());
                    }
                }
                sb = new StringBuilder();
                sb.append("Dev log = '");
                sb.append(str2);
                sb.append("', Stacktrace message = '");
                sb.append(strA);
                sb.append("'.");
                String string2 = sb.toString();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("errorInfo", str);
                }
                jSONObjectA = a();
                if (jSONObjectA != null) {
                    jSONObject.put("device_info", jSONObjectA);
                }
                jSONObject.put("exceptionType", th.getClass().getCanonicalName());
                jSONObject.put(AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, string2);
                jSONObject.put("stackTrace", a1.a(th.getStackTrace()));
                jSONObjectA2 = a(sdk.pendo.io.r5.e.SDK_EXCEPTION, (sdk.pendo.io.r5.h.b) null, jSONObject);
                if ("PossibleCrash_androidX".equals(str2)) {
                    sdk.pendo.io.y5.a.a(PendoInternal.o(), jSONObjectA2.toString());
                } else {
                    sdk.pendo.io.f6.a.e().b(jSONObjectA2.toString());
                }
            }
        } catch (Exception e) {
            PendoLogger.d("Error while generating / sending error event: " + e.getMessage(), new Object[0]);
        }
    }

    public static void a(sdk.pendo.io.r5.n nVar, sdk.pendo.io.r5.e eVar, String str) {
        JSONObject jSONObjectA;
        nVar.a(eVar, null, str);
        if (eVar == sdk.pendo.io.r5.e.GUIDE_DISMISSED && (jSONObjectA = nVar.a()) != null && jSONObjectA.has("guideId")) {
            try {
                n0.e(jSONObjectA.getString("guideId"));
            } catch (Exception e) {
                PendoLogger.e(e, e.getMessage(), new Object[0]);
            }
        }
    }

    public static void a(sdk.pendo.io.r5.n nVar, long j, String str, String str2, JSONObject jSONObject) {
        sdk.pendo.io.r5.h hVarB = nVar.b();
        if (hVarB == null || !GuidesActionsManager.getInstance().wasGuideFullyDisplayedAfterAnimation(hVarB.c())) {
            return;
        }
        GuidesActionsManager.getInstance().removeGuideFullyDisplayedAfterAnimation(hVarB.c());
        hVarB.a(j);
        hVarB.a(str);
        nVar.a(sdk.pendo.io.r5.e.GUIDE_DISMISSED, jSONObject, str2);
        n0.e(String.valueOf(hVarB.c()));
    }

    public static void a(sdk.pendo.io.r5.n nVar, sdk.pendo.io.r5.h.b bVar, JSONObject jSONObject) {
        sdk.pendo.io.r5.h hVarB = nVar.b();
        if (hVarB != null) {
            hVarB.a(bVar);
        } else {
            PendoLogger.w("Generics analytics is null!", new Object[0]);
        }
        nVar.a(sdk.pendo.io.r5.e.GUIDE_NOT_DISPLAYED, jSONObject, null);
    }

    public static void a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("signedData", str);
            jSONObject.put("source", str2);
            jSONObject.put("exceptionMessage", str3);
            a(sdk.pendo.io.r5.h.c.INVALID_SIGNATURE, jSONObject);
        } catch (Exception e) {
            PendoLogger.e("Error while generating / sending error event: " + e.getMessage(), new Object[0]);
        }
    }

    public static void a(sdk.pendo.io.r5.h.c cVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("event", sdk.pendo.io.r5.e.SECURITY_EXCEPTION.b());
            jSONObject2.put("device_time", System.currentTimeMillis());
            if (cVar != null) {
                jSONObject2.put("reason", cVar.b());
            }
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
        } catch (Exception e) {
            PendoLogger.e("Error while generating / sending error event: " + e.getMessage(), new Object[0]);
        }
        sdk.pendo.io.f6.a.e().b(jSONObject2.toString());
    }

    public static String a(String str, int i, int i2, String str2, String str3, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return (z ? str.substring(i) : str.substring(i, i2)).replace(str2, str3);
    }

    public static void a(JSONObject jSONObject) {
        sdk.pendo.io.w6.a.a.a((JSONObject) null, jSONObject);
    }
}
