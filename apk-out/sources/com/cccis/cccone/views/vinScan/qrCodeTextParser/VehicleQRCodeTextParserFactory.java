package com.cccis.cccone.views.vinScan.qrCodeTextParser;

import com.cccis.cccone.views.vinScan.qrCodeTextParser.OEM.GM.GMVehicleQRCodeTextParser;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleQRCodeTextParserFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/vinScan/qrCodeTextParser/VehicleQRCodeTextParserFactory;", "", "<init>", "()V", "getParser", "Lcom/cccis/cccone/views/vinScan/qrCodeTextParser/IVehicleQRCodeTextParser;", "makeCode", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleQRCodeTextParserFactory {
    public static final int $stable = 0;
    public static final VehicleQRCodeTextParserFactory INSTANCE = new VehicleQRCodeTextParserFactory();

    private VehicleQRCodeTextParserFactory() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final IVehicleQRCodeTextParser getParser(String makeCode) {
        Intrinsics.checkNotNullParameter(makeCode, "makeCode");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = makeCode.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case 70685:
                if (!upperCase.equals("GMC")) {
                    return null;
                }
                break;
            case 2050221:
                if (!upperCase.equals("BUIC")) {
                    return null;
                }
                break;
            case 2060643:
                if (!upperCase.equals("CADI")) {
                    return null;
                }
                break;
            case 2067414:
                if (!upperCase.equals("CHEV")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        return new GMVehicleQRCodeTextParser();
    }
}
