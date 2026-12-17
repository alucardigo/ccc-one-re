package com.cccis.cccone.xrfmobile.core.io;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: IZipExtractor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "", "extract", "", "zipFile", "Lkotlinx/io/files/Path;", "destinationDirectory", "(Lkotlinx/io/files/Path;Lkotlinx/io/files/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractInMemory", "zipBytes", "", "([BLkotlinx/io/files/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IZipExtractor {
    Object extract(Path path, Path path2, Continuation<? super Unit> continuation) throws Exception;

    Object extractInMemory(byte[] bArr, Path path, Continuation<? super Unit> continuation);
}
