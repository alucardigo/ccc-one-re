package com.airbnb.epoxy.preload;

import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.airbnb.epoxy.BaseEpoxyAdapter;
import com.airbnb.epoxy.BoundViewHolders;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.EpoxyViewHolder;
import com.airbnb.epoxy.InternalExposerKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PreloadableViewDataProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001.B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012 \u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\t0\u0005j\u0002`\n¢\u0006\u0002\u0010\u000bJA\u0010\u0015\u001a\u00020\u0010\"\f\b\u0000\u0010\u0016*\u0006\u0012\u0002\b\u00030\u00172\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u0002H\u0016\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00192\u0006\u0010\u001a\u001a\u0002H\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010\u001dJe\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001f0\u00120\u0011\"\f\b\u0000\u0010\u0016*\u0006\u0012\u0002\b\u00030\u0017\"\n\b\u0001\u0010\u001f*\u0004\u0018\u00010 \"\b\b\u0002\u0010!*\u00020\"2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u001f\u0012\u0004\u0012\u0002H!0\u00192\u0006\u0010\u001a\u001a\u0002H\u00162\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010#Ji\u0010$\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001f0\u0012\u0018\u00010\u0011\"\f\b\u0000\u0010\u0016*\u0006\u0012\u0002\b\u00030\u0017\"\n\b\u0001\u0010\u001f*\u0004\u0018\u00010 \"\b\b\u0002\u0010!*\u00020\"2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u001f\u0012\u0004\u0012\u0002H!0\u00192\u0006\u0010\u001a\u001a\u0002H\u00162\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0002\u0010%J_\u0010&\u001a\n\u0012\u0004\u0012\u0002H\u001f\u0018\u00010\u0012\"\f\b\u0000\u0010\u0016*\u0006\u0012\u0002\b\u00030\u0017\"\n\b\u0001\u0010\u001f*\u0004\u0018\u00010 \"\b\b\u0002\u0010!*\u00020\"*\u00020'2\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u001f\u0012\u0004\u0012\u0002H!0\u00192\u0006\u0010\u001a\u001a\u0002H\u0016H\u0002¢\u0006\u0002\u0010(J;\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u0011\"\f\b\u0000\u0010\u0016*\u0006\u0012\u0002\b\u00030\u0017*\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00112\u0006\u0010\u001a\u001a\u0002H\u0016H\u0002¢\u0006\u0002\u0010+J!\u0010,\u001a\b\u0012\u0004\u0012\u00020'0\u0011\"\b\b\u0000\u0010\u0016*\u00020'*\u0002H\u0016H\u0002¢\u0006\u0002\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR&\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0010\u0012\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0018\u00010\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\u0004\u0012\u00020\t0\u0005j\u0002`\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006/"}, d2 = {"Lcom/airbnb/epoxy/preload/PreloadableViewDataProvider;", "", "adapter", "Lcom/airbnb/epoxy/BaseEpoxyAdapter;", "errorHandler", "Lkotlin/Function2;", "Landroid/content/Context;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "Lcom/airbnb/epoxy/preload/PreloadErrorHandler;", "(Lcom/airbnb/epoxy/BaseEpoxyAdapter;Lkotlin/jvm/functions/Function2;)V", "getAdapter", "()Lcom/airbnb/epoxy/BaseEpoxyAdapter;", "cache", "", "Lcom/airbnb/epoxy/preload/PreloadableViewDataProvider$CacheKey;", "", "Lcom/airbnb/epoxy/preload/ViewData;", "getErrorHandler", "()Lkotlin/jvm/functions/Function2;", "cacheKey", "T", "Lcom/airbnb/epoxy/EpoxyModel;", "preloader", "Lcom/airbnb/epoxy/preload/EpoxyModelPreloader;", "epoxyModel", "position", "", "(Lcom/airbnb/epoxy/preload/EpoxyModelPreloader;Lcom/airbnb/epoxy/EpoxyModel;I)Lcom/airbnb/epoxy/preload/PreloadableViewDataProvider$CacheKey;", "dataForModel", "U", "Lcom/airbnb/epoxy/preload/ViewMetadata;", "P", "Lcom/airbnb/epoxy/preload/PreloadRequestHolder;", "(Lcom/airbnb/epoxy/preload/EpoxyModelPreloader;Lcom/airbnb/epoxy/EpoxyModel;I)Ljava/util/List;", "findViewData", "(Lcom/airbnb/epoxy/preload/EpoxyModelPreloader;Lcom/airbnb/epoxy/EpoxyModel;Lcom/airbnb/epoxy/preload/PreloadableViewDataProvider$CacheKey;)Ljava/util/List;", "buildData", "Landroid/view/View;", "(Landroid/view/View;Lcom/airbnb/epoxy/preload/EpoxyModelPreloader;Lcom/airbnb/epoxy/EpoxyModel;)Lcom/airbnb/epoxy/preload/ViewData;", "findViews", "viewIds", "(Landroid/view/View;Ljava/util/List;Lcom/airbnb/epoxy/EpoxyModel;)Ljava/util/List;", "recursePreloadableViews", "(Landroid/view/View;)Ljava/util/List;", "CacheKey", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
public final class PreloadableViewDataProvider {
    private final BaseEpoxyAdapter adapter;
    private final Map<CacheKey, List<ViewData<?>>> cache;
    private final Function2<Context, RuntimeException, Unit> errorHandler;

    /* JADX WARN: Multi-variable type inference failed */
    public PreloadableViewDataProvider(BaseEpoxyAdapter adapter, Function2<? super Context, ? super RuntimeException, Unit> errorHandler) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.adapter = adapter;
        this.errorHandler = errorHandler;
        this.cache = new LinkedHashMap();
    }

    public final BaseEpoxyAdapter getAdapter() {
        return this.adapter;
    }

    public final Function2<Context, RuntimeException, Unit> getErrorHandler() {
        return this.errorHandler;
    }

    /* JADX INFO: compiled from: PreloadableViewDataProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\tJ\u0015\u0010\u0011\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/airbnb/epoxy/preload/PreloadableViewDataProvider$CacheKey;", "", "epoxyModelClass", "Ljava/lang/Class;", "Lcom/airbnb/epoxy/EpoxyModel;", "spanSize", "", "viewType", "signature", "(Ljava/lang/Class;IILjava/lang/Object;)V", "getEpoxyModelClass", "()Ljava/lang/Class;", "getSignature", "()Ljava/lang/Object;", "getSpanSize", "()I", "getViewType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "epoxy-adapter_release"}, k = 1, mv = {1, 4, 2})
    private static final /* data */ class CacheKey {
        private final Class<? extends EpoxyModel<?>> epoxyModelClass;
        private final Object signature;
        private final int spanSize;
        private final int viewType;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheKey copy$default(CacheKey cacheKey, Class cls, int i, int i2, Object obj, int i3, Object obj2) {
            if ((i3 & 1) != 0) {
                cls = cacheKey.epoxyModelClass;
            }
            if ((i3 & 2) != 0) {
                i = cacheKey.spanSize;
            }
            if ((i3 & 4) != 0) {
                i2 = cacheKey.viewType;
            }
            if ((i3 & 8) != 0) {
                obj = cacheKey.signature;
            }
            return cacheKey.copy(cls, i, i2, obj);
        }

        public final Class<? extends EpoxyModel<?>> component1() {
            return this.epoxyModelClass;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSpanSize() {
            return this.spanSize;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getViewType() {
            return this.viewType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Object getSignature() {
            return this.signature;
        }

        public final CacheKey copy(Class<? extends EpoxyModel<?>> epoxyModelClass, int spanSize, int viewType, Object signature) {
            Intrinsics.checkNotNullParameter(epoxyModelClass, "epoxyModelClass");
            return new CacheKey(epoxyModelClass, spanSize, viewType, signature);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey) other;
            return Intrinsics.areEqual(this.epoxyModelClass, cacheKey.epoxyModelClass) && this.spanSize == cacheKey.spanSize && this.viewType == cacheKey.viewType && Intrinsics.areEqual(this.signature, cacheKey.signature);
        }

        public int hashCode() {
            Class<? extends EpoxyModel<?>> cls = this.epoxyModelClass;
            int iHashCode = (((((cls != null ? cls.hashCode() : 0) * 31) + this.spanSize) * 31) + this.viewType) * 31;
            Object obj = this.signature;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }

        public String toString() {
            return "CacheKey(epoxyModelClass=" + this.epoxyModelClass + ", spanSize=" + this.spanSize + ", viewType=" + this.viewType + ", signature=" + this.signature + ")";
        }

        public CacheKey(Class<? extends EpoxyModel<?>> epoxyModelClass, int i, int i2, Object obj) {
            Intrinsics.checkNotNullParameter(epoxyModelClass, "epoxyModelClass");
            this.epoxyModelClass = epoxyModelClass;
            this.spanSize = i;
            this.viewType = i2;
            this.signature = obj;
        }

        public final Class<? extends EpoxyModel<?>> getEpoxyModelClass() {
            return this.epoxyModelClass;
        }

        public final int getSpanSize() {
            return this.spanSize;
        }

        public final int getViewType() {
            return this.viewType;
        }

        public final Object getSignature() {
            return this.signature;
        }
    }

    public final <T extends EpoxyModel<?>, U extends ViewMetadata, P extends PreloadRequestHolder> List<ViewData<U>> dataForModel(EpoxyModelPreloader<T, U, P> preloader, T epoxyModel, int position) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        Intrinsics.checkNotNullParameter(epoxyModel, "epoxyModel");
        CacheKey cacheKey = cacheKey(preloader, epoxyModel, position);
        Map<CacheKey, List<ViewData<?>>> map = this.cache;
        Collection collectionFindViewData = map.get(cacheKey);
        if (collectionFindViewData == null) {
            collectionFindViewData = findViewData(preloader, epoxyModel, cacheKey);
            map.put(cacheKey, (List<ViewData<?>>) collectionFindViewData);
        }
        if (!(collectionFindViewData instanceof List)) {
            collectionFindViewData = null;
        }
        List<ViewData<U>> list = (List) collectionFindViewData;
        return list != null ? list : CollectionsKt.emptyList();
    }

    private final <T extends EpoxyModel<?>> CacheKey cacheKey(EpoxyModelPreloader<T, ?, ?> preloader, T epoxyModel, int position) {
        return new CacheKey(epoxyModel.getClass(), this.adapter.isMultiSpan() ? epoxyModel.spanSize(this.adapter.getSpanCount(), position, this.adapter.getItemCount()) : 1, InternalExposerKt.viewTypeInternal(epoxyModel), preloader.viewSignature(epoxyModel));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends EpoxyModel<?>, U extends ViewMetadata, P extends PreloadRequestHolder> List<ViewData<U>> findViewData(EpoxyModelPreloader<T, U, P> preloader, T epoxyModel, CacheKey cacheKey) {
        EpoxyViewHolder next;
        View view;
        List<View> viewsToPreload;
        BoundViewHolders boundViewHoldersBoundViewHoldersInternal = InternalExposerKt.boundViewHoldersInternal(this.adapter);
        Intrinsics.checkNotNullExpressionValue(boundViewHoldersBoundViewHoldersInternal, "adapter.boundViewHoldersInternal()");
        Iterator<EpoxyViewHolder> it = boundViewHoldersBoundViewHoldersInternal.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EpoxyViewHolder it2 = next;
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            EpoxyModel<?> model = it2.getModel();
            if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(model.getClass()), Reflection.getOrCreateKotlinClass(epoxyModel.getClass())) && ViewCompat.isAttachedToWindow(it2.itemView) && ViewCompat.isLaidOut(it2.itemView)) {
                if (model == null) {
                    throw new NullPointerException("null cannot be cast to non-null type T");
                }
                if (Intrinsics.areEqual(cacheKey(preloader, model, it2.getAdapterPosition()), cacheKey)) {
                    break;
                }
            }
        }
        EpoxyViewHolder epoxyViewHolder = next;
        if (epoxyViewHolder == null || (view = epoxyViewHolder.itemView) == 0) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(view, "holderMatch?.itemView ?: return null");
        Object objObjectToBindInternal = InternalExposerKt.objectToBindInternal(epoxyViewHolder);
        if (!preloader.getPreloadableViewIds().isEmpty()) {
            viewsToPreload = findViews(view, preloader.getPreloadableViewIds(), epoxyModel);
        } else if (view instanceof Preloadable) {
            viewsToPreload = ((Preloadable) view).getViewsToPreload();
        } else {
            viewsToPreload = objObjectToBindInternal instanceof Preloadable ? ((Preloadable) objObjectToBindInternal).getViewsToPreload() : CollectionsKt.emptyList();
        }
        if (viewsToPreload.isEmpty()) {
            Function2<Context, RuntimeException, Unit> function2 = this.errorHandler;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "rootView.context");
            function2.invoke(context, new EpoxyPreloadException("No preloadable views were found in " + epoxyModel.getClass().getSimpleName()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it3 = viewsToPreload.iterator();
        while (it3.hasNext()) {
            CollectionsKt.addAll(arrayList, recursePreloadableViews((View) it3.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ViewData viewDataBuildData = buildData((View) it4.next(), preloader, epoxyModel);
            if (viewDataBuildData != null) {
                arrayList2.add(viewDataBuildData);
            }
        }
        return arrayList2;
    }

    private final <T extends EpoxyModel<?>> List<View> findViews(View view, List<Integer> list, T t) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            View viewFindViewById = view.findViewById(iIntValue);
            if (viewFindViewById == null) {
                Function2<Context, RuntimeException, Unit> function2 = this.errorHandler;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                function2.invoke(context, new EpoxyPreloadException("View with id " + iIntValue + " in " + t.getClass().getSimpleName() + " could not be found."));
            }
            if (viewFindViewById != null) {
                arrayList.add(viewFindViewById);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T extends View> List<View> recursePreloadableViews(T t) {
        if (t instanceof Preloadable) {
            List<View> viewsToPreload = ((Preloadable) t).getViewsToPreload();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = viewsToPreload.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, recursePreloadableViews((View) it.next()));
            }
            return arrayList;
        }
        return CollectionsKt.listOf(t);
    }

    private final <T extends EpoxyModel<?>, U extends ViewMetadata, P extends PreloadRequestHolder> ViewData<U> buildData(View view, EpoxyModelPreloader<T, U, P> epoxyModelPreloader, T t) {
        int width = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        int height = (view.getHeight() - view.getPaddingTop()) - view.getPaddingBottom();
        if (width <= 0 || height <= 0) {
            Function2<Context, RuntimeException, Unit> function2 = this.errorHandler;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            function2.invoke(context, new EpoxyPreloadException(view.getClass().getSimpleName() + " in " + t.getClass().getSimpleName() + " has zero size. A size must be set to allow preloading."));
            return null;
        }
        return new ViewData<>(view.getId(), width, height, epoxyModelPreloader.buildViewMetadata(view));
    }
}
