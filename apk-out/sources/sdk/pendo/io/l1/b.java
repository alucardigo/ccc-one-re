package sdk.pendo.io.l1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class b extends c {
    private final a f;

    b(a aVar) {
        this.f = aVar;
    }

    @Override // sdk.pendo.io.l1.j
    public void a(String str, sdk.pendo.io.e1.h hVar, Object obj, g gVar) {
        if (c(str, obj, gVar)) {
            boolean zB = this.f.b();
            a aVar = this.f;
            if (zB) {
                a(aVar.a().get(0).intValue(), str, obj, gVar);
                return;
            }
            Iterator<Integer> it = aVar.a().iterator();
            while (it.hasNext()) {
                a(it.next().intValue(), str, obj, gVar);
            }
        }
    }

    @Override // sdk.pendo.io.l1.j
    public boolean e() {
        return this.f.b();
    }

    @Override // sdk.pendo.io.l1.j
    public String a() {
        return this.f.toString();
    }
}
