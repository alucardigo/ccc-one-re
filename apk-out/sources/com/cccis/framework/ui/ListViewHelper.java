package com.cccis.framework.ui;

import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;

/* JADX INFO: loaded from: classes7.dex */
public final class ListViewHelper {
    public static void refreshListViewDataRow(AbsListView absListView, Object obj) {
        int firstVisiblePosition = absListView.getFirstVisiblePosition();
        int lastVisiblePosition = absListView.getLastVisiblePosition();
        for (int i = firstVisiblePosition; i <= lastVisiblePosition; i++) {
            if (obj == absListView.getItemAtPosition(i)) {
                ((ListAdapter) absListView.getAdapter()).getView(i, absListView.getChildAt(i - firstVisiblePosition), absListView);
                return;
            }
        }
    }

    public static <T> T getViewByPosition(int i, ListView listView) {
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int childCount = (listView.getChildCount() + firstVisiblePosition) - 1;
        if (i < firstVisiblePosition || i > childCount) {
            return (T) listView.getAdapter().getView(i, null, listView);
        }
        return (T) listView.getChildAt(i - firstVisiblePosition);
    }
}
