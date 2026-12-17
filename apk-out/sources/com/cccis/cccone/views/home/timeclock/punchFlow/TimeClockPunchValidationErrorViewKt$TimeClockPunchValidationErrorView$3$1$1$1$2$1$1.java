package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessData;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoute;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import external.sdk.pendo.io.mozilla.javascript.Token;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockPunchValidationErrorView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1", f = "TimeClockPunchValidationErrorView.kt", i = {2}, l = {Token.YIELD_STAR, 177, ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", n = {"answer"}, nl = {Token.TEMPLATE_LITERAL_SUBST, 178, 183}, s = {"L$0"}, v = 2)
final class TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ IGeoLocationService $geoLocationService;
    final /* synthetic */ Function0<LocationAccessData> $locationAccessData;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ Function0<Unit> $onRetry;
    final /* synthetic */ MutableState<LocationAccessRoute> $route$delegate;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: compiled from: TimeClockPunchValidationErrorView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocationAccessRoute.values().length];
            try {
                iArr[LocationAccessRoute.DeviceLocationOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationAccessRoute.Prompt.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocationAccessRoute.AppSettings.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LocationAccessRoute.Retry.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1(Context context, Function0<Unit> function0, IGeoLocationService iGeoLocationService, Function0<Unit> function1, Function0<LocationAccessData> function2, MutableState<LocationAccessRoute> mutableState, Continuation<? super TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$onDismiss = function0;
        this.$geoLocationService = iGeoLocationService;
        this.$onRetry = function1;
        this.$locationAccessData = function2;
        this.$route$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1(this.$context, this.$onDismiss, this.$geoLocationService, this.$onRetry, this.$locationAccessData, this.$route$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r8 == r0) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
