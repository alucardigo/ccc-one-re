package com.cccis.cccone.views.workFile.areas.vehicle;

import com.cccis.cccone.views.workFile.models.VehicleDateField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleViewEvents.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/ShowDatePicker;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/VehicleViewEvent;", "field", "Lcom/cccis/cccone/views/workFile/models/VehicleDateField;", "month", "", "year", "minDate", "", "maxDate", "<init>", "(Lcom/cccis/cccone/views/workFile/models/VehicleDateField;IIJJ)V", "getField", "()Lcom/cccis/cccone/views/workFile/models/VehicleDateField;", "getMonth", "()I", "getYear", "getMinDate", "()J", "getMaxDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShowDatePicker extends VehicleViewEvent {
    public static final int $stable = 0;
    private final VehicleDateField field;
    private final long maxDate;
    private final long minDate;
    private final int month;
    private final int year;

    public static /* synthetic */ ShowDatePicker copy$default(ShowDatePicker showDatePicker, VehicleDateField vehicleDateField, int i, int i2, long j, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            vehicleDateField = showDatePicker.field;
        }
        if ((i3 & 2) != 0) {
            i = showDatePicker.month;
        }
        if ((i3 & 4) != 0) {
            i2 = showDatePicker.year;
        }
        if ((i3 & 8) != 0) {
            j = showDatePicker.minDate;
        }
        if ((i3 & 16) != 0) {
            j2 = showDatePicker.maxDate;
        }
        long j3 = j2;
        int i4 = i2;
        return showDatePicker.copy(vehicleDateField, i, i4, j, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VehicleDateField getField() {
        return this.field;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getMinDate() {
        return this.minDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getMaxDate() {
        return this.maxDate;
    }

    public final ShowDatePicker copy(VehicleDateField field, int month, int year, long minDate, long maxDate) {
        Intrinsics.checkNotNullParameter(field, "field");
        return new ShowDatePicker(field, month, year, minDate, maxDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowDatePicker)) {
            return false;
        }
        ShowDatePicker showDatePicker = (ShowDatePicker) other;
        return this.field == showDatePicker.field && this.month == showDatePicker.month && this.year == showDatePicker.year && this.minDate == showDatePicker.minDate && this.maxDate == showDatePicker.maxDate;
    }

    public int hashCode() {
        return (((((((this.field.hashCode() * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.year)) * 31) + Long.hashCode(this.minDate)) * 31) + Long.hashCode(this.maxDate);
    }

    public String toString() {
        return "ShowDatePicker(field=" + this.field + ", month=" + this.month + ", year=" + this.year + ", minDate=" + this.minDate + ", maxDate=" + this.maxDate + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowDatePicker(VehicleDateField field, int i, int i2, long j, long j2) {
        super(null);
        Intrinsics.checkNotNullParameter(field, "field");
        this.field = field;
        this.month = i;
        this.year = i2;
        this.minDate = j;
        this.maxDate = j2;
    }

    public final VehicleDateField getField() {
        return this.field;
    }

    public final long getMaxDate() {
        return this.maxDate;
    }

    public final long getMinDate() {
        return this.minDate;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }
}
