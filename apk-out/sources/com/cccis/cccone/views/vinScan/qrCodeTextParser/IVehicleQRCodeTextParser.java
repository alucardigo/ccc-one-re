package com.cccis.cccone.views.vinScan.qrCodeTextParser;

import com.cccis.cccone.p002domainobjects.GMQRCodeVehicleInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: VehicleQRCodeTextParserFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/vinScan/qrCodeTextParser/IVehicleQRCodeTextParser;", "", "tryParse", "Lcom/cccis/cccone/domainobjects/GMQRCodeVehicleInfo;", "vehicleInfo", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVehicleQRCodeTextParser {
    GMQRCodeVehicleInfo tryParse(String vehicleInfo);
}
