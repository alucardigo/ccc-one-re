package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.ColorInputSource;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.BindableViewModel;
import com.cccis.framework.ui.android.base.ParcelableObservable;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorPickerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 *2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001*B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\"\u001a\u00020#H\u0002J\u0006\u0010$\u001a\u00020\u000bJ\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\u00168FX\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\u00020\u0005X\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010!¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Landroid/os/Parcelable;", "Lcom/cccis/framework/ui/android/base/ParcelableObservable;", "currentColor", "", LinkHeader.Parameters.Title, "colorItems", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPaletteItem;", "maxColorTextLength", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getCurrentColor", "()Ljava/lang/String;", "getTitle", "getColorItems", "()Ljava/util/List;", "getMaxColorTextLength", "()I", "source", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "getSource$annotations", "()V", "getSource", "()Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "setSource", "(Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;)V", "updatedColor", "getUpdatedColor$annotations", "getUpdatedColor", "setUpdatedColor", "(Ljava/lang/String;)V", "colorChanged", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ColorPickerViewModel extends BindableViewModel implements Parcelable, ParcelableObservable {
    private final List<ColorPaletteItem> colorItems;
    private final String currentColor;
    private final int maxColorTextLength;
    private ColorInputSource source;
    private final String title;
    private String updatedColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ColorPickerViewModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ColorPickerViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ColorPickerViewModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ColorPickerViewModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(ColorPaletteItem.CREATOR.createFromParcel(parcel));
            }
            return new ColorPickerViewModel(string, string2, arrayList, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ColorPickerViewModel[] newArray(int i) {
            return new ColorPickerViewModel[i];
        }
    }

    public static /* synthetic */ void getSource$annotations() {
    }

    public static /* synthetic */ void getUpdatedColor$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.currentColor);
        dest.writeString(this.title);
        List<ColorPaletteItem> list = this.colorItems;
        dest.writeInt(list.size());
        Iterator<ColorPaletteItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.maxColorTextLength);
    }

    public ColorPickerViewModel(String currentColor, String title, List<ColorPaletteItem> colorItems, int i) {
        Intrinsics.checkNotNullParameter(currentColor, "currentColor");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(colorItems, "colorItems");
        this.currentColor = currentColor;
        this.title = title;
        this.colorItems = colorItems;
        this.maxColorTextLength = i;
        this.source = ColorInputSource.None;
        this.updatedColor = currentColor;
    }

    public /* synthetic */ ColorPickerViewModel(String str, String str2, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, list, (i2 & 8) != 0 ? Integer.MAX_VALUE : i);
    }

    public final String getCurrentColor() {
        return this.currentColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<ColorPaletteItem> getColorItems() {
        return this.colorItems;
    }

    public final int getMaxColorTextLength() {
        return this.maxColorTextLength;
    }

    public final void setSource(ColorInputSource colorInputSource) {
        Intrinsics.checkNotNullParameter(colorInputSource, "<set-?>");
        this.source = colorInputSource;
    }

    public final ColorInputSource getSource() {
        boolean z = this.source == ColorInputSource.Picker;
        if (colorChanged() && !z) {
            this.source = ColorInputSource.Manual;
        }
        return this.source;
    }

    public final String getUpdatedColor() {
        return this.updatedColor;
    }

    public final void setUpdatedColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updatedColor = str;
    }

    private final boolean colorChanged() {
        return !Intrinsics.areEqual(this.currentColor, this.updatedColor);
    }

    /* JADX INFO: compiled from: ColorPickerViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerViewModel$Companion;", "", "<init>", "()V", "createExteriorColorPickerViewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerViewModel;", "exteriorColor", "", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "colorsListFactory", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorsListFactory;", "createInteriorColorPickerViewModel", "interiorColor", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ColorPickerViewModel createExteriorColorPickerViewModel(String exteriorColor, ResourceResolver resolver, ColorsListFactory colorsListFactory) {
            Intrinsics.checkNotNullParameter(exteriorColor, "exteriorColor");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            Intrinsics.checkNotNullParameter(colorsListFactory, "colorsListFactory");
            return new ColorPickerViewModel(exteriorColor, resolver.getString(R.string.titleCardVehicleExterior), CollectionsKt.listOf((Object[]) new ColorPaletteItem[]{colorsListFactory.getWhite(), colorsListFactory.getSilver(), colorsListFactory.getGrey(), colorsListFactory.getBlack(), colorsListFactory.getRed(), colorsListFactory.getBlue(), colorsListFactory.getGreen(), colorsListFactory.getTan(), colorsListFactory.getBurgundy(), colorsListFactory.getOrange(), colorsListFactory.getGold(), colorsListFactory.getBrown()}), resolver.getInteger(R.integer.exteriorColorMaxLength));
        }

        public final ColorPickerViewModel createInteriorColorPickerViewModel(String interiorColor, ResourceResolver resolver, ColorsListFactory colorsListFactory) {
            Intrinsics.checkNotNullParameter(interiorColor, "interiorColor");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            Intrinsics.checkNotNullParameter(colorsListFactory, "colorsListFactory");
            return new ColorPickerViewModel(interiorColor, resolver.getString(R.string.titleCardVehicleInterior), CollectionsKt.listOf((Object[]) new ColorPaletteItem[]{colorsListFactory.getBlack(), colorsListFactory.getCharcoal(), colorsListFactory.getGrey(), colorsListFactory.getBeige()}), resolver.getInteger(R.integer.interiorColorMaxLength));
        }
    }
}
