package com.cccis.framework.core.android.objectModel;

import com.cccis.framework.core.common.api.Tracer;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseModel implements IDisposable {
    private boolean isDisposed;
    private WeakReference<ModelListener> modelListener;
    private final List<IDisposable> disposables = new ArrayList();
    protected final PropertyChangeSupport propertyChangeSupport = new PropertyChangeSupport(this);

    public void addPropertyChangedListener(PropertyChangeListener propertyChangeListener) {
        this.propertyChangeSupport.addPropertyChangeListener(propertyChangeListener);
    }

    public void removePropertyChangedListener(PropertyChangeListener propertyChangeListener) {
        this.propertyChangeSupport.removePropertyChangeListener(propertyChangeListener);
    }

    public void setListener(ModelListener modelListener) {
        this.modelListener = modelListener == null ? null : new WeakReference<>(modelListener);
    }

    protected void fireOnModelUpdated(String str) {
        ModelListener modelListener;
        WeakReference<ModelListener> weakReference = this.modelListener;
        if (weakReference != null && (modelListener = weakReference.get()) != null) {
            modelListener.onModelUpdated(this, str);
        }
        this.propertyChangeSupport.firePropertyChange(new PropertyChangeEvent(this, str, null, null));
    }

    private void removePropertyChangedListeners() {
        for (PropertyChangeListener propertyChangeListener : this.propertyChangeSupport.getPropertyChangeListeners()) {
            this.propertyChangeSupport.removePropertyChangeListener(propertyChangeListener);
        }
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public boolean isDisposed() {
        return this.isDisposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.isDisposed) {
            return;
        }
        this.modelListener = null;
        removePropertyChangedListeners();
        Iterator<IDisposable> it = this.disposables.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.disposables.clear();
        onDispose();
        this.isDisposed = true;
    }

    protected void addDisposable(IDisposable iDisposable) {
        if (this.disposables.contains(iDisposable)) {
            return;
        }
        this.disposables.add(iDisposable);
    }

    protected void onDispose() {
        Tracer.traceDebug("%s disposed.", getClass().getSimpleName());
    }
}
