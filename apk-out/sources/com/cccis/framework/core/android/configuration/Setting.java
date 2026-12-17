package com.cccis.framework.core.android.configuration;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class Setting<T> implements Serializable {
    private static final long serialVersionUID = 5913759121104829357L;
    private final String name;
    public T value;

    public Setting(String str, T t) {
        this.name = str;
        this.value = t;
    }

    public T getValue() {
        return this.value;
    }

    public void setValue(T t) {
        this.value = t;
    }

    public String getName() {
        return this.name;
    }
}
