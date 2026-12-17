package com.cccis.cccone.p002domainobjects.jumpstart;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartBeginResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J?\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "", "universalKeys", "", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntry;", "predictions", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;", "settings", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartSettings;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getUniversalKeys", "()Ljava/util/List;", "getPredictions", "getSettings", "toDto", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponseDto;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JumpStartBeginResponse {
    private final List<UniversalKeyPrediction> predictions;
    private final List<JumpStartSettings> settings;
    private final List<UniversalKeyEntry> universalKeys;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JumpStartBeginResponse copy$default(JumpStartBeginResponse jumpStartBeginResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = jumpStartBeginResponse.universalKeys;
        }
        if ((i & 2) != 0) {
            list2 = jumpStartBeginResponse.predictions;
        }
        if ((i & 4) != 0) {
            list3 = jumpStartBeginResponse.settings;
        }
        return jumpStartBeginResponse.copy(list, list2, list3);
    }

    public final List<UniversalKeyEntry> component1() {
        return this.universalKeys;
    }

    public final List<UniversalKeyPrediction> component2() {
        return this.predictions;
    }

    public final List<JumpStartSettings> component3() {
        return this.settings;
    }

    public final JumpStartBeginResponse copy(List<UniversalKeyEntry> universalKeys, List<UniversalKeyPrediction> predictions, List<JumpStartSettings> settings) {
        return new JumpStartBeginResponse(universalKeys, predictions, settings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JumpStartBeginResponse)) {
            return false;
        }
        JumpStartBeginResponse jumpStartBeginResponse = (JumpStartBeginResponse) other;
        return Intrinsics.areEqual(this.universalKeys, jumpStartBeginResponse.universalKeys) && Intrinsics.areEqual(this.predictions, jumpStartBeginResponse.predictions) && Intrinsics.areEqual(this.settings, jumpStartBeginResponse.settings);
    }

    public int hashCode() {
        List<UniversalKeyEntry> list = this.universalKeys;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<UniversalKeyPrediction> list2 = this.predictions;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<JumpStartSettings> list3 = this.settings;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "JumpStartBeginResponse(universalKeys=" + this.universalKeys + ", predictions=" + this.predictions + ", settings=" + this.settings + ")";
    }

    public JumpStartBeginResponse(List<UniversalKeyEntry> list, List<UniversalKeyPrediction> list2, List<JumpStartSettings> list3) {
        this.universalKeys = list;
        this.predictions = list2;
        this.settings = list3;
    }

    public final List<UniversalKeyEntry> getUniversalKeys() {
        return this.universalKeys;
    }

    public final List<UniversalKeyPrediction> getPredictions() {
        return this.predictions;
    }

    public final List<JumpStartSettings> getSettings() {
        return this.settings;
    }

    public final JumpStartBeginResponseDto toDto() {
        return new JumpStartBeginResponseDto(this);
    }
}
