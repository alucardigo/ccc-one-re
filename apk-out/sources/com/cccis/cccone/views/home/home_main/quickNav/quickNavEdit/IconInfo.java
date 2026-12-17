package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: QuickNavSettingModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\fJ.\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IconInfo;", "", "icon", "", "width", "Landroidx/compose/ui/unit/Dp;", "height", "<init>", "(IFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()I", "getWidth-D9Ej5fM", "()F", "F", "getHeight-D9Ej5fM", "component1", "component2", "component2-D9Ej5fM", "component3", "component3-D9Ej5fM", "copy", "copy-VpY3zN4", "(IFF)Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IconInfo;", "equals", "", "other", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class IconInfo {
    public static final int $stable = 0;
    private final float height;
    private final int icon;
    private final float width;

    public /* synthetic */ IconInfo(int i, float f, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, f, f2);
    }

    /* JADX INFO: renamed from: copy-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ IconInfo m10995copyVpY3zN4$default(IconInfo iconInfo, int i, float f, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = iconInfo.icon;
        }
        if ((i2 & 2) != 0) {
            f = iconInfo.width;
        }
        if ((i2 & 4) != 0) {
            f2 = iconInfo.height;
        }
        return iconInfo.m10998copyVpY3zN4(i, f, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name and from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: copy-VpY3zN4, reason: not valid java name */
    public final IconInfo m10998copyVpY3zN4(int icon, float width, float height) {
        return new IconInfo(icon, width, height, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconInfo)) {
            return false;
        }
        IconInfo iconInfo = (IconInfo) other;
        return this.icon == iconInfo.icon && Dp.m9429equalsimpl0(this.width, iconInfo.width) && Dp.m9429equalsimpl0(this.height, iconInfo.height);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.icon) * 31) + Dp.m9430hashCodeimpl(this.width)) * 31) + Dp.m9430hashCodeimpl(this.height);
    }

    public String toString() {
        return "IconInfo(icon=" + this.icon + ", width=" + Dp.m9435toStringimpl(this.width) + ", height=" + Dp.m9435toStringimpl(this.height) + ")";
    }

    private IconInfo(int i, float f, float f2) {
        this.icon = i;
        this.width = f;
        this.height = f2;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m10999getHeightD9Ej5fM() {
        return this.height;
    }

    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m11000getWidthD9Ej5fM() {
        return this.width;
    }
}
