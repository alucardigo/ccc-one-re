package com.cccis.framework.core.common.caching;

import com.cccis.framework.core.common.serialization.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class MruCacheItem<T> extends MemoryCacheItem<T> {
    protected String key;

    public MruCacheItem(String str, T t) {
        this(str, t, DEFAULT_POLICY, null);
    }

    public MruCacheItem(String str, T t, CacheExpirationPolicy cacheExpirationPolicy) {
        this(str, t, cacheExpirationPolicy, null);
    }

    public MruCacheItem(String str, T t, CacheExpirationPolicy cacheExpirationPolicy, Date date) {
        super(t, cacheExpirationPolicy, date);
        this.key = str;
    }

    public Map<String, String> toMap() {
        T data = getData();
        if (data == null) {
            return null;
        }
        CacheExpirationPolicy cacheExpirationPolicy = this.expirationPolicy;
        Date date = this.lastModifiedDateTime;
        HashMap map = new HashMap();
        map.put("dataObject", new JsonSerializer().serialize((Object) data));
        map.put("objectClassName", data.getClass().getCanonicalName());
        map.put("lmDate", new JsonSerializer().serialize(date));
        map.put("expirationPolicy", "0");
        int i = AnonymousClass1.$SwitchMap$com$cccis$framework$core$common$caching$CacheExpirationPolicy$Type[cacheExpirationPolicy.getType().ordinal()];
        if (i == 1) {
            map.put("expirationPolicy", "1");
            map.put("expirationDate", new JsonSerializer().serialize(((CacheExpirationPolicy.Absolute) cacheExpirationPolicy).getExpirationDate()));
            return map;
        }
        if (i != 2) {
            return map;
        }
        map.put("expirationPolicy", "2");
        map.put("expirationInterval", ((CacheExpirationPolicy.SlidingWindow) cacheExpirationPolicy).getIntervalMilliseconds() + "");
        return map;
    }

    /* JADX INFO: renamed from: com.cccis.framework.core.common.caching.MruCacheItem$1, reason: invalid class name */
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

    public static <T> MruCacheItem<T> create(Map<String, String> map) throws NumberFormatException, ClassNotFoundException {
        CacheExpirationPolicy slidingWindow;
        int i = Integer.parseInt(map.get("expirationPolicy"));
        if (i == 0) {
            slidingWindow = CacheExpirationPolicy.NEVER;
        } else if (i == 1) {
            slidingWindow = new CacheExpirationPolicy.Absolute((Date) new JsonSerializer().deserialize(map.get("expirationDate"), (Class) Date.class));
        } else {
            slidingWindow = i == 2 ? new CacheExpirationPolicy.SlidingWindow(Long.parseLong(map.get("expirationInterval"))) : null;
        }
        return new MruCacheItem<>(null, new JsonSerializer().deserialize(map.get("dataObject"), (Type) Class.forName(map.get("objectClassName"))), slidingWindow, (Date) new JsonSerializer().deserialize(map.get("lmDate"), (Class) Date.class));
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public static class LastModifiedComparator<V> implements Comparator<MruCacheItem<V>> {
        @Override // java.util.Comparator
        public int compare(MruCacheItem<V> mruCacheItem, MruCacheItem<V> mruCacheItem2) {
            return mruCacheItem2.lastModifiedDateTime.compareTo(mruCacheItem.lastModifiedDateTime);
        }
    }
}
