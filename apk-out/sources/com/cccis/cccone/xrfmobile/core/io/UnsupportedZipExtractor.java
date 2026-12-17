package com.cccis.cccone.xrfmobile.core.io;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: IZipExtractor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/io/UnsupportedZipExtractor;", "Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "<init>", "()V", "extract", "", "zipFile", "Lkotlinx/io/files/Path;", "destinationDirectory", "(Lkotlinx/io/files/Path;Lkotlinx/io/files/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractInMemory", "zipBytes", "", "([BLkotlinx/io/files/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UnsupportedZipExtractor implements IZipExtractor {
    @Override // com.cccis.cccone.xrfmobile.core.io.IZipExtractor
    public Object extract(Path path, Path path2, Continuation<? super Unit> continuation) {
        throw new UnsupportedOperationException("No IZipExtractor was registered. Provide a platform implementation via IAppComponentFactory.zipExtractor so remote AI model packages can be unpacked.");
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IZipExtractor
    public Object extractInMemory(byte[] bArr, Path path, Continuation<? super Unit> continuation) {
        throw new UnsupportedOperationException("No IZipExtractor was registered. Provide a platform implementation via IAppComponentFactory.zipExtractor so remote AI model packages can be unpacked.");
    }
}
