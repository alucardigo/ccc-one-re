package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TLValuationNavRoutes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes;", "", "<init>", "()V", "RequestView", "InsuranceView", "ValuationDetailsView", "VehicleConditionView", "VehicleConditionDetailView", "RefurbishmentsView", "RefurbishmentsDetailView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationRoutes {
    public static final int $stable = 0;
    public static final NavigationRoutes INSTANCE = new NavigationRoutes();

    private NavigationRoutes() {
    }

    /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$RequestView;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class RequestView {
        public static final RequestView INSTANCE = new RequestView();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes$RequestView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationRoutes.RequestView._init_$_anonymous_();
            }
        });
        public static final int $stable = 8;

        private RequestView() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes.RequestView", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<RequestView> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$InsuranceView;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class InsuranceView {
        public static final InsuranceView INSTANCE = new InsuranceView();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes$InsuranceView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationRoutes.InsuranceView._init_$_anonymous_();
            }
        });
        public static final int $stable = 8;

        private InsuranceView() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes.InsuranceView", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<InsuranceView> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$ValuationDetailsView;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class ValuationDetailsView {
        public static final ValuationDetailsView INSTANCE = new ValuationDetailsView();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes$ValuationDetailsView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationRoutes.ValuationDetailsView._init_$_anonymous_();
            }
        });
        public static final int $stable = 8;

        private ValuationDetailsView() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes.ValuationDetailsView", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<ValuationDetailsView> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$VehicleConditionView;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class VehicleConditionView {
        public static final VehicleConditionView INSTANCE = new VehicleConditionView();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes$VehicleConditionView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationRoutes.VehicleConditionView._init_$_anonymous_();
            }
        });
        public static final int $stable = 8;

        private VehicleConditionView() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes.VehicleConditionView", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<VehicleConditionView> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ%\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$VehicleConditionDetailView;", "", "modelJson", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelJson", "()Ljava/lang/String;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class VehicleConditionDetailView {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String modelJson;

        /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$VehicleConditionDetailView$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$VehicleConditionDetailView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<VehicleConditionDetailView> serializer() {
                return NavigationRoutes$VehicleConditionDetailView$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ VehicleConditionDetailView(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, NavigationRoutes$VehicleConditionDetailView$$serializer.INSTANCE.getDescriptor());
            }
            this.modelJson = str;
        }

        public VehicleConditionDetailView(String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            this.modelJson = modelJson;
        }

        public final String getModelJson() {
            return this.modelJson;
        }
    }

    /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$RefurbishmentsView;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class RefurbishmentsView {
        public static final RefurbishmentsView INSTANCE = new RefurbishmentsView();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes$RefurbishmentsView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationRoutes.RefurbishmentsView._init_$_anonymous_();
            }
        });
        public static final int $stable = 8;

        private RefurbishmentsView() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.cccis.cccone.views.workFile.areas.tlValuation.request.NavigationRoutes.RefurbishmentsView", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<RefurbishmentsView> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ%\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$RefurbishmentsDetailView;", "", "modelJson", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelJson", "()Ljava/lang/String;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class RefurbishmentsDetailView {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String modelJson;

        /* JADX INFO: compiled from: TLValuationNavRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$RefurbishmentsDetailView$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/NavigationRoutes$RefurbishmentsDetailView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<RefurbishmentsDetailView> serializer() {
                return NavigationRoutes$RefurbishmentsDetailView$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ RefurbishmentsDetailView(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, NavigationRoutes$RefurbishmentsDetailView$$serializer.INSTANCE.getDescriptor());
            }
            this.modelJson = str;
        }

        public RefurbishmentsDetailView(String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            this.modelJson = modelJson;
        }

        public final String getModelJson() {
            return this.modelJson;
        }
    }
}
