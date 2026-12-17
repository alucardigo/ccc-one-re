package com.cccis.cccone.xrfmobile.core.io;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Metadata;
import kotlinx.io.files.Path;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: IFileSystemCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u0004\u0018\u0001H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000eH&¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\fH&J1\u0010\u0012\u001a\u00020\u0013\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u0002H\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u000eH&¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0011H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u001c\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemCache;", "", "isConfigured", "", "()Z", "rootPath", "Lkotlinx/io/files/Path;", "getRootPath", "()Lkotlinx/io/files/Path;", "get", "T", "key", "", "serializer", "Lkotlinx/serialization/KSerializer;", "(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;", "getBytes", "", "set", "", "value", "(Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/KSerializer;)V", "setBytes", "bytes", ProductAction.ACTION_REMOVE, "configure", "path", "name", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IFileSystemCache {
    void configure(String path, String name) throws Exception;

    <T> T get(String key, KSerializer<T> serializer) throws Exception;

    byte[] getBytes(String key) throws Exception;

    Path getRootPath();

    boolean isConfigured();

    boolean remove(String key) throws Exception;

    <T> void set(String key, T value, KSerializer<T> serializer) throws Exception;

    void setBytes(String key, byte[] bytes) throws Exception;

    /* JADX INFO: compiled from: IFileSystemCache.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void configure$default(IFileSystemCache iFileSystemCache, String str, String str2, int i, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configure");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        iFileSystemCache.configure(str, str2);
    }
}
