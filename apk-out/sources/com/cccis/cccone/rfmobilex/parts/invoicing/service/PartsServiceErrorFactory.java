package com.cccis.cccone.rfmobilex.parts.invoicing.service;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.InvoiceScanUpsertOrFinalizeErrorCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PartsServiceErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartsServiceErrorFactory;", "", "<init>", "()V", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsServiceErrorFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<InvoiceScanUpsertOrFinalizeErrorCode> HANDLED_ERROR_CODES = CollectionsKt.listOf((Object[]) new InvoiceScanUpsertOrFinalizeErrorCode[]{InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_004, InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_006, InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_007, InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_011, InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_012, InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_013});

    /* JADX INFO: compiled from: PartsServiceErrorFactory.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\fj\u0002`\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartsServiceErrorFactory$Companion;", "", "<init>", "()V", "HANDLED_ERROR_CODES", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/InvoiceScanUpsertOrFinalizeErrorCode;", "getHANDLED_ERROR_CODES", "()Ljava/util/List;", "createInstance", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartsServiceError;", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "saveAsDraft", "", "(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<InvoiceScanUpsertOrFinalizeErrorCode> getHANDLED_ERROR_CODES() {
            return PartsServiceErrorFactory.HANDLED_ERROR_CODES;
        }

        public static /* synthetic */ Object createInstance$default(Companion companion, Exception exc, String str, Boolean bool, Continuation continuation, int i, Object obj) {
            if ((i & 4) != 0) {
                bool = null;
            }
            return companion.createInstance(exc, str, bool, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:44:0x0104  */
        /* JADX WARN: Code duplicated, block: B:47:0x010d  */
        /* JADX WARN: Code duplicated, block: B:50:0x0123  */
        /* JADX WARN: Code duplicated, block: B:55:0x0135  */
        /* JADX WARN: Code duplicated, block: B:57:0x0143  */
        /* JADX WARN: Code duplicated, block: B:58:0x0148  */
        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        /* JADX WARN: Code duplicated, block: B:95:0x0130 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:0: B:48:0x011d->B:96:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x01a6, code lost:
        
            if (r3 == r5) goto L67;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object createInstance(java.lang.Exception r22, java.lang.String r23, java.lang.Boolean r24, kotlin.coroutines.Continuation<? super com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsServiceError> r25) {
            /*
                Method dump skipped, instruction units count: 507
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsServiceErrorFactory.Companion.createInstance(java.lang.Exception, java.lang.String, java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
