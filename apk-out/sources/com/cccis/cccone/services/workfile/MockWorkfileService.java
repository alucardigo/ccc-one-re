package com.cccis.cccone.services.workfile;

import android.content.res.AssetManager;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.OpportunityCreateRequest;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException;
import com.cccis.framework.core.common.io.IOUtil;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: MockWorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bH\u0096@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0096@¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/cccis/cccone/services/workfile/MockWorkfileService;", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "assetManager", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "downloadWorkfileAsync", "", "workfileId", "", "mruCacheItemBuilder", "Lcom/cccis/framework/core/common/objectmodel/Function1;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lcom/cccis/cccone/services/workfile/WorkfileMetaData;", "(JLcom/cccis/framework/core/common/objectmodel/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOpportunityAsync", "request", "Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;", "vinCaptureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "(Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;Lcom/cccis/framework/barcodeScanner/VinCaptureMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorkFileAsync", "workfile", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWorkfileToMruAsync", "", "getEstimateAsync", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartsAsync", "getWorkOrdersAsync", "getWorkOrderDetailsAsync", "laborAssignmentId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockWorkfileService implements IWorkfileService {
    public static final int $stable = 8;
    private final AssetManager assetManager;

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.MockWorkfileService$getEstimateAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: MockWorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.MockWorkfileService", f = "MockWorkfileService.kt", i = {0}, l = {32}, m = "getEstimateAsync", n = {"workfileId"}, nl = {33}, s = {"J$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockWorkfileService.this.getEstimateAsync(0L, this);
        }
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object downloadWorkfileAsync(long j, Function1<WorkFile, WorkfileMetaData> function1, Continuation continuation) {
        return null;
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object updateWorkFileAsync(WorkFile workFile, Continuation continuation) {
        return null;
    }

    @Inject
    public MockWorkfileService(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.assetManager = assetManager;
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object createOpportunityAsync(OpportunityCreateRequest opportunityCreateRequest, VinCaptureMode vinCaptureMode, Continuation<?> continuation) {
        throw new NotImplementedError(null, 1, null);
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object saveWorkfileToMruAsync(WorkFile workFile, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getEstimateAsync(long j, Continuation<? super EstimateResult> continuation) throws IOException {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 1;
            if (DelayKt.delay(2000L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = anonymousClass1.J$0;
            ResultKt.throwOnFailure(obj);
        }
        InputStream inputStreamOpen = this.assetManager.open("estimate-frontend.json");
        try {
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStreamOpen);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str = new String(bytesFromStream, charsetDefaultCharset);
            if (str.length() > 0) {
                try {
                    Object objDeserialize = new JsonSerializer().deserialize(str, (Class<Object>) Estimate.class);
                    Intrinsics.checkNotNull(objDeserialize);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return new EstimateResult((Estimate) objDeserialize, null, 2, null);
                } catch (JsonSyntaxException e) {
                    throw new CCCJsonDeserializationException(str, Estimate.class, e);
                }
            }
            throw new Exception("Unable to read estimate json");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getPartsAsync(long j, Continuation<?> continuation) {
        throw new NotImplementedError(null, 1, null);
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getWorkOrdersAsync(long j, Continuation<?> continuation) {
        throw new NotImplementedError(null, 1, null);
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getWorkOrderDetailsAsync(long j, long j2, Continuation<?> continuation) {
        throw new NotImplementedError(null, 1, null);
    }
}
