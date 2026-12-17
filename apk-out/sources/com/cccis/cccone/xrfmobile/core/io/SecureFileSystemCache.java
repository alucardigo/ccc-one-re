package com.cccis.cccone.xrfmobile.core.io;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureFileSystemCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/io/SecureFileSystemCache;", "Lcom/cccis/cccone/xrfmobile/core/io/FileSystemCache;", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "fileSystemPaths", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;)V", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SecureFileSystemCache extends FileSystemCache implements ISecureFileSystemCache {
    public SecureFileSystemCache(IFileSystemPaths fileSystemPaths) throws Exception {
        Intrinsics.checkNotNullParameter(fileSystemPaths, "fileSystemPaths");
        IFileSystemCache.configure$default(this, fileSystemPaths.getPrivateCacheDirectory(), null, 2, null);
    }
}
