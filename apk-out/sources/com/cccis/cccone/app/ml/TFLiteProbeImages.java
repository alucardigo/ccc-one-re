package com.cccis.cccone.app.ml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.squareup.otto.Bus;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TFLiteProbeImages.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001/B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010$\u001a\u00020%H\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010(2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J4\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\u001e\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R.\u0010&\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010(0'j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010(`)X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteProbeImages;", "", "<init>", "()V", "FRONT", "", "ODOMETER_ZOOM", "FUEL_ODOMETER", "LICENSE_PLATE", "FUEL_GAUGE_CROP", "Landroid/graphics/RectF;", "ODOMETER_DIGITS_CROP", "PLATE_TEXT_CROP", "LETTERBOX_GRAY", "", "TEXT_PAD_GRAY", Bus.DEFAULT_IDENTIFIER, "Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeSet;", "getDefault", "()Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeSet;", "yolox", "getYolox", "fuelDetector", "getFuelDetector", "fuelClassifier", "getFuelClassifier", "paddleRecognizer", "getPaddleRecognizer", TypedValues.AttributesType.S_FRAME, "Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeFrame;", "asset", "normalizer", "Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;", "fit", "Lcom/cccis/cccone/app/ml/TFLiteProbeImages$Fit;", "crop", "bgr", "", "assets", "Ljava/util/HashMap;", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "load", "render", "", "width", "height", "Fit", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TFLiteProbeImages {
    public static final int $stable;
    private static final String FRONT = "model_probe_front.jpeg";
    private static final RectF FUEL_GAUGE_CROP;
    private static final String FUEL_ODOMETER = "model_probe_fuel_odo.jpeg";
    public static final TFLiteProbeImages INSTANCE;
    private static final int LETTERBOX_GRAY = 114;
    private static final String LICENSE_PLATE = "model_probe_lp.jpeg";
    private static final RectF ODOMETER_DIGITS_CROP;
    private static final String ODOMETER_ZOOM = "model_probe_odo_zoom.jpeg";
    private static final RectF PLATE_TEXT_CROP;
    private static final int TEXT_PAD_GRAY = 128;
    private static final HashMap<String, Bitmap> assets;
    private static final TFLiteParity.ProbeSet default;
    private static final TFLiteParity.ProbeSet fuelClassifier;
    private static final TFLiteParity.ProbeSet fuelDetector;
    private static final TFLiteParity.ProbeSet paddleRecognizer;
    private static final TFLiteParity.ProbeSet yolox;

    /* JADX INFO: compiled from: TFLiteProbeImages.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteProbeImages$Fit;", "", "<init>", "(Ljava/lang/String;I)V", "SQUASH", "LETTERBOX_CENTER", "LETTERBOX_TOP_LEFT", "HEIGHT_PAD_RIGHT", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Fit {
        SQUASH,
        LETTERBOX_CENTER,
        LETTERBOX_TOP_LEFT,
        HEIGHT_PAD_RIGHT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Fit> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TFLiteProbeImages.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Fit.values().length];
            try {
                iArr[Fit.SQUASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Fit.LETTERBOX_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Fit.LETTERBOX_TOP_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Fit.HEIGHT_PAD_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TFLiteProbeImages() {
    }

    static {
        TFLiteProbeImages tFLiteProbeImages = new TFLiteProbeImages();
        INSTANCE = tFLiteProbeImages;
        RectF rectF = new RectF(0.03f, 0.33f, 0.45f, 0.89f);
        FUEL_GAUGE_CROP = rectF;
        RectF rectF2 = new RectF(0.19f, 0.385f, 0.7f, 0.47f);
        ODOMETER_DIGITS_CROP = rectF2;
        RectF rectF3 = new RectF(0.11f, 0.34f, 0.86f, 0.63f);
        PLATE_TEXT_CROP = rectF3;
        default = new TFLiteParity.ProbeSet(CollectionsKt.listOf((Object[]) new TFLiteParity.ProbeFrame[]{frame$default(tFLiteProbeImages, FRONT, TFLiteParity.Normalizers.INSTANCE.getRAW_255(), Fit.SQUASH, null, false, 24, null), frame$default(tFLiteProbeImages, FRONT, TFLiteParity.Normalizers.INSTANCE.getUNIT(), Fit.SQUASH, null, false, 24, null)}), true);
        yolox = new TFLiteParity.ProbeSet(CollectionsKt.listOf((Object[]) new TFLiteParity.ProbeFrame[]{frame$default(tFLiteProbeImages, ODOMETER_ZOOM, TFLiteParity.Normalizers.INSTANCE.getRAW_255(), Fit.LETTERBOX_CENTER, null, true, 8, null), frame$default(tFLiteProbeImages, LICENSE_PLATE, TFLiteParity.Normalizers.INSTANCE.getRAW_255(), Fit.LETTERBOX_CENTER, null, true, 8, null)}), false);
        fuelDetector = new TFLiteParity.ProbeSet(CollectionsKt.listOf(frame$default(tFLiteProbeImages, FUEL_ODOMETER, TFLiteParity.Normalizers.INSTANCE.getRAW_255(), Fit.LETTERBOX_TOP_LEFT, null, false, 24, null)), false);
        fuelClassifier = new TFLiteParity.ProbeSet(CollectionsKt.listOf(frame$default(tFLiteProbeImages, FUEL_ODOMETER, TFLiteParity.Normalizers.INSTANCE.getIMAGENET(), Fit.SQUASH, rectF, false, 16, null)), false);
        paddleRecognizer = new TFLiteParity.ProbeSet(CollectionsKt.listOf((Object[]) new TFLiteParity.ProbeFrame[]{frame$default(tFLiteProbeImages, ODOMETER_ZOOM, TFLiteParity.Normalizers.INSTANCE.getMINUS_ONE_TO_ONE(), Fit.HEIGHT_PAD_RIGHT, rectF2, false, 16, null), frame$default(tFLiteProbeImages, LICENSE_PLATE, TFLiteParity.Normalizers.INSTANCE.getMINUS_ONE_TO_ONE(), Fit.HEIGHT_PAD_RIGHT, rectF3, false, 16, null)}), false);
        assets = new HashMap<>();
        $stable = 8;
    }

    public final TFLiteParity.ProbeSet getDefault() {
        return default;
    }

    public final TFLiteParity.ProbeSet getYolox() {
        return yolox;
    }

    public final TFLiteParity.ProbeSet getFuelDetector() {
        return fuelDetector;
    }

    public final TFLiteParity.ProbeSet getFuelClassifier() {
        return fuelClassifier;
    }

    public final TFLiteParity.ProbeSet getPaddleRecognizer() {
        return paddleRecognizer;
    }

    static /* synthetic */ TFLiteParity.ProbeFrame frame$default(TFLiteProbeImages tFLiteProbeImages, String str, TFLiteParity.Normalizer normalizer, Fit fit, RectF rectF, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            rectF = null;
        }
        RectF rectF2 = rectF;
        if ((i & 16) != 0) {
            z = false;
        }
        return tFLiteProbeImages.frame(str, normalizer, fit, rectF2, z);
    }

    private final TFLiteParity.ProbeFrame frame(final String asset, TFLiteParity.Normalizer normalizer, final Fit fit, final RectF crop, boolean bgr) {
        return new TFLiteParity.ProbeFrame(normalizer, new TFLiteParity.ProbeImageSource() { // from class: com.cccis.cccone.app.ml.TFLiteProbeImages$$ExternalSyntheticLambda0
            @Override // com.cccis.cccone.app.ml.TFLiteParity.ProbeImageSource
            public final int[] pixels(int i, int i2) {
                return TFLiteProbeImages.INSTANCE.render(asset, crop, fit, i, i2);
            }
        }, bgr);
    }

    private final synchronized Bitmap load(String asset) {
        Bitmap bitmap;
        Object objM12054constructorimpl;
        HashMap<String, Bitmap> map = assets;
        bitmap = map.get(asset);
        if (bitmap == null) {
            Object obj = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                InputStream inputStreamOpen = CCCOneApplication.INSTANCE.getInstance().getApplicationContext().getAssets().open(asset);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    Unit unit = Unit.INSTANCE;
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    objM12054constructorimpl = Result.m12054constructorimpl(bitmapDecodeStream);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th3));
            }
            if (!Result.m12060isFailureimpl(objM12054constructorimpl)) {
                obj = objM12054constructorimpl;
            }
            if (((Bitmap) obj) == null) {
                TracerKt.getTracerX().traceInfo("TFLite probe image " + asset + " could not be loaded; models using it stay on CPU");
            }
            bitmap = (Bitmap) obj;
            map.put(asset, bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] render(String asset, RectF crop, Fit fit, int width, int height) {
        Object objM12054constructorimpl;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapLoad = load(asset);
        Object obj = null;
        if (bitmapLoad == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteProbeImages tFLiteProbeImages = this;
            Bitmap bitmap = (crop == null || (bitmapCreateBitmap = Bitmap.createBitmap(bitmapLoad, RangesKt.coerceIn((int) (crop.left * ((float) bitmapLoad.getWidth())), 0, bitmapLoad.getWidth() - 1), RangesKt.coerceIn((int) (crop.top * ((float) bitmapLoad.getHeight())), 0, bitmapLoad.getHeight() - 1), RangesKt.coerceIn((int) ((crop.right - crop.left) * ((float) bitmapLoad.getWidth())), 1, bitmapLoad.getWidth()), RangesKt.coerceIn((int) ((crop.bottom - crop.top) * ((float) bitmapLoad.getHeight())), 1, bitmapLoad.getHeight()))) == null) ? bitmapLoad : bitmapCreateBitmap;
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Paint paint = new Paint(2);
            int i = WhenMappings.$EnumSwitchMapping$0[fit.ordinal()];
            if (i == 1) {
                canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, width, height), paint);
            } else if (i == 2 || i == 3) {
                bitmapCreateBitmap2.eraseColor(Color.rgb(114, 114, 114));
                float f = width;
                float f2 = height;
                float fMin = Math.min(f / bitmap.getWidth(), f2 / bitmap.getHeight());
                float width2 = bitmap.getWidth() * fMin;
                float height2 = bitmap.getHeight() * fMin;
                float f3 = fit == Fit.LETTERBOX_CENTER ? (f - width2) / 2.0f : 0.0f;
                float f4 = fit == Fit.LETTERBOX_CENTER ? (f2 - height2) / 2.0f : 0.0f;
                canvas.drawBitmap(bitmap, (Rect) null, new RectF(f3, f4, width2 + f3, height2 + f4), paint);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                bitmapCreateBitmap2.eraseColor(Color.rgb(128, 128, 128));
                float f5 = height;
                canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, Math.min(width, (bitmap.getWidth() * f5) / bitmap.getHeight()), f5), paint);
            }
            int[] iArr = new int[width * height];
            bitmapCreateBitmap2.getPixels(iArr, 0, width, 0, 0, width, height);
            bitmapCreateBitmap2.recycle();
            if (bitmap != bitmapLoad) {
                bitmap.recycle();
            }
            objM12054constructorimpl = Result.m12054constructorimpl(iArr);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
        if (thM12057exceptionOrNullimpl == null) {
            obj = objM12054constructorimpl;
        } else {
            TracerKt.getTracerX().traceInfo("TFLite probe image " + asset + " could not be prepared for " + width + "x" + height + ": " + thM12057exceptionOrNullimpl.getMessage());
        }
        return (int[]) obj;
    }
}
