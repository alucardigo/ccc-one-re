package external.sdk.pendo.io.jose4j.jwt.consumer;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class e implements b {
    private Set<String> a;
    private boolean b;

    public e(String str, boolean z) {
        if (str != null) {
            this.a = Collections.singleton(str);
        }
        this.b = z;
    }

    private String a() {
        int size = this.a.size();
        Set<String> set = this.a;
        if (size == 1) {
            return set.iterator().next();
        }
        return "one of " + set;
    }

    @Override // external.sdk.pendo.io.jose4j.jwt.consumer.b
    public b.a a(g gVar) {
        String strD = gVar.c().d();
        if (strD == null) {
            if (this.b) {
                return new b.a(11, "No Issuer (iss) claim present.");
            }
            return null;
        }
        Set<String> set = this.a;
        if (set == null || set.contains(strD)) {
            return null;
        }
        return new b.a(12, "Issuer (iss) claim value (" + strD + ") doesn't match expected value of " + a());
    }
}
