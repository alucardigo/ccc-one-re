package com.cccis.cccone.views.vinScan.qrCodeTextParser.OEM.GM;

import com.cccis.cccone.p002domainobjects.GMQRCodeVehicleInfo;
import com.cccis.cccone.views.vinScan.qrCodeTextParser.IVehicleQRCodeTextParser;
import com.cccis.framework.core.common.api.Tracer;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GMQRCodeVehicleInfoParser.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/vinScan/qrCodeTextParser/OEM/GM/GMVehicleQRCodeTextParser;", "Lcom/cccis/cccone/views/vinScan/qrCodeTextParser/IVehicleQRCodeTextParser;", "<init>", "()V", "tryParse", "Lcom/cccis/cccone/domainobjects/GMQRCodeVehicleInfo;", "vehicleInfo", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GMVehicleQRCodeTextParser implements IVehicleQRCodeTextParser {
    public static final int $stable = 0;

    @Override // com.cccis.cccone.views.vinScan.qrCodeTextParser.IVehicleQRCodeTextParser
    public GMQRCodeVehicleInfo tryParse(String vehicleInfo) {
        Intrinsics.checkNotNullParameter(vehicleInfo, "vehicleInfo");
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) vehicleInfo, new String[]{","}, false, 0, 6, (Object) null);
            return new GMQRCodeVehicleInfo((String) listSplit$default.get(0), (String) listSplit$default.get(2), Integer.parseInt((String) listSplit$default.get(1)), Integer.parseInt((String) listSplit$default.get(3)), Integer.parseInt((String) listSplit$default.get(4)), (String) listSplit$default.get(5), (String) listSplit$default.get(6), StringsKt.split$default((CharSequence) listSplit$default.get(7), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null), (String) listSplit$default.get(8));
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to parse GM QRCode Vehicle Info:\n`" + vehicleInfo + "`", new Object[0]);
            return null;
        }
    }
}
