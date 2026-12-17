package com.cccis.framework.core.common.caching;

import com.cccis.framework.core.common.async.AsyncFunction;
import java.io.File;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IFileSystemCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002J\b\u0010\u0007\u001a\u00020\u0005H&J\b\u0010\b\u001a\u00020\tH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&JO\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0016\u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H&¢\u0006\u0002\u0010\u0014JJ\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00032\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011H&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u0003H&R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/caching/IFileSystemCache;", "T", "Lcom/cccis/framework/core/common/caching/Cache;", "", "isInitialized", "", "()Z", "tryInitialize", "init", "", "getAllCacheFileDescriptors", "", "Lcom/cccis/framework/core/common/caching/CacheFileDescriptor;", "putAsync", "key", "value", "successCb", "Lcom/cccis/framework/core/common/async/AsyncFunction;", "Ljava/lang/Void;", "errorCb", "(Ljava/lang/String;Ljava/lang/Object;Lcom/cccis/framework/core/common/async/AsyncFunction;Lcom/cccis/framework/core/common/async/AsyncFunction;)V", "getAsync", "type", "Ljava/lang/Class;", "getFileForKey", "Ljava/io/File;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IFileSystemCache<T> extends Cache<String, T> {
    List<CacheFileDescriptor> getAllCacheFileDescriptors() throws Exception;

    void getAsync(String key, Class<?> type, AsyncFunction<T, Void> successCb, AsyncFunction<Void, Void> errorCb);

    File getFileForKey(String key);

    void init();

    boolean isInitialized();

    void putAsync(String key, T value, AsyncFunction<Void, Void> successCb, AsyncFunction<Void, Void> errorCb);

    boolean tryInitialize();
}
