package com.cccis.framework.core.android.tools;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.SparseArray;
import android.util.SparseIntArray;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorResCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\nH\u0007J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\r\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/core/android/tools/ColorResCache;", "", "<init>", "()V", "colorsMap", "Landroid/util/SparseIntArray;", "colorStateListMap", "Landroid/util/SparseArray;", "Landroid/content/res/ColorStateList;", "getOrResolveColor", "", "context", "Landroid/content/Context;", "colorRes", "getOrResolveColorStateList", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorResCache {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ColorResCache instance = new ColorResCache();
    private final SparseIntArray colorsMap = new SparseIntArray();
    private final SparseArray<ColorStateList> colorStateListMap = new SparseArray<>();

    @JvmStatic
    public static final ColorStateList getColorStateList(Context context, int i) {
        return INSTANCE.getColorStateList(context, i);
    }

    @JvmStatic
    public static final int getOrResolve(Context context, int i) {
        return INSTANCE.getOrResolve(context, i);
    }

    private ColorResCache() {
    }

    public final int getOrResolveColor(Context context, int colorRes) throws InvalidColorResourceException {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.colorsMap.get(colorRes);
        if (i != 0) {
            return i;
        }
        int color = context.getColor(colorRes);
        if (color == 0) {
            throw new InvalidColorResourceException("invalid color resource: " + colorRes);
        }
        this.colorsMap.put(colorRes, color);
        return color;
    }

    public final ColorStateList getOrResolveColorStateList(Context context, int colorRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        ColorStateList colorStateList = this.colorStateListMap.get(colorRes);
        if (colorStateList != null) {
            return colorStateList;
        }
        ColorStateList colorStateList2 = context.getColorStateList(colorRes);
        Intrinsics.checkNotNullExpressionValue(colorStateList2, "getColorStateList(...)");
        this.colorStateListMap.put(colorRes, colorStateList2);
        return colorStateList2;
    }

    /* JADX INFO: compiled from: ColorResCache.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u0007H\u0007J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/framework/core/android/tools/ColorResCache$Companion;", "", "<init>", "()V", "instance", "Lcom/cccis/framework/core/android/tools/ColorResCache;", "getOrResolve", "", "context", "Landroid/content/Context;", "colorRes", "getColorStateList", "Landroid/content/res/ColorStateList;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final int getOrResolve(Context context, int colorRes) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ColorResCache.instance.getOrResolveColor(context, colorRes);
        }

        @JvmStatic
        public final ColorStateList getColorStateList(Context context, int colorRes) {
            Intrinsics.checkNotNullParameter(context, "context");
            return ColorResCache.instance.getOrResolveColorStateList(context, colorRes);
        }
    }
}
