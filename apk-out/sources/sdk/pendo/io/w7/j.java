package sdk.pendo.io.w7;

import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\"!\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroid/view/View;", "", "a", "Ljava/lang/Class;", "Lkotlin/Lazy;", "()Ljava/lang/Class;", "abstractComposeViewClass", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class j {
    private static final Lazy a = LazyKt.lazy(a.a);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<Class<?>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke() {
            try {
                return Class.forName("androidx.compose.ui.platform.AbstractComposeView");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    private static final Class<?> a() {
        return (Class) a.getValue();
    }

    public static final boolean a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Class<?> clsA = a();
        return clsA != null && clsA.isInstance(view);
    }
}
