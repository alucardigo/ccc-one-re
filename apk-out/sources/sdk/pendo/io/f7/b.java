package sdk.pendo.io.f7;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.platform.InspectableValue;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.x6.j;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\bK\u0010%J=\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J=\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0018J\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J6\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001b2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001c\u001a\u00020\nH\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J2\u0010\u001d\u001a\u0004\u0018\u00010#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J2\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J2\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J%\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010$J\u000f\u0010\u000b\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u000b\u0010%J\u0010\u0010\u000b\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020\u0004J/\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b\u000b\u0010)J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b\u0014\u0010,JE\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u001b2\u0006\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010/J/\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020*2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b\u000b\u00100J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010+\u001a\u00020*R\u001b\u00104\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u00102\u001a\u0004\b\r\u00103R\u001b\u00107\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u00102\u001a\u0004\b\u001d\u00106R$\u0010;\u001a\u0004\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u00108\u001a\u0004\b\u0014\u00109\"\u0004\b\u000b\u0010:R:\u0010B\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n0<j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n`=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR0\u0010G\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100Cj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010`D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR6\u0010J\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0<j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#`=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bI\u0010A¨\u0006L"}, d2 = {"Lsdk/pendo/io/f7/b;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "width", "height", "tintArgb", "", "renderAtIntrinsicSize", "Landroid/graphics/Bitmap;", "a", "(Landroidx/compose/ui/semantics/SemanticsNode;IILjava/lang/Integer;Z)Landroid/graphics/Bitmap;", "d", "", "key", "Lsdk/pendo/io/f7/b$a;", "path", "", "Landroidx/compose/ui/graphics/painter/Painter;", "b", "painter", "nodeWidth", "nodeHeight", "(Landroidx/compose/ui/graphics/painter/Painter;IILjava/lang/Integer;Z)Landroid/graphics/Bitmap;", "targetWidth", "targetHeight", "Lkotlin/Pair;", "bitmap", "c", "Landroid/view/View;", "rootView", "", "winLeft", "winTop", "Landroid/graphics/Rect;", "(Landroid/graphics/Bitmap;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "()V", "nodeId", "Landroidx/compose/ui/layout/ContentScale;", "contentScale", "(Landroidx/compose/ui/semantics/SemanticsNode;Ljava/lang/Integer;Landroidx/compose/ui/layout/ContentScale;)Landroid/graphics/Bitmap;", "Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "(Landroidx/compose/ui/layout/LayoutInfo;)Landroidx/compose/ui/graphics/painter/Painter;", "intrinsicWidth", "intrinsicHeight", "(FFIIZ)Lkotlin/Pair;", "(Landroidx/compose/ui/layout/LayoutInfo;Ljava/lang/Integer;Landroidx/compose/ui/layout/ContentScale;)Landroid/graphics/Bitmap;", "Landroid/os/HandlerThread;", "Lkotlin/Lazy;", "()Landroid/os/HandlerThread;", "pixelCopyThread", "Landroid/os/Handler;", "()Landroid/os/Handler;", "pixelCopyHandler", "Landroid/view/View;", "()Landroid/view/View;", "(Landroid/view/View;)V", "composeRootView", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "e", "Ljava/util/HashMap;", "getExtractedImageBitmapCache$pendoIO_release", "()Ljava/util/HashMap;", "extractedImageBitmapCache", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "f", "Ljava/util/LinkedHashMap;", "extractionPathPreference", "g", "getFallbackExtractionBounds$pendoIO_release", "fallbackExtractionBounds", "<init>", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static View composeRootView;
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Lazy pixelCopyThread = LazyKt.lazy(f.a);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Lazy pixelCopyHandler = LazyKt.lazy(e.a);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final HashMap<Integer, Bitmap> extractedImageBitmapCache = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final LinkedHashMap<String, a> extractionPathPreference = new LinkedHashMap<>();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final HashMap<Integer, Rect> fallbackExtractionBounds = new HashMap<>();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lsdk/pendo/io/f7/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "PAINTER_FIRST", "FALLBACK_FIRST", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private enum a {
        PAINTER_FIRST,
        FALLBACK_FIRST;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(a());
    }

    /* JADX INFO: renamed from: sdk.pendo.io.f7.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C0272b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.PAINTER_FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FALLBACK_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/ModifierInfo;", "it", "", "a", "(Landroidx/compose/ui/layout/ModifierInfo;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 9, 0})
    static final class c extends Lambda implements Function1<ModifierInfo, CharSequence> {
        public static final c a = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ModifierInfo it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String simpleName = it.getModifier().getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/ModifierInfo;", "it", "", "a", "(Landroidx/compose/ui/layout/ModifierInfo;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 9, 0})
    static final class d extends Lambda implements Function1<ModifierInfo, CharSequence> {
        public static final d a = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(ModifierInfo it) {
            Intrinsics.checkNotNullParameter(it, "it");
            String simpleName = it.getModifier().getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/os/Handler;", "a", "()Landroid/os/Handler;"}, k = 3, mv = {1, 9, 0})
    static final class e extends Lambda implements Function0<Handler> {
        public static final e a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(b.a.d().getLooper());
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/os/HandlerThread;", "a", "()Landroid/os/HandlerThread;"}, k = 3, mv = {1, 9, 0})
    static final class f extends Lambda implements Function0<HandlerThread> {
        public static final f a = new f();

        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HandlerThread invoke() {
            HandlerThread handlerThread = new HandlerThread("SRComposePixelCopy");
            handlerThread.start();
            return handlerThread;
        }
    }

    private b() {
    }

    private final Painter b(SemanticsNode semanticsNode) {
        return b(semanticsNode.getLayoutInfo());
    }

    private final Handler c() {
        return (Handler) pixelCopyHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HandlerThread d() {
        return (HandlerThread) pixelCopyThread.getValue();
    }

    private final Bitmap a(Bitmap bitmap, Integer tintArgb) {
        if (bitmap != null && tintArgb != null) {
            try {
                Bitmap.Config config = bitmap.getConfig();
                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCopy = config == config2 ? bitmap : bitmap.copy(config2, false);
                if (bitmapCopy != null) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint(1);
                    paint.setColorFilter(new PorterDuffColorFilter(tintArgb.intValue(), PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmapCopy, 0.0f, 0.0f, paint);
                    bitmap.recycle();
                    return bitmapCreateBitmap;
                }
            } catch (Exception unused) {
            }
        }
        return bitmap;
    }

    private final Bitmap c(SemanticsNode semanticsNode) {
        View view = composeRootView;
        if (view == null) {
            return null;
        }
        Bitmap bitmapA = a(semanticsNode, view);
        if (bitmapA != null) {
            return bitmapA;
        }
        try {
            androidx.compose.ui.geometry.Rect boundsInWindow = semanticsNode.getBoundsInWindow();
            if (boundsInWindow.getRight() - boundsInWindow.getLeft() > 0.0f && boundsInWindow.getBottom() - boundsInWindow.getTop() > 0.0f) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                int iFloor = (int) Math.floor(boundsInWindow.getLeft() - iArr[0]);
                int iFloor2 = (int) Math.floor(boundsInWindow.getTop() - iArr[1]);
                int iCeil = (int) Math.ceil(boundsInWindow.getRight() - iArr[0]);
                int iCeil2 = (int) Math.ceil(boundsInWindow.getBottom() - iArr[1]);
                int iCoerceIn = RangesKt.coerceIn(iFloor, 0, view.getWidth());
                int iCoerceIn2 = RangesKt.coerceIn(iFloor2, 0, view.getHeight());
                int iCoerceIn3 = RangesKt.coerceIn(iCeil, 0, view.getWidth());
                int iCoerceIn4 = RangesKt.coerceIn(iCeil2, 0, view.getHeight());
                if (iCoerceIn3 > iCoerceIn && iCoerceIn4 > iCoerceIn2) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceIn3 - iCoerceIn, iCoerceIn4 - iCoerceIn2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.translate(-iCoerceIn, -iCoerceIn2);
                    view.draw(canvas);
                    return a(bitmapCreateBitmap);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final Bitmap d(SemanticsNode semanticsNode) {
        Bitmap bitmapC = c(semanticsNode);
        if (bitmapC == null) {
            return null;
        }
        try {
            androidx.compose.ui.geometry.Rect boundsInWindow = semanticsNode.getBoundsInWindow();
            if (boundsInWindow.getRight() - boundsInWindow.getLeft() > 0.0f && boundsInWindow.getBottom() - boundsInWindow.getTop() > 0.0f) {
                View view = composeRootView;
                ViewParent parent = view != null ? view.getParent() : null;
                View view2 = parent instanceof View ? (View) parent : null;
                int[] iArr = new int[2];
                if (view2 != null) {
                    view2.getLocationInWindow(iArr);
                }
                fallbackExtractionBounds.put(Integer.valueOf(semanticsNode.getId()), new Rect(MathKt.roundToInt(boundsInWindow.getLeft()) - iArr[0], MathKt.roundToInt(boundsInWindow.getTop()) - iArr[1], MathKt.roundToInt(boundsInWindow.getRight() - boundsInWindow.getLeft()), MathKt.roundToInt(boundsInWindow.getBottom() - boundsInWindow.getTop())));
            }
        } catch (Exception unused) {
        }
        return bitmapC;
    }

    public final Painter b(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        List<ModifierInfo> modifierInfo = layoutInfo.getModifierInfo();
        Iterator<ModifierInfo> it = modifierInfo.iterator();
        while (true) {
            Field field = null;
            if (!it.hasNext()) {
                PendoLogger.d("ComposeImageExtractionUtils", "extractPainterFromModifiers: no painter found in " + modifierInfo.size() + " modifiers [" + CollectionsKt.joinToString$default(modifierInfo, null, null, null, 0, null, d.a, 31, null) + "]");
                return null;
            }
            Modifier modifier = it.next().getModifier();
            String simpleName = modifier.getClass().getSimpleName();
            if (modifier instanceof InspectableValue) {
                try {
                    for (ValueElement valueElement : ((InspectableValue) modifier).getInspectableElements()) {
                        if (Intrinsics.areEqual(valueElement.getName(), "painter") && (valueElement.getValue() instanceof Painter)) {
                            PendoLogger.d("ComposeImageExtractionUtils", "extractPainterFromModifiers: found via InspectableValue on " + simpleName);
                            Object value = valueElement.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.ui.graphics.painter.Painter");
                            return (Painter) value;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            try {
                Field[] declaredFields = modifier.getClass().getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                for (Field field2 : declaredFields) {
                    if (Intrinsics.areEqual(field2.getName(), "painter")) {
                        field = field2;
                        break;
                    }
                }
                if (field != null) {
                    field.setAccessible(true);
                    Object obj = field.get(modifier);
                    if (obj instanceof Painter) {
                        PendoLogger.d("ComposeImageExtractionUtils", "extractPainterFromModifiers: found via field name on " + simpleName);
                        return (Painter) obj;
                    }
                }
            } catch (Exception unused2) {
            }
            try {
                Field[] declaredFields2 = modifier.getClass().getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                for (Field field3 : declaredFields2) {
                    if (Painter.class.isAssignableFrom(field3.getType())) {
                        field3.setAccessible(true);
                        Object obj2 = field3.get(modifier);
                        if (obj2 instanceof Painter) {
                            PendoLogger.d("ComposeImageExtractionUtils", "extractPainterFromModifiers: found via type search field=" + field3.getName() + " type=" + field3.getType().getSimpleName() + " on " + simpleName);
                            return (Painter) obj2;
                        }
                    }
                }
            } catch (Exception unused3) {
            }
        }
    }

    private final String a(SemanticsNode semanticsNode) {
        Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> next;
        String string;
        String strJoinToString$default;
        Object value;
        Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it = semanticsNode.getConfig().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(next.getKey().getName(), "Role"));
        Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> entry = next;
        if (entry == null || (value = entry.getValue()) == null || (string = value.toString()) == null) {
            string = "no-role";
        }
        try {
            List<ModifierInfo> modifierInfo = semanticsNode.getLayoutInfo().getModifierInfo();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(modifierInfo, 10));
            Iterator<T> it2 = modifierInfo.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ModifierInfo) it2.next()).getModifier().getClass().getName());
            }
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.sorted(arrayList), j.NEW_DELIMITER, null, null, 0, null, null, 62, null);
        } catch (Exception unused) {
            strJoinToString$default = "no-modifiers";
        }
        return string + "::" + strJoinToString$default;
    }

    private final Rect c(float winLeft, float winTop, int width, int height, View rootView) {
        int[] iArr = new int[2];
        rootView.getLocationInWindow(iArr);
        int iCoerceIn = RangesKt.coerceIn((int) Math.floor(winLeft - iArr[0]), 0, rootView.getWidth());
        int iCoerceIn2 = RangesKt.coerceIn((int) Math.floor(winTop - iArr[1]), 0, rootView.getHeight());
        int iCoerceIn3 = RangesKt.coerceIn((int) Math.ceil((winLeft - iArr[0]) + width), 0, rootView.getWidth());
        int iCoerceIn4 = RangesKt.coerceIn((int) Math.ceil((winTop - iArr[1]) + height), 0, rootView.getHeight());
        if (iCoerceIn3 <= iCoerceIn || iCoerceIn4 <= iCoerceIn2) {
            return null;
        }
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(iCoerceIn + i, iCoerceIn2 + i2, iCoerceIn3 + i, iCoerceIn4 + i2);
    }

    public final View b() {
        return composeRootView;
    }

    private final Bitmap b(float winLeft, float winTop, int width, int height, View rootView) {
        Activity activityA;
        Rect rectC;
        if (Build.VERSION.SDK_INT < 26 || (activityA = sdk.pendo.io.d6.c.h().a()) == null || (rectC = c(winLeft, winTop, width, height, rootView)) == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rectC.width(), rectC.height(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        try {
            PixelCopy.request(activityA.getWindow(), rectC, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: sdk.pendo.io.f7.b$$ExternalSyntheticLambda2
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    b.b(intRef, countDownLatch, i);
                }
            }, c());
            countDownLatch.await(800L, TimeUnit.MILLISECONDS);
            if (intRef.element != 0) {
                return null;
            }
            return a(bitmapCreateBitmap);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void a() {
        extractedImageBitmapCache.clear();
        fallbackExtractionBounds.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(Ref.IntRef result, CountDownLatch latch, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(latch, "$latch");
        result.element = i;
        latch.countDown();
    }

    public final Pair<Integer, Integer> a(float intrinsicWidth, float intrinsicHeight, int nodeWidth, int nodeHeight, boolean renderAtIntrinsicSize) {
        if (intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f || Float.isInfinite(intrinsicWidth) || Float.isInfinite(intrinsicHeight) || Float.isNaN(intrinsicWidth) || Float.isNaN(intrinsicHeight)) {
            return TuplesKt.to(Integer.valueOf(nodeWidth), Integer.valueOf(nodeHeight));
        }
        if (nodeWidth <= 0 || nodeHeight <= 0) {
            return TuplesKt.to(Integer.valueOf(nodeWidth), Integer.valueOf(nodeHeight));
        }
        if (!renderAtIntrinsicSize) {
            float f2 = nodeWidth;
            if (intrinsicWidth <= f2) {
                float f3 = nodeHeight;
                if (intrinsicHeight <= f3) {
                    float fMax = Math.max(f2 / intrinsicWidth, f3 / intrinsicHeight);
                    float f4 = intrinsicWidth * fMax;
                    float f5 = intrinsicHeight * fMax;
                    float fMax2 = Math.max(f4, f5);
                    if (fMax2 > 500.0f) {
                        float f6 = 500.0f / fMax2;
                        f4 *= f6;
                        f5 *= f6;
                    }
                    return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(f4), 1)), Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(f5), 1)));
                }
            }
        }
        float fMax3 = Math.max(nodeWidth, Math.max(nodeHeight, 500));
        float fMax4 = Math.max(intrinsicWidth, intrinsicHeight);
        float f7 = fMax4 > fMax3 ? fMax3 / fMax4 : 1.0f;
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(intrinsicWidth * f7), 1)), Integer.valueOf(RangesKt.coerceAtLeast(MathKt.roundToInt(intrinsicHeight * f7), 1)));
    }

    private final Pair<Integer, Integer> a(Painter painter, int nodeWidth, int nodeHeight, boolean renderAtIntrinsicSize) {
        long intrinsicSize = painter.getIntrinsicSize();
        return Size.m6390equalsimpl0(intrinsicSize, Size.INSTANCE.m6402getUnspecifiedNHjbRc()) ? TuplesKt.to(Integer.valueOf(nodeWidth), Integer.valueOf(nodeHeight)) : a(Float.intBitsToFloat((int) (intrinsicSize >> 32)), Float.intBitsToFloat((int) (intrinsicSize & 4294967295L)), nodeWidth, nodeHeight, renderAtIntrinsicSize);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0008, code lost:
    
        r1 = a(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.graphics.Bitmap a(androidx.compose.ui.graphics.painter.Painter r2, int r3, int r4) {
        /*
            r1 = this;
            android.graphics.Bitmap r2 = r1.a(r2)
            r0 = 0
            if (r2 != 0) goto L8
            return r0
        L8:
            android.graphics.Bitmap r1 = r1.a(r2)
            if (r1 != 0) goto Lf
            return r0
        Lf:
            if (r3 <= 0) goto L24
            if (r4 <= 0) goto L24
            int r2 = r1.getWidth()
            if (r3 != r2) goto L1f
            int r2 = r1.getHeight()
            if (r4 == r2) goto L24
        L1f:
            r2 = 1
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createScaledBitmap(r1, r3, r4, r2)     // Catch: java.lang.Exception -> L24
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.f7.b.a(androidx.compose.ui.graphics.painter.Painter, int, int):android.graphics.Bitmap");
    }

    private final Bitmap a(Painter painter) {
        Bitmap bitmapA;
        try {
            Field[] declaredFields = painter.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                field.setAccessible(true);
                Object obj = field.get(painter);
                if (obj != null) {
                    if (obj instanceof ImageBitmap) {
                        return AndroidImageBitmap_androidKt.asAndroidBitmap((ImageBitmap) obj);
                    }
                    if ((obj instanceof Painter) && (bitmapA = a((Painter) obj)) != null) {
                        return bitmapA;
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Bitmap a(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        View view = composeRootView;
        if (view == null) {
            return null;
        }
        int width = layoutInfo.getWidth();
        int height = layoutInfo.getHeight();
        if (width > 0 && height > 0) {
            try {
                LayoutCoordinates coordinates = layoutInfo.getCoordinates();
                if (!coordinates.isAttached()) {
                    return null;
                }
                long jPositionInWindow = LayoutCoordinatesKt.positionInWindow(coordinates);
                int i = (int) (jPositionInWindow >> 32);
                int i2 = (int) (jPositionInWindow & 4294967295L);
                Bitmap bitmapB = b(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), width, height, view);
                return bitmapB == null ? a(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), width, height, view) : bitmapB;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0088 A[PHI: r3 r4
  0x0088: PHI (r3v10 android.graphics.Bitmap) = (r3v8 android.graphics.Bitmap), (r3v13 android.graphics.Bitmap) binds: [B:26:0x0086, B:21:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x0088: PHI (r4v5 sdk.pendo.io.f7.b) = (r4v4 sdk.pendo.io.f7.b), (r4v8 sdk.pendo.io.f7.b) binds: [B:26:0x0086, B:21:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    public final Bitmap a(SemanticsNode semanticsNode, Integer tintArgb, ContentScale contentScale) {
        b bVar;
        Bitmap bitmapA;
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        int id = semanticsNode.getId();
        HashMap<Integer, Bitmap> map = extractedImageBitmapCache;
        if (map.containsKey(Integer.valueOf(id))) {
            return map.get(Integer.valueOf(id));
        }
        int iM8630getSizeYbymL2g = (int) (semanticsNode.m8630getSizeYbymL2g() >> 32);
        int iM8630getSizeYbymL2g2 = (int) (semanticsNode.m8630getSizeYbymL2g() & 4294967295L);
        a aVar = null;
        if (iM8630getSizeYbymL2g <= 0 || iM8630getSizeYbymL2g2 <= 0) {
            map.put(Integer.valueOf(id), null);
            return null;
        }
        boolean zAreEqual = Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getNone());
        String strA = a(semanticsNode);
        a aVar2 = extractionPathPreference.get(strA);
        if (aVar2 == null) {
            aVar2 = a.PAINTER_FIRST;
        }
        Intrinsics.checkNotNull(aVar2);
        int i = C0272b.a[aVar2.ordinal()];
        if (i == 1) {
            bVar = this;
            bitmapA = bVar.a(semanticsNode, iM8630getSizeYbymL2g, iM8630getSizeYbymL2g2, tintArgb, zAreEqual);
            if (bitmapA != null) {
                aVar = a.PAINTER_FIRST;
            } else {
                bitmapA = bVar.d(semanticsNode);
                if (bitmapA != null) {
                    aVar = a.FALLBACK_FIRST;
                }
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            bitmapA = d(semanticsNode);
            if (bitmapA != null) {
                aVar = a.FALLBACK_FIRST;
                bVar = this;
            } else {
                bVar = this;
                bitmapA = bVar.a(semanticsNode, iM8630getSizeYbymL2g, iM8630getSizeYbymL2g2, tintArgb, zAreEqual);
                if (bitmapA != null) {
                    aVar = a.PAINTER_FIRST;
                }
            }
        }
        if (bitmapA == null) {
            PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmap: all strategies failed nodeId=" + id);
        } else if (aVar != null) {
            bVar.a(strA, aVar);
        }
        map.put(Integer.valueOf(id), bitmapA);
        return bitmapA;
    }

    public final Bitmap a(LayoutInfo layoutInfo, Integer tintArgb, ContentScale contentScale) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        int width = layoutInfo.getWidth();
        int height = layoutInfo.getHeight();
        if (width <= 0 || height <= 0) {
            PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmapFromLayout: zero size " + width + "x" + height);
            return null;
        }
        try {
            strJoinToString$default = CollectionsKt.joinToString$default(layoutInfo.getModifierInfo(), null, null, null, 0, null, c.a, 31, null);
        } catch (Exception unused) {
            strJoinToString$default = "?";
        }
        PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmapFromLayout: size=" + width + "x" + height + " modifiers=[" + strJoinToString$default + "]");
        Painter painterB = b(layoutInfo);
        if (painterB == null) {
            PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmapFromLayout: painter extraction failed");
            return null;
        }
        PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmapFromLayout: painter=" + painterB.getClass().getSimpleName() + " intrinsic=" + Size.m6398toStringimpl(painterB.getIntrinsicSize()));
        try {
            Bitmap bitmapA = a(painterB, width, height, tintArgb, Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getNone()));
            if (bitmapA == null) {
                PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmapFromLayout: renderPainterToBitmap returned null");
            } else {
                PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmapFromLayout: success " + bitmapA.getWidth() + "x" + bitmapA.getHeight());
            }
            return bitmapA;
        } catch (Exception e2) {
            PendoLogger.d("ComposeImageExtractionUtils", "extractImageBitmapFromLayout: render threw " + e2.getClass().getSimpleName() + ": " + e2.getMessage());
            return null;
        }
    }

    public final Rect a(int nodeId) {
        return fallbackExtractionBounds.get(Integer.valueOf(nodeId));
    }

    private final Bitmap a(Bitmap bitmap) {
        if (!bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            Bitmap.Config config = bitmap.getConfig();
            if (config != null && (Build.VERSION.SDK_INT < 26 || config != Bitmap.Config.HARDWARE)) {
                return bitmap;
            }
            try {
                return bitmap.copy(Bitmap.Config.ARGB_8888, false);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private final Bitmap a(SemanticsNode semanticsNode, View rootView) {
        Activity activityA;
        if (Build.VERSION.SDK_INT < 26 || (activityA = sdk.pendo.io.d6.c.h().a()) == null) {
            return null;
        }
        try {
            androidx.compose.ui.geometry.Rect boundsInWindow = semanticsNode.getBoundsInWindow();
            int[] iArr = new int[2];
            rootView.getLocationInWindow(iArr);
            int iFloor = (int) Math.floor(boundsInWindow.getLeft() - iArr[0]);
            int iFloor2 = (int) Math.floor(boundsInWindow.getTop() - iArr[1]);
            int iCeil = (int) Math.ceil(boundsInWindow.getRight() - iArr[0]);
            int iCeil2 = (int) Math.ceil(boundsInWindow.getBottom() - iArr[1]);
            int iCoerceIn = RangesKt.coerceIn(iFloor, 0, rootView.getWidth());
            int iCoerceIn2 = RangesKt.coerceIn(iFloor2, 0, rootView.getHeight());
            int iCoerceIn3 = RangesKt.coerceIn(iCeil, 0, rootView.getWidth());
            int iCoerceIn4 = RangesKt.coerceIn(iCeil2, 0, rootView.getHeight());
            if (iCoerceIn3 > iCoerceIn && iCoerceIn4 > iCoerceIn2) {
                int i = iArr[0];
                int i2 = iArr[1];
                Rect rect = new Rect(iCoerceIn + i, iCoerceIn2 + i2, iCoerceIn3 + i, iCoerceIn4 + i2);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 1;
                PixelCopy.request(activityA.getWindow(), rect, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: sdk.pendo.io.f7.b$$ExternalSyntheticLambda1
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i3) {
                        b.a(intRef, countDownLatch, i3);
                    }
                }, c());
                countDownLatch.await(800L, TimeUnit.MILLISECONDS);
                if (intRef.element == 0) {
                    return a(bitmapCreateBitmap);
                }
                PendoLogger.d("ComposeImageExtractionUtils", "renderNodeWithPixelCopy: failed nodeId=" + semanticsNode.getId() + " copyResult=" + intRef.element);
                return null;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(Ref.IntRef result, CountDownLatch latch, int i) {
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(latch, "$latch");
        result.element = i;
        latch.countDown();
    }

    private final Bitmap a(Painter painter, int nodeWidth, int nodeHeight, Integer tintArgb, boolean renderAtIntrinsicSize) {
        int i;
        int i2;
        Painter painter2 = painter;
        Pair<Integer, Integer> pairA = a(painter2, nodeWidth, nodeHeight, renderAtIntrinsicSize);
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        if (iIntValue <= 0 || iIntValue2 <= 0) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
            androidx.compose.ui.graphics.Canvas Canvas = AndroidCanvas_androidKt.Canvas(new Canvas(bitmapCreateBitmap));
            Density densityDensity$default = DensityKt.Density$default(Resources.getSystem().getDisplayMetrics().density, 0.0f, 2, null);
            long jM6385constructorimpl = Size.m6385constructorimpl((((long) Float.floatToRawIntBits(iIntValue2)) & 4294967295L) | (Float.floatToRawIntBits(iIntValue) << 32));
            CanvasDrawScope canvasDrawScope = new CanvasDrawScope();
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            CanvasDrawScope.DrawParams drawParams = canvasDrawScope.getDrawParams();
            Density density = drawParams.getDensity();
            LayoutDirection layoutDirection2 = drawParams.getLayoutDirection();
            androidx.compose.ui.graphics.Canvas canvas = drawParams.getCanvas();
            long size = drawParams.getSize();
            try {
                CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.getDrawParams();
                drawParams2.setDensity(densityDensity$default);
                drawParams2.setLayoutDirection(layoutDirection);
                drawParams2.setCanvas(Canvas);
                drawParams2.m7081setSizeuvyYCjk(jM6385constructorimpl);
                Canvas.save();
                painter2 = painter;
                try {
                    Painter.m7286drawx_KDEd0$default(painter2, canvasDrawScope, jM6385constructorimpl, 0.0f, null, 6, null);
                    Canvas.restore();
                    CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope.getDrawParams();
                    drawParams3.setDensity(density);
                    drawParams3.setLayoutDirection(layoutDirection2);
                    drawParams3.setCanvas(canvas);
                    drawParams3.m7081setSizeuvyYCjk(size);
                    return a(bitmapCreateBitmap, tintArgb);
                } catch (Exception unused) {
                    i = iIntValue;
                    i2 = iIntValue2;
                    return a(a(painter2, i, i2), tintArgb);
                }
            } catch (Exception unused2) {
                painter2 = painter;
                i = iIntValue;
                i2 = iIntValue2;
                return a(a(painter2, i, i2), tintArgb);
            }
        } catch (Exception unused3) {
        }
    }

    private final Bitmap a(float winLeft, float winTop, int width, int height, View rootView) {
        try {
            int[] iArr = new int[2];
            rootView.getLocationInWindow(iArr);
            int iCoerceIn = RangesKt.coerceIn((int) Math.floor(winLeft - iArr[0]), 0, rootView.getWidth());
            int iCoerceIn2 = RangesKt.coerceIn((int) Math.floor(winTop - iArr[1]), 0, rootView.getHeight());
            int iCoerceIn3 = RangesKt.coerceIn((int) Math.ceil((winLeft - iArr[0]) + width), 0, rootView.getWidth());
            int iCoerceIn4 = RangesKt.coerceIn((int) Math.ceil((winTop - iArr[1]) + height), 0, rootView.getHeight());
            if (iCoerceIn3 > iCoerceIn && iCoerceIn4 > iCoerceIn2) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceIn3 - iCoerceIn, iCoerceIn4 - iCoerceIn2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.translate(-iCoerceIn, -iCoerceIn2);
                rootView.draw(canvas);
                return a(bitmapCreateBitmap);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void a(View view) {
        composeRootView = view;
    }

    private final Bitmap a(SemanticsNode semanticsNode, int width, int height, Integer tintArgb, boolean renderAtIntrinsicSize) {
        try {
            Painter painterB = b(semanticsNode);
            if (painterB == null) {
                return null;
            }
            return a(painterB, width, height, tintArgb, renderAtIntrinsicSize);
        } catch (Exception unused) {
            return null;
        }
    }

    private final void a(String key, a path) {
        LinkedHashMap<String, a> linkedHashMap = extractionPathPreference;
        if (linkedHashMap.size() >= 128 && !linkedHashMap.containsKey(key)) {
            Set<Map.Entry<String, a>> setEntrySet = linkedHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
            String str = entry != null ? (String) entry.getKey() : null;
            if (str != null) {
                linkedHashMap.remove(str);
            }
        }
        linkedHashMap.put(key, path);
    }
}
