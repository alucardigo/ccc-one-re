package com.cccis.cccone.domainObjects.eaas.contact;

import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: StandardContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bV\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u0080\u00012\u00020\u0001:\u0003\u007f\u0080\u0001Bë\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001d\u0010\u001eBÛ\u0001\b\u0010\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\u001d\u0010\"J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010`\u001a\u00020\u0007HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010MJ\u000b\u0010n\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0010\u0010o\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010VJ\u0010\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010MJò\u0001\u0010q\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010rJ\u0014\u0010s\u001a\u00020\u00072\b\u0010t\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010u\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010v\u001a\u00020\tHÖ\u0081\u0004J%\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020\u00002\u0006\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020}H\u0001¢\u0006\u0002\b~R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010+\"\u0004\b,\u0010-R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R\u001c\u0010\f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\u001c\u0010\r\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010/\"\u0004\b;\u00101R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010/\"\u0004\b=\u00101R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010C\"\u0004\bK\u0010ER\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010P\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010Y\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010P\u001a\u0004\bZ\u0010M\"\u0004\b[\u0010OR\u0013\u0010\\\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b]\u0010/¨\u0006\u0081\u0001"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "", "id", "", "contactType", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactType;", "isPreferred", "", "clientId", "", "companyName", "firstName", "lastName", "salutation", "email", "note", "addresses", "", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;", "primaryPhoneNumber", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;", "alternatePhoneNumber1", "alternatePhoneNumber2", "alternatePhoneNumber3", "callPlanId", "commPreferenceType", "Lcom/cccis/cccone/domainObjects/eaas/contact/CommPreferenceType;", "consentNewlyGivenForTextMessages", "commPreferencePhoneIndex", "<init>", "(ILcom/cccis/cccone/domainObjects/eaas/contact/ContactType;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/eaas/contact/CommPreferenceType;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/cccis/cccone/domainObjects/eaas/contact/ContactType;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/eaas/contact/CommPreferenceType;Ljava/lang/Boolean;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "setId", "(I)V", "getContactType", "()Lcom/cccis/cccone/domainObjects/eaas/contact/ContactType;", "setContactType", "(Lcom/cccis/cccone/domainObjects/eaas/contact/ContactType;)V", "()Z", "setPreferred", "(Z)V", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "getCompanyName", "setCompanyName", "getFirstName", "setFirstName", "getLastName", "setLastName", "getSalutation", "setSalutation", "getEmail", "setEmail", "getNote", "setNote", "getAddresses", "()Ljava/util/List;", "setAddresses", "(Ljava/util/List;)V", "getPrimaryPhoneNumber", "()Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;", "setPrimaryPhoneNumber", "(Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;)V", "getAlternatePhoneNumber1", "setAlternatePhoneNumber1", "getAlternatePhoneNumber2", "setAlternatePhoneNumber2", "getAlternatePhoneNumber3", "setAlternatePhoneNumber3", "getCallPlanId", "()Ljava/lang/Integer;", "setCallPlanId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCommPreferenceType", "()Lcom/cccis/cccone/domainObjects/eaas/contact/CommPreferenceType;", "setCommPreferenceType", "(Lcom/cccis/cccone/domainObjects/eaas/contact/CommPreferenceType;)V", "getConsentNewlyGivenForTextMessages", "()Ljava/lang/Boolean;", "setConsentNewlyGivenForTextMessages", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getCommPreferencePhoneIndex", "setCommPreferencePhoneIndex", "displayName", "getDisplayName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(ILcom/cccis/cccone/domainObjects/eaas/contact/ContactType;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/eaas/contact/CommPreferenceType;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class StandardContact {
    private List<ContactAddress> addresses;
    private ContactPhoneInformation alternatePhoneNumber1;
    private ContactPhoneInformation alternatePhoneNumber2;
    private ContactPhoneInformation alternatePhoneNumber3;
    private Integer callPlanId;
    private String clientId;
    private Integer commPreferencePhoneIndex;
    private CommPreferenceType commPreferenceType;
    private String companyName;
    private Boolean consentNewlyGivenForTextMessages;
    private ContactType contactType;
    private String email;
    private String firstName;
    private int id;
    private boolean isPreferred;
    private String lastName;
    private String note;
    private ContactPhoneInformation primaryPhoneNumber;
    private String salutation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.StandardContact$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StandardContact._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.StandardContact$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StandardContact._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.StandardContact$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StandardContact._childSerializers$_anonymous_$1();
        }
    }), null, null};

    public StandardContact() {
        this(0, (ContactType) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (ContactPhoneInformation) null, (ContactPhoneInformation) null, (ContactPhoneInformation) null, (ContactPhoneInformation) null, (Integer) null, (CommPreferenceType) null, (Boolean) null, (Integer) null, 524287, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ContactType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(ContactAddress$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return CommPreferenceType.INSTANCE.serializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StandardContact copy$default(StandardContact standardContact, int i, ContactType contactType, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactPhoneInformation contactPhoneInformation3, ContactPhoneInformation contactPhoneInformation4, Integer num, CommPreferenceType commPreferenceType, Boolean bool, Integer num2, int i2, Object obj) {
        Integer num3;
        Boolean bool2;
        int i3 = (i2 & 1) != 0 ? standardContact.id : i;
        ContactType contactType2 = (i2 & 2) != 0 ? standardContact.contactType : contactType;
        boolean z2 = (i2 & 4) != 0 ? standardContact.isPreferred : z;
        String str8 = (i2 & 8) != 0 ? standardContact.clientId : str;
        String str9 = (i2 & 16) != 0 ? standardContact.companyName : str2;
        String str10 = (i2 & 32) != 0 ? standardContact.firstName : str3;
        String str11 = (i2 & 64) != 0 ? standardContact.lastName : str4;
        String str12 = (i2 & 128) != 0 ? standardContact.salutation : str5;
        String str13 = (i2 & 256) != 0 ? standardContact.email : str6;
        String str14 = (i2 & 512) != 0 ? standardContact.note : str7;
        List list2 = (i2 & 1024) != 0 ? standardContact.addresses : list;
        ContactPhoneInformation contactPhoneInformation5 = (i2 & 2048) != 0 ? standardContact.primaryPhoneNumber : contactPhoneInformation;
        ContactPhoneInformation contactPhoneInformation6 = (i2 & 4096) != 0 ? standardContact.alternatePhoneNumber1 : contactPhoneInformation2;
        ContactPhoneInformation contactPhoneInformation7 = (i2 & 8192) != 0 ? standardContact.alternatePhoneNumber2 : contactPhoneInformation3;
        int i4 = i3;
        ContactPhoneInformation contactPhoneInformation8 = (i2 & 16384) != 0 ? standardContact.alternatePhoneNumber3 : contactPhoneInformation4;
        Integer num4 = (i2 & 32768) != 0 ? standardContact.callPlanId : num;
        CommPreferenceType commPreferenceType2 = (i2 & 65536) != 0 ? standardContact.commPreferenceType : commPreferenceType;
        Boolean bool3 = (i2 & 131072) != 0 ? standardContact.consentNewlyGivenForTextMessages : bool;
        if ((i2 & 262144) != 0) {
            bool2 = bool3;
            num3 = standardContact.commPreferencePhoneIndex;
        } else {
            num3 = num2;
            bool2 = bool3;
        }
        return standardContact.copy(i4, contactType2, z2, str8, str9, str10, str11, str12, str13, str14, list2, contactPhoneInformation5, contactPhoneInformation6, contactPhoneInformation7, contactPhoneInformation8, num4, commPreferenceType2, bool2, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final List<ContactAddress> component11() {
        return this.addresses;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final ContactPhoneInformation getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ContactPhoneInformation getAlternatePhoneNumber1() {
        return this.alternatePhoneNumber1;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ContactPhoneInformation getAlternatePhoneNumber2() {
        return this.alternatePhoneNumber2;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final ContactPhoneInformation getAlternatePhoneNumber3() {
        return this.alternatePhoneNumber3;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getCallPlanId() {
        return this.callPlanId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final CommPreferenceType getCommPreferenceType() {
        return this.commPreferenceType;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getConsentNewlyGivenForTextMessages() {
        return this.consentNewlyGivenForTextMessages;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getCommPreferencePhoneIndex() {
        return this.commPreferencePhoneIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContactType getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPreferred() {
        return this.isPreferred;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSalutation() {
        return this.salutation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    public final StandardContact copy(int id, ContactType contactType, boolean isPreferred, String clientId, String companyName, String firstName, String lastName, String salutation, String email, String note, List<ContactAddress> addresses, ContactPhoneInformation primaryPhoneNumber, ContactPhoneInformation alternatePhoneNumber1, ContactPhoneInformation alternatePhoneNumber2, ContactPhoneInformation alternatePhoneNumber3, Integer callPlanId, CommPreferenceType commPreferenceType, Boolean consentNewlyGivenForTextMessages, Integer commPreferencePhoneIndex) {
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        return new StandardContact(id, contactType, isPreferred, clientId, companyName, firstName, lastName, salutation, email, note, addresses, primaryPhoneNumber, alternatePhoneNumber1, alternatePhoneNumber2, alternatePhoneNumber3, callPlanId, commPreferenceType, consentNewlyGivenForTextMessages, commPreferencePhoneIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandardContact)) {
            return false;
        }
        StandardContact standardContact = (StandardContact) other;
        return this.id == standardContact.id && this.contactType == standardContact.contactType && this.isPreferred == standardContact.isPreferred && Intrinsics.areEqual(this.clientId, standardContact.clientId) && Intrinsics.areEqual(this.companyName, standardContact.companyName) && Intrinsics.areEqual(this.firstName, standardContact.firstName) && Intrinsics.areEqual(this.lastName, standardContact.lastName) && Intrinsics.areEqual(this.salutation, standardContact.salutation) && Intrinsics.areEqual(this.email, standardContact.email) && Intrinsics.areEqual(this.note, standardContact.note) && Intrinsics.areEqual(this.addresses, standardContact.addresses) && Intrinsics.areEqual(this.primaryPhoneNumber, standardContact.primaryPhoneNumber) && Intrinsics.areEqual(this.alternatePhoneNumber1, standardContact.alternatePhoneNumber1) && Intrinsics.areEqual(this.alternatePhoneNumber2, standardContact.alternatePhoneNumber2) && Intrinsics.areEqual(this.alternatePhoneNumber3, standardContact.alternatePhoneNumber3) && Intrinsics.areEqual(this.callPlanId, standardContact.callPlanId) && this.commPreferenceType == standardContact.commPreferenceType && Intrinsics.areEqual(this.consentNewlyGivenForTextMessages, standardContact.consentNewlyGivenForTextMessages) && Intrinsics.areEqual(this.commPreferencePhoneIndex, standardContact.commPreferencePhoneIndex);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        ContactType contactType = this.contactType;
        int iHashCode2 = (((iHashCode + (contactType == null ? 0 : contactType.hashCode())) * 31) + Boolean.hashCode(this.isPreferred)) * 31;
        String str = this.clientId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.companyName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.firstName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastName;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.salutation;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.email;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.note;
        int iHashCode9 = (((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.addresses.hashCode()) * 31;
        ContactPhoneInformation contactPhoneInformation = this.primaryPhoneNumber;
        int iHashCode10 = (iHashCode9 + (contactPhoneInformation == null ? 0 : contactPhoneInformation.hashCode())) * 31;
        ContactPhoneInformation contactPhoneInformation2 = this.alternatePhoneNumber1;
        int iHashCode11 = (iHashCode10 + (contactPhoneInformation2 == null ? 0 : contactPhoneInformation2.hashCode())) * 31;
        ContactPhoneInformation contactPhoneInformation3 = this.alternatePhoneNumber2;
        int iHashCode12 = (iHashCode11 + (contactPhoneInformation3 == null ? 0 : contactPhoneInformation3.hashCode())) * 31;
        ContactPhoneInformation contactPhoneInformation4 = this.alternatePhoneNumber3;
        int iHashCode13 = (iHashCode12 + (contactPhoneInformation4 == null ? 0 : contactPhoneInformation4.hashCode())) * 31;
        Integer num = this.callPlanId;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        CommPreferenceType commPreferenceType = this.commPreferenceType;
        int iHashCode15 = (iHashCode14 + (commPreferenceType == null ? 0 : commPreferenceType.hashCode())) * 31;
        Boolean bool = this.consentNewlyGivenForTextMessages;
        int iHashCode16 = (iHashCode15 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.commPreferencePhoneIndex;
        return iHashCode16 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "StandardContact(id=" + this.id + ", contactType=" + this.contactType + ", isPreferred=" + this.isPreferred + ", clientId=" + this.clientId + ", companyName=" + this.companyName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", salutation=" + this.salutation + ", email=" + this.email + ", note=" + this.note + ", addresses=" + this.addresses + ", primaryPhoneNumber=" + this.primaryPhoneNumber + ", alternatePhoneNumber1=" + this.alternatePhoneNumber1 + ", alternatePhoneNumber2=" + this.alternatePhoneNumber2 + ", alternatePhoneNumber3=" + this.alternatePhoneNumber3 + ", callPlanId=" + this.callPlanId + ", commPreferenceType=" + this.commPreferenceType + ", consentNewlyGivenForTextMessages=" + this.consentNewlyGivenForTextMessages + ", commPreferencePhoneIndex=" + this.commPreferencePhoneIndex + ")";
    }

    /* JADX INFO: compiled from: StandardContact.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<StandardContact> serializer() {
            return StandardContact$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ StandardContact(int i, int i2, ContactType contactType, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactPhoneInformation contactPhoneInformation3, ContactPhoneInformation contactPhoneInformation4, Integer num, CommPreferenceType commPreferenceType, Boolean bool, Integer num2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = 0;
        } else {
            this.id = i2;
        }
        if ((i & 2) == 0) {
            this.contactType = null;
        } else {
            this.contactType = contactType;
        }
        if ((i & 4) == 0) {
            this.isPreferred = false;
        } else {
            this.isPreferred = z;
        }
        if ((i & 8) == 0) {
            this.clientId = null;
        } else {
            this.clientId = str;
        }
        if ((i & 16) == 0) {
            this.companyName = null;
        } else {
            this.companyName = str2;
        }
        if ((i & 32) == 0) {
            this.firstName = null;
        } else {
            this.firstName = str3;
        }
        if ((i & 64) == 0) {
            this.lastName = null;
        } else {
            this.lastName = str4;
        }
        if ((i & 128) == 0) {
            this.salutation = null;
        } else {
            this.salutation = str5;
        }
        if ((i & 256) == 0) {
            this.email = null;
        } else {
            this.email = str6;
        }
        if ((i & 512) == 0) {
            this.note = null;
        } else {
            this.note = str7;
        }
        if ((i & 1024) == 0) {
            this.addresses = CollectionsKt.emptyList();
        } else {
            this.addresses = list;
        }
        if ((i & 2048) == 0) {
            this.primaryPhoneNumber = null;
        } else {
            this.primaryPhoneNumber = contactPhoneInformation;
        }
        if ((i & 4096) == 0) {
            this.alternatePhoneNumber1 = null;
        } else {
            this.alternatePhoneNumber1 = contactPhoneInformation2;
        }
        if ((i & 8192) == 0) {
            this.alternatePhoneNumber2 = null;
        } else {
            this.alternatePhoneNumber2 = contactPhoneInformation3;
        }
        if ((i & 16384) == 0) {
            this.alternatePhoneNumber3 = null;
        } else {
            this.alternatePhoneNumber3 = contactPhoneInformation4;
        }
        if ((32768 & i) == 0) {
            this.callPlanId = null;
        } else {
            this.callPlanId = num;
        }
        if ((65536 & i) == 0) {
            this.commPreferenceType = null;
        } else {
            this.commPreferenceType = commPreferenceType;
        }
        if ((131072 & i) == 0) {
            this.consentNewlyGivenForTextMessages = null;
        } else {
            this.consentNewlyGivenForTextMessages = bool;
        }
        if ((i & 262144) == 0) {
            this.commPreferencePhoneIndex = null;
        } else {
            this.commPreferencePhoneIndex = num2;
        }
    }

    public StandardContact(int i, ContactType contactType, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, List<ContactAddress> addresses, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactPhoneInformation contactPhoneInformation3, ContactPhoneInformation contactPhoneInformation4, Integer num, CommPreferenceType commPreferenceType, Boolean bool, Integer num2) {
        Intrinsics.checkNotNullParameter(addresses, "addresses");
        this.id = i;
        this.contactType = contactType;
        this.isPreferred = z;
        this.clientId = str;
        this.companyName = str2;
        this.firstName = str3;
        this.lastName = str4;
        this.salutation = str5;
        this.email = str6;
        this.note = str7;
        this.addresses = addresses;
        this.primaryPhoneNumber = contactPhoneInformation;
        this.alternatePhoneNumber1 = contactPhoneInformation2;
        this.alternatePhoneNumber2 = contactPhoneInformation3;
        this.alternatePhoneNumber3 = contactPhoneInformation4;
        this.callPlanId = num;
        this.commPreferenceType = commPreferenceType;
        this.consentNewlyGivenForTextMessages = bool;
        this.commPreferencePhoneIndex = num2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(StandardContact self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != 0) {
            output.encodeIntElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.contactType != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.contactType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.isPreferred) {
            output.encodeBooleanElement(serialDesc, 2, self.isPreferred);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.clientId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.clientId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.companyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.companyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.firstName != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.firstName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.lastName != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.lastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.salutation != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.salutation);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.email != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.email);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.note != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.note);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.addresses, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.addresses);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.primaryPhoneNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, ContactPhoneInformation$$serializer.INSTANCE, self.primaryPhoneNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.alternatePhoneNumber1 != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, ContactPhoneInformation$$serializer.INSTANCE, self.alternatePhoneNumber1);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.alternatePhoneNumber2 != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, ContactPhoneInformation$$serializer.INSTANCE, self.alternatePhoneNumber2);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.alternatePhoneNumber3 != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, ContactPhoneInformation$$serializer.INSTANCE, self.alternatePhoneNumber3);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.callPlanId != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, IntSerializer.INSTANCE, self.callPlanId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.commPreferenceType != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.commPreferenceType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.consentNewlyGivenForTextMessages != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, BooleanSerializer.INSTANCE, self.consentNewlyGivenForTextMessages);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 18) && self.commPreferencePhoneIndex == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 18, IntSerializer.INSTANCE, self.commPreferencePhoneIndex);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final ContactType getContactType() {
        return this.contactType;
    }

    public final void setContactType(ContactType contactType) {
        this.contactType = contactType;
    }

    public final boolean isPreferred() {
        return this.isPreferred;
    }

    public final void setPreferred(boolean z) {
        this.isPreferred = z;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final void setClientId(String str) {
        this.clientId = str;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final void setCompanyName(String str) {
        this.companyName = str;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(String str) {
        this.firstName = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final String getSalutation() {
        return this.salutation;
    }

    public final void setSalutation(String str) {
        this.salutation = str;
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final String getNote() {
        return this.note;
    }

    public final void setNote(String str) {
        this.note = str;
    }

    public /* synthetic */ StandardContact(int i, ContactType contactType, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactPhoneInformation contactPhoneInformation3, ContactPhoneInformation contactPhoneInformation4, Integer num, CommPreferenceType commPreferenceType, Boolean bool, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : contactType, (i2 & 4) == 0 ? z : false, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2048) != 0 ? null : contactPhoneInformation, (i2 & 4096) != 0 ? null : contactPhoneInformation2, (i2 & 8192) != 0 ? null : contactPhoneInformation3, (i2 & 16384) != 0 ? null : contactPhoneInformation4, (i2 & 32768) != 0 ? null : num, (i2 & 65536) != 0 ? null : commPreferenceType, (i2 & 131072) != 0 ? null : bool, (i2 & 262144) != 0 ? null : num2);
    }

    public final List<ContactAddress> getAddresses() {
        return this.addresses;
    }

    public final void setAddresses(List<ContactAddress> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.addresses = list;
    }

    public final ContactPhoneInformation getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    public final void setPrimaryPhoneNumber(ContactPhoneInformation contactPhoneInformation) {
        this.primaryPhoneNumber = contactPhoneInformation;
    }

    public final ContactPhoneInformation getAlternatePhoneNumber1() {
        return this.alternatePhoneNumber1;
    }

    public final void setAlternatePhoneNumber1(ContactPhoneInformation contactPhoneInformation) {
        this.alternatePhoneNumber1 = contactPhoneInformation;
    }

    public final ContactPhoneInformation getAlternatePhoneNumber2() {
        return this.alternatePhoneNumber2;
    }

    public final void setAlternatePhoneNumber2(ContactPhoneInformation contactPhoneInformation) {
        this.alternatePhoneNumber2 = contactPhoneInformation;
    }

    public final ContactPhoneInformation getAlternatePhoneNumber3() {
        return this.alternatePhoneNumber3;
    }

    public final void setAlternatePhoneNumber3(ContactPhoneInformation contactPhoneInformation) {
        this.alternatePhoneNumber3 = contactPhoneInformation;
    }

    public final Integer getCallPlanId() {
        return this.callPlanId;
    }

    public final void setCallPlanId(Integer num) {
        this.callPlanId = num;
    }

    public final CommPreferenceType getCommPreferenceType() {
        return this.commPreferenceType;
    }

    public final void setCommPreferenceType(CommPreferenceType commPreferenceType) {
        this.commPreferenceType = commPreferenceType;
    }

    public final Boolean getConsentNewlyGivenForTextMessages() {
        return this.consentNewlyGivenForTextMessages;
    }

    public final void setConsentNewlyGivenForTextMessages(Boolean bool) {
        this.consentNewlyGivenForTextMessages = bool;
    }

    public final Integer getCommPreferencePhoneIndex() {
        return this.commPreferencePhoneIndex;
    }

    public final void setCommPreferencePhoneIndex(Integer num) {
        this.commPreferencePhoneIndex = num;
    }

    public final String getDisplayName() {
        String str;
        String str2 = this.companyName;
        if (str2 != null) {
            return str2;
        }
        String str3 = this.firstName;
        if (str3 != null && (str = this.lastName) != null) {
            return str3 + ServerSentEventKt.SPACE + str;
        }
        String str4 = this.lastName;
        return str4 == null ? str3 : str4;
    }
}
