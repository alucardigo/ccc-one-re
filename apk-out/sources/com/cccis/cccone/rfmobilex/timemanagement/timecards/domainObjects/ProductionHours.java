package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Z2\u00020\u0001:\u0002YZBç\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u001aBß\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0019\u0010\u001fJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J÷\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010M\u001a\u00020\u00032\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010O\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010P\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00002\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0001¢\u0006\u0002\bXR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#¨\u0006["}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;", "", "sundayIsOpen", "", "sundayOpenTime", "", "sundayCloseTime", "mondayIsOpen", "mondayOpenTime", "mondayCloseTime", "tuesdayIsOpen", "tuesdayOpenTime", "tuesdayCloseTime", "wednesdayIsOpen", "wednesdayOpenTime", "wednesdayCloseTime", "thursdayIsOpen", "thursdayOpenTime", "thursdayCloseTime", "fridayIsOpen", "fridayOpenTime", "fridayCloseTime", "saturdayIsOpen", "saturdayOpenTime", "saturdayCloseTime", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSundayIsOpen", "()Z", "getSundayOpenTime", "()Ljava/lang/String;", "getSundayCloseTime", "getMondayIsOpen", "getMondayOpenTime", "getMondayCloseTime", "getTuesdayIsOpen", "getTuesdayOpenTime", "getTuesdayCloseTime", "getWednesdayIsOpen", "getWednesdayOpenTime", "getWednesdayCloseTime", "getThursdayIsOpen", "getThursdayOpenTime", "getThursdayCloseTime", "getFridayIsOpen", "getFridayOpenTime", "getFridayCloseTime", "getSaturdayIsOpen", "getSaturdayOpenTime", "getSaturdayCloseTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ProductionHours {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String fridayCloseTime;
    private final boolean fridayIsOpen;
    private final String fridayOpenTime;
    private final String mondayCloseTime;
    private final boolean mondayIsOpen;
    private final String mondayOpenTime;
    private final String saturdayCloseTime;
    private final boolean saturdayIsOpen;
    private final String saturdayOpenTime;
    private final String sundayCloseTime;
    private final boolean sundayIsOpen;
    private final String sundayOpenTime;
    private final String thursdayCloseTime;
    private final boolean thursdayIsOpen;
    private final String thursdayOpenTime;
    private final String tuesdayCloseTime;
    private final boolean tuesdayIsOpen;
    private final String tuesdayOpenTime;
    private final String wednesdayCloseTime;
    private final boolean wednesdayIsOpen;
    private final String wednesdayOpenTime;

    public static /* synthetic */ ProductionHours copy$default(ProductionHours productionHours, boolean z, String str, String str2, boolean z2, String str3, String str4, boolean z3, String str5, String str6, boolean z4, String str7, String str8, boolean z5, String str9, String str10, boolean z6, String str11, String str12, boolean z7, String str13, String str14, int i, Object obj) {
        String str15;
        String str16;
        boolean z8 = (i & 1) != 0 ? productionHours.sundayIsOpen : z;
        String str17 = (i & 2) != 0 ? productionHours.sundayOpenTime : str;
        String str18 = (i & 4) != 0 ? productionHours.sundayCloseTime : str2;
        boolean z9 = (i & 8) != 0 ? productionHours.mondayIsOpen : z2;
        String str19 = (i & 16) != 0 ? productionHours.mondayOpenTime : str3;
        String str20 = (i & 32) != 0 ? productionHours.mondayCloseTime : str4;
        boolean z10 = (i & 64) != 0 ? productionHours.tuesdayIsOpen : z3;
        String str21 = (i & 128) != 0 ? productionHours.tuesdayOpenTime : str5;
        String str22 = (i & 256) != 0 ? productionHours.tuesdayCloseTime : str6;
        boolean z11 = (i & 512) != 0 ? productionHours.wednesdayIsOpen : z4;
        String str23 = (i & 1024) != 0 ? productionHours.wednesdayOpenTime : str7;
        String str24 = (i & 2048) != 0 ? productionHours.wednesdayCloseTime : str8;
        boolean z12 = (i & 4096) != 0 ? productionHours.thursdayIsOpen : z5;
        String str25 = (i & 8192) != 0 ? productionHours.thursdayOpenTime : str9;
        boolean z13 = z8;
        String str26 = (i & 16384) != 0 ? productionHours.thursdayCloseTime : str10;
        boolean z14 = (i & 32768) != 0 ? productionHours.fridayIsOpen : z6;
        String str27 = (i & 65536) != 0 ? productionHours.fridayOpenTime : str11;
        String str28 = (i & 131072) != 0 ? productionHours.fridayCloseTime : str12;
        boolean z15 = (i & 262144) != 0 ? productionHours.saturdayIsOpen : z7;
        String str29 = (i & 524288) != 0 ? productionHours.saturdayOpenTime : str13;
        if ((i & 1048576) != 0) {
            str16 = str29;
            str15 = productionHours.saturdayCloseTime;
        } else {
            str15 = str14;
            str16 = str29;
        }
        return productionHours.copy(z13, str17, str18, z9, str19, str20, z10, str21, str22, z11, str23, str24, z12, str25, str26, z14, str27, str28, z15, str16, str15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSundayIsOpen() {
        return this.sundayIsOpen;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getWednesdayIsOpen() {
        return this.wednesdayIsOpen;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getWednesdayOpenTime() {
        return this.wednesdayOpenTime;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getWednesdayCloseTime() {
        return this.wednesdayCloseTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getThursdayIsOpen() {
        return this.thursdayIsOpen;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getThursdayOpenTime() {
        return this.thursdayOpenTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getThursdayCloseTime() {
        return this.thursdayCloseTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getFridayIsOpen() {
        return this.fridayIsOpen;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFridayOpenTime() {
        return this.fridayOpenTime;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getFridayCloseTime() {
        return this.fridayCloseTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getSaturdayIsOpen() {
        return this.saturdayIsOpen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSundayOpenTime() {
        return this.sundayOpenTime;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getSaturdayOpenTime() {
        return this.saturdayOpenTime;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getSaturdayCloseTime() {
        return this.saturdayCloseTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSundayCloseTime() {
        return this.sundayCloseTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMondayIsOpen() {
        return this.mondayIsOpen;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMondayOpenTime() {
        return this.mondayOpenTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMondayCloseTime() {
        return this.mondayCloseTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getTuesdayIsOpen() {
        return this.tuesdayIsOpen;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTuesdayOpenTime() {
        return this.tuesdayOpenTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTuesdayCloseTime() {
        return this.tuesdayCloseTime;
    }

    public final ProductionHours copy(boolean sundayIsOpen, String sundayOpenTime, String sundayCloseTime, boolean mondayIsOpen, String mondayOpenTime, String mondayCloseTime, boolean tuesdayIsOpen, String tuesdayOpenTime, String tuesdayCloseTime, boolean wednesdayIsOpen, String wednesdayOpenTime, String wednesdayCloseTime, boolean thursdayIsOpen, String thursdayOpenTime, String thursdayCloseTime, boolean fridayIsOpen, String fridayOpenTime, String fridayCloseTime, boolean saturdayIsOpen, String saturdayOpenTime, String saturdayCloseTime) {
        return new ProductionHours(sundayIsOpen, sundayOpenTime, sundayCloseTime, mondayIsOpen, mondayOpenTime, mondayCloseTime, tuesdayIsOpen, tuesdayOpenTime, tuesdayCloseTime, wednesdayIsOpen, wednesdayOpenTime, wednesdayCloseTime, thursdayIsOpen, thursdayOpenTime, thursdayCloseTime, fridayIsOpen, fridayOpenTime, fridayCloseTime, saturdayIsOpen, saturdayOpenTime, saturdayCloseTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductionHours)) {
            return false;
        }
        ProductionHours productionHours = (ProductionHours) other;
        return this.sundayIsOpen == productionHours.sundayIsOpen && Intrinsics.areEqual(this.sundayOpenTime, productionHours.sundayOpenTime) && Intrinsics.areEqual(this.sundayCloseTime, productionHours.sundayCloseTime) && this.mondayIsOpen == productionHours.mondayIsOpen && Intrinsics.areEqual(this.mondayOpenTime, productionHours.mondayOpenTime) && Intrinsics.areEqual(this.mondayCloseTime, productionHours.mondayCloseTime) && this.tuesdayIsOpen == productionHours.tuesdayIsOpen && Intrinsics.areEqual(this.tuesdayOpenTime, productionHours.tuesdayOpenTime) && Intrinsics.areEqual(this.tuesdayCloseTime, productionHours.tuesdayCloseTime) && this.wednesdayIsOpen == productionHours.wednesdayIsOpen && Intrinsics.areEqual(this.wednesdayOpenTime, productionHours.wednesdayOpenTime) && Intrinsics.areEqual(this.wednesdayCloseTime, productionHours.wednesdayCloseTime) && this.thursdayIsOpen == productionHours.thursdayIsOpen && Intrinsics.areEqual(this.thursdayOpenTime, productionHours.thursdayOpenTime) && Intrinsics.areEqual(this.thursdayCloseTime, productionHours.thursdayCloseTime) && this.fridayIsOpen == productionHours.fridayIsOpen && Intrinsics.areEqual(this.fridayOpenTime, productionHours.fridayOpenTime) && Intrinsics.areEqual(this.fridayCloseTime, productionHours.fridayCloseTime) && this.saturdayIsOpen == productionHours.saturdayIsOpen && Intrinsics.areEqual(this.saturdayOpenTime, productionHours.saturdayOpenTime) && Intrinsics.areEqual(this.saturdayCloseTime, productionHours.saturdayCloseTime);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.sundayIsOpen) * 31;
        String str = this.sundayOpenTime;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sundayCloseTime;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.mondayIsOpen)) * 31;
        String str3 = this.mondayOpenTime;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mondayCloseTime;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.tuesdayIsOpen)) * 31;
        String str5 = this.tuesdayOpenTime;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tuesdayCloseTime;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.wednesdayIsOpen)) * 31;
        String str7 = this.wednesdayOpenTime;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.wednesdayCloseTime;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.thursdayIsOpen)) * 31;
        String str9 = this.thursdayOpenTime;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.thursdayCloseTime;
        int iHashCode11 = (((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.fridayIsOpen)) * 31;
        String str11 = this.fridayOpenTime;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.fridayCloseTime;
        int iHashCode13 = (((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + Boolean.hashCode(this.saturdayIsOpen)) * 31;
        String str13 = this.saturdayOpenTime;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.saturdayCloseTime;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }

    public String toString() {
        return "ProductionHours(sundayIsOpen=" + this.sundayIsOpen + ", sundayOpenTime=" + this.sundayOpenTime + ", sundayCloseTime=" + this.sundayCloseTime + ", mondayIsOpen=" + this.mondayIsOpen + ", mondayOpenTime=" + this.mondayOpenTime + ", mondayCloseTime=" + this.mondayCloseTime + ", tuesdayIsOpen=" + this.tuesdayIsOpen + ", tuesdayOpenTime=" + this.tuesdayOpenTime + ", tuesdayCloseTime=" + this.tuesdayCloseTime + ", wednesdayIsOpen=" + this.wednesdayIsOpen + ", wednesdayOpenTime=" + this.wednesdayOpenTime + ", wednesdayCloseTime=" + this.wednesdayCloseTime + ", thursdayIsOpen=" + this.thursdayIsOpen + ", thursdayOpenTime=" + this.thursdayOpenTime + ", thursdayCloseTime=" + this.thursdayCloseTime + ", fridayIsOpen=" + this.fridayIsOpen + ", fridayOpenTime=" + this.fridayOpenTime + ", fridayCloseTime=" + this.fridayCloseTime + ", saturdayIsOpen=" + this.saturdayIsOpen + ", saturdayOpenTime=" + this.saturdayOpenTime + ", saturdayCloseTime=" + this.saturdayCloseTime + ")";
    }

    /* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ProductionHours> serializer() {
            return ProductionHours$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ProductionHours(int i, boolean z, String str, String str2, boolean z2, String str3, String str4, boolean z3, String str5, String str6, boolean z4, String str7, String str8, boolean z5, String str9, String str10, boolean z6, String str11, String str12, boolean z7, String str13, String str14, SerializationConstructorMarker serializationConstructorMarker) {
        if (299593 != (i & 299593)) {
            PluginExceptionsKt.throwMissingFieldException(i, 299593, ProductionHours$$serializer.INSTANCE.getDescriptor());
        }
        this.sundayIsOpen = z;
        if ((i & 2) == 0) {
            this.sundayOpenTime = null;
        } else {
            this.sundayOpenTime = str;
        }
        if ((i & 4) == 0) {
            this.sundayCloseTime = null;
        } else {
            this.sundayCloseTime = str2;
        }
        this.mondayIsOpen = z2;
        if ((i & 16) == 0) {
            this.mondayOpenTime = null;
        } else {
            this.mondayOpenTime = str3;
        }
        if ((i & 32) == 0) {
            this.mondayCloseTime = null;
        } else {
            this.mondayCloseTime = str4;
        }
        this.tuesdayIsOpen = z3;
        if ((i & 128) == 0) {
            this.tuesdayOpenTime = null;
        } else {
            this.tuesdayOpenTime = str5;
        }
        if ((i & 256) == 0) {
            this.tuesdayCloseTime = null;
        } else {
            this.tuesdayCloseTime = str6;
        }
        this.wednesdayIsOpen = z4;
        if ((i & 1024) == 0) {
            this.wednesdayOpenTime = null;
        } else {
            this.wednesdayOpenTime = str7;
        }
        if ((i & 2048) == 0) {
            this.wednesdayCloseTime = null;
        } else {
            this.wednesdayCloseTime = str8;
        }
        this.thursdayIsOpen = z5;
        if ((i & 8192) == 0) {
            this.thursdayOpenTime = null;
        } else {
            this.thursdayOpenTime = str9;
        }
        if ((i & 16384) == 0) {
            this.thursdayCloseTime = null;
        } else {
            this.thursdayCloseTime = str10;
        }
        this.fridayIsOpen = z6;
        if ((65536 & i) == 0) {
            this.fridayOpenTime = null;
        } else {
            this.fridayOpenTime = str11;
        }
        if ((131072 & i) == 0) {
            this.fridayCloseTime = null;
        } else {
            this.fridayCloseTime = str12;
        }
        this.saturdayIsOpen = z7;
        if ((524288 & i) == 0) {
            this.saturdayOpenTime = null;
        } else {
            this.saturdayOpenTime = str13;
        }
        if ((i & 1048576) == 0) {
            this.saturdayCloseTime = null;
        } else {
            this.saturdayCloseTime = str14;
        }
    }

    public ProductionHours(boolean z, String str, String str2, boolean z2, String str3, String str4, boolean z3, String str5, String str6, boolean z4, String str7, String str8, boolean z5, String str9, String str10, boolean z6, String str11, String str12, boolean z7, String str13, String str14) {
        this.sundayIsOpen = z;
        this.sundayOpenTime = str;
        this.sundayCloseTime = str2;
        this.mondayIsOpen = z2;
        this.mondayOpenTime = str3;
        this.mondayCloseTime = str4;
        this.tuesdayIsOpen = z3;
        this.tuesdayOpenTime = str5;
        this.tuesdayCloseTime = str6;
        this.wednesdayIsOpen = z4;
        this.wednesdayOpenTime = str7;
        this.wednesdayCloseTime = str8;
        this.thursdayIsOpen = z5;
        this.thursdayOpenTime = str9;
        this.thursdayCloseTime = str10;
        this.fridayIsOpen = z6;
        this.fridayOpenTime = str11;
        this.fridayCloseTime = str12;
        this.saturdayIsOpen = z7;
        this.saturdayOpenTime = str13;
        this.saturdayCloseTime = str14;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(ProductionHours self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeBooleanElement(serialDesc, 0, self.sundayIsOpen);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.sundayOpenTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.sundayOpenTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.sundayCloseTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.sundayCloseTime);
        }
        output.encodeBooleanElement(serialDesc, 3, self.mondayIsOpen);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.mondayOpenTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.mondayOpenTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.mondayCloseTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.mondayCloseTime);
        }
        output.encodeBooleanElement(serialDesc, 6, self.tuesdayIsOpen);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.tuesdayOpenTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.tuesdayOpenTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.tuesdayCloseTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.tuesdayCloseTime);
        }
        output.encodeBooleanElement(serialDesc, 9, self.wednesdayIsOpen);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.wednesdayOpenTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.wednesdayOpenTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.wednesdayCloseTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.wednesdayCloseTime);
        }
        output.encodeBooleanElement(serialDesc, 12, self.thursdayIsOpen);
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.thursdayOpenTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.thursdayOpenTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.thursdayCloseTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.thursdayCloseTime);
        }
        output.encodeBooleanElement(serialDesc, 15, self.fridayIsOpen);
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.fridayOpenTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.fridayOpenTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.fridayCloseTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.fridayCloseTime);
        }
        output.encodeBooleanElement(serialDesc, 18, self.saturdayIsOpen);
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.saturdayOpenTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, StringSerializer.INSTANCE, self.saturdayOpenTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 20) && self.saturdayCloseTime == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 20, StringSerializer.INSTANCE, self.saturdayCloseTime);
    }

    public /* synthetic */ ProductionHours(boolean z, String str, String str2, boolean z2, String str3, String str4, boolean z3, String str5, String str6, boolean z4, String str7, String str8, boolean z5, String str9, String str10, boolean z6, String str11, String str12, boolean z7, String str13, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, z2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, z3, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, z4, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, z5, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? null : str10, z6, (65536 & i) != 0 ? null : str11, (131072 & i) != 0 ? null : str12, z7, (524288 & i) != 0 ? null : str13, (i & 1048576) != 0 ? null : str14);
    }

    public final boolean getSundayIsOpen() {
        return this.sundayIsOpen;
    }

    public final String getSundayOpenTime() {
        return this.sundayOpenTime;
    }

    public final String getSundayCloseTime() {
        return this.sundayCloseTime;
    }

    public final boolean getMondayIsOpen() {
        return this.mondayIsOpen;
    }

    public final String getMondayOpenTime() {
        return this.mondayOpenTime;
    }

    public final String getMondayCloseTime() {
        return this.mondayCloseTime;
    }

    public final boolean getTuesdayIsOpen() {
        return this.tuesdayIsOpen;
    }

    public final String getTuesdayOpenTime() {
        return this.tuesdayOpenTime;
    }

    public final String getTuesdayCloseTime() {
        return this.tuesdayCloseTime;
    }

    public final boolean getWednesdayIsOpen() {
        return this.wednesdayIsOpen;
    }

    public final String getWednesdayOpenTime() {
        return this.wednesdayOpenTime;
    }

    public final String getWednesdayCloseTime() {
        return this.wednesdayCloseTime;
    }

    public final boolean getThursdayIsOpen() {
        return this.thursdayIsOpen;
    }

    public final String getThursdayOpenTime() {
        return this.thursdayOpenTime;
    }

    public final String getThursdayCloseTime() {
        return this.thursdayCloseTime;
    }

    public final boolean getFridayIsOpen() {
        return this.fridayIsOpen;
    }

    public final String getFridayOpenTime() {
        return this.fridayOpenTime;
    }

    public final String getFridayCloseTime() {
        return this.fridayCloseTime;
    }

    public final boolean getSaturdayIsOpen() {
        return this.saturdayIsOpen;
    }

    public final String getSaturdayOpenTime() {
        return this.saturdayOpenTime;
    }

    public final String getSaturdayCloseTime() {
        return this.saturdayCloseTime;
    }
}
