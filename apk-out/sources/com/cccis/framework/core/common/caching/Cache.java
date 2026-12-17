package com.cccis.framework.core.common.caching;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface Cache<K, T> {
    void clear();

    T get(Class<?> cls, K k);

    List<File> getAllFiles();

    boolean put(K k, T t);

    boolean remove(K k);
}
