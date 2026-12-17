package sdk.pendo.io.d7;

import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.webkit.WebView;
import android.widget.VideoView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR)\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\f0\u00078@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0013"}, d2 = {"Lsdk/pendo/io/d7/g;", "", "Landroid/view/View;", Promotion.ACTION_VIEW, "", "a", "(Landroid/view/View;)Z", "", "", "b", "Ljava/util/List;", "OPTIONAL_MEDIA_VIEW_CLASS_NAMES", "Ljava/lang/Class;", "c", "Lkotlin/Lazy;", "()Ljava/util/List;", "optionalMediaViewClasses", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class g {
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final List<String> OPTIONAL_MEDIA_VIEW_CLASS_NAMES = CollectionsKt.listOf((Object[]) new String[]{"com.google.android.exoplayer2.ui.PlayerView", "com.google.android.exoplayer2.ui.StyledPlayerView", "com.google.android.exoplayer2.ui.SimpleExoPlayerView", "com.google.android.exoplayer2.ui.PlayerControlView", "androidx.media3.ui.PlayerView", "androidx.media3.ui.LegacyPlayerControlView", "androidx.media3.ui.PlayerControlView"});

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Lazy optionalMediaViewClasses = LazyKt.lazy(a.a);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Ljava/lang/Class;", "Landroid/view/View;", "a", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<List<? extends Class<? extends View>>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Class<? extends View>> invoke() {
            Class<?> cls;
            List list = g.OPTIONAL_MEDIA_VIEW_CLASS_NAMES;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    cls = Class.forName((String) it.next());
                    if (View.class.isAssignableFrom(cls)) {
                        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out android.view.View>");
                    } else {
                        cls = null;
                    }
                } catch (Throwable unused) {
                }
                if (cls != null) {
                    arrayList.add(cls);
                }
            }
            return arrayList;
        }
    }

    private g() {
    }

    public final List<Class<? extends View>> b() {
        return (List) optionalMediaViewClasses.getValue();
    }

    public final boolean a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if ((view instanceof WebView) || (view instanceof VideoView) || (view instanceof SurfaceView) || (view instanceof TextureView)) {
            return true;
        }
        List<Class<? extends View>> listB = b();
        if ((listB instanceof Collection) && listB.isEmpty()) {
            return false;
        }
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            if (((Class) it.next()).isInstance(view)) {
                return true;
            }
        }
        return false;
    }
}
