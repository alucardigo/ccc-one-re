package com.cccis.framework.ui.behavior;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseBehavior<T> implements Behavior {
    protected final T attachedObject;

    @Override // com.cccis.framework.ui.behavior.Behavior
    public abstract void attach();

    @Override // com.cccis.framework.ui.behavior.Behavior
    public abstract void detach();

    public BaseBehavior(T t) {
        this.attachedObject = t;
    }
}
