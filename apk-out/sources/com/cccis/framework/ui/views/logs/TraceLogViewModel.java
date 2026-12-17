package com.cccis.framework.ui.views.logs;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.webkit.Profile;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TraceLogViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0016J\u0016\u0010\"\u001a\u00020\u00102\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u001e\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020\u0014H\u0016R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c¨\u0006+"}, d2 = {"Lcom/cccis/framework/ui/views/logs/TraceLogViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/framework/ui/views/logs/ITraceLogViewModel;", "errorWatcher", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "<init>", "(Lcom/cccis/framework/core/common/logs/ITraceWatcher;)V", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", "visibleItems", "Landroidx/databinding/ObservableArrayList;", "getVisibleItems", "()Landroidx/databinding/ObservableArrayList;", "traceLog", "Landroidx/lifecycle/MutableLiveData;", "", "getTraceLog", "()Landroidx/lifecycle/MutableLiveData;", "showUnexpectedErrorsOnly", "", "getShowUnexpectedErrorsOnly", "()Z", "setShowUnexpectedErrorsOnly", "(Z)V", "selectedCategories", "", "getSelectedCategories", "()Ljava/util/List;", "categories", "getCategories", "filterItems", "", "clearAll", "createTraceLog", "saveToLogFile", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onShowUnexpectedErrorsChanged", "checked", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TraceLogViewModel extends ViewModel implements ITraceLogViewModel {
    private final List<ITraceLogItem> items;
    private final List<String> selectedCategories;
    private boolean showUnexpectedErrorsOnly;
    private final MutableLiveData<String> traceLog;
    private final ObservableArrayList<ITraceLogItem> visibleItems;

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public Object saveToLogFile(Context context, Uri uri, Continuation<? super Boolean> continuation) {
        return saveToLogFile$suspendImpl(this, context, uri, continuation);
    }

    public TraceLogViewModel(ITraceWatcher errorWatcher) {
        Intrinsics.checkNotNullParameter(errorWatcher, "errorWatcher");
        ObservableArrayList<ITraceLogItem> items = errorWatcher.getItems();
        ArrayList arrayList = new ArrayList();
        for (ITraceLogItem iTraceLogItem : items) {
            ITraceLogItem iTraceLogItem2 = iTraceLogItem;
            if ((iTraceLogItem2 != null ? iTraceLogItem2.getCreatedDateTime() : null) != null) {
                arrayList.add(iTraceLogItem);
            }
        }
        List<ITraceLogItem> listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.cccis.framework.ui.views.logs.TraceLogViewModel$special$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((ITraceLogItem) t).getCreatedDateTime(), ((ITraceLogItem) t2).getCreatedDateTime());
            }
        });
        this.items = listSortedWith;
        ObservableArrayList<ITraceLogItem> observableArrayList = new ObservableArrayList<>();
        observableArrayList.addAll(listSortedWith);
        this.visibleItems = observableArrayList;
        this.traceLog = new MutableLiveData<>(createTraceLog(listSortedWith));
        this.selectedCategories = new ArrayList();
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public ObservableArrayList<ITraceLogItem> getVisibleItems() {
        return this.visibleItems;
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public MutableLiveData<String> getTraceLog() {
        return this.traceLog;
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public boolean getShowUnexpectedErrorsOnly() {
        return this.showUnexpectedErrorsOnly;
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public void setShowUnexpectedErrorsOnly(boolean z) {
        this.showUnexpectedErrorsOnly = z;
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public List<String> getSelectedCategories() {
        return this.selectedCategories;
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public List<String> getCategories() {
        String category;
        List<ITraceLogItem> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ITraceLogItem iTraceLogItem : list) {
            if (iTraceLogItem.getCategory() != null) {
                category = iTraceLogItem.getCategory();
                Intrinsics.checkNotNull(category);
            } else {
                category = Profile.DEFAULT_PROFILE_NAME;
            }
            arrayList.add(category);
        }
        return CollectionsKt.sorted(CollectionsKt.distinct(arrayList));
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public void filterItems() {
        getVisibleItems().clear();
        if (getSelectedCategories().isEmpty()) {
            getVisibleItems().addAll(this.items);
            return;
        }
        ObservableArrayList<ITraceLogItem> visibleItems = getVisibleItems();
        List<ITraceLogItem> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (CollectionsKt.contains(getSelectedCategories(), ((ITraceLogItem) obj).getCategory())) {
                arrayList.add(obj);
            }
        }
        visibleItems.addAll(arrayList);
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public void clearAll() {
        getVisibleItems().clear();
        getTraceLog().setValue("");
    }

    private final String createTraceLog(List<? extends ITraceLogItem> items) {
        StringBuilder sb = new StringBuilder();
        for (ITraceLogItem iTraceLogItem : items) {
            sb.append(iTraceLogItem.getCreatedDateTimeDisplay() + " [" + iTraceLogItem.getCategory() + "] " + iTraceLogItem.getMessage() + "\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.logs.TraceLogViewModel$saveToLogFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: TraceLogViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.logs.TraceLogViewModel$saveToLogFile$2", f = "TraceLogViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ TraceLogViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Uri uri, TraceLogViewModel traceLogViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.this$0 = traceLogViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$uri, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.$context.getContentResolver().openFileDescriptor(this.$uri, "w");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return Boxing.boxBoolean(false);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                String value = this.this$0.getTraceLog().getValue();
                Intrinsics.checkNotNull(value);
                byte[] bytes = value.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                fileOutputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                return Boxing.boxBoolean(true);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    static /* synthetic */ Object saveToLogFile$suspendImpl(TraceLogViewModel traceLogViewModel, Context context, Uri uri, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, uri, traceLogViewModel, null), continuation);
    }

    @Override // com.cccis.framework.ui.views.logs.ITraceLogViewModel
    public void onShowUnexpectedErrorsChanged(boolean checked) {
        setShowUnexpectedErrorsOnly(checked);
        getVisibleItems().clear();
        if (!getShowUnexpectedErrorsOnly()) {
            getVisibleItems().addAll(this.items);
            return;
        }
        ObservableArrayList<ITraceLogItem> visibleItems = getVisibleItems();
        List<ITraceLogItem> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ITraceLogItem iTraceLogItem = (ITraceLogItem) obj;
            if (iTraceLogItem.isError() && !iTraceLogItem.isExpectedError()) {
                arrayList.add(obj);
            }
        }
        visibleItems.addAll(arrayList);
    }
}
