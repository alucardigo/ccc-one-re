package sdk.pendo.io.l6;

import android.graphics.Bitmap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.n6.g;
import sdk.pendo.io.p6.b;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: sdk.pendo.io.l6.a$a, reason: collision with other inner class name */
    class C0302a extends g {
        final /* synthetic */ Bitmap a;
        final /* synthetic */ JSONObject b;
        final /* synthetic */ JSONArray c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;

        C0302a(Bitmap bitmap, JSONObject jSONObject, JSONArray jSONArray, String str, int i, int i2) {
            this.a = bitmap;
            this.b = jSONObject;
            this.c = jSONArray;
            this.d = str;
            this.e = i;
            this.f = i2;
        }

        @Override // sdk.pendo.io.a5.a.InterfaceC0222a
        public void call(Object... objArr) {
            try {
                Bitmap bitmap = this.a;
                if (bitmap != null) {
                    b.a(sdk.pendo.io.m6.a.EVENT_SCREEN_CAPTURED, this.b, this.c, bitmap, null);
                } else {
                    b.a(sdk.pendo.io.m6.a.EVENT_SCREEN_CAPTURED, this.b, this.c, this.d, this.e, this.f, null);
                }
                sdk.pendo.io.o6.a.d().a(sdk.pendo.io.o6.a.d.EVENT_CAPTURE_MODE_SCREEN_CAPTURED, new Object[0]);
            } catch (JSONException e) {
                PendoLogger.e(e, e.getMessage(), new Object[0]);
            }
        }
    }

    public static void a(JSONObject jSONObject, JSONArray jSONArray, Bitmap bitmap) {
        a(jSONObject, jSONArray, bitmap, null, 0, 0);
    }

    private static void a(JSONObject jSONObject, JSONArray jSONArray, Bitmap bitmap, String str, int i, int i2) {
        sdk.pendo.io.k6.a aVar = sdk.pendo.io.k6.a.a;
        sdk.pendo.io.m6.a aVar2 = sdk.pendo.io.m6.a.EVENT_READY_TO_RECEIVE_SCREEN;
        aVar.a(aVar2.b());
        b.a(sdk.pendo.io.m6.a.EVENT_PREPARE_TO_RECEIVE_SCREEN.b(), new JSONObject());
        aVar.a(aVar2.b(), new C0302a(bitmap, jSONObject, jSONArray, str, i, i2));
    }

    public static void a(JSONObject jSONObject, JSONArray jSONArray, String str, int i, int i2) {
        a(jSONObject, jSONArray, null, str, i, i2);
    }
}
