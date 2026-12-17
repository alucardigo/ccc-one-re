package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.framework.core.android.tools.ResourceResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorPaletteItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerListFactory;", "", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "create", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPaletteItem;", "nameRes", "", "colorRes", "isBordered", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorPickerListFactory {
    public static final int $stable = 8;
    private final ResourceResolver resolver;

    public ColorPickerListFactory(ResourceResolver resolver) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        this.resolver = resolver;
    }

    public static /* synthetic */ ColorPaletteItem create$default(ColorPickerListFactory colorPickerListFactory, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        return colorPickerListFactory.create(i, i2, z);
    }

    public final ColorPaletteItem create(int nameRes, int colorRes, boolean isBordered) {
        return new ColorPaletteItem(this.resolver.getString(nameRes), this.resolver.getColor(colorRes), isBordered);
    }
}
