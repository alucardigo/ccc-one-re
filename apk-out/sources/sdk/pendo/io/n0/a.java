package sdk.pendo.io.n0;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import sdk.pendo.io.a1.g;
import sdk.pendo.io.o0.e;
import sdk.pendo.io.p0.c;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static final sdk.pendo.io.p0.a a = new C0311a();

    /* JADX INFO: renamed from: sdk.pendo.io.n0.a$a, reason: collision with other inner class name */
    class C0311a implements sdk.pendo.io.p0.a {
        C0311a() {
        }

        @Override // sdk.pendo.io.p0.a
        public Map a() {
            return new b();
        }

        @Override // sdk.pendo.io.p0.a
        public List b() {
            return new ArrayList();
        }
    }

    static class b extends LinkedHashMap<String, Object> {
        b() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object put(String str, Object obj) {
            if (!containsKey(str)) {
                return super.put(str, obj);
            }
            throw new IllegalArgumentException("An entry for '" + str + "' already exists. Names must be unique.");
        }
    }

    public static Map<String, Object> a(String str) throws g {
        try {
            Object objA = new sdk.pendo.io.p0.b().a(str, a);
            if (objA != null) {
                return (Map) objA;
            }
            throw new g("Parsing returned null");
        } catch (ClassCastException e) {
            throw new g("Expecting a JSON object at the root but " + e, e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new g("Parsing error: " + e, e);
        } catch (c e3) {
            e = e3;
            throw new g("Parsing error: " + e, e);
        }
    }

    public static String a(Map<String, ?> map) {
        return e.a(map);
    }
}
