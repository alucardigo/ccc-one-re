package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail;

import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: VehicleConditionDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;IB)V", "getRawValue", "()Ljava/lang/Byte;", "Rating0", "Rating1", "Rating2", "Rating3", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum VehicleConditionRating implements RawRepresentable<Byte> {
    Rating0((byte) 0),
    Rating1((byte) 1),
    Rating2((byte) 2),
    Rating3((byte) 3);

    private final byte rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRating$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehicleConditionRating._init_$_anonymous_();
        }
    });

    public static EnumEntries<VehicleConditionRating> getEntries() {
        return $ENTRIES;
    }

    VehicleConditionRating(byte b) {
        this.rawValue = b;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Byte getRawValue() {
        return Byte.valueOf(this.rawValue);
    }

    /* JADX INFO: compiled from: VehicleConditionDetailModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\b\u0010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "value", "", "fromRawValue$tlvaluation", "(Ljava/lang/Byte;)Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) VehicleConditionRating.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<VehicleConditionRating> serializer() {
            return get$cachedSerializer();
        }

        public final VehicleConditionRating fromRawValue$tlvaluation(Byte value) {
            VehicleConditionRating next;
            Iterator<VehicleConditionRating> it = VehicleConditionRating.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                VehicleConditionRating vehicleConditionRating = next;
                if (value != null && vehicleConditionRating.getRawValue().byteValue() == value.byteValue()) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRating", values());
    }
}
