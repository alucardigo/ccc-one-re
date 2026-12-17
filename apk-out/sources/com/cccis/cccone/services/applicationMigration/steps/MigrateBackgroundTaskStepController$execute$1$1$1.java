package com.cccis.cccone.services.applicationMigration.steps;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MigrateBackgroundTaskStepController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController$execute$1$1$1", f = "MigrateBackgroundTaskStepController.kt", i = {0, 0, 1, 1}, l = {59, 64}, m = "invokeSuspend", n = {"fullSize", "$i$a$-also-MigrateBackgroundTaskStepController$execute$1$1$1$2", "thumbnail", "$i$a$-also-MigrateBackgroundTaskStepController$execute$1$1$1$4"}, nl = {60, 65}, s = {"L$1", "I$0", "L$1", "I$0"}, v = 2)
final class MigrateBackgroundTaskStepController$execute$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $guid;
    final /* synthetic */ com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask $uploadTask;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MigrateBackgroundTaskStepController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MigrateBackgroundTaskStepController$execute$1$1$1(MigrateBackgroundTaskStepController migrateBackgroundTaskStepController, String str, com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask attachmentUploadBackgroundTask, Continuation<? super MigrateBackgroundTaskStepController$execute$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = migrateBackgroundTaskStepController;
        this.$guid = str;
        this.$uploadTask = attachmentUploadBackgroundTask;
    }

    static final String invokeSuspend$lambda$0(String str) {
        return str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MigrateBackgroundTaskStepController$execute$1$1$1(this.this$0, this.$guid, this.$uploadTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MigrateBackgroundTaskStepController$execute$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007b  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0095, code lost:
    
        if (r6.cacheBitmapAsync(r7, r8, true, true, r11) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 0
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L32
            if (r1 == r5) goto L26
            if (r1 != r3) goto L1e
            java.lang.Object r0 = r13.L$1
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            java.lang.Object r0 = r13.L$0
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            kotlin.ResultKt.throwOnFailure(r14)
            r11 = r13
            goto L98
        L1e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L26:
            java.lang.Object r1 = r13.L$1
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            java.lang.Object r1 = r13.L$0
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L67
        L32:
            kotlin.ResultKt.throwOnFailure(r14)
            com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController r14 = r13.this$0
            com.cccis.cccone.services.attachment.AttachmentService r14 = com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController.access$getAttachmentService$p(r14)
            java.lang.String r1 = r13.$guid
            com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController$execute$1$1$1$$ExternalSyntheticLambda0 r6 = new com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController$execute$1$1$1$$ExternalSyntheticLambda0
            r6.<init>()
            android.graphics.Bitmap r8 = r14.getCachedBitmap(r1, r4, r6, r2)
            if (r8 == 0) goto L67
            com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController r14 = r13.this$0
            java.lang.String r9 = r13.$guid
            com.cccis.cccone.services.attachment.AttachmentService r7 = com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController.access$getAttachmentService$p(r14)
            r13.L$0 = r8
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r13.L$1 = r14
            r13.I$0 = r4
            r13.label = r5
            r10 = 0
            r11 = 1
            r12 = r13
            java.lang.Object r13 = r7.cacheBitmapAsync(r8, r9, r10, r11, r12)
            r11 = r12
            if (r13 != r0) goto L68
            goto L97
        L67:
            r11 = r13
        L68:
            com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController r13 = r11.this$0
            com.cccis.cccone.services.attachment.AttachmentService r13 = com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController.access$getAttachmentService$p(r13)
            java.lang.String r14 = r11.$guid
            com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController$execute$1$1$1$$ExternalSyntheticLambda1 r1 = new com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController$execute$1$1$1$$ExternalSyntheticLambda1
            r1.<init>()
            android.graphics.Bitmap r7 = r13.getCachedBitmap(r14, r5, r1, r2)
            if (r7 == 0) goto L98
            com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController r13 = r11.this$0
            java.lang.String r8 = r11.$guid
            com.cccis.cccone.services.attachment.AttachmentService r6 = com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController.access$getAttachmentService$p(r13)
            r11.L$0 = r7
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r11.L$1 = r13
            r11.I$0 = r4
            r11.label = r3
            r9 = 1
            r10 = 1
            java.lang.Object r13 = r6.cacheBitmapAsync(r7, r8, r9, r10, r11)
            if (r13 != r0) goto L98
        L97:
            return r0
        L98:
            com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController r13 = r11.this$0
            com.cccis.core.android.tasks.IBackgroundTaskService r13 = com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController.access$getBackgroundTaskService(r13)
            com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask r14 = r11.$uploadTask
            com.cccis.core.android.tasks.BackgroundTask r14 = (com.cccis.core.android.tasks.BackgroundTask) r14
            r13.submitTask(r14)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.applicationMigration.steps.MigrateBackgroundTaskStepController$execute$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final String invokeSuspend$lambda$2(String str) {
        return str + "tn";
    }
}
