package sdk.pendo.io.m4;

import com.bumptech.glide.load.Key;
import external.sdk.pendo.io.gson.Gson;
import external.sdk.pendo.io.gson.TypeAdapter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import sdk.pendo.io.e2.c0;
import sdk.pendo.io.e2.x;
import sdk.pendo.io.l4.f;
import sdk.pendo.io.s2.d;

/* JADX INFO: loaded from: classes10.dex */
final class b<T> implements f<T, c0> {
    private static final x c = x.a("application/json; charset=UTF-8");
    private static final Charset d = Charset.forName(Key.STRING_CHARSET_NAME);
    private final Gson a;
    private final TypeAdapter<T> b;

    b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.a = gson;
        this.b = typeAdapter;
    }

    @Override // sdk.pendo.io.l4.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c0 convert(T t) throws IOException {
        d dVar = new d();
        sdk.pendo.io.h0.c cVarA = this.a.a((Writer) new OutputStreamWriter(dVar.outputStream(), d));
        this.b.a(cVarA, t);
        cVarA.close();
        return c0.a(c, dVar.g());
    }
}
