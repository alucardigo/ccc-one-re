package sdk.pendo.io.v7;

import android.graphics.Rect;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.m;
import sdk.pendo.io.l7.t;
import sdk.pendo.io.l7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.w7.g1;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¨\u0006\u0012"}, d2 = {"Lsdk/pendo/io/v7/h;", "", "", "Landroid/graphics/Rect;", "a", "", "b", "Lsdk/pendo/io/w7/g1$a;", "roots", "Lsdk/pendo/io/l7/t;", "privacyConfig", "Lsdk/pendo/io/l7/v;", "displayData", "Lsdk/pendo/io/z6/e;", "displayLayout", "Lsdk/pendo/io/n7/w;", "Lsdk/pendo/io/l7/m;", "privacyConfigFacade", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public interface h {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        public static List<Rect> a(h hVar) {
            return CollectionsKt.emptyList();
        }

        public static void b(h hVar) {
        }

        public static List<w> a(h hVar, List<? extends g1.a> roots, m privacyConfigFacade, v displayData, sdk.pendo.io.z6.e displayLayout) {
            Intrinsics.checkNotNullParameter(roots, "roots");
            Intrinsics.checkNotNullParameter(privacyConfigFacade, "privacyConfigFacade");
            Intrinsics.checkNotNullParameter(displayData, "displayData");
            Intrinsics.checkNotNullParameter(displayLayout, "displayLayout");
            return hVar.a(roots, privacyConfigFacade.getBackendConfig(), displayData, displayLayout);
        }
    }

    List<Rect> a();

    List<w> a(List<? extends g1.a> roots, m privacyConfigFacade, v displayData, sdk.pendo.io.z6.e displayLayout);

    List<w> a(List<? extends g1.a> roots, t privacyConfig, v displayData, sdk.pendo.io.z6.e displayLayout);

    void b();
}
