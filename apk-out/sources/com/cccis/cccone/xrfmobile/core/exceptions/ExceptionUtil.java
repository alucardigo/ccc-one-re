package com.cccis.cccone.xrfmobile.core.exceptions;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ExceptionUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/exceptions/ExceptionUtil;", "", "<init>", "()V", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ExceptionUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ExceptionUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tJ\u001a\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/exceptions/ExceptionUtil$Companion;", "", "<init>", "()V", "unwrappedExceptionIsType", "", "rootError", "", "unwrapToType", "Lkotlin/reflect/KClass;", "unwrapExceptionToTypes", "isCancellationError", "throwable", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean unwrappedExceptionIsType(Throwable rootError, KClass<?> unwrapToType) {
            Intrinsics.checkNotNullParameter(rootError, "rootError");
            Intrinsics.checkNotNullParameter(unwrapToType, "unwrapToType");
            return unwrapToType.isInstance(unwrapExceptionToTypes(rootError, unwrapToType));
        }

        public final Throwable unwrapExceptionToTypes(Throwable rootError, KClass<?> unwrapToType) {
            Intrinsics.checkNotNullParameter(rootError, "rootError");
            Intrinsics.checkNotNullParameter(unwrapToType, "unwrapToType");
            for (Throwable cause = rootError; cause != null; cause = cause.getCause()) {
                if (unwrapToType.isInstance(cause)) {
                    return cause;
                }
            }
            return rootError;
        }

        public final boolean isCancellationError(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return unwrapExceptionToTypes(throwable, Reflection.getOrCreateKotlinClass(CancellationException.class)) instanceof CancellationException;
        }
    }
}
