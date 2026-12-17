package sdk.pendo.io.f7;

import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\t"}, d2 = {"Lsdk/pendo/io/f7/e;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "node", "", "a", "b", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class e {
    public static final e a = new e();

    private e() {
    }

    public final boolean a(SemanticsNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Iterable config = node.getConfig();
        if ((config instanceof Collection) && ((Collection) config).isEmpty()) {
            return false;
        }
        Iterator it = config.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((SemanticsPropertyKey) ((Map.Entry) it.next()).getKey()).getName(), SemanticsProperties.INSTANCE.getProgressBarRangeInfo().getName())) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(SemanticsNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> entry : node.getConfig()) {
            String name = entry.getKey().getName();
            if (Intrinsics.areEqual(name, SemanticsProperties.INSTANCE.getProgressBarRangeInfo().getName())) {
                z = true;
            } else if (Intrinsics.areEqual(name, "Role")) {
                if (Intrinsics.areEqual(String.valueOf(entry.getValue()), "Slider")) {
                    z2 = true;
                }
            } else if (Intrinsics.areEqual(name, "SetProgress")) {
                z3 = true;
            }
            if (z && (z2 || z3)) {
                return true;
            }
        }
        return false;
    }
}
