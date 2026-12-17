package io.ktor.client.plugins.compression;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentEncoding.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/client/plugins/compression/UnsupportedContentEncodingException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "", "encoding", "<init>", "(Ljava/lang/String;)V", "ktor-client-encoding"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnsupportedContentEncodingException extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnsupportedContentEncodingException(String encoding) {
        super("Content-Encoding: " + encoding + " unsupported.");
        Intrinsics.checkNotNullParameter(encoding, "encoding");
    }
}
