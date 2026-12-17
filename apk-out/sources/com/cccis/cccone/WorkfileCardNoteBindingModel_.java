package com.cccis.cccone;

import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.GeneratedModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.notes.NoteActionDelegate;
import com.cccis.cccone.views.workFile.areas.notes.NoteViewModel;

/* JADX INFO: loaded from: classes5.dex */
public class WorkfileCardNoteBindingModel_ extends DataBindingEpoxyModel implements GeneratedModel<DataBindingEpoxyModel.DataBindingHolder>, WorkfileCardNoteBindingModelBuilder {
    private NoteActionDelegate delegate;
    private NoteViewModel note;
    private OnModelBoundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener_epoxyGeneratedModel;
    private OnModelUnboundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener_epoxyGeneratedModel;
    private OnModelVisibilityChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener_epoxyGeneratedModel;
    private OnModelVisibilityStateChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener_epoxyGeneratedModel;

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePreBind(EpoxyViewHolder epoxyViewHolder, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardNoteBindingModelBuilder onBind(OnModelBoundListener onModelBoundListener) {
        return onBind((OnModelBoundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelBoundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardNoteBindingModelBuilder onUnbind(OnModelUnboundListener onModelUnboundListener) {
        return onUnbind((OnModelUnboundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelUnboundListener);
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardNoteBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener onModelVisibilityChangedListener) {
        return onVisibilityChanged((OnModelVisibilityChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityChangedListener);
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public /* bridge */ /* synthetic */ WorkfileCardNoteBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener onModelVisibilityStateChangedListener) {
        return onVisibilityStateChanged((OnModelVisibilityStateChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder>) onModelVisibilityStateChangedListener);
    }

    @Override // com.airbnb.epoxy.GeneratedModel
    public void handlePostBind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder, int i) {
        OnModelBoundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener = this.onModelBoundListener_epoxyGeneratedModel;
        if (onModelBoundListener != null) {
            onModelBoundListener.onModelBound(this, dataBindingHolder, i);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public WorkfileCardNoteBindingModel_ onBind(OnModelBoundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener) {
        onMutation();
        this.onModelBoundListener_epoxyGeneratedModel = onModelBoundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel, com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void unbind(DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        super.unbind(dataBindingHolder);
        OnModelUnboundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener = this.onModelUnboundListener_epoxyGeneratedModel;
        if (onModelUnboundListener != null) {
            onModelUnboundListener.onModelUnbound(this, dataBindingHolder);
        }
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public WorkfileCardNoteBindingModel_ onUnbind(OnModelUnboundListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener) {
        onMutation();
        this.onModelUnboundListener_epoxyGeneratedModel = onModelUnboundListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityStateChanged(int i, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityStateChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener = this.onModelVisibilityStateChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityStateChangedListener != null) {
            onModelVisibilityStateChangedListener.onVisibilityStateChanged(this, dataBindingHolder, i);
        }
        super.onVisibilityStateChanged(i, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public WorkfileCardNoteBindingModel_ onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener) {
        onMutation();
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = onModelVisibilityStateChangedListener;
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModelWithHolder, com.airbnb.epoxy.EpoxyModel
    public void onVisibilityChanged(float f, float f2, int i, int i2, DataBindingEpoxyModel.DataBindingHolder dataBindingHolder) {
        OnModelVisibilityChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener = this.onModelVisibilityChangedListener_epoxyGeneratedModel;
        if (onModelVisibilityChangedListener != null) {
            onModelVisibilityChangedListener.onVisibilityChanged(this, dataBindingHolder, f, f2, i, i2);
        }
        super.onVisibilityChanged(f, f2, i, i2, dataBindingHolder);
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public WorkfileCardNoteBindingModel_ onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardNoteBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener) {
        onMutation();
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = onModelVisibilityChangedListener;
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public WorkfileCardNoteBindingModel_ note(NoteViewModel noteViewModel) {
        onMutation();
        this.note = noteViewModel;
        return this;
    }

    public NoteViewModel note() {
        return this.note;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    public WorkfileCardNoteBindingModel_ delegate(NoteActionDelegate noteActionDelegate) {
        onMutation();
        this.delegate = noteActionDelegate;
        return this;
    }

    public NoteActionDelegate delegate() {
        return this.delegate;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10377id(long j) {
        super.mo10377id(j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10382id(Number... numberArr) {
        super.mo10382id(numberArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10378id(long j, long j2) {
        super.mo10378id(j, j2);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10379id(CharSequence charSequence) {
        super.mo10379id(charSequence);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10381id(CharSequence charSequence, CharSequence... charSequenceArr) {
        super.mo10381id(charSequence, charSequenceArr);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: id, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10380id(CharSequence charSequence, long j) {
        super.mo10380id(charSequence, j);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: layout, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10383layout(int i) {
        super.mo10383layout(i);
        return this;
    }

    @Override // com.cccis.cccone.WorkfileCardNoteBindingModelBuilder
    /* JADX INFO: renamed from: spanSizeOverride, reason: merged with bridge method [inline-methods] */
    public WorkfileCardNoteBindingModel_ mo10384spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback) {
        super.mo10384spanSizeOverride(spanSizeOverrideCallback);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardNoteBindingModel_ show2() {
        super.show2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: show */
    public WorkfileCardNoteBindingModel_ show2(boolean z) {
        super.show2(z);
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: hide */
    public WorkfileCardNoteBindingModel_ hide2() {
        super.hide2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    protected int getDefaultLayout() {
        return R.layout.epoxy_workfile_card_note;
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding) {
        viewDataBinding.setVariable(27, this.note);
        viewDataBinding.setVariable(11, this.delegate);
    }

    @Override // com.airbnb.epoxy.DataBindingEpoxyModel
    protected void setDataBindingVariables(ViewDataBinding viewDataBinding, EpoxyModel epoxyModel) {
        if (!(epoxyModel instanceof WorkfileCardNoteBindingModel_)) {
            setDataBindingVariables(viewDataBinding);
            return;
        }
        WorkfileCardNoteBindingModel_ workfileCardNoteBindingModel_ = (WorkfileCardNoteBindingModel_) epoxyModel;
        NoteViewModel noteViewModel = this.note;
        if (noteViewModel == null ? workfileCardNoteBindingModel_.note != null : !noteViewModel.equals(workfileCardNoteBindingModel_.note)) {
            viewDataBinding.setVariable(27, this.note);
        }
        NoteActionDelegate noteActionDelegate = this.delegate;
        if ((noteActionDelegate == null) != (workfileCardNoteBindingModel_.delegate == null)) {
            viewDataBinding.setVariable(11, noteActionDelegate);
        }
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    /* JADX INFO: renamed from: reset */
    public WorkfileCardNoteBindingModel_ reset2() {
        this.onModelBoundListener_epoxyGeneratedModel = null;
        this.onModelUnboundListener_epoxyGeneratedModel = null;
        this.onModelVisibilityStateChangedListener_epoxyGeneratedModel = null;
        this.onModelVisibilityChangedListener_epoxyGeneratedModel = null;
        this.note = null;
        this.delegate = null;
        super.reset2();
        return this;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WorkfileCardNoteBindingModel_) || !super.equals(obj)) {
            return false;
        }
        WorkfileCardNoteBindingModel_ workfileCardNoteBindingModel_ = (WorkfileCardNoteBindingModel_) obj;
        if ((this.onModelBoundListener_epoxyGeneratedModel == null) != (workfileCardNoteBindingModel_.onModelBoundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelUnboundListener_epoxyGeneratedModel == null) != (workfileCardNoteBindingModel_.onModelUnboundListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null) != (workfileCardNoteBindingModel_.onModelVisibilityStateChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        if ((this.onModelVisibilityChangedListener_epoxyGeneratedModel == null) != (workfileCardNoteBindingModel_.onModelVisibilityChangedListener_epoxyGeneratedModel == null)) {
            return false;
        }
        NoteViewModel noteViewModel = this.note;
        if (noteViewModel == null ? workfileCardNoteBindingModel_.note == null : noteViewModel.equals(workfileCardNoteBindingModel_.note)) {
            return (this.delegate == null) == (workfileCardNoteBindingModel_.delegate == null);
        }
        return false;
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public int hashCode() {
        int iHashCode = ((((((((super.hashCode() * 31) + (this.onModelBoundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelUnboundListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityStateChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31) + (this.onModelVisibilityChangedListener_epoxyGeneratedModel != null ? 1 : 0)) * 31;
        NoteViewModel noteViewModel = this.note;
        return ((iHashCode + (noteViewModel != null ? noteViewModel.hashCode() : 0)) * 31) + (this.delegate == null ? 0 : 1);
    }

    @Override // com.airbnb.epoxy.EpoxyModel
    public String toString() {
        return "WorkfileCardNoteBindingModel_{note=" + this.note + ", delegate=" + this.delegate + "}" + super.toString();
    }
}
