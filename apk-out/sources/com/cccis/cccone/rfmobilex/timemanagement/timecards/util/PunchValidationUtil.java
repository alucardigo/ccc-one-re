package com.cccis.cccone.rfmobilex.timemanagement.timecards.util;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GeofencePunchApplicabilityType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.LocationGeofenceSetting;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ProductionHours;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.SpecialProductionHours;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ServerClock;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.PunchProcessType;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.location.GeoCoordinates;
import com.cccis.cccone.xrfmobile.services.location.GeoLocationUtilKt;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.datetime.DayOfWeek;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PunchValidationUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\nJ,\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J!\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u0018J'\u0010\u0019\u001a\u00020\f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000e2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0000¢\u0006\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationUtil;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "validatePunchCommand", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "punchProcessType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", "geofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkGeofence", "", "types", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GeofencePunchApplicabilityType;", "settings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/LocationGeofenceSetting;", "currentCoordinate", "isWithinProductionHours", "hours", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ProductionHours;", "now", "Lkotlinx/datetime/LocalDateTime;", "isWithinProductionHours$timemanagement", "isWithinSpecialProductionHours", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SpecialProductionHours;", "isWithinSpecialProductionHours$timemanagement", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PunchValidationUtil implements KoinComponent {

    /* JADX INFO: compiled from: PunchValidationUtil.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DayOfWeek.values().length];
            try {
                iArr[DayOfWeek.SUNDAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DayOfWeek.MONDAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DayOfWeek.TUESDAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DayOfWeek.WEDNESDAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DayOfWeek.THURSDAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DayOfWeek.FRIDAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DayOfWeek.SATURDAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationUtil$validatePunchCommand$2, reason: invalid class name */
    /* JADX INFO: compiled from: PunchValidationUtil.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationUtil$validatePunchCommand$2", f = "PunchValidationUtil.kt", i = {0}, l = {89}, m = "invokeSuspend", n = {"geoLocationService"}, nl = {90}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeoCoordinates>, Object> {
        final /* synthetic */ GetGeofenceSettingsByWorkerResponse $geofenceSettings;
        final /* synthetic */ PunchProcessType $punchProcessType;
        Object L$0;
        int label;
        final /* synthetic */ PunchValidationUtil this$0;

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationUtil$validatePunchCommand$2$WhenMappings */
        /* JADX INFO: compiled from: PunchValidationUtil.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PunchProcessType.values().length];
                try {
                    iArr[PunchProcessType.ClockIn.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PunchProcessType.Break.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PunchProcessType.Resume.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PunchProcessType.SwitchWork.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse, PunchValidationUtil punchValidationUtil, PunchProcessType punchProcessType, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$geofenceSettings = getGeofenceSettingsByWorkerResponse;
            this.this$0 = punchValidationUtil;
            this.$punchProcessType = punchProcessType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$geofenceSettings, this.this$0, this.$punchProcessType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GeoCoordinates> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Scope rootScope;
            Class<IGeoLocationService> cls;
            boolean zCheckGeofence;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse = this.$geofenceSettings;
                    List<LocationGeofenceSetting> geofenceSettings = getGeofenceSettingsByWorkerResponse != null ? getGeofenceSettingsByWorkerResponse.getGeofenceSettings() : null;
                    if (geofenceSettings == null || geofenceSettings.isEmpty()) {
                        return null;
                    }
                    KoinComponent koinComponent = this.this$0;
                    if (koinComponent instanceof KoinScopeComponent) {
                        rootScope = ((KoinScopeComponent) koinComponent).getScope();
                        cls = IGeoLocationService.class;
                    } else {
                        rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                        cls = IGeoLocationService.class;
                    }
                    IGeoLocationService iGeoLocationService = (IGeoLocationService) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(iGeoLocationService);
                    this.label = 1;
                    obj = iGeoLocationService.getCurrentLocation(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                GeoCoordinates geoCoordinates = (GeoCoordinates) obj;
                PunchProcessType punchProcessType = this.$punchProcessType;
                int i2 = punchProcessType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[punchProcessType.ordinal()];
                if (i2 == -1) {
                    zCheckGeofence = this.this$0.checkGeofence(CollectionsKt.listOf((Object[]) new GeofencePunchApplicabilityType[]{GeofencePunchApplicabilityType.ClockInAndClockOut, GeofencePunchApplicabilityType.AllPunches}), this.$geofenceSettings.getGeofenceSettings(), geoCoordinates);
                } else if (i2 == 1) {
                    zCheckGeofence = this.this$0.checkGeofence(CollectionsKt.listOf((Object[]) new GeofencePunchApplicabilityType[]{GeofencePunchApplicabilityType.ClockInOnly, GeofencePunchApplicabilityType.ClockInAndClockOut, GeofencePunchApplicabilityType.AllPunches}), this.$geofenceSettings.getGeofenceSettings(), geoCoordinates);
                } else {
                    if (i2 != 2 && i2 != 3 && i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zCheckGeofence = this.this$0.checkGeofence(CollectionsKt.listOf(GeofencePunchApplicabilityType.AllPunches), this.$geofenceSettings.getGeofenceSettings(), geoCoordinates);
                }
                if (!zCheckGeofence) {
                    throw new PunchValidationException(PunchValidationFailureReason.OutOfGeofenceArea, "Punching is not allowed outside of the geofence area.", null, 4, null);
                }
                LocalDateTime localDateTimeNowLocal = ServerClock.INSTANCE.nowLocal();
                boolean zIsWithinProductionHours$timemanagement = this.this$0.isWithinProductionHours$timemanagement(this.$geofenceSettings.getProductionHours(), localDateTimeNowLocal);
                boolean zIsWithinSpecialProductionHours$timemanagement = this.this$0.isWithinSpecialProductionHours$timemanagement(this.$geofenceSettings.getSpecialProductionHours(), localDateTimeNowLocal);
                if (zIsWithinProductionHours$timemanagement && zIsWithinSpecialProductionHours$timemanagement) {
                    return geoCoordinates;
                }
                throw new PunchValidationException(PunchValidationFailureReason.OutsideProductionHours, "Punching is not allowed outside of production hours.", null, 4, null);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                throw new PunchValidationException(PunchValidationFailureReason.LocationAccessError, "Location access is required to validate punch command", e2);
            }
        }
    }

    public final Object validatePunchCommand(PunchProcessType punchProcessType, GetGeofenceSettingsByWorkerResponse getGeofenceSettingsByWorkerResponse, Continuation<? super GeoCoordinates> continuation) throws Exception {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(getGeofenceSettingsByWorkerResponse, this, punchProcessType, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkGeofence(List<? extends GeofencePunchApplicabilityType> types, List<LocationGeofenceSetting> settings, GeoCoordinates currentCoordinate) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : settings) {
            if (types.contains(((LocationGeofenceSetting) obj).getGeofencePunchApplicability())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        boolean z = true;
        if (arrayList2.isEmpty()) {
            return true;
        }
        ArrayList<LocationGeofenceSetting> arrayList3 = arrayList2;
        if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
            z = false;
        } else {
            for (LocationGeofenceSetting locationGeofenceSetting : arrayList3) {
                if (GeoLocationUtilKt.checkGeofence(currentCoordinate, new GeoCoordinates(locationGeofenceSetting.getFenceLatitude(), locationGeofenceSetting.getFenceLongitude()), locationGeofenceSetting.getFenceRadiusFt()).isWithinRadius()) {
                }
            }
            z = false;
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Geofence check result: " + z + " for current coordinate: " + currentCoordinate + " and applicable settings: " + arrayList2, null, 2, null);
        return z;
    }

    public static /* synthetic */ boolean isWithinProductionHours$timemanagement$default(PunchValidationUtil punchValidationUtil, ProductionHours productionHours, LocalDateTime localDateTime, int i, Object obj) throws Exception {
        if ((i & 2) != 0) {
            localDateTime = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        }
        return punchValidationUtil.isWithinProductionHours$timemanagement(productionHours, localDateTime);
    }

    public final boolean isWithinProductionHours$timemanagement(ProductionHours hours, LocalDateTime now) throws Exception {
        Triple triple;
        Intrinsics.checkNotNullParameter(now, "now");
        if (hours == null) {
            throw new PunchValidationException(PunchValidationFailureReason.NoProductionHoursAvailable, "Production hours are not configured for this shop location.", null, 4, null);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[now.m13653getDayOfWeek().ordinal()]) {
            case 1:
                triple = new Triple(Boolean.valueOf(hours.getSundayIsOpen()), hours.getSundayOpenTime(), hours.getSundayCloseTime());
                break;
            case 2:
                triple = new Triple(Boolean.valueOf(hours.getMondayIsOpen()), hours.getMondayOpenTime(), hours.getMondayCloseTime());
                break;
            case 3:
                triple = new Triple(Boolean.valueOf(hours.getTuesdayIsOpen()), hours.getTuesdayOpenTime(), hours.getTuesdayCloseTime());
                break;
            case 4:
                triple = new Triple(Boolean.valueOf(hours.getWednesdayIsOpen()), hours.getWednesdayOpenTime(), hours.getWednesdayCloseTime());
                break;
            case 5:
                triple = new Triple(Boolean.valueOf(hours.getThursdayIsOpen()), hours.getThursdayOpenTime(), hours.getThursdayCloseTime());
                break;
            case 6:
                triple = new Triple(Boolean.valueOf(hours.getFridayIsOpen()), hours.getFridayOpenTime(), hours.getFridayCloseTime());
                break;
            case 7:
                triple = new Triple(Boolean.valueOf(hours.getSaturdayIsOpen()), hours.getSaturdayOpenTime(), hours.getSaturdayCloseTime());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
        String str = (String) triple.component2();
        String str2 = (String) triple.component3();
        if (!zBooleanValue) {
            return false;
        }
        if (str == null || str2 == null) {
            TracerKt.getTracerX().traceWarning("Production hours are not configured for today. Open: " + str + ", Close: " + str2);
            return false;
        }
        LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(str);
        LocalDateTime localDateTimeFromUtc = punchInDateTime != null ? LocalDateTime_ExtKt.fromUtc(punchInDateTime) : null;
        LocalDateTime punchInDateTime2 = TimeClockUtil.INSTANCE.parsePunchInDateTime(str2);
        LocalDateTime localDateTimeFromUtc2 = punchInDateTime2 != null ? LocalDateTime_ExtKt.fromUtc(punchInDateTime2) : null;
        if (localDateTimeFromUtc == null || localDateTimeFromUtc2 == null) {
            TracerKt.getTracerX().traceWarning("Unable to parse production hours. Open: " + str + ", Close: " + str2);
            return false;
        }
        if (localDateTimeFromUtc.compareTo(localDateTimeFromUtc2) >= 0) {
            TracerKt.getTracerX().traceWarning("Production hours are configured with an open dateTime later than the close dateTime. Open: " + localDateTimeFromUtc + ", Close: " + localDateTimeFromUtc2);
            return false;
        }
        if (localDateTimeFromUtc2.getDate().compareTo(now.getDate()) > 0) {
            localDateTimeFromUtc2 = new LocalDateTime(now.getDate(), new LocalTime(23, 59, 59, 0, 8, null));
        }
        if (localDateTimeFromUtc.getDate().compareTo(now.getDate()) < 0) {
            localDateTimeFromUtc = new LocalDateTime(now.getDate(), new LocalTime(0, 0, 0, 0, 8, null));
        }
        LocalTime time = now.getTime();
        return time.compareTo(localDateTimeFromUtc2.getTime()) <= 0 && time.compareTo(localDateTimeFromUtc.getTime()) >= 0;
    }

    public static /* synthetic */ boolean isWithinSpecialProductionHours$timemanagement$default(PunchValidationUtil punchValidationUtil, List list, LocalDateTime localDateTime, int i, Object obj) throws Exception {
        if ((i & 2) != 0) {
            localDateTime = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        }
        return punchValidationUtil.isWithinSpecialProductionHours$timemanagement(list, localDateTime);
    }

    public final boolean isWithinSpecialProductionHours$timemanagement(List<SpecialProductionHours> hours, LocalDateTime now) throws Exception {
        Object next;
        SpecialProductionHours specialProductionHours;
        String specialDate;
        Intrinsics.checkNotNullParameter(now, "now");
        List<SpecialProductionHours> list = hours;
        if (list == null || list.isEmpty()) {
            return true;
        }
        now.m13653getDayOfWeek();
        Iterator<T> it = hours.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            specialProductionHours = (SpecialProductionHours) next;
            specialDate = specialProductionHours.getSpecialDate();
        } while (!((specialDate == null || StringsKt.isBlank(specialDate)) ? false : Intrinsics.areEqual(LocalDate.Companion.parse$default(LocalDate.INSTANCE, specialProductionHours.getSpecialDate(), null, 2, null), now.getDate())));
        SpecialProductionHours specialProductionHours2 = (SpecialProductionHours) next;
        if (specialProductionHours2 == null) {
            return true;
        }
        Boolean boolIsOpen = specialProductionHours2.isOpen();
        if (boolIsOpen != null) {
            boolean zBooleanValue = boolIsOpen.booleanValue();
            String openTime = specialProductionHours2.getOpenTime();
            String closeTime = specialProductionHours2.getCloseTime();
            if (!zBooleanValue) {
                return false;
            }
            if (openTime == null || closeTime == null) {
                TracerKt.getTracerX().traceWarning("Special production hours are not configured for today. Open: " + openTime + ", Close: " + closeTime);
            } else {
                LocalDateTime punchInDateTime = TimeClockUtil.INSTANCE.parsePunchInDateTime(openTime);
                LocalDateTime localDateTimeFromUtc = punchInDateTime != null ? LocalDateTime_ExtKt.fromUtc(punchInDateTime) : null;
                LocalDateTime punchInDateTime2 = TimeClockUtil.INSTANCE.parsePunchInDateTime(closeTime);
                LocalDateTime localDateTimeFromUtc2 = punchInDateTime2 != null ? LocalDateTime_ExtKt.fromUtc(punchInDateTime2) : null;
                if (localDateTimeFromUtc == null || localDateTimeFromUtc2 == null) {
                    TracerKt.getTracerX().traceWarning("Unable to parse special production hours. Open: " + openTime + ", Close: " + closeTime);
                    return false;
                }
                if (localDateTimeFromUtc.compareTo(localDateTimeFromUtc2) >= 0) {
                    TracerKt.getTracerX().traceWarning("Special production hours are configured with an open dateTime later than the close dateTime. Open: " + localDateTimeFromUtc + ", Close: " + localDateTimeFromUtc2);
                    return false;
                }
                if (localDateTimeFromUtc2.getDate().compareTo(now.getDate()) > 0) {
                    localDateTimeFromUtc2 = new LocalDateTime(now.getDate(), new LocalTime(23, 59, 59, 0, 8, null));
                }
                if (localDateTimeFromUtc.getDate().compareTo(now.getDate()) < 0) {
                    localDateTimeFromUtc = new LocalDateTime(now.getDate(), new LocalTime(0, 0, 0, 0, 8, null));
                }
                LocalTime time = now.getTime();
                return time.compareTo(localDateTimeFromUtc2.getTime()) <= 0 && time.compareTo(localDateTimeFromUtc.getTime()) >= 0;
            }
        }
        return false;
    }
}
