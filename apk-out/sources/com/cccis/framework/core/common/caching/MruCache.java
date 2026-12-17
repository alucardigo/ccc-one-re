package com.cccis.framework.core.common.caching;

import android.content.Context;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class MruCache<T> extends MemoryCache<T, MruCacheItem<T>> {
    private static final int MAX_CACHED_ITEM_THRESHOLD = 10;
    public String fileSystemCacheKey;
    private final IFileSystemCache<String> mruFileSystemCache;
    private final Object dataLock = new Object();
    private final Object diskLock = new Object();
    private final MruCacheItem.LastModifiedComparator<T> cacheItemComparator = new MruCacheItem.LastModifiedComparator<>();

    public MruCache(Context context, String str, String str2) {
        this.fileSystemCacheKey = str2;
        this.mruFileSystemCache = new FileSystemCache(context, str);
    }

    @Override // com.cccis.framework.core.common.caching.MemoryCache, com.cccis.framework.core.common.caching.Cache
    public boolean put(String str, T t) {
        return put(str, t, null);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.cccis.framework.core.common.caching.MemoryCache
    public boolean put(String str, T t, CacheExpirationPolicy cacheExpirationPolicy) {
        synchronized (this.dataLock) {
            if (!this.dataMap.containsKey(str) && this.dataMap.size() >= 10) {
                removeOldest();
            }
            this.dataMap.put(str, new MruCacheItem(str, t, cacheExpirationPolicy));
        }
        return true;
    }

    private void removeOldest() {
        synchronized (this.dataLock) {
            ArrayList arrayList = new ArrayList(CollectionUtil.sortMapByValue(this.dataMap, this.cacheItemComparator).entrySet());
            this.dataMap.remove(((Map.Entry) arrayList.get(arrayList.size() - 1)).getKey());
        }
    }

    public void saveToDisk() {
        HashMap map;
        synchronized (this.dataLock) {
            map = new HashMap(this.dataMap);
        }
        if (map.isEmpty()) {
            return;
        }
        synchronized (this.diskLock) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                Map<String, String> map2 = ((MruCacheItem) entry.getValue()).toMap();
                if (map2 != null) {
                    linkedHashMap.put((String) entry.getKey(), map2);
                }
            }
            String strSerialize = new JsonSerializer().serialize(linkedHashMap);
            Tracer.traceVerbose("serialized mru-cache data: " + strSerialize, new Object[0]);
            if (!this.mruFileSystemCache.put(this.fileSystemCacheKey, strSerialize)) {
                Tracer.traceError(new RuntimeException("Unable to save cache item. Unable to save item to disk"), strSerialize, new Object[0]);
            }
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void loadFromDisk() {
        String str;
        synchronized (this.diskLock) {
            str = this.mruFileSystemCache.get(String.class, this.fileSystemCacheKey);
        }
        synchronized (this.dataLock) {
            this.dataMap.clear();
            if (str == null) {
                return;
            }
            for (Map.Entry entry : ((Map) new JsonSerializer().deserialize(str, (Type) new HashMap().getClass())).entrySet()) {
                String str2 = (String) entry.getKey();
                try {
                    MruCacheItem mruCacheItemCreate = MruCacheItem.create((Map) entry.getValue());
                    mruCacheItemCreate.setKey(str2);
                    this.dataMap.put(str2, mruCacheItemCreate);
                } catch (ClassNotFoundException | NumberFormatException e) {
                    Tracer.traceError(e, "Unable to create MemoryCacheItem because of parse exception", new Object[0]);
                }
            }
        }
    }

    public List<T> getCachedItems() {
        HashMap map;
        T t;
        synchronized (this.dataLock) {
            map = new HashMap(this.dataMap);
        }
        if (map.isEmpty()) {
            return new ArrayList(0);
        }
        LinkedHashMap linkedHashMapSortMapByValue = CollectionUtil.sortMapByValue(map, this.cacheItemComparator);
        ArrayList arrayList = new ArrayList(10);
        Iterator it = linkedHashMapSortMapByValue.entrySet().iterator();
        while (it.hasNext()) {
            MruCacheItem mruCacheItem = (MruCacheItem) ((Map.Entry) it.next()).getValue();
            if (mruCacheItem != null && (t = get2(Object.class, mruCacheItem.key)) != null) {
                arrayList.add(t);
            }
        }
        synchronized (this.diskLock) {
            if (arrayList.isEmpty()) {
                this.mruFileSystemCache.remove(this.fileSystemCacheKey);
            }
        }
        return arrayList;
    }
}
