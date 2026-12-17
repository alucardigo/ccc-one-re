package com.cccis.framework.ui.views.settings;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SettingItem {
    protected final Context context;
    protected final String hint;
    protected final String title;

    public abstract View getView();

    protected void onSelected() {
    }

    public SettingItem(String str, String str2, Context context) {
        this.title = str;
        this.context = context;
        this.hint = str2;
    }

    public void select() {
        onSelected();
    }

    public View createView(ViewGroup viewGroup) {
        return getView();
    }
}
