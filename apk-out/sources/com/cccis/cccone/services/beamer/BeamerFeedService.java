package com.cccis.cccone.services.beamer;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.BeamerApiProvider;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.framework.core.common.api.Tracer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BeamerFeedService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/services/beamer/BeamerFeedService;", "Lcom/cccis/cccone/services/beamer/IBeamerFeedService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "beamerApiProvider", "Lcom/cccis/cccone/app/net/BeamerApiProvider;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/BeamerApiProvider;)V", "beamerApi", "Lcom/cccis/cccone/services/beamer/BeamerAPI;", "getNotificationsFeed", "Lcom/cccis/cccone/services/beamer/BeamerFeedResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserPermissionForBeamer", "", "permissions", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BeamerFeedService implements IBeamerFeedService {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final BeamerAPI beamerApi;

    /* JADX INFO: renamed from: com.cccis.cccone.services.beamer.BeamerFeedService$getNotificationsFeed$1, reason: invalid class name */
    /* JADX INFO: compiled from: BeamerFeedService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.beamer.BeamerFeedService", f = "BeamerFeedService.kt", i = {0}, l = {27}, m = "getNotificationsFeed", n = {"filterParam"}, nl = {26}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BeamerFeedService.this.getNotificationsFeed(this);
        }
    }

    public BeamerFeedService(AppViewModel appViewModel, BeamerApiProvider beamerApiProvider) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(beamerApiProvider, "beamerApiProvider");
        this.appViewModel = appViewModel;
        this.beamerApi = beamerApiProvider.provideBeamerApi();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.beamer.IBeamerFeedService
    public Object getNotificationsFeed(Continuation<? super BeamerFeedResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object unreadCount$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(unreadCount$default);
            String userPermissionForBeamer = getUserPermissionForBeamer(this.appViewModel.getUser().getPermissions());
            String defaultRfLicenseNumber = this.appViewModel.getDefaultRfLicenseNumber();
            Intrinsics.checkNotNullExpressionValue(defaultRfLicenseNumber, "getDefaultRfLicenseNumber(...)");
            if (defaultRfLicenseNumber.length() > 0) {
                userPermissionForBeamer = userPermissionForBeamer + ";" + this.appViewModel.getDefaultRfLicenseNumber();
            }
            String str = userPermissionForBeamer;
            BeamerAPI beamerAPI = this.beamerApi;
            int userId = (int) this.appViewModel.getUserId();
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass2.label = 1;
            unreadCount$default = BeamerAPI.getUnreadCount$default(beamerAPI, 0, userId, str, anonymousClass2, 1, null);
            if (unreadCount$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(unreadCount$default);
        }
        BeamerFeedResponse beamerFeedResponse = (BeamerFeedResponse) unreadCount$default;
        Tracer.traceInfo("beamer successful, unread-count=" + beamerFeedResponse.getCount(), new Object[0]);
        return beamerFeedResponse;
    }

    private final String getUserPermissionForBeamer(List<String> permissions) {
        if (permissions.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : permissions) {
            String str = (String) obj;
            if (StringsKt.equals(str, PermissionCodes.editWorkfiles, true) || StringsKt.equals(str, PermissionCodes.manageRepairFacilityProfile, true) || StringsKt.equals(str, PermissionCodes.manageRepairerProfile, true)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, new Function1() { // from class: com.cccis.cccone.services.beamer.BeamerFeedService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return BeamerFeedService.getUserPermissionForBeamer$lambda$1((String) obj2);
            }
        }, 30, null);
    }

    static final CharSequence getUserPermissionForBeamer$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "PERM_" + it;
    }
}
