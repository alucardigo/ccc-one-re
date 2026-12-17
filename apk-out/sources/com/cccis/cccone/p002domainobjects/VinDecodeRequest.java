package com.cccis.cccone.p002domainobjects;

/* JADX INFO: loaded from: classes6.dex */
public class VinDecodeRequest {
    public long repairFacilityID;
    public String vin;

    public VinDecodeRequest(String str, long j) {
        this.vin = str;
        this.repairFacilityID = j;
    }
}
