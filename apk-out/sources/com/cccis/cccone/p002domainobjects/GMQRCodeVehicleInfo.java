package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GMQRCodeVehicleInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 ;2\u00020\u0001:\u0001;BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010(\u001a\u00020)H\u0002J\u0006\u0010*\u001a\u00020+J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003Ji\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00109\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010:\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u0006<"}, d2 = {"Lcom/cccis/cccone/domainobjects/GMQRCodeVehicleInfo;", "", "vin", "", "model", "modelYear", "", "buildMonth", "buildYear", "engineeringBook", "vehicleOrderNumber", "rpoCodes", "", "paintCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getVin", "()Ljava/lang/String;", "setVin", "(Ljava/lang/String;)V", "getModel", "setModel", "getModelYear", "()I", "setModelYear", "(I)V", "getBuildMonth", "setBuildMonth", "getBuildYear", "setBuildYear", "getEngineeringBook", "setEngineeringBook", "getVehicleOrderNumber", "setVehicleOrderNumber", "getRpoCodes", "()Ljava/util/List;", "setRpoCodes", "(Ljava/util/List;)V", "getPaintCode", "setPaintCode", "getBuildDate", "Ljava/util/Date;", "toVehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GMQRCodeVehicleInfo {
    public static final String TraceLabel = "GMQRCodeTrace";
    private int buildMonth;
    private int buildYear;
    private String engineeringBook;
    private String model;
    private int modelYear;
    private String paintCode;
    private List<String> rpoCodes;
    private String vehicleOrderNumber;
    private String vin;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GMQRCodeVehicleInfo copy$default(GMQRCodeVehicleInfo gMQRCodeVehicleInfo, String str, String str2, int i, int i2, int i3, String str3, String str4, List list, String str5, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = gMQRCodeVehicleInfo.vin;
        }
        if ((i4 & 2) != 0) {
            str2 = gMQRCodeVehicleInfo.model;
        }
        if ((i4 & 4) != 0) {
            i = gMQRCodeVehicleInfo.modelYear;
        }
        if ((i4 & 8) != 0) {
            i2 = gMQRCodeVehicleInfo.buildMonth;
        }
        if ((i4 & 16) != 0) {
            i3 = gMQRCodeVehicleInfo.buildYear;
        }
        if ((i4 & 32) != 0) {
            str3 = gMQRCodeVehicleInfo.engineeringBook;
        }
        if ((i4 & 64) != 0) {
            str4 = gMQRCodeVehicleInfo.vehicleOrderNumber;
        }
        if ((i4 & 128) != 0) {
            list = gMQRCodeVehicleInfo.rpoCodes;
        }
        if ((i4 & 256) != 0) {
            str5 = gMQRCodeVehicleInfo.paintCode;
        }
        List list2 = list;
        String str6 = str5;
        String str7 = str3;
        String str8 = str4;
        int i5 = i3;
        int i6 = i;
        return gMQRCodeVehicleInfo.copy(str, str2, i6, i2, i5, str7, str8, list2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getModelYear() {
        return this.modelYear;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBuildMonth() {
        return this.buildMonth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBuildYear() {
        return this.buildYear;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEngineeringBook() {
        return this.engineeringBook;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVehicleOrderNumber() {
        return this.vehicleOrderNumber;
    }

    public final List<String> component8() {
        return this.rpoCodes;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPaintCode() {
        return this.paintCode;
    }

    public final GMQRCodeVehicleInfo copy(String vin, String model, int modelYear, int buildMonth, int buildYear, String engineeringBook, String vehicleOrderNumber, List<String> rpoCodes, String paintCode) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(engineeringBook, "engineeringBook");
        Intrinsics.checkNotNullParameter(vehicleOrderNumber, "vehicleOrderNumber");
        Intrinsics.checkNotNullParameter(rpoCodes, "rpoCodes");
        Intrinsics.checkNotNullParameter(paintCode, "paintCode");
        return new GMQRCodeVehicleInfo(vin, model, modelYear, buildMonth, buildYear, engineeringBook, vehicleOrderNumber, rpoCodes, paintCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GMQRCodeVehicleInfo)) {
            return false;
        }
        GMQRCodeVehicleInfo gMQRCodeVehicleInfo = (GMQRCodeVehicleInfo) other;
        return Intrinsics.areEqual(this.vin, gMQRCodeVehicleInfo.vin) && Intrinsics.areEqual(this.model, gMQRCodeVehicleInfo.model) && this.modelYear == gMQRCodeVehicleInfo.modelYear && this.buildMonth == gMQRCodeVehicleInfo.buildMonth && this.buildYear == gMQRCodeVehicleInfo.buildYear && Intrinsics.areEqual(this.engineeringBook, gMQRCodeVehicleInfo.engineeringBook) && Intrinsics.areEqual(this.vehicleOrderNumber, gMQRCodeVehicleInfo.vehicleOrderNumber) && Intrinsics.areEqual(this.rpoCodes, gMQRCodeVehicleInfo.rpoCodes) && Intrinsics.areEqual(this.paintCode, gMQRCodeVehicleInfo.paintCode);
    }

    public int hashCode() {
        return (((((((((((((((this.vin.hashCode() * 31) + this.model.hashCode()) * 31) + Integer.hashCode(this.modelYear)) * 31) + Integer.hashCode(this.buildMonth)) * 31) + Integer.hashCode(this.buildYear)) * 31) + this.engineeringBook.hashCode()) * 31) + this.vehicleOrderNumber.hashCode()) * 31) + this.rpoCodes.hashCode()) * 31) + this.paintCode.hashCode();
    }

    public String toString() {
        return "GMQRCodeVehicleInfo(vin=" + this.vin + ", model=" + this.model + ", modelYear=" + this.modelYear + ", buildMonth=" + this.buildMonth + ", buildYear=" + this.buildYear + ", engineeringBook=" + this.engineeringBook + ", vehicleOrderNumber=" + this.vehicleOrderNumber + ", rpoCodes=" + this.rpoCodes + ", paintCode=" + this.paintCode + ")";
    }

    public GMQRCodeVehicleInfo(String vin, String model, int i, int i2, int i3, String engineeringBook, String vehicleOrderNumber, List<String> rpoCodes, String paintCode) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(engineeringBook, "engineeringBook");
        Intrinsics.checkNotNullParameter(vehicleOrderNumber, "vehicleOrderNumber");
        Intrinsics.checkNotNullParameter(rpoCodes, "rpoCodes");
        Intrinsics.checkNotNullParameter(paintCode, "paintCode");
        this.vin = vin;
        this.model = model;
        this.modelYear = i;
        this.buildMonth = i2;
        this.buildYear = i3;
        this.engineeringBook = engineeringBook;
        this.vehicleOrderNumber = vehicleOrderNumber;
        this.rpoCodes = rpoCodes;
        this.paintCode = paintCode;
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vin = str;
    }

    public final String getModel() {
        return this.model;
    }

    public final void setModel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.model = str;
    }

    public final int getModelYear() {
        return this.modelYear;
    }

    public final void setModelYear(int i) {
        this.modelYear = i;
    }

    public final int getBuildMonth() {
        return this.buildMonth;
    }

    public final void setBuildMonth(int i) {
        this.buildMonth = i;
    }

    public final int getBuildYear() {
        return this.buildYear;
    }

    public final void setBuildYear(int i) {
        this.buildYear = i;
    }

    public final String getEngineeringBook() {
        return this.engineeringBook;
    }

    public final void setEngineeringBook(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.engineeringBook = str;
    }

    public final String getVehicleOrderNumber() {
        return this.vehicleOrderNumber;
    }

    public final void setVehicleOrderNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vehicleOrderNumber = str;
    }

    public final List<String> getRpoCodes() {
        return this.rpoCodes;
    }

    public final void setRpoCodes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.rpoCodes = list;
    }

    public final String getPaintCode() {
        return this.paintCode;
    }

    public final void setPaintCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paintCode = str;
    }

    private final Date getBuildDate() throws ParseException {
        String strSubstring = String.valueOf(Calendar.getInstance().get(1)).substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Date dateConvertToDateUnsafe = DateTimeUtil.convertToDateUnsafe(this.buildMonth + "/" + strSubstring + this.buildYear, "MM/yyyy");
        Intrinsics.checkNotNullExpressionValue(dateConvertToDateUnsafe, "convertToDateUnsafe(...)");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(dateConvertToDateUnsafe);
        calendar.add(5, 3);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public final Vehicle toVehicle() {
        Vehicle vehicle = new Vehicle();
        vehicle.productionDate = getBuildDate();
        vehicle.paintCode = this.paintCode;
        return vehicle;
    }
}
