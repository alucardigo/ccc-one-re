package com.cccis.framework.ui.views.logs;

import android.content.Context;
import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TraceLogViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0019\u001a\u00020\u001aH&J\b\u0010\u001b\u001a\u00020\u001aH&J\b\u0010\u001c\u001a\u00020\tH&J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\rH&J\u001e\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H¦@¢\u0006\u0002\u0010$R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u00020\rX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/views/logs/ITraceLogViewModel;", "", "visibleItems", "Landroidx/databinding/ObservableArrayList;", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", "getVisibleItems", "()Landroidx/databinding/ObservableArrayList;", "traceLog", "Landroidx/lifecycle/MutableLiveData;", "", "getTraceLog", "()Landroidx/lifecycle/MutableLiveData;", "showUnexpectedErrorsOnly", "", "getShowUnexpectedErrorsOnly", "()Z", "setShowUnexpectedErrorsOnly", "(Z)V", "categories", "", "getCategories", "()Ljava/util/List;", "selectedCategories", "", "getSelectedCategories", "filterItems", "", "clearAll", "createLogFileName", "onShowUnexpectedErrorsChanged", "checked", "saveToLogFile", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITraceLogViewModel {
    void clearAll();

    String createLogFileName();

    void filterItems();

    List<String> getCategories();

    List<String> getSelectedCategories();

    boolean getShowUnexpectedErrorsOnly();

    MutableLiveData<String> getTraceLog();

    ObservableArrayList<ITraceLogItem> getVisibleItems();

    void onShowUnexpectedErrorsChanged(boolean checked);

    Object saveToLogFile(Context context, Uri uri, Continuation<? super Boolean> continuation);

    void setShowUnexpectedErrorsOnly(boolean z);
}
