package sdk.pendo.io.x6;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Lsdk/pendo/io/x6/n;", "Lsdk/pendo/io/x6/o;", "Landroid/view/View;", "root", "", "x", "y", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class n implements o {
    public static final n a = new n();

    private n() {
    }

    @Override // sdk.pendo.io.x6.o
    public View a(View root, int x, int y) {
        View viewA;
        Intrinsics.checkNotNullParameter(root, "root");
        if (!p.a(root, x, y)) {
            return null;
        }
        if (root instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) root;
            int childCount = viewGroup.getChildCount();
            do {
                childCount--;
                if (-1 < childCount) {
                    View childAt = viewGroup.getChildAt(childCount);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    viewA = a(childAt, x, y);
                }
            } while (viewA == null);
            return viewA;
        }
        return root;
    }
}
