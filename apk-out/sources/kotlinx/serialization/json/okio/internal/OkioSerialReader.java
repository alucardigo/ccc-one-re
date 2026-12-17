package kotlinx.serialization.json.okio.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.InternalJsonReaderCodePointImpl;
import okio.BufferedSource;

/* JADX INFO: compiled from: OkioJsonStreams.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0011\bF\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u00020\u0007H\u0096\u0080\u0004J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004R\u000f\u0010\u0002\u001a\u00020\u0003X\u0082\u0084\b¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lkotlinx/serialization/json/okio/internal/OkioSerialReader;", "Lkotlinx/serialization/json/internal/InternalJsonReaderCodePointImpl;", "source", "Lokio/BufferedSource;", "<init>", "(Lokio/BufferedSource;)V", "exhausted", "", "nextCodePoint", "", "kotlinx-serialization-json-okio"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OkioSerialReader extends InternalJsonReaderCodePointImpl {
    private final BufferedSource source;

    public OkioSerialReader(BufferedSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonReaderCodePointImpl
    public boolean exhausted() {
        return this.source.exhausted();
    }

    @Override // kotlinx.serialization.json.internal.InternalJsonReaderCodePointImpl
    public int nextCodePoint() {
        return this.source.readUtf8CodePoint();
    }
}
