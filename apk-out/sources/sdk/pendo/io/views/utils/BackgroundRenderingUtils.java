package sdk.pendo.io.views.utils;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ImagesContract;
import external.sdk.pendo.io.glide.load.resource.gif.GifDrawable;
import external.sdk.pendo.io.glide.request.target.CustomTarget;
import external.sdk.pendo.io.glide.request.target.Target;
import io.ktor.http.ContentType;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sdk.pendo.io.g8.a;
import sdk.pendo.io.listeners.glide.GlideListener;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.views.GuideViewHolder;
import sdk.pendo.io.views.custom.IBackgroundRenderView;
import sdk.pendo.io.w7.v;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J(\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007J,\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0007J\u0016\u0010\u000b\u001a\u00020\u0004*\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0002J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0007J \u0010\u000b\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0002J\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH\u0002J$\u0010\u000b\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001cJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0002H\u0007R\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 R&\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001a0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020%0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#¨\u0006)"}, d2 = {"Lsdk/pendo/io/views/utils/BackgroundRenderingUtils;", "", "Landroid/view/View;", "hostView", "", "d", "", "pinnedWidthPx", "intrinsicWidth", "intrinsicHeight", "viewportCapPx", "a", "Landroid/graphics/drawable/Drawable;", ContentType.Image.TYPE, "viewportHeightPx", "closeButton", "", "b", Promotion.ACTION_VIEW, "resource", "Lsdk/pendo/io/h8/a;", "config", "e", "", ImagesContract.URL, "c", "Lexternal/sdk/pendo/io/glide/request/target/Target;", TypedValues.AttributesType.S_TARGET, "Lkotlin/Function0;", "addExtraPadding", "f", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "activeGlideTargets", "Landroid/view/View$OnAttachStateChangeListener;", "detachListeners", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class BackgroundRenderingUtils {
    public static final BackgroundRenderingUtils a = new BackgroundRenderingUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final WeakHashMap<View, Target<Drawable>> activeGlideTargets = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final WeakHashMap<View, View.OnAttachStateChangeListener> detachListeners = new WeakHashMap<>();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"sdk/pendo/io/views/utils/BackgroundRenderingUtils$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "onViewDetachedFromWindow", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class a implements View.OnAttachStateChangeListener {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            if (BackgroundRenderingUtils.a.f(v)) {
                ((IBackgroundRenderView) v).renderBackground();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            BackgroundRenderingUtils.a.c(v);
        }
    }

    private BackgroundRenderingUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(final View view) {
        final Target<Drawable> targetRemove;
        WeakHashMap<View, Target<Drawable>> weakHashMap = activeGlideTargets;
        synchronized (weakHashMap) {
            targetRemove = weakHashMap.remove(view);
        }
        if (targetRemove == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: sdk.pendo.io.views.utils.BackgroundRenderingUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BackgroundRenderingUtils.a(view, targetRemove);
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.run();
        } else {
            mainHandler.post(runnable);
        }
    }

    @JvmStatic
    public static final boolean d(View hostView) {
        View view;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Object tag = hostView.getTag();
        GuideViewHolder guideViewHolder = tag instanceof GuideViewHolder ? (GuideViewHolder) tag : null;
        return (guideViewHolder == null || (view = guideViewHolder.imageView) == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width != -1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof sdk.pendo.io.g8.a) {
            try {
                ((sdk.pendo.io.g8.a) background).stop();
            } catch (Exception e) {
                PendoLogger.w("BackgroundRenderingUtils: Error recycling old drawable: " + e.getMessage(), new Object[0]);
            }
        }
        view.setBackground(null);
    }

    public final boolean f(View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof IBackgroundRenderView) || view.getBackground() != null) {
            return false;
        }
        WeakHashMap<View, Target<Drawable>> weakHashMap = activeGlideTargets;
        synchronized (weakHashMap) {
            z = !weakHashMap.containsKey(view);
        }
        return z;
    }

    @JvmStatic
    public static final void b(View closeButton) {
        if (closeButton instanceof TextView) {
            TextView textView = (TextView) closeButton;
            textView.setMinWidth(0);
            textView.setMinHeight(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(final View view, Drawable resource, sdk.pendo.io.h8.a config) {
        final Drawable drawableA = a(resource, config);
        view.setBackground(drawableA);
        if ((drawableA instanceof sdk.pendo.io.g8.a) && ((sdk.pendo.io.g8.a) drawableA).getIsAnimated()) {
            drawableA.setVisible(true, true);
            view.post(new Runnable() { // from class: sdk.pendo.io.views.utils.BackgroundRenderingUtils$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BackgroundRenderingUtils.a(view, drawableA);
                }
            });
        }
    }

    private final void b(View view, Target<Drawable> target) {
        View.OnAttachStateChangeListener onAttachStateChangeListenerPut;
        WeakHashMap<View, Target<Drawable>> weakHashMap = activeGlideTargets;
        synchronized (weakHashMap) {
            weakHashMap.put(view, target);
            Unit unit = Unit.INSTANCE;
        }
        a aVar = new a();
        WeakHashMap<View, View.OnAttachStateChangeListener> weakHashMap2 = detachListeners;
        synchronized (weakHashMap2) {
            onAttachStateChangeListenerPut = weakHashMap2.put(view, aVar);
        }
        if (onAttachStateChangeListenerPut != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListenerPut);
        }
        view.addOnAttachStateChangeListener(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View view, Drawable styledDrawable) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(styledDrawable, "$styledDrawable");
        if (view.isAttachedToWindow() && Intrinsics.areEqual(view.getBackground(), styledDrawable)) {
            try {
                ((sdk.pendo.io.g8.a) styledDrawable).start();
            } catch (Exception e) {
                PendoLogger.e(e, "BackgroundRenderingUtils: Error starting GIF: " + e.getMessage(), new Object[0]);
            }
        }
    }

    private final void a(View view) {
        WeakHashMap<View, View.OnAttachStateChangeListener> weakHashMap = detachListeners;
        synchronized (weakHashMap) {
            View.OnAttachStateChangeListener onAttachStateChangeListenerRemove = weakHashMap.remove(view);
            if (onAttachStateChangeListenerRemove != null) {
                view.removeOnAttachStateChangeListener(onAttachStateChangeListenerRemove);
                Unit unit = Unit.INSTANCE;
            }
        }
        c(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(View view, Target target) {
        Intrinsics.checkNotNullParameter(view, "$view");
        Intrinsics.checkNotNullParameter(target, "$target");
        try {
            external.sdk.pendo.io.glide.a.d(view.getContext().getApplicationContext()).clear((Target<?>) target);
        } catch (Exception e) {
            PendoLogger.w("BackgroundRenderingUtils: Error clearing Glide target: " + e.getMessage(), new Object[0]);
        }
    }

    @JvmStatic
    public static final int a(int pinnedWidthPx, int intrinsicWidth, int intrinsicHeight, int viewportCapPx) {
        if (pinnedWidthPx <= 0 || intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return 0;
        }
        int i = (int) ((((long) pinnedWidthPx) * ((long) intrinsicHeight)) / ((long) intrinsicWidth));
        return viewportCapPx > 0 ? Math.min(i, viewportCapPx) : i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014  */
    private final boolean a(View view, View view2) {
        int height;
        if (view2 == null) {
            height = 0;
        } else {
            if (view2.getVisibility() == 8) {
                view2 = null;
            }
            if (view2 != null) {
                height = view2.getHeight();
            } else {
                height = 0;
            }
        }
        return view.getHeight() > (view.getPaddingTop() + view.getPaddingBottom()) + height;
    }

    @JvmStatic
    public static final boolean a(View hostView, Drawable image, int viewportHeightPx, View closeButton) {
        int iA;
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(image, "image");
        if (a.a(hostView, closeButton) || (iA = a(hostView.getMinimumWidth(), image.getIntrinsicWidth(), image.getIntrinsicHeight(), viewportHeightPx)) <= 0 || hostView.getMinimumHeight() == iA) {
            return false;
        }
        hostView.setMinimumHeight(iA);
        hostView.requestLayout();
        return true;
    }

    public final void a(final View view, final sdk.pendo.io.h8.a config, Function0<Unit> addExtraPadding) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(addExtraPadding, "addExtraPadding");
        String imageUrl = config.getImageUrl();
        String string = imageUrl != null ? StringsKt.trim((CharSequence) imageUrl).toString() : null;
        if (string == null || string.length() == 0) {
            return;
        }
        if (v.a(string)) {
            PendoLogger.w("BackgroundRenderingUtils: refusing insecure background image url=" + a(string), new Object[0]);
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof sdk.pendo.io.g8.a) {
            sdk.pendo.io.g8.a aVar = (sdk.pendo.io.g8.a) background;
            if (aVar.getIsAnimated() && Intrinsics.areEqual(aVar.getSourceUrl(), string)) {
                if (aVar.isRunning()) {
                    return;
                }
                aVar.start();
                return;
            }
        }
        a(view);
        addExtraPadding.invoke();
        view.setVisibility(4);
        final String strA = a(string);
        Target<Drawable> targetInto = external.sdk.pendo.io.glide.a.d(view.getContext().getApplicationContext()).asDrawable().m11804load(string).override(config.getScreenSize().x, config.getScreenSize().y).disallowHardwareConfig().diskCacheStrategy(sdk.pendo.io.h.a.c).into(new CustomTarget<Drawable>() { // from class: sdk.pendo.io.views.utils.BackgroundRenderingUtils$renderBackground$target$1
            @Override // external.sdk.pendo.io.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
                Drawable background2 = view.getBackground();
                if (background2 instanceof a) {
                    ((a) background2).stop();
                }
                view.setBackground(null);
            }

            @Override // external.sdk.pendo.io.glide.request.target.CustomTarget, external.sdk.pendo.io.glide.request.target.Target
            public void onLoadFailed(Drawable errorDrawable) {
                PendoLogger.w("BackgroundRenderingUtils: Load background failed url=" + strA, new Object[0]);
            }

            public void onResourceReady(Drawable resource, external.sdk.pendo.io.glide.request.transition.a<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                BackgroundRenderingUtils backgroundRenderingUtils = BackgroundRenderingUtils.a;
                backgroundRenderingUtils.e(view);
                Drawable drawableConstrainToSize = GlideListener.constrainToSize(resource, view.getResources(), config.getScreenSize());
                View view2 = view;
                Intrinsics.checkNotNull(drawableConstrainToSize);
                backgroundRenderingUtils.a(view2, drawableConstrainToSize, config);
                view.setVisibility(0);
            }

            @Override // external.sdk.pendo.io.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, external.sdk.pendo.io.glide.request.transition.a aVar2) {
                onResourceReady((Drawable) obj, (external.sdk.pendo.io.glide.request.transition.a<? super Drawable>) aVar2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(targetInto, "into(...)");
        b(view, (BackgroundRenderingUtils$renderBackground$target$1) targetInto);
    }

    private final String a(String url) {
        try {
            Uri uri = Uri.parse(url);
            String host = uri.getHost();
            if (host == null) {
                host = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            return host + path;
        } catch (Exception unused) {
            return "[invalid_url]";
        }
    }

    public final Drawable a(Drawable resource, sdk.pendo.io.h8.a config) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!(resource instanceof GifDrawable) && !(resource instanceof BitmapDrawable)) {
            return resource;
        }
        GlideListener.loopGifForever(resource);
        String imageFillType = config.getImageFillType();
        int backgroundColor = config.getBackgroundColor();
        int borderColor = config.getBorderColor();
        int borderWidth = config.getBorderWidth();
        float fD = config.d();
        String imageUrl = config.getImageUrl();
        return new sdk.pendo.io.g8.a(resource, imageFillType, backgroundColor, borderColor, borderWidth, fD, imageUrl != null ? StringsKt.trim((CharSequence) imageUrl).toString() : null);
    }
}
