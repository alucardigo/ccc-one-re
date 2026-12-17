package sdk.pendo.io.g6;

import android.graphics.drawable.Drawable;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000#\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\b\u0006*\u0001\n\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/g6/c;", "", "", ImagesContract.URL, "b", "guideId", "Landroid/graphics/drawable/Drawable;", "drawable", "", "a", "sdk/pendo/io/g6/c$c", "Lsdk/pendo/io/g6/c$c;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final C0275c entries = new C0275c();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0012"}, d2 = {"Lsdk/pendo/io/g6/c$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "guideId", "b", "getUrl", ImagesContract.URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String guideId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String url;

        public a(String guideId, String url) {
            Intrinsics.checkNotNullParameter(guideId, "guideId");
            Intrinsics.checkNotNullParameter(url, "url");
            this.guideId = guideId;
            this.url = url;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getGuideId() {
            return this.guideId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.guideId, aVar.guideId) && Intrinsics.areEqual(this.url, aVar.url);
        }

        public int hashCode() {
            return (this.guideId.hashCode() * 31) + this.url.hashCode();
        }

        public String toString() {
            return "Key(guideId=" + this.guideId + ", url=" + this.url + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsdk/pendo/io/g6/c$a;", "it", "", "a", "(Lsdk/pendo/io/g6/c$a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function1<a, Boolean> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(Intrinsics.areEqual(it.getGuideId(), this.a));
        }
    }

    /* JADX INFO: renamed from: sdk.pendo.io.g6.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J\u001e\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0014¨\u0006\t"}, d2 = {"sdk/pendo/io/g6/c$c", "Ljava/util/LinkedHashMap;", "Lsdk/pendo/io/g6/c$a;", "Landroid/graphics/drawable/Drawable;", "Lkotlin/collections/LinkedHashMap;", "", "eldest", "", "removeEldestEntry", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class C0275c extends LinkedHashMap<a, Drawable> {
        C0275c() {
            super(32, 0.75f, false);
        }

        public /* bridge */ boolean a(a aVar) {
            return super.containsKey(aVar);
        }

        public /* bridge */ Drawable b(a aVar) {
            return (Drawable) super.get(aVar);
        }

        public /* bridge */ int c() {
            return super.size();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof a) {
                return a((a) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof Drawable) {
                return a((Drawable) obj);
            }
            return false;
        }

        public /* bridge */ Collection<Drawable> d() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<a, Drawable>> entrySet() {
            return a();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof a) {
                return b((a) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof a) ? obj2 : a((a) obj, (Drawable) obj2);
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<a> keySet() {
            return b();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof a) {
                return c((a) obj);
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<a, Drawable> eldest) {
            return size() > 32;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return c();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<Drawable> values() {
            return d();
        }

        public /* bridge */ boolean a(Drawable drawable) {
            return super.containsValue(drawable);
        }

        public /* bridge */ Set<a> b() {
            return super.keySet();
        }

        public /* bridge */ Drawable c(a aVar) {
            return (Drawable) super.remove(aVar);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof a) && (obj2 instanceof Drawable)) {
                return b((a) obj, (Drawable) obj2);
            }
            return false;
        }

        public /* bridge */ Set<Map.Entry<a, Drawable>> a() {
            return super.entrySet();
        }

        public /* bridge */ boolean b(a aVar, Drawable drawable) {
            return super.remove(aVar, drawable);
        }

        public /* bridge */ Drawable a(a aVar, Drawable drawable) {
            return (Drawable) super.getOrDefault(aVar, drawable);
        }
    }

    private c() {
    }

    private final String b(String url) {
        return StringsKt.trim((CharSequence) url).toString();
    }

    public final synchronized void a(String guideId) {
        Intrinsics.checkNotNullParameter(guideId, "guideId");
        Set<a> setKeySet = entries.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        CollectionsKt.removeAll(setKeySet, new b(guideId));
    }

    public final synchronized void a(String guideId, String url, Drawable drawable) {
        Intrinsics.checkNotNullParameter(guideId, "guideId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        entries.put(new a(guideId, b(url)), drawable);
    }

    public final synchronized Drawable a(String guideId, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (guideId == null) {
            return null;
        }
        return (Drawable) entries.remove(new a(guideId, b(url)));
    }
}
