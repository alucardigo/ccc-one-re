package com.squareup.okhttp.internal.http;

import java.io.IOException;
import okio.Sink;

/* JADX INFO: loaded from: classes9.dex */
public interface CacheRequest {
    void abort();

    Sink body() throws IOException;
}
