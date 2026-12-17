package com.cccis.cccone.views.workFile.photoDetail.license;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkfileLicensePlatePhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u000eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", "", "canShareWithCustomer", "", "canShareWithInsurance", "isVisibleCustomer", "isSentExternally", "isPhotoSharingViewVisible", "<init>", "(ZZZZZ)V", "getCanShareWithCustomer", "()Z", "getCanShareWithInsurance", "shareWithCustomerTitle", "", "getShareWithCustomerTitle", "()Ljava/lang/String;", "shareWithInsuranceTitle", "getShareWithInsuranceTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfilePhotoDetailSharingViewState {
    public static final int $stable = 0;
    private final boolean canShareWithCustomer;
    private final boolean canShareWithInsurance;
    private final boolean isPhotoSharingViewVisible;
    private final boolean isSentExternally;
    private final boolean isVisibleCustomer;
    private final String shareWithCustomerTitle;
    private final String shareWithInsuranceTitle;

    public static /* synthetic */ WorkfilePhotoDetailSharingViewState copy$default(WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 1) != 0) {
            z = workfilePhotoDetailSharingViewState.canShareWithCustomer;
        }
        if ((i & 2) != 0) {
            z2 = workfilePhotoDetailSharingViewState.canShareWithInsurance;
        }
        if ((i & 4) != 0) {
            z3 = workfilePhotoDetailSharingViewState.isVisibleCustomer;
        }
        if ((i & 8) != 0) {
            z4 = workfilePhotoDetailSharingViewState.isSentExternally;
        }
        if ((i & 16) != 0) {
            z5 = workfilePhotoDetailSharingViewState.isPhotoSharingViewVisible;
        }
        boolean z6 = z5;
        boolean z7 = z3;
        return workfilePhotoDetailSharingViewState.copy(z, z2, z7, z4, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCanShareWithCustomer() {
        return this.canShareWithCustomer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getCanShareWithInsurance() {
        return this.canShareWithInsurance;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsVisibleCustomer() {
        return this.isVisibleCustomer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSentExternally() {
        return this.isSentExternally;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPhotoSharingViewVisible() {
        return this.isPhotoSharingViewVisible;
    }

    public final WorkfilePhotoDetailSharingViewState copy(boolean canShareWithCustomer, boolean canShareWithInsurance, boolean isVisibleCustomer, boolean isSentExternally, boolean isPhotoSharingViewVisible) {
        return new WorkfilePhotoDetailSharingViewState(canShareWithCustomer, canShareWithInsurance, isVisibleCustomer, isSentExternally, isPhotoSharingViewVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfilePhotoDetailSharingViewState)) {
            return false;
        }
        WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState = (WorkfilePhotoDetailSharingViewState) other;
        return this.canShareWithCustomer == workfilePhotoDetailSharingViewState.canShareWithCustomer && this.canShareWithInsurance == workfilePhotoDetailSharingViewState.canShareWithInsurance && this.isVisibleCustomer == workfilePhotoDetailSharingViewState.isVisibleCustomer && this.isSentExternally == workfilePhotoDetailSharingViewState.isSentExternally && this.isPhotoSharingViewVisible == workfilePhotoDetailSharingViewState.isPhotoSharingViewVisible;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.canShareWithCustomer) * 31) + Boolean.hashCode(this.canShareWithInsurance)) * 31) + Boolean.hashCode(this.isVisibleCustomer)) * 31) + Boolean.hashCode(this.isSentExternally)) * 31) + Boolean.hashCode(this.isPhotoSharingViewVisible);
    }

    public String toString() {
        return "WorkfilePhotoDetailSharingViewState(canShareWithCustomer=" + this.canShareWithCustomer + ", canShareWithInsurance=" + this.canShareWithInsurance + ", isVisibleCustomer=" + this.isVisibleCustomer + ", isSentExternally=" + this.isSentExternally + ", isPhotoSharingViewVisible=" + this.isPhotoSharingViewVisible + ")";
    }

    public WorkfilePhotoDetailSharingViewState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.canShareWithCustomer = z;
        this.canShareWithInsurance = z2;
        this.isVisibleCustomer = z3;
        this.isSentExternally = z4;
        this.isPhotoSharingViewVisible = z5;
        this.shareWithCustomerTitle = "Share w/Customer";
        this.shareWithInsuranceTitle = "Share w/Insurance";
    }

    public /* synthetic */ WorkfilePhotoDetailSharingViewState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, z3, z4, (i & 16) != 0 ? true : z5);
    }

    public final boolean getCanShareWithCustomer() {
        return this.canShareWithCustomer;
    }

    public final boolean getCanShareWithInsurance() {
        return this.canShareWithInsurance;
    }

    public final boolean isVisibleCustomer() {
        return this.isVisibleCustomer;
    }

    public final boolean isSentExternally() {
        return this.isSentExternally;
    }

    public final boolean isPhotoSharingViewVisible() {
        return this.isPhotoSharingViewVisible;
    }

    public final String getShareWithCustomerTitle() {
        return this.shareWithCustomerTitle;
    }

    public final String getShareWithInsuranceTitle() {
        return this.shareWithInsuranceTitle;
    }
}
