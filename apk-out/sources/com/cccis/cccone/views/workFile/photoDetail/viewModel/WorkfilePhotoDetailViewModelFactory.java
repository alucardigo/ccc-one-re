package com.cccis.cccone.views.workFile.photoDetail.viewModel;

import android.content.Context;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfileFuelDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.odometer.WorkfileOdometerDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModel;
import com.cccis.framework.core.common.domainObjects.USState;
import com.cccis.framework.core.common.tools.LookupUtility;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoDetailViewModelFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModelFactory;", "", "isAssignment", "", "isTech", "isCarwiseEnabled", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "context", "Landroid/content/Context;", "defaultLicenseStateCode", "", "<init>", "(ZZZLcom/cccis/cccone/domainobjects/WorkFile;Landroid/content/Context;Ljava/lang/String;)V", "createInstance", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "attachment", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", LinkHeader.Parameters.Title, "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoDetailViewModelFactory {
    public static final int $stable = 8;
    private final Context context;
    private final String defaultLicenseStateCode;
    private final boolean isAssignment;
    private final boolean isCarwiseEnabled;
    private final boolean isTech;
    private final WorkFile workfile;

    /* JADX INFO: compiled from: WorkfilePhotoDetailViewModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.Undefined.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentClassificationType.LicensePlate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentClassificationType.Odometer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AttachmentClassificationType.Fuel.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WorkfilePhotoDetailViewModelFactory(boolean z, boolean z2, boolean z3, WorkFile workfile, Context context, String defaultLicenseStateCode) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultLicenseStateCode, "defaultLicenseStateCode");
        this.isAssignment = z;
        this.isTech = z2;
        this.isCarwiseEnabled = z3;
        this.workfile = workfile;
        this.context = context;
        this.defaultLicenseStateCode = defaultLicenseStateCode;
    }

    public /* synthetic */ WorkfilePhotoDetailViewModelFactory(boolean z, boolean z2, boolean z3, WorkFile workFile, Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, workFile, context, str);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    public final WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> createInstance(WorkfileAttachmentViewModel attachment, String title) throws IOException {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(title, "title");
        AttachmentClassificationType classification = attachment.getClassification();
        int i = classification == null ? -1 : WhenMappings.$EnumSwitchMapping$0[classification.ordinal()];
        if (i == -1 || i == 1) {
            return new WorkfileLabelPhotoDetailViewModel(true, attachment, title, this.isAssignment, this.isTech, attachment.getIsCheckListItem(), this.isCarwiseEnabled);
        }
        if (i != 2) {
            if (i == 3) {
                return new WorkfileOdometerDetailViewModel(this.workfile.vehicleInfo.mileageIn, attachment, title, this.isAssignment, this.isTech, attachment.getIsCheckListItem(), this.isCarwiseEnabled);
            }
            if (i == 4) {
                return new WorkfileFuelDetailViewModel(this.workfile.vehicleInfo.fuelLevel, attachment, title, this.isAssignment, this.isTech, attachment.getIsCheckListItem(), this.isCarwiseEnabled);
            }
            return new WorkfileLabelPhotoDetailViewModel(false, attachment, title, this.isAssignment, this.isTech, attachment.getIsCheckListItem(), this.isCarwiseEnabled);
        }
        String str = this.workfile.vehicleInfo.licensePlateStateCode;
        if (str == null) {
            str = this.defaultLicenseStateCode;
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = this.defaultLicenseStateCode;
            }
        }
        String str2 = str;
        String str3 = this.defaultLicenseStateCode;
        String str4 = this.workfile.vehicleInfo.licensePlateNumber;
        Date date = this.workfile.vehicleInfo.licensePlateExpirationDate;
        List<USState> uSStateList = LookupUtility.getUSStateList(this.context);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(uSStateList, 10));
        Iterator<T> it = uSStateList.iterator();
        while (it.hasNext()) {
            arrayList.add(((USState) it.next()).abbrev);
        }
        return new WorkfileLicensePlatePhotoDetailViewModel(str2, str3, str4, date, arrayList, attachment, title, this.isAssignment, this.isTech, attachment.getIsCheckListItem(), this.isCarwiseEnabled);
    }
}
