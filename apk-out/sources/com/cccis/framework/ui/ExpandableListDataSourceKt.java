package com.cccis.framework.ui;

import android.view.View;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpandableListDataSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u001e\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¨\u0006\u000b"}, d2 = {"restoreState", "", "Landroid/widget/ExpandableListView;", "adapter", "Landroid/widget/ExpandableListAdapter;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/framework/ui/ExpandableListDataSource$SavedState;", "applyToAllCells", "action", "Lkotlin/Function1;", "Landroid/view/View;", "FrameworkUI"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ExpandableListDataSourceKt {
    public static final void restoreState(ExpandableListView expandableListView, ExpandableListAdapter adapter, ExpandableListDataSource.SavedState state) {
        Intrinsics.checkNotNullParameter(expandableListView, "<this>");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(state, "state");
        int groupCount = adapter.getGroupCount();
        int i = 0;
        for (Object obj : state.getGroupExpandedArray()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((Boolean) obj).booleanValue() && i < groupCount) {
                expandableListView.expandGroup(i);
            }
            i = i2;
        }
        expandableListView.setSelection(state.getFirstVisiblePosition());
    }

    public static final void applyToAllCells(ExpandableListView expandableListView, Function1<? super View, Unit> action) {
        Intrinsics.checkNotNullParameter(expandableListView, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int childCount = expandableListView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = expandableListView.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            action.invoke(childAt);
        }
    }
}
