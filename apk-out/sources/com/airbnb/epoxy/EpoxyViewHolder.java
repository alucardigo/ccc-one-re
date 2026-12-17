package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes5.dex */
public class EpoxyViewHolder extends RecyclerView.ViewHolder {
    private EpoxyHolder epoxyHolder;
    private EpoxyModel epoxyModel;
    ViewHolderState.ViewState initialViewState;
    private ViewParent parent;
    private List<Object> payloads;

    public EpoxyViewHolder(ViewParent viewParent, View view, boolean z) {
        super(view);
        this.parent = viewParent;
        if (z) {
            ViewHolderState.ViewState viewState = new ViewHolderState.ViewState();
            this.initialViewState = viewState;
            viewState.save(this.itemView);
        }
    }

    void restoreInitialViewState() {
        ViewHolderState.ViewState viewState = this.initialViewState;
        if (viewState != null) {
            viewState.restore(this.itemView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bind(EpoxyModel epoxyModel, EpoxyModel<?> epoxyModel2, List<Object> list, int i) {
        this.payloads = list;
        if (this.epoxyHolder == null && (epoxyModel instanceof EpoxyModelWithHolder)) {
            EpoxyHolder epoxyHolderCreateNewHolder = ((EpoxyModelWithHolder) epoxyModel).createNewHolder(this.parent);
            this.epoxyHolder = epoxyHolderCreateNewHolder;
            epoxyHolderCreateNewHolder.bindView(this.itemView);
        }
        this.parent = null;
        boolean z = epoxyModel instanceof GeneratedModel;
        if (z) {
            ((GeneratedModel) epoxyModel).handlePreBind(this, objectToBind(), i);
        }
        epoxyModel.preBind(objectToBind(), epoxyModel2);
        if (epoxyModel2 != null) {
            epoxyModel.bind(objectToBind(), epoxyModel2);
        } else if (list.isEmpty()) {
            epoxyModel.bind(objectToBind());
        } else {
            epoxyModel.bind(objectToBind(), list);
        }
        if (z) {
            ((GeneratedModel) epoxyModel).handlePostBind(objectToBind(), i);
        }
        this.epoxyModel = epoxyModel;
    }

    Object objectToBind() {
        EpoxyHolder epoxyHolder = this.epoxyHolder;
        return epoxyHolder != null ? epoxyHolder : this.itemView;
    }

    public void unbind() {
        assertBound();
        this.epoxyModel.unbind(objectToBind());
        this.epoxyModel = null;
        this.payloads = null;
    }

    public void visibilityStateChanged(int i) {
        assertBound();
        this.epoxyModel.onVisibilityStateChanged(i, objectToBind());
    }

    public void visibilityChanged(float f, float f2, int i, int i2) {
        assertBound();
        this.epoxyModel.onVisibilityChanged(f, f2, i, i2, objectToBind());
    }

    public List<Object> getPayloads() {
        assertBound();
        return this.payloads;
    }

    public EpoxyModel<?> getModel() {
        assertBound();
        return this.epoxyModel;
    }

    public EpoxyHolder getHolder() {
        assertBound();
        return this.epoxyHolder;
    }

    private void assertBound() {
        if (this.epoxyModel == null) {
            throw new IllegalStateException("This holder is not currently bound.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
    public String toString() {
        return "EpoxyViewHolder{epoxyModel=" + this.epoxyModel + ", view=" + this.itemView + ", super=" + super.toString() + AbstractJsonLexerKt.END_OBJ;
    }
}
