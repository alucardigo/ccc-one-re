package com.airbnb.epoxy.preload;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.EpoxyController;
import com.airbnb.epoxy.EpoxyModel;
import com.airbnb.epoxy.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreloaderExtensions.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u008c\u0001\u0010\u0000\u001a\u00020\u0001\"\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u0003\"\n\b\u0001\u0010\u0004*\u0004\u0018\u00010\u0005\"\b\b\u0002\u0010\u0006*\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\"\b\u0002\u0010\r\u001a\u001c\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u00060\u0010j\u0002`\u0011\u0012\u0004\u0012\u00020\u00010\u000ej\u0002`\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00060\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0016¨\u0006\u0017"}, d2 = {"addEpoxyPreloader", "", "T", "Lcom/airbnb/epoxy/EpoxyModel;", "U", "Lcom/airbnb/epoxy/preload/ViewMetadata;", "P", "Lcom/airbnb/epoxy/preload/PreloadRequestHolder;", "Landroidx/recyclerview/widget/RecyclerView;", "epoxyController", "Lcom/airbnb/epoxy/EpoxyController;", "maxPreloadDistance", "", "errorHandler", "Lkotlin/Function2;", "Landroid/content/Context;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lcom/airbnb/epoxy/preload/PreloadErrorHandler;", "preloader", "Lcom/airbnb/epoxy/preload/EpoxyModelPreloader;", "requestHolderFactory", "Lkotlin/Function0;", "epoxy-adapter_release"}, k = 2, mv = {1, 4, 2})
public final class PreloaderExtensionsKt {
    public static /* synthetic */ void addEpoxyPreloader$default(RecyclerView recyclerView, EpoxyController epoxyController, int i, Function2 function2, EpoxyModelPreloader epoxyModelPreloader, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 3;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            function2 = new Function2<Context, RuntimeException, Unit>() { // from class: com.airbnb.epoxy.preload.PreloaderExtensionsKt.addEpoxyPreloader.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Context context, RuntimeException runtimeException) {
                    invoke2(context, runtimeException);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Context context, RuntimeException err) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(err, "err");
                    if (!UtilsKt.isDebuggable(context)) {
                        throw err;
                    }
                }
            };
        }
        addEpoxyPreloader(recyclerView, epoxyController, i3, function2, epoxyModelPreloader, function0);
    }

    public static final <T extends EpoxyModel<?>, U extends ViewMetadata, P extends PreloadRequestHolder> void addEpoxyPreloader(RecyclerView addEpoxyPreloader, EpoxyController epoxyController, int i, Function2<? super Context, ? super RuntimeException, Unit> errorHandler, EpoxyModelPreloader<T, U, P> preloader, Function0<? extends P> requestHolderFactory) {
        Intrinsics.checkNotNullParameter(addEpoxyPreloader, "$this$addEpoxyPreloader");
        Intrinsics.checkNotNullParameter(epoxyController, "epoxyController");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        Intrinsics.checkNotNullParameter(requestHolderFactory, "requestHolderFactory");
        addEpoxyPreloader.addOnScrollListener(EpoxyPreloader.INSTANCE.with(epoxyController, requestHolderFactory, errorHandler, i, preloader));
    }
}
