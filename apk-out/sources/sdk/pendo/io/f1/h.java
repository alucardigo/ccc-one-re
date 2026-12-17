package sdk.pendo.io.f1;

import io.ktor.sse.ServerSentEventKt;
import sdk.pendo.io.d1.l;

/* JADX INFO: loaded from: classes10.dex */
public class h extends c {
    private static final sdk.pendo.io.v4.a d = sdk.pendo.io.v4.b.a((Class<?>) h.class);
    private final j a;
    private final i b;
    private final j c;

    public h(j jVar, i iVar, j jVar2) {
        this.a = jVar;
        this.b = iVar;
        this.c = jVar2;
        d.a("ExpressionNode {}", toString());
    }

    @Override // sdk.pendo.io.d1.l
    public boolean a(l.a aVar) {
        j jVarB = this.a;
        j jVarB2 = this.c;
        if (jVarB.n()) {
            jVarB = this.a.e().b(aVar);
        }
        if (this.c.n()) {
            jVarB2 = this.c.e().b(aVar);
        }
        a aVarA = b.a(this.b);
        if (aVarA != null) {
            return aVarA.a(jVarB, jVarB2, aVar);
        }
        return false;
    }

    public String toString() {
        i iVar = this.b;
        i iVar2 = i.EXISTS;
        j jVar = this.a;
        if (iVar == iVar2) {
            return jVar.toString();
        }
        return jVar.toString() + ServerSentEventKt.SPACE + this.b.toString() + ServerSentEventKt.SPACE + this.c.toString();
    }
}
