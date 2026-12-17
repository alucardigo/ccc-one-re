package com.airbnb.epoxy;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface GroupModelBuilder extends ModelCollector {
    /* JADX INFO: renamed from: id */
    GroupModelBuilder mo10299id(long j);

    /* JADX INFO: renamed from: id */
    GroupModelBuilder mo10300id(long j, long j2);

    /* JADX INFO: renamed from: id */
    GroupModelBuilder mo10301id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    GroupModelBuilder mo10302id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    GroupModelBuilder mo10303id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    GroupModelBuilder mo10304id(Number... numberArr);

    /* JADX INFO: renamed from: layout */
    GroupModelBuilder mo10305layout(int i);

    GroupModelBuilder onBind(OnModelBoundListener<GroupModel_, ModelGroupHolder> onModelBoundListener);

    GroupModelBuilder onUnbind(OnModelUnboundListener<GroupModel_, ModelGroupHolder> onModelUnboundListener);

    GroupModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<GroupModel_, ModelGroupHolder> onModelVisibilityChangedListener);

    GroupModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<GroupModel_, ModelGroupHolder> onModelVisibilityStateChangedListener);

    /* JADX INFO: renamed from: shouldSaveViewState */
    GroupModelBuilder mo10306shouldSaveViewState(boolean z);

    /* JADX INFO: renamed from: spanSizeOverride */
    GroupModelBuilder mo10307spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
