package com.cccis.cccone.views.workFile.areas.workOrders.details;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsFinalItemDto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\bD\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b!\u0010\"J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010D\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010E\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010F\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u0010I\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010J\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010K\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010L\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010O\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010P\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010R\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010+J\u0010\u0010S\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÆ\u0002\u0010X\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010YJ\u0006\u0010Z\u001a\u00020\u0018J\u0014\u0010[\u001a\u00020\n2\b\u0010\\\u001a\u0004\u0018\u00010]HÖ\u0083\u0004J\n\u0010^\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010_\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010'\u001a\u0004\b(\u0010&R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\t\u0010+R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0015\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b0\u0010.R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u000e\u0010+R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u000f\u0010+R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010'\u001a\u0004\b1\u0010&R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u0011\u0010+R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u0012\u0010+R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u0013\u0010+R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u0014\u0010+R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010/\u001a\u0004\b3\u0010.R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00106\u001a\u0004\b7\u00105R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00106\u001a\u0004\b8\u00105R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010,\u001a\u0004\b\u001b\u0010+R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00106\u001a\u0004\b9\u00105R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010$R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010$R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$¨\u0006e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/EstimateLineItemDto;", "Landroid/os/Parcelable;", "description", "", FirebaseAnalytics.Param.QUANTITY, "", "estimateLineItemID", "modifiedSupplementNumber", "lineItemType", "isDescriptionModified", "", "paintHours", "", "extPrice", "isExtPriceModified", "isPriceIncluded", "lineNumber", "isLaborModified", "isLaborIncluded", "isPaintModified", "isPaintIncluded", "lineNotes", "laborHours", "estimateLineNumber", "", "estimateLineGroup", "estimateLineKey", "isPartCodeLine", "lineType", "operation", "partType", "partNumber", "altPartNumber", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getQuantity", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEstimateLineItemID", "getModifiedSupplementNumber", "getLineItemType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPaintHours", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getExtPrice", "getLineNumber", "getLineNotes", "getLaborHours", "getEstimateLineNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEstimateLineGroup", "getEstimateLineKey", "getLineType", "getOperation", "getPartType", "getPartNumber", "getAltPartNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/views/workFile/areas/workOrders/details/EstimateLineItemDto;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EstimateLineItemDto implements Parcelable {
    private final String altPartNumber;
    private final String description;
    private final Integer estimateLineGroup;
    private final Long estimateLineItemID;
    private final Integer estimateLineKey;
    private final Integer estimateLineNumber;
    private final Double extPrice;
    private final Boolean isDescriptionModified;
    private final Boolean isExtPriceModified;
    private final Boolean isLaborIncluded;
    private final Boolean isLaborModified;
    private final Boolean isPaintIncluded;
    private final Boolean isPaintModified;
    private final Boolean isPartCodeLine;
    private final Boolean isPriceIncluded;
    private final Double laborHours;
    private final String lineItemType;
    private final String lineNotes;
    private final Long lineNumber;
    private final Integer lineType;
    private final String modifiedSupplementNumber;
    private final String operation;
    private final Double paintHours;
    private final String partNumber;
    private final String partType;
    private final Long quantity;
    public static final Parcelable.Creator<EstimateLineItemDto> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkOrderDetailsFinalItemDto.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EstimateLineItemDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EstimateLineItemDto createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Boolean boolValueOf5;
            Boolean boolValueOf6;
            Boolean boolValueOf7;
            Boolean boolValueOf8;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            Long lValueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Long lValueOf3 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf7 = null;
            } else {
                boolValueOf7 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Double d = dValueOf2;
            Boolean bool = boolValueOf3;
            Boolean bool2 = boolValueOf4;
            Boolean bool3 = boolValueOf6;
            String string4 = parcel.readString();
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                boolValueOf8 = null;
            } else {
                boolValueOf8 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new EstimateLineItemDto(string, lValueOf, lValueOf2, string2, string3, boolValueOf, dValueOf, d, boolValueOf2, bool, lValueOf3, bool2, boolValueOf5, bool3, boolValueOf7, string4, dValueOf3, numValueOf, numValueOf2, numValueOf3, boolValueOf8, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EstimateLineItemDto[] newArray(int i) {
            return new EstimateLineItemDto[i];
        }
    }

    public EstimateLineItemDto() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
    }

    public static /* synthetic */ EstimateLineItemDto copy$default(EstimateLineItemDto estimateLineItemDto, String str, Long l, Long l2, String str2, String str3, Boolean bool, Double d, Double d2, Boolean bool2, Boolean bool3, Long l3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, String str4, Double d3, Integer num, Integer num2, Integer num3, Boolean bool8, Integer num4, String str5, String str6, String str7, String str8, int i, Object obj) {
        String str9;
        String str10;
        String str11 = (i & 1) != 0 ? estimateLineItemDto.description : str;
        Long l4 = (i & 2) != 0 ? estimateLineItemDto.quantity : l;
        Long l5 = (i & 4) != 0 ? estimateLineItemDto.estimateLineItemID : l2;
        String str12 = (i & 8) != 0 ? estimateLineItemDto.modifiedSupplementNumber : str2;
        String str13 = (i & 16) != 0 ? estimateLineItemDto.lineItemType : str3;
        Boolean bool9 = (i & 32) != 0 ? estimateLineItemDto.isDescriptionModified : bool;
        Double d4 = (i & 64) != 0 ? estimateLineItemDto.paintHours : d;
        Double d5 = (i & 128) != 0 ? estimateLineItemDto.extPrice : d2;
        Boolean bool10 = (i & 256) != 0 ? estimateLineItemDto.isExtPriceModified : bool2;
        Boolean bool11 = (i & 512) != 0 ? estimateLineItemDto.isPriceIncluded : bool3;
        Long l6 = (i & 1024) != 0 ? estimateLineItemDto.lineNumber : l3;
        Boolean bool12 = (i & 2048) != 0 ? estimateLineItemDto.isLaborModified : bool4;
        Boolean bool13 = (i & 4096) != 0 ? estimateLineItemDto.isLaborIncluded : bool5;
        Boolean bool14 = (i & 8192) != 0 ? estimateLineItemDto.isPaintModified : bool6;
        String str14 = str11;
        Boolean bool15 = (i & 16384) != 0 ? estimateLineItemDto.isPaintIncluded : bool7;
        String str15 = (i & 32768) != 0 ? estimateLineItemDto.lineNotes : str4;
        Double d6 = (i & 65536) != 0 ? estimateLineItemDto.laborHours : d3;
        Integer num5 = (i & 131072) != 0 ? estimateLineItemDto.estimateLineNumber : num;
        Integer num6 = (i & 262144) != 0 ? estimateLineItemDto.estimateLineGroup : num2;
        Integer num7 = (i & 524288) != 0 ? estimateLineItemDto.estimateLineKey : num3;
        Boolean bool16 = (i & 1048576) != 0 ? estimateLineItemDto.isPartCodeLine : bool8;
        Integer num8 = (i & 2097152) != 0 ? estimateLineItemDto.lineType : num4;
        String str16 = (i & 4194304) != 0 ? estimateLineItemDto.operation : str5;
        String str17 = (i & 8388608) != 0 ? estimateLineItemDto.partType : str6;
        String str18 = (i & 16777216) != 0 ? estimateLineItemDto.partNumber : str7;
        if ((i & GroupFlagsKt.HasAuxSlotFlag) != 0) {
            str10 = str18;
            str9 = estimateLineItemDto.altPartNumber;
        } else {
            str9 = str8;
            str10 = str18;
        }
        return estimateLineItemDto.copy(str14, l4, l5, str12, str13, bool9, d4, d5, bool10, bool11, l6, bool12, bool13, bool14, bool15, str15, d6, num5, num6, num7, bool16, num8, str16, str17, str10, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsPriceIncluded() {
        return this.isPriceIncluded;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsLaborModified() {
        return this.isLaborModified;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsLaborIncluded() {
        return this.isLaborIncluded;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsPaintModified() {
        return this.isPaintModified;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsPaintIncluded() {
        return this.isPaintIncluded;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLineNotes() {
        return this.lineNotes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Double getLaborHours() {
        return this.laborHours;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getEstimateLineNumber() {
        return this.estimateLineNumber;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getEstimateLineGroup() {
        return this.estimateLineGroup;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getEstimateLineKey() {
        return this.estimateLineKey;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getIsPartCodeLine() {
        return this.isPartCodeLine;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getLineType() {
        return this.lineType;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getPartType() {
        return this.partType;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getAltPartNumber() {
        return this.altPartNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getEstimateLineItemID() {
        return this.estimateLineItemID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModifiedSupplementNumber() {
        return this.modifiedSupplementNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLineItemType() {
        return this.lineItemType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getIsDescriptionModified() {
        return this.isDescriptionModified;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getPaintHours() {
        return this.paintHours;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getExtPrice() {
        return this.extPrice;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getIsExtPriceModified() {
        return this.isExtPriceModified;
    }

    public final EstimateLineItemDto copy(String description, Long quantity, Long estimateLineItemID, String modifiedSupplementNumber, String lineItemType, Boolean isDescriptionModified, Double paintHours, Double extPrice, Boolean isExtPriceModified, Boolean isPriceIncluded, Long lineNumber, Boolean isLaborModified, Boolean isLaborIncluded, Boolean isPaintModified, Boolean isPaintIncluded, String lineNotes, Double laborHours, Integer estimateLineNumber, Integer estimateLineGroup, Integer estimateLineKey, Boolean isPartCodeLine, Integer lineType, String operation, String partType, String partNumber, String altPartNumber) {
        return new EstimateLineItemDto(description, quantity, estimateLineItemID, modifiedSupplementNumber, lineItemType, isDescriptionModified, paintHours, extPrice, isExtPriceModified, isPriceIncluded, lineNumber, isLaborModified, isLaborIncluded, isPaintModified, isPaintIncluded, lineNotes, laborHours, estimateLineNumber, estimateLineGroup, estimateLineKey, isPartCodeLine, lineType, operation, partType, partNumber, altPartNumber);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimateLineItemDto)) {
            return false;
        }
        EstimateLineItemDto estimateLineItemDto = (EstimateLineItemDto) other;
        return Intrinsics.areEqual(this.description, estimateLineItemDto.description) && Intrinsics.areEqual(this.quantity, estimateLineItemDto.quantity) && Intrinsics.areEqual(this.estimateLineItemID, estimateLineItemDto.estimateLineItemID) && Intrinsics.areEqual(this.modifiedSupplementNumber, estimateLineItemDto.modifiedSupplementNumber) && Intrinsics.areEqual(this.lineItemType, estimateLineItemDto.lineItemType) && Intrinsics.areEqual(this.isDescriptionModified, estimateLineItemDto.isDescriptionModified) && Intrinsics.areEqual((Object) this.paintHours, (Object) estimateLineItemDto.paintHours) && Intrinsics.areEqual((Object) this.extPrice, (Object) estimateLineItemDto.extPrice) && Intrinsics.areEqual(this.isExtPriceModified, estimateLineItemDto.isExtPriceModified) && Intrinsics.areEqual(this.isPriceIncluded, estimateLineItemDto.isPriceIncluded) && Intrinsics.areEqual(this.lineNumber, estimateLineItemDto.lineNumber) && Intrinsics.areEqual(this.isLaborModified, estimateLineItemDto.isLaborModified) && Intrinsics.areEqual(this.isLaborIncluded, estimateLineItemDto.isLaborIncluded) && Intrinsics.areEqual(this.isPaintModified, estimateLineItemDto.isPaintModified) && Intrinsics.areEqual(this.isPaintIncluded, estimateLineItemDto.isPaintIncluded) && Intrinsics.areEqual(this.lineNotes, estimateLineItemDto.lineNotes) && Intrinsics.areEqual((Object) this.laborHours, (Object) estimateLineItemDto.laborHours) && Intrinsics.areEqual(this.estimateLineNumber, estimateLineItemDto.estimateLineNumber) && Intrinsics.areEqual(this.estimateLineGroup, estimateLineItemDto.estimateLineGroup) && Intrinsics.areEqual(this.estimateLineKey, estimateLineItemDto.estimateLineKey) && Intrinsics.areEqual(this.isPartCodeLine, estimateLineItemDto.isPartCodeLine) && Intrinsics.areEqual(this.lineType, estimateLineItemDto.lineType) && Intrinsics.areEqual(this.operation, estimateLineItemDto.operation) && Intrinsics.areEqual(this.partType, estimateLineItemDto.partType) && Intrinsics.areEqual(this.partNumber, estimateLineItemDto.partNumber) && Intrinsics.areEqual(this.altPartNumber, estimateLineItemDto.altPartNumber);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.quantity;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.estimateLineItemID;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.modifiedSupplementNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lineItemType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isDescriptionModified;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Double d = this.paintHours;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.extPrice;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Boolean bool2 = this.isExtPriceModified;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.isPriceIncluded;
        int iHashCode10 = (iHashCode9 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l3 = this.lineNumber;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Boolean bool4 = this.isLaborModified;
        int iHashCode12 = (iHashCode11 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.isLaborIncluded;
        int iHashCode13 = (iHashCode12 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isPaintModified;
        int iHashCode14 = (iHashCode13 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isPaintIncluded;
        int iHashCode15 = (iHashCode14 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        String str4 = this.lineNotes;
        int iHashCode16 = (iHashCode15 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d3 = this.laborHours;
        int iHashCode17 = (iHashCode16 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num = this.estimateLineNumber;
        int iHashCode18 = (iHashCode17 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.estimateLineGroup;
        int iHashCode19 = (iHashCode18 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.estimateLineKey;
        int iHashCode20 = (iHashCode19 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool8 = this.isPartCodeLine;
        int iHashCode21 = (iHashCode20 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Integer num4 = this.lineType;
        int iHashCode22 = (iHashCode21 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.operation;
        int iHashCode23 = (iHashCode22 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.partType;
        int iHashCode24 = (iHashCode23 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.partNumber;
        int iHashCode25 = (iHashCode24 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.altPartNumber;
        return iHashCode25 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "EstimateLineItemDto(description=" + this.description + ", quantity=" + this.quantity + ", estimateLineItemID=" + this.estimateLineItemID + ", modifiedSupplementNumber=" + this.modifiedSupplementNumber + ", lineItemType=" + this.lineItemType + ", isDescriptionModified=" + this.isDescriptionModified + ", paintHours=" + this.paintHours + ", extPrice=" + this.extPrice + ", isExtPriceModified=" + this.isExtPriceModified + ", isPriceIncluded=" + this.isPriceIncluded + ", lineNumber=" + this.lineNumber + ", isLaborModified=" + this.isLaborModified + ", isLaborIncluded=" + this.isLaborIncluded + ", isPaintModified=" + this.isPaintModified + ", isPaintIncluded=" + this.isPaintIncluded + ", lineNotes=" + this.lineNotes + ", laborHours=" + this.laborHours + ", estimateLineNumber=" + this.estimateLineNumber + ", estimateLineGroup=" + this.estimateLineGroup + ", estimateLineKey=" + this.estimateLineKey + ", isPartCodeLine=" + this.isPartCodeLine + ", lineType=" + this.lineType + ", operation=" + this.operation + ", partType=" + this.partType + ", partNumber=" + this.partNumber + ", altPartNumber=" + this.altPartNumber + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.description);
        Long l = this.quantity;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Long l2 = this.estimateLineItemID;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeString(this.modifiedSupplementNumber);
        dest.writeString(this.lineItemType);
        Boolean bool = this.isDescriptionModified;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Double d = this.paintHours;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.extPrice;
        if (d2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
        }
        Boolean bool2 = this.isExtPriceModified;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isPriceIncluded;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Long l3 = this.lineNumber;
        if (l3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l3.longValue());
        }
        Boolean bool4 = this.isLaborModified;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.isLaborIncluded;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.isPaintModified;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Boolean bool7 = this.isPaintIncluded;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.lineNotes);
        Double d3 = this.laborHours;
        if (d3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d3.doubleValue());
        }
        Integer num = this.estimateLineNumber;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.estimateLineGroup;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.estimateLineKey;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Boolean bool8 = this.isPartCodeLine;
        if (bool8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool8.booleanValue() ? 1 : 0);
        }
        Integer num4 = this.lineType;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        dest.writeString(this.operation);
        dest.writeString(this.partType);
        dest.writeString(this.partNumber);
        dest.writeString(this.altPartNumber);
    }

    public EstimateLineItemDto(String str, Long l, Long l2, String str2, String str3, Boolean bool, Double d, Double d2, Boolean bool2, Boolean bool3, Long l3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, String str4, Double d3, Integer num, Integer num2, Integer num3, Boolean bool8, Integer num4, String str5, String str6, String str7, String str8) {
        this.description = str;
        this.quantity = l;
        this.estimateLineItemID = l2;
        this.modifiedSupplementNumber = str2;
        this.lineItemType = str3;
        this.isDescriptionModified = bool;
        this.paintHours = d;
        this.extPrice = d2;
        this.isExtPriceModified = bool2;
        this.isPriceIncluded = bool3;
        this.lineNumber = l3;
        this.isLaborModified = bool4;
        this.isLaborIncluded = bool5;
        this.isPaintModified = bool6;
        this.isPaintIncluded = bool7;
        this.lineNotes = str4;
        this.laborHours = d3;
        this.estimateLineNumber = num;
        this.estimateLineGroup = num2;
        this.estimateLineKey = num3;
        this.isPartCodeLine = bool8;
        this.lineType = num4;
        this.operation = str5;
        this.partType = str6;
        this.partNumber = str7;
        this.altPartNumber = str8;
    }

    public /* synthetic */ EstimateLineItemDto(String str, Long l, Long l2, String str2, String str3, Boolean bool, Double d, Double d2, Boolean bool2, Boolean bool3, Long l3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, String str4, Double d3, Integer num, Integer num2, Integer num3, Boolean bool8, Integer num4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : l2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : d, (i & 128) != 0 ? null : d2, (i & 256) != 0 ? null : bool2, (i & 512) != 0 ? null : bool3, (i & 1024) != 0 ? null : l3, (i & 2048) != 0 ? null : bool4, (i & 4096) != 0 ? null : bool5, (i & 8192) != 0 ? null : bool6, (i & 16384) != 0 ? null : bool7, (i & 32768) != 0 ? null : str4, (i & 65536) != 0 ? null : d3, (i & 131072) != 0 ? null : num, (i & 262144) != 0 ? null : num2, (i & 524288) != 0 ? null : num3, (i & 1048576) != 0 ? null : bool8, (i & 2097152) != 0 ? null : num4, (i & 4194304) != 0 ? null : str5, (i & 8388608) != 0 ? null : str6, (i & 16777216) != 0 ? null : str7, (i & GroupFlagsKt.HasAuxSlotFlag) != 0 ? null : str8);
    }

    public final String getDescription() {
        return this.description;
    }

    public final Long getQuantity() {
        return this.quantity;
    }

    public final Long getEstimateLineItemID() {
        return this.estimateLineItemID;
    }

    public final String getModifiedSupplementNumber() {
        return this.modifiedSupplementNumber;
    }

    public final String getLineItemType() {
        return this.lineItemType;
    }

    public final Boolean isDescriptionModified() {
        return this.isDescriptionModified;
    }

    public final Double getPaintHours() {
        return this.paintHours;
    }

    public final Double getExtPrice() {
        return this.extPrice;
    }

    public final Boolean isExtPriceModified() {
        return this.isExtPriceModified;
    }

    public final Boolean isPriceIncluded() {
        return this.isPriceIncluded;
    }

    public final Long getLineNumber() {
        return this.lineNumber;
    }

    public final Boolean isLaborModified() {
        return this.isLaborModified;
    }

    public final Boolean isLaborIncluded() {
        return this.isLaborIncluded;
    }

    public final Boolean isPaintModified() {
        return this.isPaintModified;
    }

    public final Boolean isPaintIncluded() {
        return this.isPaintIncluded;
    }

    public final String getLineNotes() {
        return this.lineNotes;
    }

    public final Double getLaborHours() {
        return this.laborHours;
    }

    public final Integer getEstimateLineNumber() {
        return this.estimateLineNumber;
    }

    public final Integer getEstimateLineGroup() {
        return this.estimateLineGroup;
    }

    public final Integer getEstimateLineKey() {
        return this.estimateLineKey;
    }

    public final Boolean isPartCodeLine() {
        return this.isPartCodeLine;
    }

    public final Integer getLineType() {
        return this.lineType;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final String getPartType() {
        return this.partType;
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final String getAltPartNumber() {
        return this.altPartNumber;
    }
}
