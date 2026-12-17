package sdk.pendo.io.listeners.glide;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import external.sdk.pendo.io.glide.load.engine.n;
import external.sdk.pendo.io.glide.load.resource.gif.GifDrawable;
import external.sdk.pendo.io.glide.request.target.Target;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sdk.pendo.io.actions.GuidePreparationManager;
import sdk.pendo.io.actions.PendoCommand;
import sdk.pendo.io.actions.PendoCommandAction;
import sdk.pendo.io.actions.PendoCommandDispatcher;
import sdk.pendo.io.actions.PendoCommandEventType;
import sdk.pendo.io.actions.PendoCommandsEventBus;
import sdk.pendo.io.e.a;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.u.b;
import sdk.pendo.io.utilities.AndroidUtils;
import sdk.pendo.io.w7.d;

/* JADX INFO: loaded from: classes10.dex */
public class GlideListener<T extends Drawable> implements b<T> {
    private final PendoCommandAction.PendoInternalAction mAction;
    private final String mGuideId;
    private final List<String> mImageSources;
    private final ImageView mImageView;
    private static final String IMAGE_FETCH_RESULT = "ImageFetchResult";
    static final PendoCommandsEventBus.Parameter SUCCESS = new PendoCommandsEventBus.Parameter(IMAGE_FETCH_RESULT, TypedValues.Custom.S_BOOLEAN, "true");
    static final PendoCommandsEventBus.Parameter FAIL = new PendoCommandsEventBus.Parameter(IMAGE_FETCH_RESULT, TypedValues.Custom.S_BOOLEAN, "false");

    public GlideListener(String str, List<String> list, PendoCommandAction.PendoInternalAction pendoInternalAction) {
        this(str, list, pendoInternalAction, null);
    }

    public static Drawable constrainToSize(Drawable drawable, Resources resources, Point point) {
        Bitmap bitmap;
        if (!(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || point.x <= 0 || point.y <= 0 || (bitmap.getWidth() <= point.x && bitmap.getHeight() <= point.y)) {
            return drawable;
        }
        float fMin = Math.min(point.x / bitmap.getWidth(), point.y / bitmap.getHeight());
        int iMax = Math.max(1, (int) (bitmap.getWidth() * fMin));
        int iMax2 = Math.max(1, (int) (bitmap.getHeight() * fMin));
        PendoLogger.d("GlideListener: constrainToSize " + bitmap.getWidth() + "x" + bitmap.getHeight() + " → " + iMax + "x" + iMax2, new Object[0]);
        return new BitmapDrawable(resources, Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true));
    }

    public static void dispatchImageLoadResult(String str, PendoCommandAction.PendoInternalAction pendoInternalAction, boolean z) {
        if (str == null) {
            return;
        }
        PendoCommandDispatcher.getInstance().dispatchCommand(new PendoCommand.Builder(pendoInternalAction, PendoCommandEventType.PendoPreparationEventType.PREFETCH_IMAGES_END).setDestinationId(GuidePreparationManager.COMMAND_ACTION_DESTINATION).setSourceId(str).addParameter(z ? SUCCESS : FAIL).build(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void displayDrawable(ImageView imageView, Drawable drawable) {
        Drawable drawableConstrainToSize = constrainToSize(drawable, imageView.getResources(), AndroidUtils.h());
        imageView.setImageDrawable(drawableConstrainToSize);
        if (drawableConstrainToSize instanceof Animatable) {
            ((Animatable) drawableConstrainToSize).start();
        }
    }

    public static String drawableInfo(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return AbstractJsonLexerKt.NULL;
        }
        String simpleName = drawable.getClass().getSimpleName();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (!(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null) {
            return simpleName + ServerSentEventKt.SPACE + intrinsicWidth + "x" + intrinsicHeight;
        }
        return simpleName + ServerSentEventKt.SPACE + bitmap.getWidth() + "x" + bitmap.getHeight() + ServerSentEventKt.SPACE + (bitmap.getByteCount() / 1024) + " KB";
    }

    public static void loopGifForever(Drawable drawable) {
        if (drawable instanceof GifDrawable) {
            ((GifDrawable) drawable).setLoopCount(-1);
        }
    }

    /* JADX INFO: renamed from: lambda$onResourceReady$0$sdk-pendo-io-listeners-glide-GlideListener, reason: not valid java name */
    /* synthetic */ void m14122x39ed5a77(Drawable drawable) {
        displayDrawable(this.mImageView, drawable);
    }

    @Override // sdk.pendo.io.u.b
    public boolean onLoadFailed(n nVar, Object obj, Target<T> target, boolean z) {
        if (nVar != null) {
            PendoLogger.e(nVar, nVar.getMessage(), "GlideListener.onLoadFailed guideStepId=" + this.mGuideId + " causes=" + nVar.b());
        } else {
            PendoLogger.w("GlideListener.onLoadFailed guideStepId=" + this.mGuideId + " (null GlideException)", new Object[0]);
        }
        d.a(this.mGuideId, this.mImageSources);
        dispatchImageLoadResult(this.mGuideId, this.mAction, false);
        return false;
    }

    public boolean onResourceReady(final T t, Object obj, Target<T> target, a aVar, boolean z) {
        PendoLogger.d("GlideListener.onResourceReady guideStepId=" + this.mGuideId + ServerSentEventKt.SPACE + drawableInfo(t) + " dataSource=" + aVar, new Object[0]);
        dispatchImageLoadResult(this.mGuideId, this.mAction, true);
        loopGifForever(t);
        if (this.mImageView != null && t != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: sdk.pendo.io.listeners.glide.GlideListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m14122x39ed5a77(t);
                }
            });
        }
        return false;
    }

    public GlideListener(String str, List<String> list, PendoCommandAction.PendoInternalAction pendoInternalAction, ImageView imageView) {
        this.mGuideId = str;
        this.mImageSources = list;
        this.mAction = pendoInternalAction;
        this.mImageView = imageView;
    }

    @Override // sdk.pendo.io.u.b
    public /* bridge */ /* synthetic */ boolean onResourceReady(Object obj, Object obj2, Target target, a aVar, boolean z) {
        return onResourceReady((Drawable) obj, obj2, (Target<Drawable>) target, aVar, z);
    }
}
