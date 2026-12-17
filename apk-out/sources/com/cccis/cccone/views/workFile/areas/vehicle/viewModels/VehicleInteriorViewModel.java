package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;
import org.threeten.bp.OffsetDateTime;
import org.threeten.bp.format.DateTimeFormatter;

/* JADX INFO: compiled from: VehicleInteriorViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010#\u001a\u00020\u0004HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003JQ\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0014\u0010+\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0004HÖ\u0081\u0004R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u001d\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u001e\u001a\n  *\u0004\u0018\u00010\u001f0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010!\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012¨\u00062"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleInteriorViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "interiorColor", "", "productionDate", "Lorg/threeten/bp/LocalDate;", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "dateFormat", "isEditable", "", "isVehicleValid", "<init>", "(Ljava/lang/String;Lorg/threeten/bp/LocalDate;Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;Lcom/cccis/framework/core/android/tools/ResourceResolver;Ljava/lang/String;ZZ)V", "getInteriorColor", "()Ljava/lang/String;", "getProductionDate", "()Lorg/threeten/bp/LocalDate;", "getThumbnail", "()Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getDateFormat", "()Z", LinkHeader.Parameters.Title, "getTitle", "isProductionDateEditable", "formatter", "Lorg/threeten/bp/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "productionDateDisplay", "getProductionDateDisplay", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleInteriorViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    private final String dateFormat;
    private final DateTimeFormatter formatter;
    private final String interiorColor;
    private final boolean isEditable;
    private final boolean isProductionDateEditable;
    private final boolean isVehicleValid;
    private final LocalDate productionDate;
    private final String productionDateDisplay;
    private final ResourceResolver resolver;
    private final ThumbnailViewModel thumbnail;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ VehicleInteriorViewModel copy$default(VehicleInteriorViewModel vehicleInteriorViewModel, String str, LocalDate localDate, ThumbnailViewModel thumbnailViewModel, ResourceResolver resourceResolver, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicleInteriorViewModel.interiorColor;
        }
        if ((i & 2) != 0) {
            localDate = vehicleInteriorViewModel.productionDate;
        }
        if ((i & 4) != 0) {
            thumbnailViewModel = vehicleInteriorViewModel.thumbnail;
        }
        if ((i & 8) != 0) {
            resourceResolver = vehicleInteriorViewModel.resolver;
        }
        if ((i & 16) != 0) {
            str2 = vehicleInteriorViewModel.dateFormat;
        }
        if ((i & 32) != 0) {
            z = vehicleInteriorViewModel.isEditable;
        }
        if ((i & 64) != 0) {
            z2 = vehicleInteriorViewModel.isVehicleValid;
        }
        boolean z3 = z;
        boolean z4 = z2;
        String str3 = str2;
        ThumbnailViewModel thumbnailViewModel2 = thumbnailViewModel;
        return vehicleInteriorViewModel.copy(str, localDate, thumbnailViewModel2, resourceResolver, str3, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInteriorColor() {
        return this.interiorColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getProductionDate() {
        return this.productionDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ThumbnailViewModel getThumbnail() {
        return this.thumbnail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsVehicleValid() {
        return this.isVehicleValid;
    }

    public final VehicleInteriorViewModel copy(String interiorColor, LocalDate productionDate, ThumbnailViewModel thumbnail, ResourceResolver resolver, String dateFormat, boolean isEditable, boolean isVehicleValid) {
        Intrinsics.checkNotNullParameter(interiorColor, "interiorColor");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        return new VehicleInteriorViewModel(interiorColor, productionDate, thumbnail, resolver, dateFormat, isEditable, isVehicleValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleInteriorViewModel)) {
            return false;
        }
        VehicleInteriorViewModel vehicleInteriorViewModel = (VehicleInteriorViewModel) other;
        return Intrinsics.areEqual(this.interiorColor, vehicleInteriorViewModel.interiorColor) && Intrinsics.areEqual(this.productionDate, vehicleInteriorViewModel.productionDate) && Intrinsics.areEqual(this.thumbnail, vehicleInteriorViewModel.thumbnail) && Intrinsics.areEqual(this.resolver, vehicleInteriorViewModel.resolver) && Intrinsics.areEqual(this.dateFormat, vehicleInteriorViewModel.dateFormat) && this.isEditable == vehicleInteriorViewModel.isEditable && this.isVehicleValid == vehicleInteriorViewModel.isVehicleValid;
    }

    public int hashCode() {
        int iHashCode = this.interiorColor.hashCode() * 31;
        LocalDate localDate = this.productionDate;
        return ((((((((((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.thumbnail.hashCode()) * 31) + this.resolver.hashCode()) * 31) + this.dateFormat.hashCode()) * 31) + Boolean.hashCode(this.isEditable)) * 31) + Boolean.hashCode(this.isVehicleValid);
    }

    public String toString() {
        return "VehicleInteriorViewModel(interiorColor=" + this.interiorColor + ", productionDate=" + this.productionDate + ", thumbnail=" + this.thumbnail + ", resolver=" + this.resolver + ", dateFormat=" + this.dateFormat + ", isEditable=" + this.isEditable + ", isVehicleValid=" + this.isVehicleValid + ")";
    }

    public VehicleInteriorViewModel(String interiorColor, LocalDate localDate, ThumbnailViewModel thumbnail, ResourceResolver resolver, String dateFormat, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(interiorColor, "interiorColor");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        this.interiorColor = interiorColor;
        this.productionDate = localDate;
        this.thumbnail = thumbnail;
        this.resolver = resolver;
        this.dateFormat = dateFormat;
        this.isEditable = z;
        this.isVehicleValid = z2;
        this.title = resolver.getString(R.string.titleCardVehicleInterior);
        this.isProductionDateEditable = z && z2;
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(dateFormat);
        this.formatter = dateTimeFormatterOfPattern;
        String str = localDate != null ? localDate.format(dateTimeFormatterOfPattern) : null;
        this.productionDateDisplay = str == null ? "" : str;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    public /* synthetic */ VehicleInteriorViewModel(String str, LocalDate localDate, ThumbnailViewModel thumbnailViewModel, ResourceResolver resourceResolver, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : localDate, thumbnailViewModel, resourceResolver, str2, (i & 32) != 0 ? true : z, z2);
    }

    public final String getInteriorColor() {
        return this.interiorColor;
    }

    public final LocalDate getProductionDate() {
        return this.productionDate;
    }

    public final ThumbnailViewModel getThumbnail() {
        return this.thumbnail;
    }

    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    public final String getDateFormat() {
        return this.dateFormat;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    public final boolean isVehicleValid() {
        return this.isVehicleValid;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isProductionDateEditable, reason: from getter */
    public final boolean getIsProductionDateEditable() {
        return this.isProductionDateEditable;
    }

    public final String getProductionDateDisplay() {
        return this.productionDateDisplay;
    }

    /* JADX INFO: compiled from: VehicleInteriorViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleInteriorViewModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleInteriorViewModel;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "isEditable", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VehicleInteriorViewModel create(ImmutableVehicle vehicle, Collection<? extends WorkFileAttachment> attachments, ResourceResolver resolver, boolean isEditable) {
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            String interiorColor = vehicle.getInteriorColor();
            if (interiorColor == null) {
                interiorColor = "";
            }
            String str = interiorColor;
            OffsetDateTime productionDate = vehicle.getProductionDate();
            return new VehicleInteriorViewModel(str, productionDate != null ? productionDate.toLocalDate() : null, ThumbnailViewModel.INSTANCE.create(new PhotoThumbnailType.VehicleTab(AttachmentClassificationType.Interior), isEditable, attachments), resolver, resolver.getString(R.string.monthYearDateFormat), isEditable, vehicle.isVehicleValid());
        }
    }
}
