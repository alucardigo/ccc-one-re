package com.cccis.cccone.views.settings.items;

import android.content.Context;
import android.widget.CompoundButton;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.views.settings.items.base.BooleanSettingItem;
import com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.koin.core.context.GlobalContext;

/* JADX INFO: compiled from: TimeCardMockDataSettingItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0014J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/settings/items/TimeCardMockDataSettingItem;", "Lcom/cccis/cccone/views/settings/items/base/BooleanSettingItem;", "context", "Landroid/content/Context;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "refreshJob", "Lkotlinx/coroutines/Job;", "getSettingKey", "", "onCheckedChanged", "", "compoundButton", "Landroid/widget/CompoundButton;", "isChecked", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeCardMockDataSettingItem extends BooleanSettingItem {
    public static final int $stable = 8;
    private Job refreshJob;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public TimeCardMockDataSettingItem(@ForActivity Context context, UserSettingsService userSettingsService) {
        super(context, userSettingsService, "Time Card Mock Data", "Use mock data for time card");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected String getSettingKey() {
        return SettingKeys.User.UseMockTimeCardData;
    }

    @Override // com.cccis.cccone.views.settings.items.base.BooleanSettingItem
    protected void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
        Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
        super.onCheckedChanged(compoundButton, isChecked);
        Job job = this.refreshJob;
        if (job != null) {
            Job.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.refreshJob = BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.settings.items.TimeCardMockDataSettingItem$onCheckedChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeCardMockDataSettingItem.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.settings.items.TimeCardMockDataSettingItem$onCheckedChanged$1", f = "TimeCardMockDataSettingItem.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, nl = {42}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (TimeClockHomeCardViewModel.refreshTimeClockData$default((TimeClockHomeCardViewModel) GlobalContext.INSTANCE.get().getScopeRegistry().getRootScope().get(Reflection.getOrCreateKotlinClass(TimeClockHomeCardViewModel.class), null, null), false, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                TracerKt.getTracerX().traceError("Unable to refresh time clock data after mock-data toggle", KMPErrorFactory.INSTANCE.createError(e2));
            }
            return Unit.INSTANCE;
        }
    }
}
