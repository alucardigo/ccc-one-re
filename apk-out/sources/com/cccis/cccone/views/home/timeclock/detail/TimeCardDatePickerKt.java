package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDefaults;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.SelectableDates;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import external.sdk.pendo.io.mozilla.javascript.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;

/* JADX INFO: compiled from: TimeCardDatePicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"TimeCardDetailDatePickerDialog", "", "selectedDate", "Lkotlinx/datetime/LocalDateTime;", "onDismiss", "Lkotlin/Function0;", "onDateSelected", "Lkotlin/Function1;", "(Lkotlinx/datetime/LocalDateTime;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "TimeCardDetailDatePickerDialogPreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeCardDatePickerKt {
    static final Unit TimeCardDetailDatePickerDialog$lambda$3(LocalDateTime localDateTime, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        TimeCardDetailDatePickerDialog(localDateTime, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailDatePickerDialogPreview$lambda$2(int i, Composer composer, int i2) {
        TimeCardDetailDatePickerDialogPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TimeCardDetailDatePickerDialog(final LocalDateTime localDateTime, final Function0<Unit> onDismiss, final Function1<? super LocalDateTime, Unit> onDateSelected, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Instant instant$default;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onDateSelected, "onDateSelected");
        Composer composerStartRestartGroup = composer.startRestartGroup(1651744050);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailDatePickerDialog)N(selectedDate,onDismiss,onDateSelected)30@1192L332,41@1622L36,42@1684L550,56@2260L208,63@2476L656,39@1530L1602:TimeCardDatePicker.kt#4ah4c0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(localDateTime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDateSelected) ? 256 : 128;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1651744050, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailDatePickerDialog (TimeCardDatePicker.kt:28)");
            }
            Long lValueOf = null;
            final long epochMilliseconds = TimeZoneKt__TimeZoneJvmKt.toInstant$default(DateTime_ExtKt.now(LocalDateTime.INSTANCE), TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null).toEpochMilliseconds();
            if (localDateTime != null && (instant$default = TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null)) != null) {
                lValueOf = Long.valueOf(instant$default.toEpochMilliseconds());
            }
            final DatePickerState datePickerStateM3580rememberDatePickerStateEU0dCGE = DatePickerKt.m3580rememberDatePickerStateEU0dCGE(lValueOf, null, null, 0, new SelectableDates() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$TimeCardDetailDatePickerDialog$datePickerState$1
                @Override // androidx.compose.material3.SelectableDates
                public /* bridge */ boolean isSelectableYear(int i4) {
                    return super.isSelectableYear(i4);
                }

                @Override // androidx.compose.material3.SelectableDates
                public boolean isSelectableDate(long utcTimeMillis) {
                    return utcTimeMillis <= epochMilliseconds;
                }
            }, composerStartRestartGroup, 0, 14);
            composer2 = composerStartRestartGroup;
            DatePickerDialog_androidKt.m3572DatePickerDialogGmEhDVc(onDismiss, ComposableLambdaKt.rememberComposableLambda(-246859068, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDatePickerKt.TimeCardDetailDatePickerDialog$lambda$0(datePickerStateM3580rememberDatePickerStateEU0dCGE, onDateSelected, onDismiss, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(280534982, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDatePickerKt.TimeCardDetailDatePickerDialog$lambda$1(onDismiss, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, 0.0f, DatePickerDefaults.INSTANCE.m3570colorsbSRYm20(Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, composer2, 6, 0, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 33554430), null, ComposableLambdaKt.rememberComposableLambda(-1765448741, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TimeCardDatePickerKt.TimeCardDetailDatePickerDialog$lambda$2(datePickerStateM3580rememberDatePickerStateEU0dCGE, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 3) & 14) | 100666416, Context.VERSION_1_8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDatePickerKt.TimeCardDetailDatePickerDialog$lambda$3(localDateTime, onDismiss, onDateSelected, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TimeCardDetailDatePickerDialog$lambda$0(final DatePickerState datePickerState, final Function1 function1, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1732L253,51@2097L42,43@1698L526:TimeCardDatePicker.kt#4ah4c0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246859068, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailDatePickerDialog.<anonymous> (TimeCardDatePicker.kt:43)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1008361279, "CC(remember):TimeCardDatePicker.kt#9igjgp");
            boolean zChanged = composer.changed(datePickerState) | composer.changed(function1) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeCardDatePickerKt.TimeCardDetailDatePickerDialog$lambda$0$0$0(datePickerState, function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function2 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button(function2, null, datePickerState.getSelectedDateMillis() != null, null, ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), 0L, 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$TimeCardDatePickerKt.INSTANCE.getLambda$1529732788$androidApp(), composer, 805306368, 490);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailDatePickerDialog$lambda$0$0$0(DatePickerState datePickerState, Function0 function0, Function1 function1) {
        Long selectedDateMillis = datePickerState.getSelectedDateMillis();
        if (selectedDateMillis != null) {
            function1.invoke(TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochMilliseconds(selectedDateMillis.longValue()), TimeZone.INSTANCE.getUTC()));
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailDatePickerDialog$lambda$1(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2301L157:TimeCardDatePicker.kt#4ah4c0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(280534982, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailDatePickerDialog.<anonymous> (TimeCardDatePicker.kt:57)");
            }
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$TimeCardDatePickerKt.INSTANCE.m11021getLambda$1349329981$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailDatePickerDialog$lambda$2(DatePickerState datePickerState, ColumnScope DatePickerDialog, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
        ComposerKt.sourceInformation(composer, "C69@2666L449,64@2486L640:TimeCardDatePicker.kt#4ah4c0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1765448741, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailDatePickerDialog.<anonymous> (TimeCardDatePicker.kt:64)");
            }
            DatePickerDefaults datePickerDefaults = DatePickerDefaults.INSTANCE;
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            long primaryBlue = ColorKt.getPrimaryBlue();
            long jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
            long primaryBlue2 = ColorKt.getPrimaryBlue();
            long primaryBlue3 = ColorKt.getPrimaryBlue();
            DatePickerKt.DatePicker(datePickerState, null, null, datePickerDefaults.m3570colorsbSRYm20(jM6624getWhite0d7_KjU, 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getPrimaryBlue(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, ColorKt.getPrimaryBlue(), 0L, 0L, 0L, jM6624getWhite0d7_KjU2, 0L, primaryBlue, 0L, primaryBlue3, primaryBlue2, 0L, 0L, 0L, null, composer, 905969670, 818085936, 196614, 31814910), null, null, false, null, composer, 1794048, 134);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void TimeCardDetailDatePickerDialogPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1623916855);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailDatePickerDialogPreview)88@3377L2,89@3406L2,86@3269L146:TimeCardDatePicker.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1623916855, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailDatePickerDialogPreview (TimeCardDatePicker.kt:85)");
            }
            LocalDateTime localDateTime = new LocalDateTime(2026, 7, 7, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1510964149, "CC(remember):TimeCardDatePicker.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1510963221, "CC(remember):TimeCardDatePicker.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeCardDatePickerKt.TimeCardDetailDatePickerDialogPreview$lambda$1$0((LocalDateTime) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeCardDetailDatePickerDialog(localDateTime, function0, (Function1) objRememberedValue2, composerStartRestartGroup, 432);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDatePickerKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDatePickerKt.TimeCardDetailDatePickerDialogPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailDatePickerDialogPreview$lambda$1$0(LocalDateTime it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
