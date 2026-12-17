package sdk.pendo.io.z6;

import android.view.Display;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.w7.g1;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000f\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\bBe\b\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0004\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\tR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\b\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001d"}, d2 = {"Lsdk/pendo/io/z6/e;", "", "", "displayId", "d", "(Ljava/lang/Integer;)I", "e", "b", "a", "", "c", "(Ljava/lang/Integer;)Z", "I", "primaryDisplayId", "", "Ljava/util/Map;", "xOffsetByDisplayId", "widthByDisplayId", "heightByDisplayId", "secondaryYOffset", "f", "()I", "extraWidth", "g", "getMaxSecondaryHeight", "maxSecondaryHeight", "<init>", "(ILjava/util/Map;Ljava/util/Map;Ljava/util/Map;III)V", "h", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class e {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int primaryDisplayId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map<Integer, Integer> xOffsetByDisplayId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map<Integer, Integer> widthByDisplayId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map<Integer, Integer> heightByDisplayId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int secondaryYOffset;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int extraWidth;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int maxSecondaryHeight;

    /* JADX INFO: renamed from: sdk.pendo.io.z6.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lsdk/pendo/io/z6/e$a;", "", "", "Lsdk/pendo/io/w7/g1$a;", "roots", "", "primaryDisplayId", "primaryWidth", "primaryTopInset", "Lsdk/pendo/io/z6/e;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(List<? extends g1.a> roots, int primaryDisplayId, int primaryWidth, int primaryTopInset) {
            View view;
            Intrinsics.checkNotNullParameter(roots, "roots");
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            Iterator<T> it = roots.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference<View> weakReference = ((g1.a) it.next()).a;
                if (weakReference != null && (view = weakReference.get()) != null) {
                    Intrinsics.checkNotNull(view);
                    Display display = view.getDisplay();
                    int displayId = display != null ? display.getDisplayId() : primaryDisplayId;
                    if (displayId != primaryDisplayId) {
                        Integer numValueOf = Integer.valueOf(displayId);
                        Integer num = (Integer) map.get(Integer.valueOf(displayId));
                        if (num == null) {
                            num = 0;
                        }
                        Intrinsics.checkNotNull(num);
                        map.put(numValueOf, Integer.valueOf(Math.max(num.intValue(), view.getWidth())));
                        Integer numValueOf2 = Integer.valueOf(displayId);
                        Integer num2 = (Integer) map2.get(Integer.valueOf(displayId));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        Intrinsics.checkNotNull(num2);
                        map2.put(numValueOf2, Integer.valueOf(Math.max(num2.intValue(), view.getHeight())));
                    }
                }
            }
            HashMap map3 = new HashMap();
            map3.put(Integer.valueOf(primaryDisplayId), 0);
            Set setKeySet = map.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator it2 = CollectionsKt.sorted(setKeySet).iterator();
            int iIntValue = primaryWidth;
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                map3.put(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
                iIntValue += ((Number) MapsKt.getValue(map, Integer.valueOf(iIntValue2))).intValue();
            }
            int i = iIntValue - primaryWidth;
            Collection collectionValues = map2.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Integer num3 = (Integer) CollectionsKt.maxOrNull((Iterable) collectionValues);
            return new e(primaryDisplayId, map3, map, map2, primaryTopInset, i, num3 != null ? num3.intValue() : 0, null);
        }
    }

    private e(int i, Map<Integer, Integer> map, Map<Integer, Integer> map2, Map<Integer, Integer> map3, int i2, int i3, int i4) {
        this.primaryDisplayId = i;
        this.xOffsetByDisplayId = map;
        this.widthByDisplayId = map2;
        this.heightByDisplayId = map3;
        this.secondaryYOffset = i2;
        this.extraWidth = i3;
        this.maxSecondaryHeight = i4;
    }

    public final int a(Integer displayId) {
        if (displayId == null) {
            return 0;
        }
        Integer num = this.heightByDisplayId.get(Integer.valueOf(displayId.intValue()));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int b(Integer displayId) {
        if (displayId == null) {
            return 0;
        }
        Integer num = this.widthByDisplayId.get(Integer.valueOf(displayId.intValue()));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final boolean c(Integer displayId) {
        if (displayId != null) {
            return displayId.intValue() != this.primaryDisplayId && this.xOffsetByDisplayId.containsKey(displayId);
        }
        return false;
    }

    public final int d(Integer displayId) {
        if (displayId == null) {
            return 0;
        }
        Integer num = this.xOffsetByDisplayId.get(Integer.valueOf(displayId.intValue()));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int e(Integer displayId) {
        if (displayId == null) {
            return 0;
        }
        if (displayId.intValue() == this.primaryDisplayId || !this.xOffsetByDisplayId.containsKey(displayId)) {
            return 0;
        }
        return this.secondaryYOffset;
    }

    public /* synthetic */ e(int i, Map map, Map map2, Map map3, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, map, map2, map3, i2, i3, i4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getExtraWidth() {
        return this.extraWidth;
    }

    public final boolean b() {
        return this.extraWidth > 0;
    }

    public final int c() {
        if (b()) {
            return this.secondaryYOffset + this.maxSecondaryHeight;
        }
        return 0;
    }
}
