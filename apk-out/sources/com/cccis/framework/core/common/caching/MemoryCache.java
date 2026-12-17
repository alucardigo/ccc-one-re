package com.cccis.framework.core.common.caching;

import com.cccis.framework.core.common.caching.MemoryCacheItem;
import com.cccis.framework.core.common.dataTypes.TimeInterval;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class MemoryCache<T, M extends MemoryCacheItem<T>> implements Cache<String, T> {
    protected HashMap<String, M> dataMap = new HashMap<>();

    @Override // com.cccis.framework.core.common.caching.Cache
    public /* bridge */ /* synthetic */ Object get(Class cls, String str) {
        return get2((Class<?>) cls, str);
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public boolean put(String str, T t) {
        return put(str, t, null);
    }

    public boolean put(String str, T t, CacheExpirationPolicy cacheExpirationPolicy) {
        this.dataMap.put(str, (M) new MemoryCacheItem(t, cacheExpirationPolicy));
        return true;
    }

    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public T get2(Class<?> cls, String str) {
        M m = this.dataMap.get(str);
        if (m != null) {
            return getValue(str, m.expirationPolicy, m);
        }
        return null;
    }

    public T getValue(String str, CacheExpirationPolicy cacheExpirationPolicy, MemoryCacheItem<T> memoryCacheItem) {
        T data = memoryCacheItem.getData();
        if (cacheExpirationPolicy != null) {
            Date date = new Date();
            int i = AnonymousClass1.$SwitchMap$com$cccis$framework$core$common$caching$CacheExpirationPolicy$Type[cacheExpirationPolicy.getType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (TimeInterval.fromDateDifference(memoryCacheItem.lastModifiedDateTime, date).compareTo(TimeInterval.fromMilliseconds(((CacheExpirationPolicy.SlidingWindow) cacheExpirationPolicy).getIntervalMilliseconds())) >= 0) {
                        remove(str);
                        return null;
                    }
                }
            } else if (date.after(((CacheExpirationPolicy.Absolute) cacheExpirationPolicy).getExpirationDate())) {
                remove(str);
                return null;
            }
        }
        return data;
    }

    /* JADX INFO: renamed from: com.cccis.framework.core.common.caching.MemoryCache$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$cccis$framework$core$common$caching$CacheExpirationPolicy$Type;

        static {
            int[] iArr = new int[CacheExpirationPolicy.Type.values().length];
            $SwitchMap$com$cccis$framework$core$common$caching$CacheExpirationPolicy$Type = iArr;
            try {
                iArr[CacheExpirationPolicy.Type.ABSOLUTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$cccis$framework$core$common$caching$CacheExpirationPolicy$Type[CacheExpirationPolicy.Type.SLIDING_WINDOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public boolean remove(String str) {
        return this.dataMap.remove(str) != null;
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public void clear() {
        this.dataMap.clear();
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public List<File> getAllFiles() {
        return new ArrayList(0);
    }
}
