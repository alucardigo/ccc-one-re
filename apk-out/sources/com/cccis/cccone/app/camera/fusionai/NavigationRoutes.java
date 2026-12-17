package com.cccis.cccone.app.camera.fusionai;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: NavigationRoutes.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/NavigationRoutes;", "", "<init>", "()V", "FusionAICamera", "WorkfileFusionAIPhotoViewer", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationRoutes {
    public static final int $stable = 0;
    public static final NavigationRoutes INSTANCE = new NavigationRoutes();

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/NavigationRoutes$FusionAICamera;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class FusionAICamera {
        public static final FusionAICamera INSTANCE = new FusionAICamera();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.NavigationRoutes$FusionAICamera$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationRoutes.FusionAICamera._init_$_anonymous_();
            }
        });
        public static final int $stable = 8;

        private FusionAICamera() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.cccis.cccone.app.camera.fusionai.NavigationRoutes.FusionAICamera", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<FusionAICamera> serializer() {
            return get$cachedSerializer();
        }
    }

    private NavigationRoutes() {
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/NavigationRoutes$WorkfileFusionAIPhotoViewer;", "", "workfileId", "", "modelJson", "", "<init>", "(JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkfileId", "()J", "getModelJson", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class WorkfileFusionAIPhotoViewer {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String modelJson;
        private final long workfileId;

        public static /* synthetic */ WorkfileFusionAIPhotoViewer copy$default(WorkfileFusionAIPhotoViewer workfileFusionAIPhotoViewer, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                j = workfileFusionAIPhotoViewer.workfileId;
            }
            if ((i & 2) != 0) {
                str = workfileFusionAIPhotoViewer.modelJson;
            }
            return workfileFusionAIPhotoViewer.copy(j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getWorkfileId() {
            return this.workfileId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelJson() {
            return this.modelJson;
        }

        public final WorkfileFusionAIPhotoViewer copy(long workfileId, String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            return new WorkfileFusionAIPhotoViewer(workfileId, modelJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WorkfileFusionAIPhotoViewer)) {
                return false;
            }
            WorkfileFusionAIPhotoViewer workfileFusionAIPhotoViewer = (WorkfileFusionAIPhotoViewer) other;
            return this.workfileId == workfileFusionAIPhotoViewer.workfileId && Intrinsics.areEqual(this.modelJson, workfileFusionAIPhotoViewer.modelJson);
        }

        public int hashCode() {
            return (Long.hashCode(this.workfileId) * 31) + this.modelJson.hashCode();
        }

        public String toString() {
            return "WorkfileFusionAIPhotoViewer(workfileId=" + this.workfileId + ", modelJson=" + this.modelJson + ")";
        }

        /* JADX INFO: compiled from: NavigationRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/NavigationRoutes$WorkfileFusionAIPhotoViewer$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/app/camera/fusionai/NavigationRoutes$WorkfileFusionAIPhotoViewer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<WorkfileFusionAIPhotoViewer> serializer() {
                return NavigationRoutes$WorkfileFusionAIPhotoViewer$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ WorkfileFusionAIPhotoViewer(int i, long j, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, NavigationRoutes$WorkfileFusionAIPhotoViewer$$serializer.INSTANCE.getDescriptor());
            }
            this.workfileId = j;
            this.modelJson = str;
        }

        public WorkfileFusionAIPhotoViewer(long j, String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            this.workfileId = j;
            this.modelJson = modelJson;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$androidApp(WorkfileFusionAIPhotoViewer self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.workfileId);
            output.encodeStringElement(serialDesc, 1, self.modelJson);
        }

        public final long getWorkfileId() {
            return this.workfileId;
        }

        public final String getModelJson() {
            return this.modelJson;
        }
    }
}
