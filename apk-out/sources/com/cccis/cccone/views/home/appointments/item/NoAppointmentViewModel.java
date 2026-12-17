package com.cccis.cccone.views.home.appointments.item;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppointmentItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/item/NoAppointmentViewModel;", "Lcom/cccis/cccone/views/home/appointments/item/IAppointmentItemViewModel;", "displayText", "", "<init>", "(Ljava/lang/String;)V", "getDisplayText", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoAppointmentViewModel implements IAppointmentItemViewModel {
    public static final int $stable = 0;
    private final String displayText;

    /* JADX WARN: Multi-variable type inference failed */
    public NoAppointmentViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public NoAppointmentViewModel(String displayText) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.displayText = displayText;
    }

    public /* synthetic */ NoAppointmentViewModel(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "No appointments scheduled" : str);
    }

    @Override // com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel
    public String getDisplayText() {
        return this.displayText;
    }
}
