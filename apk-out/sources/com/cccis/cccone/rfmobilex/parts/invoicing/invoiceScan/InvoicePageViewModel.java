package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan;

import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoicePageViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePageViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", FirebaseAnalytics.Param.INDEX, "", ContentType.Image.TYPE, "", "isMaxPageCountReached", "", "<init>", "(ILjava/lang/Object;Z)V", "getIndex", "()I", "getImage", "()Ljava/lang/Object;", "()Z", "pageTitle", "", "getPageTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InvoicePageViewModel extends CCCSharedViewModelBase {
    private final Object image;
    private final int index;
    private final boolean isMaxPageCountReached;
    private final String pageTitle;

    public static /* synthetic */ InvoicePageViewModel copy$default(InvoicePageViewModel invoicePageViewModel, int i, Object obj, boolean z, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = invoicePageViewModel.index;
        }
        if ((i2 & 2) != 0) {
            obj = invoicePageViewModel.image;
        }
        if ((i2 & 4) != 0) {
            z = invoicePageViewModel.isMaxPageCountReached;
        }
        return invoicePageViewModel.copy(i, obj, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsMaxPageCountReached() {
        return this.isMaxPageCountReached;
    }

    public final InvoicePageViewModel copy(int index, Object image, boolean isMaxPageCountReached) {
        Intrinsics.checkNotNullParameter(image, "image");
        return new InvoicePageViewModel(index, image, isMaxPageCountReached);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoicePageViewModel)) {
            return false;
        }
        InvoicePageViewModel invoicePageViewModel = (InvoicePageViewModel) other;
        return this.index == invoicePageViewModel.index && Intrinsics.areEqual(this.image, invoicePageViewModel.image) && this.isMaxPageCountReached == invoicePageViewModel.isMaxPageCountReached;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.index) * 31) + this.image.hashCode()) * 31) + Boolean.hashCode(this.isMaxPageCountReached);
    }

    public String toString() {
        return "InvoicePageViewModel(index=" + this.index + ", image=" + this.image + ", isMaxPageCountReached=" + this.isMaxPageCountReached + ")";
    }

    public InvoicePageViewModel(int i, Object image, boolean z) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.index = i;
        this.image = image;
        this.isMaxPageCountReached = z;
        this.pageTitle = "PAGE " + (i + 1);
    }

    public final int getIndex() {
        return this.index;
    }

    public final Object getImage() {
        return this.image;
    }

    public final boolean isMaxPageCountReached() {
        return this.isMaxPageCountReached;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }
}
