package com.cccis.cccone;

import com.airbnb.epoxy.DataBindingEpoxyModel;
import com.airbnb.epoxy.EpoxyBuildScope;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.OnModelBoundListener;
import com.airbnb.epoxy.OnModelUnboundListener;
import com.airbnb.epoxy.OnModelVisibilityChangedListener;
import com.airbnb.epoxy.OnModelVisibilityStateChangedListener;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPaletteItem;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerDelegate;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface SelectColorCellBindingModelBuilder {
    SelectColorCellBindingModelBuilder delegate(ColorPickerDelegate colorPickerDelegate);

    /* JADX INFO: renamed from: id */
    SelectColorCellBindingModelBuilder mo10361id(long j);

    /* JADX INFO: renamed from: id */
    SelectColorCellBindingModelBuilder mo10362id(long j, long j2);

    /* JADX INFO: renamed from: id */
    SelectColorCellBindingModelBuilder mo10363id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    SelectColorCellBindingModelBuilder mo10364id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    SelectColorCellBindingModelBuilder mo10365id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    SelectColorCellBindingModelBuilder mo10366id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    SelectColorCellBindingModelBuilder mo10367layout(int i);

    SelectColorCellBindingModelBuilder onBind(OnModelBoundListener<SelectColorCellBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelBoundListener);

    SelectColorCellBindingModelBuilder onUnbind(OnModelUnboundListener<SelectColorCellBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelUnboundListener);

    SelectColorCellBindingModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<SelectColorCellBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityChangedListener);

    SelectColorCellBindingModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<SelectColorCellBindingModel_, DataBindingEpoxyModel.DataBindingHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: spanSizeOverride */
    SelectColorCellBindingModelBuilder mo10368spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);

    SelectColorCellBindingModelBuilder viewModel(ColorPaletteItem colorPaletteItem);
}
