package com.cccis.cccone.views.workFile.areas.vehicle.claimOffice;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClaimOfficePoiLabels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"labelOf", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ClaimOfficePoiLabelsKt {
    public static final String labelOf(ClaimOfficePoiLabels claimOfficePoiLabels, PointOfImpact poi) {
        String strLabelFor;
        Intrinsics.checkNotNullParameter(poi, "poi");
        if (claimOfficePoiLabels != null && (strLabelFor = claimOfficePoiLabels.labelFor(poi)) != null) {
            return strLabelFor;
        }
        String string = poi.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
