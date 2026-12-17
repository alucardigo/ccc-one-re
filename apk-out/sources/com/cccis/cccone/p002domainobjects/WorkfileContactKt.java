package com.cccis.cccone.p002domainobjects;

import androidx.webkit.UserAgentMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toContactPhoneType", "Lcom/cccis/cccone/domainobjects/ContactPhoneType;", "", "libCCCDomainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileContactKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ContactPhoneType toContactPhoneType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -1984987966:
                if (str.equals(UserAgentMetadata.FORM_FACTOR_MOBILE)) {
                    return ContactPhoneType.Mobile;
                }
                break;
            case -1082186784:
                if (str.equals("Business")) {
                    return ContactPhoneType.Business;
                }
                break;
            case 67508:
                if (str.equals("Car")) {
                    return ContactPhoneType.Car;
                }
                break;
            case 68476:
                if (str.equals("Day")) {
                    return ContactPhoneType.Day;
                }
                break;
            case 70397:
                if (str.equals("Fax")) {
                    return ContactPhoneType.Fax;
                }
                break;
            case 74517258:
                if (str.equals("Modem")) {
                    return ContactPhoneType.Modem;
                }
                break;
            case 76517104:
                if (str.equals("Other")) {
                    return ContactPhoneType.Other;
                }
                break;
            case 76873635:
                if (str.equals("Pager")) {
                    return ContactPhoneType.Pager;
                }
                break;
            case 288141416:
                if (str.equals("Evening")) {
                    return ContactPhoneType.Evening;
                }
                break;
        }
        throw new IllegalStateException("Can not find matching ContactPhoneType");
    }
}
