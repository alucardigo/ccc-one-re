package com.airbnb.epoxy;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@EpoxyBuildScope
public interface CarouselModelBuilder {
    CarouselModelBuilder hasFixedSize(boolean z);

    /* JADX INFO: renamed from: id */
    CarouselModelBuilder mo10569id(long j);

    /* JADX INFO: renamed from: id */
    CarouselModelBuilder mo10570id(long j, long j2);

    /* JADX INFO: renamed from: id */
    CarouselModelBuilder mo10571id(CharSequence charSequence);

    /* JADX INFO: renamed from: id */
    CarouselModelBuilder mo10572id(CharSequence charSequence, long j);

    /* JADX INFO: renamed from: id */
    CarouselModelBuilder mo10573id(CharSequence charSequence, CharSequence... charSequenceArr);

    /* JADX INFO: renamed from: id */
    CarouselModelBuilder mo10574id(Number... numberArr);

    CarouselModelBuilder initialPrefetchItemCount(int i);

    CarouselModelBuilder models(List<? extends EpoxyModel<?>> list);

    CarouselModelBuilder numViewsToShowOnScreen(float f);

    CarouselModelBuilder onBind(OnModelBoundListener<CarouselModel_, Carousel> onModelBoundListener);

    CarouselModelBuilder onUnbind(OnModelUnboundListener<CarouselModel_, Carousel> onModelUnboundListener);

    CarouselModelBuilder onVisibilityChanged(OnModelVisibilityChangedListener<CarouselModel_, Carousel> onModelVisibilityChangedListener);

    CarouselModelBuilder onVisibilityStateChanged(OnModelVisibilityStateChangedListener<CarouselModel_, Carousel> onModelVisibilityStateChangedListener);

    CarouselModelBuilder padding(Carousel.Padding padding);

    CarouselModelBuilder paddingDp(int i);

    CarouselModelBuilder paddingRes(int i);

    /* JADX INFO: renamed from: spanSizeOverride */
    CarouselModelBuilder mo10576spanSizeOverride(EpoxyModel.SpanSizeOverrideCallback spanSizeOverrideCallback);
}
