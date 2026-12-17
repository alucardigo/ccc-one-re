package com.cccis.cccone.rfmobilex.parts.partScanner.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannedPartInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0010\u001a\u00020\u0004H\u0096\u0080\u0004J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ:\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0007HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartInfo;", "", "ocrData", "", "", "barcodeData", FirebaseAnalytics.Param.QUANTITY, "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getOcrData", "()Ljava/util/List;", "getBarcodeData", "getQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "toString", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartInfo;", "equals", "", "other", "hashCode", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannedPartInfo {
    private final List<String> barcodeData;
    private final List<String> ocrData;
    private final Integer quantity;

    public ScannedPartInfo() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScannedPartInfo copy$default(ScannedPartInfo scannedPartInfo, List list, List list2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            list = scannedPartInfo.ocrData;
        }
        if ((i & 2) != 0) {
            list2 = scannedPartInfo.barcodeData;
        }
        if ((i & 4) != 0) {
            num = scannedPartInfo.quantity;
        }
        return scannedPartInfo.copy(list, list2, num);
    }

    public final List<String> component1() {
        return this.ocrData;
    }

    public final List<String> component2() {
        return this.barcodeData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    public final ScannedPartInfo copy(List<String> ocrData, List<String> barcodeData, Integer quantity) {
        Intrinsics.checkNotNullParameter(ocrData, "ocrData");
        Intrinsics.checkNotNullParameter(barcodeData, "barcodeData");
        return new ScannedPartInfo(ocrData, barcodeData, quantity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannedPartInfo)) {
            return false;
        }
        ScannedPartInfo scannedPartInfo = (ScannedPartInfo) other;
        return Intrinsics.areEqual(this.ocrData, scannedPartInfo.ocrData) && Intrinsics.areEqual(this.barcodeData, scannedPartInfo.barcodeData) && Intrinsics.areEqual(this.quantity, scannedPartInfo.quantity);
    }

    public int hashCode() {
        int iHashCode = ((this.ocrData.hashCode() * 31) + this.barcodeData.hashCode()) * 31;
        Integer num = this.quantity;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public ScannedPartInfo(List<String> ocrData, List<String> barcodeData, Integer num) {
        Intrinsics.checkNotNullParameter(ocrData, "ocrData");
        Intrinsics.checkNotNullParameter(barcodeData, "barcodeData");
        this.ocrData = ocrData;
        this.barcodeData = barcodeData;
        this.quantity = num;
    }

    public /* synthetic */ ScannedPartInfo(List list, List list2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? null : num);
    }

    public final List<String> getOcrData() {
        return this.ocrData;
    }

    public final List<String> getBarcodeData() {
        return this.barcodeData;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public String toString() {
        return "ScannedPartInfo(ocrData=" + this.ocrData + ", barcodeData=" + this.barcodeData + ", quantity=" + this.quantity + ")";
    }
}
