package com.cccis.cccone.views.workFile.areas.parts;

import androidx.compose.runtime.ComposerKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PartsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u0018\u0010\u0004\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/IPartsViewModel;", "", "isNoPartsViewVisible", "", "errorText", "", "getErrorText", "()Ljava/lang/String;", "setErrorText", "(Ljava/lang/String;)V", "loadParts", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsOrEstimateError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyFilter", "", "newFilter", "Lcom/cccis/cccone/views/workFile/areas/parts/PartFilter;", "partItems", "Landroidx/lifecycle/LiveData;", "", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemLifecycleModel;", "getPartItems", "()Landroidx/lifecycle/LiveData;", "contentStartXOffset", "", "additionalContentWidth", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPartsViewModel {
    default int additionalContentWidth() {
        return TypedValues.PositionType.TYPE_POSITION_TYPE;
    }

    void applyFilter(PartFilter newFilter);

    default int contentStartXOffset() {
        return ComposerKt.referenceKey;
    }

    String getErrorText();

    LiveData<List<PartItemLifecycleModel>> getPartItems();

    boolean isNoPartsViewVisible();

    Object loadParts(Continuation<? super PartsOrEstimateError> continuation);

    void setErrorText(String str);

    /* JADX INFO: compiled from: PartsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int contentStartXOffset(IPartsViewModel iPartsViewModel) {
            return IPartsViewModel.super.contentStartXOffset();
        }

        @Deprecated
        public static int additionalContentWidth(IPartsViewModel iPartsViewModel) {
            return IPartsViewModel.super.additionalContentWidth();
        }
    }
}
