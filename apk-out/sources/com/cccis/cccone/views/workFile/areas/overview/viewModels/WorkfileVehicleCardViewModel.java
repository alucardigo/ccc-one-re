package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.cccone.views.workFile.viewModels.ThumbnailViewModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkfileVehicleCardViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\"\u001a\u00020\u00112\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\t\u0010$\u001a\u00020\u0004HÂ\u0003J\t\u0010%\u001a\u00020\u0006HÂ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÂ\u0003J\t\u0010'\u001a\u00020\u000bHÂ\u0003J9\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010)\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u000fHÖ\u0081\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u001e\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u0006/²\u0006\n\u00100\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileVehicleCardViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "resourceResolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "attachments", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "isEditable", "", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;Ljava/util/Collection;Z)V", "defaultCardTitle", "", "thumbnail", "Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "getThumbnail", "()Lcom/cccis/cccone/views/workFile/viewModels/ThumbnailViewModel;", "cardTitle", "getCardTitle", "()Ljava/lang/String;", "vehicleModel", "getVehicleModel", "vehicleBodyStyle", "getVehicleBodyStyle", "vin", "getVin", "value", "isVehicleInfoAvailable", "()Z", LinkHeader.Parameters.Title, "getTitle", "createThumbnailViewModel", "renderTitle", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "androidApp", "defaultTitle"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileVehicleCardViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    public static final int $stable = 8;
    private final Collection<WorkFileAttachment> attachments;
    private final String cardTitle;
    private final String defaultCardTitle;
    private final boolean isEditable;
    private boolean isVehicleInfoAvailable;
    private final ResourceResolver resourceResolver;
    private final ThumbnailViewModel thumbnail;
    private final String title;
    private final ImmutableVehicle vehicle;
    private final String vehicleBodyStyle;
    private final String vehicleModel;
    private final String vin;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final ResourceResolver getResourceResolver() {
        return this.resourceResolver;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final ImmutableVehicle getVehicle() {
        return this.vehicle;
    }

    private final Collection<WorkFileAttachment> component3() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkfileVehicleCardViewModel copy$default(WorkfileVehicleCardViewModel workfileVehicleCardViewModel, ResourceResolver resourceResolver, ImmutableVehicle immutableVehicle, Collection collection, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            resourceResolver = workfileVehicleCardViewModel.resourceResolver;
        }
        if ((i & 2) != 0) {
            immutableVehicle = workfileVehicleCardViewModel.vehicle;
        }
        if ((i & 4) != 0) {
            collection = workfileVehicleCardViewModel.attachments;
        }
        if ((i & 8) != 0) {
            z = workfileVehicleCardViewModel.isEditable;
        }
        return workfileVehicleCardViewModel.copy(resourceResolver, immutableVehicle, collection, z);
    }

    public final WorkfileVehicleCardViewModel copy(ResourceResolver resourceResolver, ImmutableVehicle vehicle, Collection<? extends WorkFileAttachment> attachments, boolean isEditable) {
        Intrinsics.checkNotNullParameter(resourceResolver, "resourceResolver");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        return new WorkfileVehicleCardViewModel(resourceResolver, vehicle, attachments, isEditable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileVehicleCardViewModel)) {
            return false;
        }
        WorkfileVehicleCardViewModel workfileVehicleCardViewModel = (WorkfileVehicleCardViewModel) other;
        return Intrinsics.areEqual(this.resourceResolver, workfileVehicleCardViewModel.resourceResolver) && Intrinsics.areEqual(this.vehicle, workfileVehicleCardViewModel.vehicle) && Intrinsics.areEqual(this.attachments, workfileVehicleCardViewModel.attachments) && this.isEditable == workfileVehicleCardViewModel.isEditable;
    }

    public int hashCode() {
        int iHashCode = ((this.resourceResolver.hashCode() * 31) + this.vehicle.hashCode()) * 31;
        Collection<WorkFileAttachment> collection = this.attachments;
        return ((iHashCode + (collection == null ? 0 : collection.hashCode())) * 31) + Boolean.hashCode(this.isEditable);
    }

    public String toString() {
        return "WorkfileVehicleCardViewModel(resourceResolver=" + this.resourceResolver + ", vehicle=" + this.vehicle + ", attachments=" + this.attachments + ", isEditable=" + this.isEditable + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WorkfileVehicleCardViewModel(ResourceResolver resourceResolver, ImmutableVehicle vehicle, Collection<? extends WorkFileAttachment> collection, boolean z) {
        Intrinsics.checkNotNullParameter(resourceResolver, "resourceResolver");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        this.resourceResolver = resourceResolver;
        this.vehicle = vehicle;
        this.attachments = collection;
        this.isEditable = z;
        this.defaultCardTitle = resourceResolver.getString(R.string.overview_default_title_vehicle_card);
        this.thumbnail = createThumbnailViewModel(collection);
        String strRenderTitle = renderTitle(vehicle);
        this.cardTitle = strRenderTitle;
        String modelName = vehicle.getModelName();
        this.vehicleModel = modelName == null ? "" : modelName;
        String bodyStyleName = vehicle.getBodyStyleName();
        this.vehicleBodyStyle = bodyStyleName == null ? "" : bodyStyleName;
        String vinNumber = vehicle.getVinNumber();
        this.vin = vinNumber != null ? vinNumber : "";
        this.title = strRenderTitle;
    }

    public /* synthetic */ WorkfileVehicleCardViewModel(ResourceResolver resourceResolver, ImmutableVehicle immutableVehicle, Collection collection, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(resourceResolver, immutableVehicle, collection, (i & 8) != 0 ? true : z);
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public /* bridge */ boolean isMenuVisible() {
        return super.isMenuVisible();
    }

    public final ThumbnailViewModel getThumbnail() {
        return this.thumbnail;
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final String getVehicleBodyStyle() {
        return this.vehicleBodyStyle;
    }

    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: isVehicleInfoAvailable, reason: from getter */
    public final boolean getIsVehicleInfoAvailable() {
        return this.isVehicleInfoAvailable;
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    private final ThumbnailViewModel createThumbnailViewModel(Collection<? extends WorkFileAttachment> attachments) {
        WorkFileAttachment workFileAttachment;
        AttachmentClassificationType attachmentClassificationType;
        Object next;
        if (attachments != null) {
            Iterator<T> it = attachments.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual((Object) ((WorkFileAttachment) next).isPrimary, (Object) true));
            workFileAttachment = (WorkFileAttachment) next;
        } else {
            workFileAttachment = null;
        }
        Tracer.traceDebug("Thumbnail for Primary is " + (workFileAttachment != null ? workFileAttachment.guid : null), new Object[0]);
        if (workFileAttachment == null || (attachmentClassificationType = workFileAttachment.classification) == null) {
            attachmentClassificationType = AttachmentClassificationType.Undefined;
        }
        return ThumbnailViewModel.INSTANCE.create(new PhotoThumbnailType.PrimaryPhoto(attachmentClassificationType), this.isEditable, workFileAttachment);
    }

    private final String renderTitle(ImmutableVehicle vehicle) {
        String bodyStyleName;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileVehicleCardViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.defaultCardTitle;
            }
        });
        String modelName = vehicle.getModelName();
        if ((modelName == null || StringsKt.isBlank(modelName)) && ((bodyStyleName = vehicle.getBodyStyleName()) == null || StringsKt.isBlank(bodyStyleName))) {
            return renderTitle$lambda$0$1(lazy);
        }
        Integer year = vehicle.getYear();
        String strValueOf = year != null ? String.valueOf(year.intValue()) : null;
        String makeCode = "";
        if (strValueOf == null) {
            strValueOf = "";
        }
        String makeName = vehicle.getMakeName();
        if (makeName == null || makeName.length() == 0) {
            String makeCode2 = vehicle.getMakeCode();
            if (makeCode2 != null && makeCode2.length() != 0) {
                makeCode = vehicle.getMakeCode();
            }
        } else {
            makeCode = vehicle.getMakeName();
        }
        String string = StringsKt.trim((CharSequence) (strValueOf + ServerSentEventKt.SPACE + makeCode)).toString();
        String str = StringsKt.isBlank(string) ? null : string;
        if (str != null) {
            this.isVehicleInfoAvailable = true;
            if (str != null) {
                return str;
            }
        }
        return renderTitle$lambda$0$1(lazy);
    }

    private static final String renderTitle$lambda$0$1(Lazy<String> lazy) {
        return lazy.getValue();
    }
}
