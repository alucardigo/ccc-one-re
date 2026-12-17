package sdk.pendo.io.w7;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\f\u0011B)\u0012\u0006\u0010*\u001a\u00020)\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b+\u0010,J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u00020\bH\u0014R\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u001c\u001a\u00020\u00068\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lsdk/pendo/io/w7/k0;", "Landroid/view/View;", "", "getReference", "", "getFeatureSelector", "Lsdk/pendo/io/w7/k0$b;", "newStatus", "", "setStatus", "Lsdk/pendo/io/w7/k0$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "a", "onDetachedFromWindow", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", TypedValues.Custom.S_REFERENCE, "b", "Ljava/lang/String;", "featureSelector", "c", "Lsdk/pendo/io/w7/k0$b;", "getStatus$pendoIO_release", "()Lsdk/pendo/io/w7/k0$b;", "setStatus$pendoIO_release", "(Lsdk/pendo/io/w7/k0$b;)V", "getStatus$pendoIO_release$annotations", "()V", NotificationCompat.CATEGORY_STATUS, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "listeners", "e", "Ljava/lang/Object;", "getSemanticsStrongRef", "()Ljava/lang/Object;", "setSemanticsStrongRef", "(Ljava/lang/Object;)V", "semanticsStrongRef", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Ljava/lang/ref/WeakReference;Ljava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class k0 extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private WeakReference<Object> reference;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String featureSelector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private b status;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ArrayList<a> listeners;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Object semanticsStrongRef;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lsdk/pendo/io/w7/k0$a;", "", "Lsdk/pendo/io/w7/k0$b;", "newStatus", "", "a", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public interface a {
        void a(b newStatus);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lsdk/pendo/io/w7/k0$b;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "UPDATED", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public enum b {
        ENABLED,
        DISABLED,
        UPDATED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, WeakReference<Object> reference, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reference, "reference");
        this.reference = reference;
        this.featureSelector = str;
        this.status = b.ENABLED;
    }

    public static /* synthetic */ void getStatus$pendoIO_release$annotations() {
    }

    public final void a(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.listeners == null) {
            this.listeners = new ArrayList<>();
        }
        ArrayList<a> arrayList = this.listeners;
        if (arrayList != null) {
            arrayList.add(listener);
        }
    }

    public final String getFeatureSelector() {
        return this.featureSelector;
    }

    public final Object getReference() {
        Object obj = this.semanticsStrongRef;
        return obj == null ? this.reference.get() : obj;
    }

    public final Object getSemanticsStrongRef() {
        return this.semanticsStrongRef;
    }

    /* JADX INFO: renamed from: getStatus$pendoIO_release, reason: from getter */
    public final b getStatus() {
        return this.status;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.semanticsStrongRef = null;
    }

    public final void setSemanticsStrongRef(Object obj) {
        this.semanticsStrongRef = obj;
    }

    public final void setStatus(b newStatus) {
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        this.status = newStatus;
        ArrayList<a> arrayList = this.listeners;
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(this.status);
            }
        }
    }

    public final void setStatus$pendoIO_release(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.status = bVar;
    }
}
