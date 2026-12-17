package com.cccis.cccone.rfmobilex.workfilecommon.domainObjects;

import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$serializer;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact$$serializer;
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

/* JADX INFO: compiled from: GetContactsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/GetContactsResponse;", "", "insuranceContact", "Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "otherContacts", "", "Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "<init>", "(Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInsuranceContact", "()Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "getOtherContacts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetContactsResponse {
    private final InsuranceContact insuranceContact;
    private final List<StandardContact> otherContacts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.GetContactsResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetContactsResponse._childSerializers$_anonymous_();
        }
    })};

    /* JADX WARN: Multi-variable type inference failed */
    public GetContactsResponse() {
        this((InsuranceContact) null, (List) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StandardContact$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetContactsResponse copy$default(GetContactsResponse getContactsResponse, InsuranceContact insuranceContact, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            insuranceContact = getContactsResponse.insuranceContact;
        }
        if ((i & 2) != 0) {
            list = getContactsResponse.otherContacts;
        }
        return getContactsResponse.copy(insuranceContact, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InsuranceContact getInsuranceContact() {
        return this.insuranceContact;
    }

    public final List<StandardContact> component2() {
        return this.otherContacts;
    }

    public final GetContactsResponse copy(InsuranceContact insuranceContact, List<StandardContact> otherContacts) {
        return new GetContactsResponse(insuranceContact, otherContacts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetContactsResponse)) {
            return false;
        }
        GetContactsResponse getContactsResponse = (GetContactsResponse) other;
        return Intrinsics.areEqual(this.insuranceContact, getContactsResponse.insuranceContact) && Intrinsics.areEqual(this.otherContacts, getContactsResponse.otherContacts);
    }

    public int hashCode() {
        InsuranceContact insuranceContact = this.insuranceContact;
        int iHashCode = (insuranceContact == null ? 0 : insuranceContact.hashCode()) * 31;
        List<StandardContact> list = this.otherContacts;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetContactsResponse(insuranceContact=" + this.insuranceContact + ", otherContacts=" + this.otherContacts + ")";
    }

    /* JADX INFO: compiled from: GetContactsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/GetContactsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/GetContactsResponse;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetContactsResponse> serializer() {
            return GetContactsResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetContactsResponse(int i, InsuranceContact insuranceContact, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.insuranceContact = null;
        } else {
            this.insuranceContact = insuranceContact;
        }
        if ((i & 2) == 0) {
            this.otherContacts = null;
        } else {
            this.otherContacts = list;
        }
    }

    public GetContactsResponse(InsuranceContact insuranceContact, List<StandardContact> list) {
        this.insuranceContact = insuranceContact;
        this.otherContacts = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(GetContactsResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.insuranceContact != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, InsuranceContact$$serializer.INSTANCE, self.insuranceContact);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.otherContacts == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.otherContacts);
    }

    public /* synthetic */ GetContactsResponse(InsuranceContact insuranceContact, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : insuranceContact, (i & 2) != 0 ? null : list);
    }

    public final InsuranceContact getInsuranceContact() {
        return this.insuranceContact;
    }

    public final List<StandardContact> getOtherContacts() {
        return this.otherContacts;
    }
}
