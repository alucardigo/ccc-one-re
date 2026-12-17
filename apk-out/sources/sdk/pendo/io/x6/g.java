package sdk.pendo.io.x6;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.w7.e1;
import sdk.pendo.io.w7.f1;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\f\u0010\n\u001a\u00020\t*\u00020\u0002H\u0002J\"\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lsdk/pendo/io/x6/g;", "Lsdk/pendo/io/x6/o;", "Landroid/view/View;", Promotion.ACTION_VIEW, "", "x", "y", "Lsdk/pendo/io/x6/g$a;", "b", "", "a", "root", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class g implements o {
    public static final g a = new g();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0014"}, d2 = {"Lsdk/pendo/io/x6/g$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Landroid/view/View;", "a", "Landroid/view/View;", "b", "()Landroid/view/View;", Promotion.ACTION_VIEW, "Z", "()Z", "preferred", "<init>", "(Landroid/view/View;Z)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean preferred;

        public a(View view, boolean z) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            this.preferred = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getPreferred() {
            return this.preferred;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final View getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.areEqual(this.view, aVar.view) && this.preferred == aVar.preferred;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            int iHashCode = this.view.hashCode() * 31;
            boolean z = this.preferred;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "Hit(view=" + this.view + ", preferred=" + this.preferred + ")";
        }
    }

    private g() {
    }

    private final a b(View view, int x, int y) {
        a aVar = null;
        if (!p.a(view, x, y)) {
            return null;
        }
        boolean zA = a(view);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                a aVarB = b(childAt, x, y);
                if (aVarB != null) {
                    if (aVarB.getPreferred()) {
                        return aVarB;
                    }
                    if (aVar == null) {
                        aVar = aVarB;
                    }
                }
            }
            if (aVar != null) {
                return zA ? new a(view, true) : aVar;
            }
        }
        return new a(view, zA);
    }

    @Override // sdk.pendo.io.x6.o
    public View a(View root, int x, int y) {
        Intrinsics.checkNotNullParameter(root, "root");
        a aVarB = b(root, x, y);
        if (aVarB != null) {
            return aVarB.getView();
        }
        return null;
    }

    private final boolean a(View view) {
        return e1.b(view) || f1.a.h(view);
    }
}
