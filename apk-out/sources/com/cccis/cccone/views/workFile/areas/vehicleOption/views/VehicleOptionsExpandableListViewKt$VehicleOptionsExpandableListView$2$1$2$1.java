package com.cccis.cccone.views.workFile.areas.vehicleOption.views;

import android.content.Context;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VehicleOptionsExpandableListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1 implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ LoadingViewController $loadingDialog;
    final /* synthetic */ Function2<Exception, String, Unit> $onError;
    final /* synthetic */ WorkfileVehicleOptionsViewModel $vm;

    /* JADX WARN: Multi-variable type inference failed */
    VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1(CoroutineScope coroutineScope, LoadingViewController loadingViewController, WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, Context context, Function2<? super Exception, ? super String, Unit> function2) {
        this.$coroutineScope = coroutineScope;
        this.$loadingDialog = loadingViewController;
        this.$vm = workfileVehicleOptionsViewModel;
        this.$context = context;
        this.$onError = function2;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleOptionsExpandableListView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1$1", f = "VehicleOptionsExpandableListView.kt", i = {}, l = {130, 150, 150, 150}, m = "invokeSuspend", n = {}, nl = {131, 151, 151, 152}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ LoadingViewController $loadingDialog;
        final /* synthetic */ Function2<Exception, String, Unit> $onError;
        final /* synthetic */ WorkfileVehicleOptionsViewModel $vm;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(LoadingViewController loadingViewController, WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, Context context, Function2<? super Exception, ? super String, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = loadingViewController;
            this.$vm = workfileVehicleOptionsViewModel;
            this.$context = context;
            this.$onError = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.$vm, this.$context, this.$onError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
        
            if (r9.$loadingDialog.hideAsync(r9) == r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00aa, code lost:
        
            if (r9.$loadingDialog.hideAsync(r9) == r0) goto L38;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L33
                if (r1 == r5) goto L2a
                if (r1 == r4) goto L25
                if (r1 == r3) goto L25
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1c:
                java.lang.Object r9 = r9.L$0
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lc1
            L25:
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lad
            L2a:
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                goto L4d
            L2e:
                r10 = move-exception
                goto Lb0
            L31:
                r10 = move-exception
                goto L98
            L33:
                kotlin.ResultKt.throwOnFailure(r10)
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r10 = r9.$loadingDialog
                r10.show()
                com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel r10 = r9.$vm     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VERViewModel r10 = r10.getVerViewModel()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                r1 = r9
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                r9.label = r5     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                java.lang.Object r10 = r10.getPDFData(r1)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                if (r10 != r0) goto L4d
                goto Lbf
            L4d:
                java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel r1 = r9.$vm
                if (r10 == 0) goto L85
                java.lang.String r10 = "has_buildsheet"
                r1.trackEventVerClicked(r10)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                android.content.Context r10 = r9.$context     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                android.app.Activity r10 = (android.app.Activity) r10     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                android.content.Context r5 = r9.$context     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                java.lang.Class<com.cccis.cccone.views.workFile.areas.vehicleOption.pdf.VehicleEquipmentReportActivity> r6 = com.cccis.cccone.views.workFile.areas.vehicleOption.pdf.VehicleEquipmentReportActivity.class
                r1.<init>(r5, r6)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel r5 = r9.$vm     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                java.lang.String r6 = "WORKFILE_ID"
                long r7 = r5.getWorkFileID()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                r1.putExtra(r6, r7)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                java.lang.String r6 = "PDFCacheKey"
                com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VERViewModel r5 = r5.getVerViewModel()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                java.lang.String r5 = r5.getPdfCacheKey()     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                r1.putExtra(r6, r5)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                r10.startActivity(r1)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
                goto L8a
            L85:
                java.lang.String r10 = "no_buildsheet"
                r1.trackEventVerClicked(r10)     // Catch: java.lang.Throwable -> L2e java.lang.Exception -> L31
            L8a:
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r10 = r9.$loadingDialog
                r1 = r9
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r9.label = r4
                java.lang.Object r9 = r10.hideAsync(r1)
                if (r9 != r0) goto Lad
                goto Lbf
            L98:
                kotlin.jvm.functions.Function2<java.lang.Exception, java.lang.String, kotlin.Unit> r1 = r9.$onError     // Catch: java.lang.Throwable -> L2e
                java.lang.String r4 = "An error occurred downloading report"
                r1.invoke(r10, r4)     // Catch: java.lang.Throwable -> L2e
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r10 = r9.$loadingDialog
                r1 = r9
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r9.label = r3
                java.lang.Object r9 = r10.hideAsync(r1)
                if (r9 != r0) goto Lad
                goto Lbf
            Lad:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            Lb0:
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r1 = r9.$loadingDialog
                r3 = r9
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r9.L$0 = r10
                r9.label = r2
                java.lang.Object r9 = r1.hideAsync(r3)
                if (r9 != r0) goto Lc0
            Lbf:
                return r0
            Lc0:
                r9 = r10
            Lc1:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        BuildersKt__Builders_commonKt.launch$default(this.$coroutineScope, null, null, new AnonymousClass1(this.$loadingDialog, this.$vm, this.$context, this.$onError, null), 3, null);
    }
}
