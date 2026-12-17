package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget;

import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoViewPager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"setViewPageScroller", "", "Landroidx/viewpager/widget/ViewPager;", "viewPageScroller", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/ViewPageScroller;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoViewPagerKt {
    public static final void setViewPageScroller(ViewPager viewPager, ViewPageScroller viewPageScroller) {
        Intrinsics.checkNotNullParameter(viewPager, "<this>");
        Intrinsics.checkNotNullParameter(viewPageScroller, "viewPageScroller");
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(viewPager, viewPageScroller);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException unused) {
        }
    }
}
