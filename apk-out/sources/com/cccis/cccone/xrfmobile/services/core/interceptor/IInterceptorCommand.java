package com.cccis.cccone.xrfmobile.services.core.interceptor;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: InterceptorCommands.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\t\n\u000b\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;", "", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "Companion", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptConnectedCommand;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptDisconnectedCommand;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptRequestCommand;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptResponseCommand;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public interface IInterceptorCommand {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getName();

    void setName(String str);

    /* JADX INFO: compiled from: InterceptorCommands.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final KSerializer<IInterceptorCommand> serializer() {
            return new SealedClassSerializer("com.cccis.cccone.xrfmobile.services.core.interceptor.IInterceptorCommand", Reflection.getOrCreateKotlinClass(IInterceptorCommand.class), new KClass[]{Reflection.getOrCreateKotlinClass(InterceptConnectedCommand.class), Reflection.getOrCreateKotlinClass(InterceptDisconnectedCommand.class), Reflection.getOrCreateKotlinClass(InterceptRequestCommand.class), Reflection.getOrCreateKotlinClass(InterceptResponseCommand.class)}, new KSerializer[]{InterceptConnectedCommand$$serializer.INSTANCE, InterceptDisconnectedCommand$$serializer.INSTANCE, InterceptRequestCommand$$serializer.INSTANCE, InterceptResponseCommand$$serializer.INSTANCE}, new Annotation[0]);
        }
    }
}
