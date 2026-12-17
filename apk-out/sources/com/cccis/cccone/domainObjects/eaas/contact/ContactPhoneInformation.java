package com.cccis.cccone.domainObjects.eaas.contact;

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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: ContactPhoneInformation.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;", "", ConditionData.NUMBER_VALUE, "", "extension", "type", "Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNumber", "()Ljava/lang/String;", "getExtension", "getType", "()Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ContactPhoneInformation {
    private final String extension;
    private final String number;
    private final ModernPhoneType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.ContactPhoneInformation$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContactPhoneInformation._childSerializers$_anonymous_();
        }
    })};

    public ContactPhoneInformation() {
        this((String) null, (String) null, (ModernPhoneType) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ModernPhoneType.INSTANCE.serializer();
    }

    public static /* synthetic */ ContactPhoneInformation copy$default(ContactPhoneInformation contactPhoneInformation, String str, String str2, ModernPhoneType modernPhoneType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contactPhoneInformation.number;
        }
        if ((i & 2) != 0) {
            str2 = contactPhoneInformation.extension;
        }
        if ((i & 4) != 0) {
            modernPhoneType = contactPhoneInformation.type;
        }
        return contactPhoneInformation.copy(str, str2, modernPhoneType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ModernPhoneType getType() {
        return this.type;
    }

    public final ContactPhoneInformation copy(String number, String extension, ModernPhoneType type) {
        return new ContactPhoneInformation(number, extension, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactPhoneInformation)) {
            return false;
        }
        ContactPhoneInformation contactPhoneInformation = (ContactPhoneInformation) other;
        return Intrinsics.areEqual(this.number, contactPhoneInformation.number) && Intrinsics.areEqual(this.extension, contactPhoneInformation.extension) && this.type == contactPhoneInformation.type;
    }

    public int hashCode() {
        String str = this.number;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.extension;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ModernPhoneType modernPhoneType = this.type;
        return iHashCode2 + (modernPhoneType != null ? modernPhoneType.hashCode() : 0);
    }

    public String toString() {
        return "ContactPhoneInformation(number=" + this.number + ", extension=" + this.extension + ", type=" + this.type + ")";
    }

    /* JADX INFO: compiled from: ContactPhoneInformation.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ContactPhoneInformation> serializer() {
            return ContactPhoneInformation$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ContactPhoneInformation(int i, String str, String str2, ModernPhoneType modernPhoneType, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.number = null;
        } else {
            this.number = str;
        }
        if ((i & 2) == 0) {
            this.extension = null;
        } else {
            this.extension = str2;
        }
        if ((i & 4) == 0) {
            this.type = null;
        } else {
            this.type = modernPhoneType;
        }
    }

    public ContactPhoneInformation(String str, String str2, ModernPhoneType modernPhoneType) {
        this.number = str;
        this.extension = str2;
        this.type = modernPhoneType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(ContactPhoneInformation self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.number != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.number);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.extension != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.extension);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.type == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.type);
    }

    public /* synthetic */ ContactPhoneInformation(String str, String str2, ModernPhoneType modernPhoneType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : modernPhoneType);
    }

    public final String getNumber() {
        return this.number;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final ModernPhoneType getType() {
        return this.type;
    }
}
