package kotlinx.io;

import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JvmCore.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\u0080\u0004\u001a\u000e\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0086\u0080\u0004\"\u0015\u0010\u0006\u001a\u00020\u0007X\u0086\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"asSink", "Lkotlinx/io/RawSink;", "Ljava/io/OutputStream;", "asSource", "Lkotlinx/io/RawSource;", "Ljava/io/InputStream;", "SystemLineSeparator", "", "getSystemLineSeparator", "()Ljava/lang/String;", "kotlinx-io-core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JvmCoreKt {
    private static final String SystemLineSeparator;

    public static final RawSink asSink(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return new OutputStreamSink(outputStream);
    }

    public static final RawSource asSource(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new InputStreamSource(inputStream);
    }

    static {
        String strLineSeparator = System.lineSeparator();
        Intrinsics.checkNotNullExpressionValue(strLineSeparator, "lineSeparator(...)");
        SystemLineSeparator = strLineSeparator;
    }

    public static final String getSystemLineSeparator() {
        return SystemLineSeparator;
    }
}
