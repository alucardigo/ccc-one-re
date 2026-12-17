package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.tasksTab.TaskActionsDelegate;
import com.cccis.cccone.views.workFile.areas.tasksTab.viewModels.TaskViewModel;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface WorkfileCardTaskBindingModelBuilder {
    WorkfileCardTaskBindingModelBuilder delegate(TaskActionsDelegate taskActionsDelegate);

    /* JADX INFO: renamed from: id */
    WorkfileCardTaskBindingModelBuilder mo10481id(long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardTaskBindingModelBuilder mo10482id(long j, long j2);

    /* JADX INFO: renamed from: id */
    WorkfileCardTaskBindingModelBuilder mo10483id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    WorkfileCardTaskBindingModelBuilder mo10484id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    WorkfileCardTaskBindingModelBuilder mo10485id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    WorkfileCardTaskBindingModelBuilder mo10486id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    WorkfileCardTaskBindingModelBuilder mo10487layout(int i);

    WorkfileCardTaskBindingModelBuilder onBind(OnModelBoundListener<WorkfileCardTaskBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    WorkfileCardTaskBindingModelBuilder onUnbind(OnModelUnboundListener<WorkfileCardTaskBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    WorkfileCardTaskBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<WorkfileCardTaskBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    WorkfileCardTaskBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<WorkfileCardTaskBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    WorkfileCardTaskBindingModelBuilder mo10488spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    WorkfileCardTaskBindingModelBuilder task(TaskViewModel taskViewModel);
}
