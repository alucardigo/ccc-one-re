package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLMDisplayComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006+"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;", "", "conditionComponent", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;", "displayFlag", "", "parentConditionComponent", "childConditionComponents", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getConditionComponent", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;", "getDisplayFlag", "()Ljava/lang/String;", "getParentConditionComponent", "getChildConditionComponents", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLMDisplayComponent {
    private final List<ECACategoryVO> childConditionComponents;
    private final ECACategoryVO conditionComponent;
    private final String displayFlag;
    private final ECACategoryVO parentConditionComponent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLMDisplayComponent$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLMDisplayComponent._childSerializers$_anonymous_();
        }
    })};

    public TLMDisplayComponent() {
        this((ECACategoryVO) null, (String) null, (ECACategoryVO) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ECACategoryVO$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TLMDisplayComponent copy$default(TLMDisplayComponent tLMDisplayComponent, ECACategoryVO eCACategoryVO, String str, ECACategoryVO eCACategoryVO2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            eCACategoryVO = tLMDisplayComponent.conditionComponent;
        }
        if ((i & 2) != 0) {
            str = tLMDisplayComponent.displayFlag;
        }
        if ((i & 4) != 0) {
            eCACategoryVO2 = tLMDisplayComponent.parentConditionComponent;
        }
        if ((i & 8) != 0) {
            list = tLMDisplayComponent.childConditionComponents;
        }
        return tLMDisplayComponent.copy(eCACategoryVO, str, eCACategoryVO2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ECACategoryVO getConditionComponent() {
        return this.conditionComponent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayFlag() {
        return this.displayFlag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ECACategoryVO getParentConditionComponent() {
        return this.parentConditionComponent;
    }

    public final List<ECACategoryVO> component4() {
        return this.childConditionComponents;
    }

    public final TLMDisplayComponent copy(ECACategoryVO conditionComponent, String displayFlag, ECACategoryVO parentConditionComponent, List<ECACategoryVO> childConditionComponents) {
        return new TLMDisplayComponent(conditionComponent, displayFlag, parentConditionComponent, childConditionComponents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLMDisplayComponent)) {
            return false;
        }
        TLMDisplayComponent tLMDisplayComponent = (TLMDisplayComponent) other;
        return Intrinsics.areEqual(this.conditionComponent, tLMDisplayComponent.conditionComponent) && Intrinsics.areEqual(this.displayFlag, tLMDisplayComponent.displayFlag) && Intrinsics.areEqual(this.parentConditionComponent, tLMDisplayComponent.parentConditionComponent) && Intrinsics.areEqual(this.childConditionComponents, tLMDisplayComponent.childConditionComponents);
    }

    public int hashCode() {
        ECACategoryVO eCACategoryVO = this.conditionComponent;
        int iHashCode = (eCACategoryVO == null ? 0 : eCACategoryVO.hashCode()) * 31;
        String str = this.displayFlag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ECACategoryVO eCACategoryVO2 = this.parentConditionComponent;
        int iHashCode3 = (iHashCode2 + (eCACategoryVO2 == null ? 0 : eCACategoryVO2.hashCode())) * 31;
        List<ECACategoryVO> list = this.childConditionComponents;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TLMDisplayComponent(conditionComponent=" + this.conditionComponent + ", displayFlag=" + this.displayFlag + ", parentConditionComponent=" + this.parentConditionComponent + ", childConditionComponents=" + this.childConditionComponents + ")";
    }

    /* JADX INFO: compiled from: TLMDisplayComponent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLMDisplayComponent> serializer() {
            return TLMDisplayComponent$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TLMDisplayComponent(int i, ECACategoryVO eCACategoryVO, String str, ECACategoryVO eCACategoryVO2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.conditionComponent = null;
        } else {
            this.conditionComponent = eCACategoryVO;
        }
        if ((i & 2) == 0) {
            this.displayFlag = null;
        } else {
            this.displayFlag = str;
        }
        if ((i & 4) == 0) {
            this.parentConditionComponent = null;
        } else {
            this.parentConditionComponent = eCACategoryVO2;
        }
        if ((i & 8) == 0) {
            this.childConditionComponents = null;
        } else {
            this.childConditionComponents = list;
        }
    }

    public TLMDisplayComponent(ECACategoryVO eCACategoryVO, String str, ECACategoryVO eCACategoryVO2, List<ECACategoryVO> list) {
        this.conditionComponent = eCACategoryVO;
        this.displayFlag = str;
        this.parentConditionComponent = eCACategoryVO2;
        this.childConditionComponents = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLMDisplayComponent self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.conditionComponent != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, ECACategoryVO$$serializer.INSTANCE, self.conditionComponent);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.displayFlag != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.displayFlag);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.parentConditionComponent != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, ECACategoryVO$$serializer.INSTANCE, self.parentConditionComponent);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.childConditionComponents == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.childConditionComponents);
    }

    public /* synthetic */ TLMDisplayComponent(ECACategoryVO eCACategoryVO, String str, ECACategoryVO eCACategoryVO2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : eCACategoryVO, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : eCACategoryVO2, (i & 8) != 0 ? null : list);
    }

    public final ECACategoryVO getConditionComponent() {
        return this.conditionComponent;
    }

    public final String getDisplayFlag() {
        return this.displayFlag;
    }

    public final ECACategoryVO getParentConditionComponent() {
        return this.parentConditionComponent;
    }

    public final List<ECACategoryVO> getChildConditionComponents() {
        return this.childConditionComponents;
    }
}
