package com.cccis.cccone.events;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class OpenDrawerEvent {
    private final View drawerView;
    private final Integer gravity;

    public OpenDrawerEvent(View view) {
        this(view, 0);
    }

    public OpenDrawerEvent(int i) {
        this(null, i);
    }

    public OpenDrawerEvent(View view, int i) {
        this.drawerView = view;
        this.gravity = Integer.valueOf(i);
    }

    public View getDrawerView() {
        return this.drawerView;
    }

    public Integer getDrawerGravity() {
        return this.gravity;
    }
}
