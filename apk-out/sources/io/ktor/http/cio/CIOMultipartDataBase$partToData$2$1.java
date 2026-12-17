package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CIOMultipartDataBase.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class CIOMultipartDataBase$partToData$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    CIOMultipartDataBase$partToData$2$1(Object obj) {
        super(0, obj, MultipartEvent.MultipartPart.class, "release", "release()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MultipartEvent.MultipartPart) this.receiver).release();
    }
}
