package sdk.pendo.io.l4;

import io.ktor.sse.ServerSentEventKt;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public class h extends RuntimeException {
    private final int a;
    private final String b;
    private final transient r<?> c;

    public h(r<?> rVar) {
        super(a(rVar));
        this.a = rVar.b();
        this.b = rVar.e();
        this.c = rVar;
    }

    private static String a(r<?> rVar) {
        Objects.requireNonNull(rVar, "response == null");
        return "HTTP " + rVar.b() + ServerSentEventKt.SPACE + rVar.e();
    }
}
