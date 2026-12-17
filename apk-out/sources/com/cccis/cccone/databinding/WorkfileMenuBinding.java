package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.viewbinding.ViewBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileMenuBinding implements ViewBinding {
    private final ListView rootView;
    public final ListView workfileMenuList;

    private WorkfileMenuBinding(ListView listView, ListView listView2) {
        this.rootView = listView;
        this.workfileMenuList = listView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ListView getRoot() {
        return this.rootView;
    }

    public static WorkfileMenuBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WorkfileMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.workfile_menu, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static WorkfileMenuBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ListView listView = (ListView) view;
        return new WorkfileMenuBinding(listView, listView);
    }
}
