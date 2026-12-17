package sdk.pendo.io.r5;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class n {
    private final transient sdk.pendo.io.j4.b<a> a;
    private final h b;
    private JSONObject c;

    public static final class a {
        private final e a;
        private final JSONObject b;
        private final long c = System.currentTimeMillis();
        private final String d;

        public a(e eVar, JSONObject jSONObject, String str) {
            this.a = eVar;
            this.b = jSONObject;
            this.d = str;
        }

        protected String a() {
            return this.d;
        }

        protected e b() {
            return this.a;
        }

        public JSONObject c() {
            return this.b;
        }

        public long d() {
            return this.c;
        }
    }

    protected n() {
        sdk.pendo.io.j4.b<a> bVarM = sdk.pendo.io.j4.b.m();
        this.a = bVarM;
        this.b = null;
        this.c = null;
        bVarM.a(sdk.pendo.io.t6.d.a(a(true), "Tracker trackerInfoPublisher none observer"));
    }

    public void a(e eVar, JSONObject jSONObject, String str) {
        a(new a(eVar, jSONObject, str));
    }

    public h b() {
        return this.b;
    }

    protected n(JSONObject jSONObject) {
        sdk.pendo.io.j4.b<a> bVarM = sdk.pendo.io.j4.b.m();
        this.a = bVarM;
        this.b = null;
        this.c = jSONObject;
        bVarM.a(sdk.pendo.io.t6.d.a(a(false), "Tracker trackerInfoPublisher json analytics data observer"));
    }

    public JSONObject a() {
        return this.c;
    }

    protected n(h hVar) {
        sdk.pendo.io.j4.b<a> bVarM = sdk.pendo.io.j4.b.m();
        this.a = bVarM;
        this.b = hVar;
        this.c = null;
        if (hVar != null) {
            hVar.d().setTracker(this);
        }
        bVarM.a(sdk.pendo.io.t6.d.a(a(true), "Tracker trackerInfoPublisher GenericPendoAnalyticsData observer"));
    }

    protected sdk.pendo.io.q3.e<a> a(final boolean z) {
        return new sdk.pendo.io.q3.e() { // from class: sdk.pendo.io.r5.n$$ExternalSyntheticLambda0
            @Override // sdk.pendo.io.q3.e
            public final void accept(Object obj) {
                this.f$0.a(z, (n.a) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, a aVar) {
        j.e().a(z ? new k(this.b, aVar) : new k(this.c, aVar));
    }

    public void a(a aVar) {
        this.a.onNext(aVar);
    }

    public void a(JSONObject jSONObject) {
        this.c = jSONObject;
    }
}
