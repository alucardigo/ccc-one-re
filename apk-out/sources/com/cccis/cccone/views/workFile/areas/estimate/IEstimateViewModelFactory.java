package com.cccis.cccone.views.workFile.areas.estimate;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: EstimateViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IEstimateViewModelFactory extends ViewModelProvider.Factory {

    /* JADX INFO: compiled from: EstimateViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <T extends ViewModel> T create(IEstimateViewModelFactory iEstimateViewModelFactory, Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return (T) IEstimateViewModelFactory.super.create(modelClass);
        }

        @Deprecated
        public static <T extends ViewModel> T create(IEstimateViewModelFactory iEstimateViewModelFactory, Class<T> modelClass, CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) IEstimateViewModelFactory.super.create(modelClass, extras);
        }

        @Deprecated
        public static <T extends ViewModel> T create(IEstimateViewModelFactory iEstimateViewModelFactory, KClass<T> modelClass, CreationExtras extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) IEstimateViewModelFactory.super.create(modelClass, extras);
        }
    }
}
