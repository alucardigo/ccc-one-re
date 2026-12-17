package com.cccis.cccone.views.home.appointments.item;

import com.cccis.cccone.constants.Strings;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppointmentItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/item/CalendarEventType;", "", "<init>", "(Ljava/lang/String;I)V", "WorkerTask", "EstimatorTime", Strings.UNKNOWN_STRING, "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CalendarEventType {
    WorkerTask,
    EstimatorTime,
    Unknown;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<CalendarEventType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: AppointmentItemViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/item/CalendarEventType$Companion;", "", "<init>", "()V", "of", "Lcom/cccis/cccone/views/home/appointments/item/CalendarEventType;", "text", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CalendarEventType of(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String lowerCase = text.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "workertask")) {
                return CalendarEventType.WorkerTask;
            }
            return Intrinsics.areEqual(lowerCase, "estimatortime") ? CalendarEventType.EstimatorTime : CalendarEventType.Unknown;
        }
    }
}
