package com.cccis.cccone.views.workFile.areas.common.widget.swipe;

import android.content.Context;
import android.util.AttributeSet;
import com.cccis.framework.core.common.api.Tracer;
import com.xenione.libs.swipemaker.AbsCoordinatorLayout;
import com.xenione.libs.swipemaker.R;
import com.xenione.libs.swipemaker.SwipeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ElasticCoordinatorLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/CCCAbsCoordinatorLayout;", "Lcom/xenione/libs/swipemaker/AbsCoordinatorLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "configureInitialAnchors", "", "sync", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class CCCAbsCoordinatorLayout extends AbsCoordinatorLayout {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CCCAbsCoordinatorLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CCCAbsCoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public abstract void configureInitialAnchors();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCAbsCoordinatorLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.initializeViews = new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.common.widget.swipe.CCCAbsCoordinatorLayout$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CCCAbsCoordinatorLayout._init_$lambda$0(this.f$0);
            }
        };
    }

    public /* synthetic */ CCCAbsCoordinatorLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    static final void _init_$lambda$0(CCCAbsCoordinatorLayout cCCAbsCoordinatorLayout) {
        try {
            SwipeLayout swipeLayout = (SwipeLayout) cCCAbsCoordinatorLayout.findViewById(R.id.foregroundView);
            if (swipeLayout != null) {
                swipeLayout.translateTo(0);
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to initialize SwipeLayout anchor to 0", new Object[0]);
        }
    }

    @Override // com.xenione.libs.swipemaker.AbsCoordinatorLayout
    public void sync() {
        configureInitialAnchors();
        super.sync();
    }
}
