package com.cccis.cccone.views.workFile.events;

import com.cccis.cccone.views.workFile.models.VehicleDateField;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: WorkfileUpdates.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/workFile/events/DatePickerParams;", "", "field", "Lcom/cccis/cccone/views/workFile/models/VehicleDateField;", "currentDate", "Lorg/threeten/bp/LocalDate;", "minDate", "maxDate", "<init>", "(Lcom/cccis/cccone/views/workFile/models/VehicleDateField;Lorg/threeten/bp/LocalDate;Lorg/threeten/bp/LocalDate;Lorg/threeten/bp/LocalDate;)V", "getField", "()Lcom/cccis/cccone/views/workFile/models/VehicleDateField;", "getCurrentDate", "()Lorg/threeten/bp/LocalDate;", "getMinDate", "getMaxDate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DatePickerParams {
    public static final int $stable = 8;
    private final LocalDate currentDate;
    private final VehicleDateField field;
    private final LocalDate maxDate;
    private final LocalDate minDate;

    public static /* synthetic */ DatePickerParams copy$default(DatePickerParams datePickerParams, VehicleDateField vehicleDateField, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, int i, Object obj) {
        if ((i & 1) != 0) {
            vehicleDateField = datePickerParams.field;
        }
        if ((i & 2) != 0) {
            localDate = datePickerParams.currentDate;
        }
        if ((i & 4) != 0) {
            localDate2 = datePickerParams.minDate;
        }
        if ((i & 8) != 0) {
            localDate3 = datePickerParams.maxDate;
        }
        return datePickerParams.copy(vehicleDateField, localDate, localDate2, localDate3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VehicleDateField getField() {
        return this.field;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getMinDate() {
        return this.minDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDate getMaxDate() {
        return this.maxDate;
    }

    public final DatePickerParams copy(VehicleDateField field, LocalDate currentDate, LocalDate minDate, LocalDate maxDate) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(maxDate, "maxDate");
        return new DatePickerParams(field, currentDate, minDate, maxDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatePickerParams)) {
            return false;
        }
        DatePickerParams datePickerParams = (DatePickerParams) other;
        return this.field == datePickerParams.field && Intrinsics.areEqual(this.currentDate, datePickerParams.currentDate) && Intrinsics.areEqual(this.minDate, datePickerParams.minDate) && Intrinsics.areEqual(this.maxDate, datePickerParams.maxDate);
    }

    public int hashCode() {
        int iHashCode = this.field.hashCode() * 31;
        LocalDate localDate = this.currentDate;
        return ((((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.minDate.hashCode()) * 31) + this.maxDate.hashCode();
    }

    public String toString() {
        return "DatePickerParams(field=" + this.field + ", currentDate=" + this.currentDate + ", minDate=" + this.minDate + ", maxDate=" + this.maxDate + ")";
    }

    public DatePickerParams(VehicleDateField field, LocalDate localDate, LocalDate minDate, LocalDate maxDate) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(minDate, "minDate");
        Intrinsics.checkNotNullParameter(maxDate, "maxDate");
        this.field = field;
        this.currentDate = localDate;
        this.minDate = minDate;
        this.maxDate = maxDate;
    }

    public /* synthetic */ DatePickerParams(VehicleDateField vehicleDateField, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(vehicleDateField, (i & 2) != 0 ? null : localDate, localDate2, localDate3);
    }

    public final VehicleDateField getField() {
        return this.field;
    }

    public final LocalDate getCurrentDate() {
        return this.currentDate;
    }

    public final LocalDate getMinDate() {
        return this.minDate;
    }

    public final LocalDate getMaxDate() {
        return this.maxDate;
    }
}
