package sdk.pendo.io.a2;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class g extends c {
    private final int b;
    private final int c;
    private final boolean d;

    private g(int i, int i2, boolean z) {
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public static g a(int i, int i2) {
        return new g(i, i2, true);
    }

    @Override // sdk.pendo.io.a2.c
    public boolean a(int i, Writer writer) throws IOException {
        boolean z = this.d;
        int i2 = this.b;
        if (z) {
            if (i < i2 || i > this.c) {
                return false;
            }
        } else if (i >= i2 && i <= this.c) {
            return false;
        }
        writer.write("&#");
        writer.write(Integer.toString(i, 10));
        writer.write(59);
        return true;
    }
}
