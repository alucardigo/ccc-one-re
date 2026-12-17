package com.cccis.cccone.events;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class CloseNavigationDrawerEvent {
    private View drawerView;
    private Integer gravity;

    public CloseNavigationDrawerEvent(View view) {
        this.drawerView = view;
    }

    public CloseNavigationDrawerEvent(int i) {
        this.gravity = Integer.valueOf(i);
    }

    public View getDrawerView() {
        return this.drawerView;
    }

    public Integer getDrawerGravity() {
        return this.gravity;
    }
}
