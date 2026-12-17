package sdk.pendo.io.o5;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.w7.g1;

/* JADX INFO: loaded from: classes10.dex */
public class d extends Drawable implements Drawable.Callback {
    private final Path b;
    private final Path c;
    private Point e;
    private final Paint g;
    private final Paint h;
    private float i;
    private int j;
    private int l;
    private final int m;
    private float n;
    private Drawable o;
    private final RectF d = new RectF();
    private final Point f = new Point();
    private int k = 0;
    private final RectF a = new RectF();

    public d(int i, int i2, int i3, int i4) {
        this.m = i;
        this.i = i4;
        if (i2 != 0) {
            Paint paint = new Paint(1);
            this.g = paint;
            paint.setColor(i2);
            paint.setStyle(Paint.Style.FILL);
        } else {
            this.g = null;
        }
        if (i3 != 0) {
            Paint paint2 = new Paint(1);
            this.h = paint2;
            paint2.setColor(i3);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(i);
        } else {
            this.h = null;
        }
        this.b = new Path();
        this.c = new Path();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    private void a(Rect rect) {
        int i;
        boolean z;
        int i2;
        int i3 = rect.left;
        int i4 = this.j;
        int i5 = i3 + i4;
        int i6 = rect.top + i4;
        int i7 = rect.right - i4;
        int i8 = rect.bottom - i4;
        a(i7, i8);
        int iApplyDimension = this.m + ((int) TypedValue.applyDimension(1, 1.0f, g1.a()));
        int i9 = this.l;
        if (i9 == 0) {
            i7 -= this.k;
        }
        if (i9 == 2) {
            i8 -= this.k;
        }
        if (i9 == 1) {
            i5 += this.k;
        }
        if (i9 == 3) {
            i6 += this.k;
        }
        float f = i8;
        float f2 = this.i;
        float f3 = f - f2;
        float f4 = i7;
        float f5 = f4 - f2;
        float f6 = i6;
        float f7 = f6 + f2;
        float f8 = i5;
        float f9 = f2 + f8;
        float f10 = this.n / 2.0f;
        if (this.e != null) {
            PendoLogger.d("PendoTooltipTextDrawable", "calculatePath - drawable has a targetPoint");
            Point point = this.f;
            Point point2 = this.e;
            point.set(point2.x, point2.y);
            int i10 = this.l;
            if (i10 == 1 || i10 == 0) {
                Point point3 = this.f;
                int i11 = point3.y;
                if (i11 < i6 || i11 > i8) {
                    z = false;
                } else {
                    float f11 = i11 + i6;
                    if (f11 + f10 > f3) {
                        i = (int) ((f3 - f10) - f6);
                    } else {
                        if (f11 - f10 < f7) {
                            i = (int) ((f7 + f10) - f6);
                        }
                        z = true;
                    }
                    point3.y = i;
                    z = true;
                }
            } else {
                Point point4 = this.f;
                int i12 = point4.x;
                if (i12 < i5 || i12 > i7) {
                    z = false;
                } else {
                    float f12 = i12 + i5;
                    if (f12 + f10 > f5) {
                        i2 = (int) ((f5 - f10) - f8);
                    } else {
                        if (f12 - f10 < f9) {
                            i2 = (int) ((f9 + f10) - f8);
                        }
                        z = true;
                    }
                    point4.x = i2;
                    z = true;
                }
            }
            this.b.reset();
            this.b.moveTo(this.i + f8, f6);
            if (z && this.l == 3) {
                float fMax = Math.max((this.f.x + i5) - f10, this.i + f8);
                float fMin = Math.min(this.f.x + i5 + f10, f4 - this.i);
                this.b.lineTo(fMax, f6);
                this.b.lineTo(this.f.x + f8, rect.top + iApplyDimension);
                this.b.lineTo(fMin, f6);
            }
            this.b.lineTo(f4 - this.i, f6);
            this.b.quadTo(f4, f6, f4, this.i + f6);
            if (z != 0 && this.l == 0) {
                float fMax2 = Math.max((this.f.y + i6) - f10, this.i + f6);
                float fMin2 = Math.min(this.f.y + i6 + f10, f - this.i);
                this.b.lineTo(f4, fMax2);
                this.b.lineTo(rect.right - iApplyDimension, this.f.y + f6);
                this.b.lineTo(f4, fMin2);
            }
            this.b.lineTo(f4, f - this.i);
            this.b.quadTo(f4, f, f4 - this.i, f);
            if (z != 0 && this.l == 2) {
                float fMin3 = Math.min(this.f.x + i5 + f10, f4 - this.i);
                float fMax3 = Math.max((this.f.x + i5) - f10, this.i + f8);
                this.b.lineTo(fMin3, f);
                this.b.lineTo(this.f.x + f8, rect.bottom - iApplyDimension);
                this.b.lineTo(fMax3, f);
            }
            this.b.lineTo(this.i + f8, f);
            this.b.quadTo(f8, f, f8, f - this.i);
            if (z && this.l == 1) {
                float fMin4 = Math.min(this.f.y + i6 + f10, f - this.i);
                float fMax4 = Math.max((this.f.y + i6) - f10, this.i + f6);
                this.b.lineTo(f8, fMin4);
                this.b.lineTo(rect.left + iApplyDimension, this.f.y + f6);
                this.b.lineTo(f8, fMax4);
            }
            float f13 = this.i;
            this.b.lineTo(f8, f13 == 0.0f ? f6 - (this.m / 2.0f) : f13 + f6);
            this.b.quadTo(f8, f6, this.i + f8, f6);
        } else {
            PendoLogger.d("PendoTooltipTextDrawable", "calculatePath - drawable doesn't have a targetPoint");
            this.b.reset();
            this.a.set(f8, f6, f4, f);
            Path path = this.b;
            RectF rectF = this.a;
            float f14 = this.i;
            path.addRoundRect(rectF, f14, f14, Path.Direction.CW);
        }
        this.d.set(f8, f6, f4, f);
        this.c.reset();
        Path path2 = this.c;
        RectF rectF2 = this.d;
        float f15 = this.i;
        path2.addRoundRect(rectF2, f15, f15, Path.Direction.CW);
        Drawable drawable = this.o;
        if (drawable != null) {
            drawable.setBounds(i5, i6, i7, i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.g;
        if (paint != null) {
            canvas.drawPath(this.b, paint);
        }
        if (this.o != null) {
            canvas.save();
            canvas.clipPath(this.c);
            this.o.draw(canvas);
            canvas.restore();
        }
        Paint paint2 = this.h;
        if (paint2 != null) {
            canvas.drawPath(this.b, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Paint paint = this.g;
        if (paint != null) {
            return paint.getAlpha();
        }
        Paint paint2 = this.h;
        if (paint2 != null) {
            return paint2.getAlpha();
        }
        return 255;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.o) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        a(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable == this.o) {
            scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.g;
        if (paint != null) {
            paint.setAlpha(i);
        }
        Paint paint2 = this.h;
        if (paint2 != null) {
            paint2.setAlpha(i);
        }
        Drawable drawable = this.o;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.o) {
            unscheduleSelf(runnable);
        }
    }

    private void a(int i, int i2) {
        float fMin = Math.min(i, i2) / 2;
        if (this.i > fMin) {
            this.i = fMin - (this.n / 2.0f);
        }
    }

    private boolean a(Point point, Point point2) {
        if (point == null) {
            return point2 == null;
        }
        return point.equals(point2);
    }

    public void a(int i, int i2, Point point, int i3, int i4) {
        if (i == this.l && i2 == this.j && a(this.e, point)) {
            return;
        }
        this.l = i;
        this.j = i2;
        this.k = i3;
        this.n = i4;
        this.e = point != null ? new Point(point) : null;
        if (getBounds().isEmpty()) {
            return;
        }
        a(getBounds());
        invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(Drawable drawable) {
        Drawable drawable2 = this.o;
        if (drawable2 == drawable) {
            return;
        }
        if (drawable2 != null) {
            drawable2.setCallback(null);
            Object obj = this.o;
            if (obj instanceof Animatable) {
                ((Animatable) obj).stop();
            }
        }
        this.o = drawable;
        if (drawable != 0) {
            drawable.setCallback(this);
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                a(bounds);
            }
            drawable.setVisible(true, true);
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            }
        }
        invalidateSelf();
    }
}
