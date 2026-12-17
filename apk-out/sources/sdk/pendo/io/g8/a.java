package sdk.pendo.io.g8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import sdk.pendo.io.b.f;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BE\u0012\u0006\u0010+\u001a\u00020\u0001\u0012\b\u0010`\u001a\u0004\u0018\u000105\u0012\u0006\u0010-\u001a\u00020\u0004\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u0006\u00104\u001a\u000201\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000105¢\u0006\u0004\ba\u0010bJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J(\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J(\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0001H\u0016J \u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0004H\u0016J\u0012\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\b\u0010$\u001a\u00020\u0004H\u0017J\b\u0010%\u001a\u00020\u0004H\u0016J\b\u0010&\u001a\u00020\u0004H\u0016J\b\u0010'\u001a\u00020\tH\u0016J\b\u0010(\u001a\u00020\tH\u0016J\b\u0010)\u001a\u00020\u001bH\u0016R\u0014\u0010+\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0019\u00109\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b\f\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0017\u0010G\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\b\u000b\u0010FR\u0014\u0010I\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010CR\u0014\u0010K\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010CR\u0014\u0010M\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010CR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010W\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010TR\u0014\u0010Y\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010TR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010_\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010\\¨\u0006c"}, d2 = {"Lsdk/pendo/io/g8/a;", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Animatable;", "Landroid/graphics/drawable/Drawable$Callback;", "", "contentWidth", "contentHeight", "viewWidth", "viewHeight", "", "c", "b", "a", "who", "invalidateDrawable", "Ljava/lang/Runnable;", "what", "", "when", "scheduleDrawable", "unscheduleDrawable", "Landroid/graphics/Canvas;", "canvas", "draw", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "", "visible", "restart", "setVisible", "alpha", "setAlpha", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "getOpacity", "getIntrinsicWidth", "getIntrinsicHeight", "start", "stop", "isRunning", "Landroid/graphics/drawable/Drawable;", "content", "I", "backgroundColor", "borderColor", "d", "borderWidth", "", "e", "F", "cornerRadius", "", "f", "Ljava/lang/String;", "()Ljava/lang/String;", "sourceUrl", "Lsdk/pendo/io/b/f$a;", "g", "Lsdk/pendo/io/b/f$a;", "fillMode", "Landroid/graphics/Matrix;", "h", "Landroid/graphics/Matrix;", "drawMatrix", "i", "Z", "isValid", "j", "()Z", "isAnimated", "k", "hasBackground", "l", "hasBorder", "m", "hasRoundedCorners", "Landroid/graphics/Path;", "n", "Landroid/graphics/Path;", "clipPath", "Landroid/graphics/RectF;", "o", "Landroid/graphics/RectF;", "drawRect", "p", "srcRect", "q", "dstRect", "Landroid/graphics/Paint;", "r", "Landroid/graphics/Paint;", "borderPaint", "s", "backgroundPaint", "fillType", "<init>", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;IIIFLjava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a extends Drawable implements Animatable, Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Drawable content;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int backgroundColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int borderColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int borderWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final float cornerRadius;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String sourceUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final f.a fillMode;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Matrix drawMatrix;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isValid;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final boolean isAnimated;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean hasBackground;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean hasBorder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final boolean hasRoundedCorners;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Path clipPath;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final RectF drawRect;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final RectF srcRect;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final RectF dstRect;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Paint borderPaint;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Paint backgroundPaint;

    /* JADX INFO: renamed from: sdk.pendo.io.g8.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C0276a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.a.values().length];
            try {
                iArr[f.a.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.a.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.a.SCALE_TO_FILL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public a(Drawable content, String str, int i, int i2, int i3, float f, String str2) {
        f.a aVarB;
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.backgroundColor = i;
        this.borderColor = i2;
        this.borderWidth = i3;
        this.cornerRadius = f;
        this.sourceUrl = str2;
        this.fillMode = (str == null || (aVarB = f.a.b(str)) == null) ? f.a.FILL : aVarB;
        this.drawMatrix = new Matrix();
        this.isAnimated = content instanceof Animatable;
        this.hasBackground = i != 0;
        this.hasBorder = i3 > 0;
        this.hasRoundedCorners = f > 0.0f;
        this.clipPath = new Path();
        this.drawRect = new RectF();
        this.srcRect = new RectF();
        this.dstRect = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(i2);
        paint.setStrokeWidth(i3);
        this.borderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(i);
        this.backgroundPaint = paint2;
        content.setCallback(this);
    }

    private final void a(int contentWidth, int contentHeight, int viewWidth, int viewHeight) {
        float f;
        float f2;
        float f3 = 0.0f;
        if (contentWidth * viewHeight > viewWidth * contentHeight) {
            f2 = viewHeight / contentHeight;
            float f4 = (viewWidth - (contentWidth * f2)) * 0.5f;
            f = 0.0f;
            f3 = f4;
        } else {
            float f5 = viewWidth / contentWidth;
            f = (viewHeight - (contentHeight * f5)) * 0.5f;
            f2 = f5;
        }
        this.drawMatrix.setScale(f2, f2);
        this.drawMatrix.postTranslate(MathKt.roundToInt(f3), MathKt.roundToInt(f));
    }

    private final void b(int contentWidth, int contentHeight, int viewWidth, int viewHeight) {
        Matrix matrix;
        RectF rectF;
        RectF rectF2;
        Matrix.ScaleToFit scaleToFit;
        this.srcRect.set(0.0f, 0.0f, contentWidth, contentHeight);
        this.dstRect.set(0.0f, 0.0f, viewWidth, viewHeight);
        int i = C0276a.a[this.fillMode.ordinal()];
        if (i == 1) {
            a(contentWidth, contentHeight, viewWidth, viewHeight);
            return;
        }
        if (i == 2) {
            matrix = this.drawMatrix;
            rectF = this.srcRect;
            rectF2 = this.dstRect;
            scaleToFit = Matrix.ScaleToFit.CENTER;
        } else {
            if (i != 3) {
                return;
            }
            matrix = this.drawMatrix;
            rectF = this.srcRect;
            rectF2 = this.dstRect;
            scaleToFit = Matrix.ScaleToFit.FILL;
        }
        matrix.setRectToRect(rectF, rectF2, scaleToFit);
    }

    private final void c(int contentWidth, int contentHeight, int viewWidth, int viewHeight) {
        float f = this.borderWidth / 2.0f;
        this.drawRect.set(f, f, viewWidth - f, viewHeight - f);
        if (this.hasRoundedCorners) {
            this.clipPath.reset();
            Path path = this.clipPath;
            RectF rectF = this.drawRect;
            float f2 = this.cornerRadius;
            path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        }
        b(contentWidth, contentHeight, viewWidth, viewHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth <= 0 || iHeight <= 0) {
            return;
        }
        int intrinsicWidth = this.content.getIntrinsicWidth();
        int intrinsicHeight = this.content.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            this.content.setBounds(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
            this.content.draw(canvas);
            return;
        }
        if (!this.isValid) {
            c(intrinsicWidth, intrinsicHeight, iWidth, iHeight);
            this.isValid = true;
        }
        int iSave = canvas.save();
        try {
            canvas.translate(getBounds().left, getBounds().top);
            if (this.hasRoundedCorners) {
                canvas.clipPath(this.clipPath);
            }
            if (this.hasBackground) {
                RectF rectF = this.drawRect;
                float f = this.cornerRadius;
                canvas.drawRoundRect(rectF, f, f, this.backgroundPaint);
            }
            canvas.concat(this.drawMatrix);
            this.content.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            this.content.draw(canvas);
            canvas.restoreToCount(iSave);
            if (this.hasBorder) {
                int iSave2 = canvas.save();
                try {
                    canvas.translate(getBounds().left, getBounds().top);
                    RectF rectF2 = this.drawRect;
                    float f2 = this.cornerRadius;
                    canvas.drawRoundRect(rectF2, f2, f2, this.borderPaint);
                } finally {
                    canvas.restoreToCount(iSave2);
                }
            }
        } catch (Throwable th) {
            canvas.restoreToCount(iSave);
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return this.content.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        if (who == this.content) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Object obj = this.content;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            return animatable.isRunning();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.isValid = false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable who, Runnable what, long when) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        if (who == this.content) {
            scheduleSelf(what, when);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (this.content.getAlpha() == alpha && this.backgroundPaint.getAlpha() == alpha && this.borderPaint.getAlpha() == alpha) {
            return;
        }
        this.content.setAlpha(alpha);
        this.backgroundPaint.setAlpha(alpha);
        this.borderPaint.setAlpha(alpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.content.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean visible, boolean restart) {
        boolean visible2 = super.setVisible(visible, restart);
        this.content.setVisible(visible, restart);
        return visible2;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Object obj = this.content;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Object obj = this.content;
        Animatable animatable = obj instanceof Animatable ? (Animatable) obj : null;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable who, Runnable what) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
        if (who == this.content) {
            unscheduleSelf(what);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsAnimated() {
        return this.isAnimated;
    }
}
