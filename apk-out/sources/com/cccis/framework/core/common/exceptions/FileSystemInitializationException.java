package com.cccis.framework.core.common.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0083\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/FileSystemInitializationException;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "innerException", "", "cacheName", "", "freeSpace", "", "storageState", "cacheQuotaBytes", "externalCacheQuotaBytes", "cacheSizeBytes", "externalCacheSizeBytes", "primaryStorageState", "primaryStorageIsEmulated", "primaryStorageIsRemovable", "filesDir", "cacheDir", "externalCacheDir", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;JLjava/lang/String;JJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FileSystemInitializationException extends CCCException {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FileSystemInitializationException(String cacheName, long j, String storageState, long j2, long j3, long j4, long j5, String primaryStorageState, String primaryStorageIsEmulated, String primaryStorageIsRemovable, String str, String str2, String str3) {
        this(null, cacheName, j, storageState, j2, j3, j4, j5, primaryStorageState, primaryStorageIsEmulated, primaryStorageIsRemovable, str, str2, str3, 1, null);
        Intrinsics.checkNotNullParameter(cacheName, "cacheName");
        Intrinsics.checkNotNullParameter(storageState, "storageState");
        Intrinsics.checkNotNullParameter(primaryStorageState, "primaryStorageState");
        Intrinsics.checkNotNullParameter(primaryStorageIsEmulated, "primaryStorageIsEmulated");
        Intrinsics.checkNotNullParameter(primaryStorageIsRemovable, "primaryStorageIsRemovable");
    }

    public /* synthetic */ FileSystemInitializationException(Throwable th, String str, long j, String str2, long j2, long j3, long j4, long j5, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : th, str, j, str2, j2, j3, j4, j5, str3, str4, str5, str6, str7, str8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemInitializationException(Throwable th, String cacheName, long j, String storageState, long j2, long j3, long j4, long j5, String primaryStorageState, String primaryStorageIsEmulated, String primaryStorageIsRemovable, String str, String str2, String str3) {
        super("cacheName: " + cacheName + "\nfreeSpace: " + j + "\nstorageState: " + storageState + "\ncacheQuotaBytes: " + j2 + "\nexternalCacheQuotaBytes: " + j3 + "\ncacheSizeBytes: " + j4 + "\nexternalCacheSizeBytes: " + j5 + "\nprimaryStorageState: " + primaryStorageState + "\nprimaryStorageIsEmulated: " + primaryStorageIsEmulated + "\nprimaryStorageIsRemovable: " + primaryStorageIsRemovable + "\nfilesDir: " + str + "\ncacheDir: " + str2 + "\nexternalCacheDir: " + str3, th);
        Intrinsics.checkNotNullParameter(cacheName, "cacheName");
        Intrinsics.checkNotNullParameter(storageState, "storageState");
        Intrinsics.checkNotNullParameter(primaryStorageState, "primaryStorageState");
        Intrinsics.checkNotNullParameter(primaryStorageIsEmulated, "primaryStorageIsEmulated");
        Intrinsics.checkNotNullParameter(primaryStorageIsRemovable, "primaryStorageIsRemovable");
    }
}
