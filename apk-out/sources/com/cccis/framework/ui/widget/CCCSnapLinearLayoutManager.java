package com.cccis.framework.ui.widget;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCSnapLinearLayoutManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/framework/ui/widget/CCCSnapLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "ctx", "Landroid/content/Context;", "snapPreference", "", "orientation", "reverseLayout", "", "<init>", "(Landroid/content/Context;IIZ)V", "smoothScrollToPosition", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/recyclerview/widget/RecyclerView$State;", "position", "Companion", "CCCSnapSmoothScroller", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCSnapLinearLayoutManager extends LinearLayoutManager {
    public static final int SNAP_AT_CENTER = 0;
    public static final int SNAP_AT_END = 1;
    public static final int SNAP_AT_START = -1;
    private final int snapPreference;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCSnapLinearLayoutManager(Context ctx, int i, int i2, boolean z) {
        super(ctx, i2, z);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.snapPreference = i;
    }

    public /* synthetic */ CCCSnapLinearLayoutManager(Context context, int i, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? 1 : i2, (i3 & 8) != 0 ? false : z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int position) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CCCSnapSmoothScroller cCCSnapSmoothScroller = new CCCSnapSmoothScroller(context, this.snapPreference);
        cCCSnapSmoothScroller.setTargetPosition(position);
        startSmoothScroll(cCCSnapSmoothScroller);
    }

    /* JADX INFO: compiled from: CCCSnapLinearLayoutManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/ui/widget/CCCSnapLinearLayoutManager$CCCSnapSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "context", "Landroid/content/Context;", "snap", "", "<init>", "(Landroid/content/Context;I)V", "getSnap", "()I", "calculateDtToFit", "viewStart", "viewEnd", "boxStart", "boxEnd", "snapPreference", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class CCCSnapSmoothScroller extends LinearSmoothScroller {
        private final int snap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CCCSnapSmoothScroller(Context context, int i) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.snap = i;
        }

        public final int getSnap() {
            return this.snap;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDtToFit(int viewStart, int viewEnd, int boxStart, int boxEnd, int snapPreference) {
            int i = this.snap;
            if (i == -1) {
                return boxStart - viewStart;
            }
            if (i != 0) {
                return i != 1 ? boxStart - viewStart : boxEnd - viewEnd;
            }
            return (boxStart + ((boxEnd - boxStart) / 2)) - (viewStart + ((viewEnd - viewStart) / 2));
        }
    }
}
