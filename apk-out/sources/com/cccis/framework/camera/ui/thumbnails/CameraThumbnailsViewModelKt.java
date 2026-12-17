package com.cccis.framework.camera.ui.thumbnails;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraThumbnailsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003¨\u0006\u0004"}, d2 = {"asMutable", "Landroidx/lifecycle/MutableLiveData;", "T", "Landroidx/lifecycle/LiveData;", "FrameworkCamera"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CameraThumbnailsViewModelKt {
    public static final <T> MutableLiveData<T> asMutable(LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return (MutableLiveData) liveData;
    }
}
