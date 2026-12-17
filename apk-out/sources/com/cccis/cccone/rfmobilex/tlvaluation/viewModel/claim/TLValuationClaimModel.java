package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim;

import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$serializer;
import com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.LinkHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: TLValuationClaimModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ]2\u00020\u0001:\u0002]^Bå\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cB\u0091\u0002\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0007\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\u001b\u0010!J\u0006\u0010;\u001a\u00020\u0003J\u0015\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0005H\u0000¢\u0006\u0002\b>J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u001aHÆ\u0003J\u0085\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00072\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÆ\u0001J\u0014\u0010Q\u001a\u00020\u00052\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010S\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010T\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u00002\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[H\u0001¢\u0006\u0002\b\\R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010$R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u00010\u00158F¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006_"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "", LinkHeader.Parameters.Title, "", "isCompleted", "", "insuranceCompany", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "city", RemoteConfigConstants.ResponseFieldKey.STATE, "zip", "claimNumber", "adjusterFirstName", "adjusterLastName", "adjusterEmail", "adjusterPhoneNumber", "phoneType", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "lossType", "lossDate", "Lkotlinx/datetime/LocalDateTime;", "lossTime", "insuranceContact", "Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "adjusterContact", "Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "<init>", "(Ljava/lang/String;ZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "()Z", "getInsuranceCompany", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "getCity", "getState", "getZip", "getClaimNumber", "getAdjusterFirstName", "getAdjusterLastName", "getAdjusterEmail", "getAdjusterPhoneNumber", "getPhoneType", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "getLossType", "getLossDate", "getLossTime", "getInsuranceContact", "()Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "getAdjusterContact", "()Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "lossDateTime", "getLossDateTime", "()Lkotlinx/datetime/LocalDateTime;", "toJson", "updateReadOnly", "isReadOnly", "updateReadOnly$tlvaluation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "Companion", "$serializer", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationClaimModel {
    private final StandardContact adjusterContact;
    private final FormFieldProperty<String> adjusterEmail;
    private final FormFieldProperty<String> adjusterFirstName;
    private final FormFieldProperty<String> adjusterLastName;
    private final FormFieldProperty<String> adjusterPhoneNumber;
    private final FormFieldProperty<String> city;
    private final FormFieldProperty<String> claimNumber;
    private final FormFieldProperty<String> insuranceCompany;
    private final InsuranceContact insuranceContact;
    private final boolean isCompleted;
    private final FormFieldProperty<LocalDateTime> lossDate;
    private final FormFieldProperty<LocalDateTime> lossTime;
    private final FormFieldProperty<String> lossType;
    private final DropDownFieldProperty<ModernPhoneType> phoneType;
    private final FormFieldProperty<String> state;
    private final String title;
    private final FormFieldProperty<String> zip;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$5();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$6();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$7();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$8();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$9();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$10();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationClaimModel._childSerializers$_anonymous_$11();
        }
    }), null, null};
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TLValuationClaimModel.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$10() {
        return FormFieldProperty.INSTANCE.serializer(LocalDateTimeSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$11() {
        return FormFieldProperty.INSTANCE.serializer(LocalDateTimeSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
        return DropDownFieldProperty.INSTANCE.serializer(ModernPhoneType.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$9() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TLValuationClaimModel copy$default(TLValuationClaimModel tLValuationClaimModel, String str, boolean z, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, FormFieldProperty formFieldProperty9, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty10, FormFieldProperty formFieldProperty11, FormFieldProperty formFieldProperty12, InsuranceContact insuranceContact, StandardContact standardContact, int i, Object obj) {
        StandardContact standardContact2;
        InsuranceContact insuranceContact2;
        String str2 = (i & 1) != 0 ? tLValuationClaimModel.title : str;
        boolean z2 = (i & 2) != 0 ? tLValuationClaimModel.isCompleted : z;
        FormFieldProperty formFieldProperty13 = (i & 4) != 0 ? tLValuationClaimModel.insuranceCompany : formFieldProperty;
        FormFieldProperty formFieldProperty14 = (i & 8) != 0 ? tLValuationClaimModel.city : formFieldProperty2;
        FormFieldProperty formFieldProperty15 = (i & 16) != 0 ? tLValuationClaimModel.state : formFieldProperty3;
        FormFieldProperty formFieldProperty16 = (i & 32) != 0 ? tLValuationClaimModel.zip : formFieldProperty4;
        FormFieldProperty formFieldProperty17 = (i & 64) != 0 ? tLValuationClaimModel.claimNumber : formFieldProperty5;
        FormFieldProperty formFieldProperty18 = (i & 128) != 0 ? tLValuationClaimModel.adjusterFirstName : formFieldProperty6;
        FormFieldProperty formFieldProperty19 = (i & 256) != 0 ? tLValuationClaimModel.adjusterLastName : formFieldProperty7;
        FormFieldProperty formFieldProperty20 = (i & 512) != 0 ? tLValuationClaimModel.adjusterEmail : formFieldProperty8;
        FormFieldProperty formFieldProperty21 = (i & 1024) != 0 ? tLValuationClaimModel.adjusterPhoneNumber : formFieldProperty9;
        DropDownFieldProperty dropDownFieldProperty2 = (i & 2048) != 0 ? tLValuationClaimModel.phoneType : dropDownFieldProperty;
        FormFieldProperty formFieldProperty22 = (i & 4096) != 0 ? tLValuationClaimModel.lossType : formFieldProperty10;
        FormFieldProperty formFieldProperty23 = (i & 8192) != 0 ? tLValuationClaimModel.lossDate : formFieldProperty11;
        String str3 = str2;
        FormFieldProperty formFieldProperty24 = (i & 16384) != 0 ? tLValuationClaimModel.lossTime : formFieldProperty12;
        InsuranceContact insuranceContact3 = (i & 32768) != 0 ? tLValuationClaimModel.insuranceContact : insuranceContact;
        if ((i & 65536) != 0) {
            insuranceContact2 = insuranceContact3;
            standardContact2 = tLValuationClaimModel.adjusterContact;
        } else {
            standardContact2 = standardContact;
            insuranceContact2 = insuranceContact3;
        }
        return tLValuationClaimModel.copy(str3, z2, formFieldProperty13, formFieldProperty14, formFieldProperty15, formFieldProperty16, formFieldProperty17, formFieldProperty18, formFieldProperty19, formFieldProperty20, formFieldProperty21, dropDownFieldProperty2, formFieldProperty22, formFieldProperty23, formFieldProperty24, insuranceContact2, standardContact2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final FormFieldProperty<String> component10() {
        return this.adjusterEmail;
    }

    public final FormFieldProperty<String> component11() {
        return this.adjusterPhoneNumber;
    }

    public final DropDownFieldProperty<ModernPhoneType> component12() {
        return this.phoneType;
    }

    public final FormFieldProperty<String> component13() {
        return this.lossType;
    }

    public final FormFieldProperty<LocalDateTime> component14() {
        return this.lossDate;
    }

    public final FormFieldProperty<LocalDateTime> component15() {
        return this.lossTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final InsuranceContact getInsuranceContact() {
        return this.insuranceContact;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final StandardContact getAdjusterContact() {
        return this.adjusterContact;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    public final FormFieldProperty<String> component3() {
        return this.insuranceCompany;
    }

    public final FormFieldProperty<String> component4() {
        return this.city;
    }

    public final FormFieldProperty<String> component5() {
        return this.state;
    }

    public final FormFieldProperty<String> component6() {
        return this.zip;
    }

    public final FormFieldProperty<String> component7() {
        return this.claimNumber;
    }

    public final FormFieldProperty<String> component8() {
        return this.adjusterFirstName;
    }

    public final FormFieldProperty<String> component9() {
        return this.adjusterLastName;
    }

    public final TLValuationClaimModel copy(String title, boolean isCompleted, FormFieldProperty<String> insuranceCompany, FormFieldProperty<String> city, FormFieldProperty<String> state, FormFieldProperty<String> zip, FormFieldProperty<String> claimNumber, FormFieldProperty<String> adjusterFirstName, FormFieldProperty<String> adjusterLastName, FormFieldProperty<String> adjusterEmail, FormFieldProperty<String> adjusterPhoneNumber, DropDownFieldProperty<ModernPhoneType> phoneType, FormFieldProperty<String> lossType, FormFieldProperty<LocalDateTime> lossDate, FormFieldProperty<LocalDateTime> lossTime, InsuranceContact insuranceContact, StandardContact adjusterContact) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(insuranceCompany, "insuranceCompany");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(zip, "zip");
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        Intrinsics.checkNotNullParameter(adjusterFirstName, "adjusterFirstName");
        Intrinsics.checkNotNullParameter(adjusterLastName, "adjusterLastName");
        Intrinsics.checkNotNullParameter(adjusterEmail, "adjusterEmail");
        Intrinsics.checkNotNullParameter(adjusterPhoneNumber, "adjusterPhoneNumber");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        Intrinsics.checkNotNullParameter(lossType, "lossType");
        Intrinsics.checkNotNullParameter(lossDate, "lossDate");
        Intrinsics.checkNotNullParameter(lossTime, "lossTime");
        return new TLValuationClaimModel(title, isCompleted, insuranceCompany, city, state, zip, claimNumber, adjusterFirstName, adjusterLastName, adjusterEmail, adjusterPhoneNumber, phoneType, lossType, lossDate, lossTime, insuranceContact, adjusterContact);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationClaimModel)) {
            return false;
        }
        TLValuationClaimModel tLValuationClaimModel = (TLValuationClaimModel) other;
        return Intrinsics.areEqual(this.title, tLValuationClaimModel.title) && this.isCompleted == tLValuationClaimModel.isCompleted && Intrinsics.areEqual(this.insuranceCompany, tLValuationClaimModel.insuranceCompany) && Intrinsics.areEqual(this.city, tLValuationClaimModel.city) && Intrinsics.areEqual(this.state, tLValuationClaimModel.state) && Intrinsics.areEqual(this.zip, tLValuationClaimModel.zip) && Intrinsics.areEqual(this.claimNumber, tLValuationClaimModel.claimNumber) && Intrinsics.areEqual(this.adjusterFirstName, tLValuationClaimModel.adjusterFirstName) && Intrinsics.areEqual(this.adjusterLastName, tLValuationClaimModel.adjusterLastName) && Intrinsics.areEqual(this.adjusterEmail, tLValuationClaimModel.adjusterEmail) && Intrinsics.areEqual(this.adjusterPhoneNumber, tLValuationClaimModel.adjusterPhoneNumber) && Intrinsics.areEqual(this.phoneType, tLValuationClaimModel.phoneType) && Intrinsics.areEqual(this.lossType, tLValuationClaimModel.lossType) && Intrinsics.areEqual(this.lossDate, tLValuationClaimModel.lossDate) && Intrinsics.areEqual(this.lossTime, tLValuationClaimModel.lossTime) && Intrinsics.areEqual(this.insuranceContact, tLValuationClaimModel.insuranceContact) && Intrinsics.areEqual(this.adjusterContact, tLValuationClaimModel.adjusterContact);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((this.title.hashCode() * 31) + Boolean.hashCode(this.isCompleted)) * 31) + this.insuranceCompany.hashCode()) * 31) + this.city.hashCode()) * 31) + this.state.hashCode()) * 31) + this.zip.hashCode()) * 31) + this.claimNumber.hashCode()) * 31) + this.adjusterFirstName.hashCode()) * 31) + this.adjusterLastName.hashCode()) * 31) + this.adjusterEmail.hashCode()) * 31) + this.adjusterPhoneNumber.hashCode()) * 31) + this.phoneType.hashCode()) * 31) + this.lossType.hashCode()) * 31) + this.lossDate.hashCode()) * 31) + this.lossTime.hashCode()) * 31;
        InsuranceContact insuranceContact = this.insuranceContact;
        int iHashCode2 = (iHashCode + (insuranceContact == null ? 0 : insuranceContact.hashCode())) * 31;
        StandardContact standardContact = this.adjusterContact;
        return iHashCode2 + (standardContact != null ? standardContact.hashCode() : 0);
    }

    public String toString() {
        return "TLValuationClaimModel(title=" + this.title + ", isCompleted=" + this.isCompleted + ", insuranceCompany=" + this.insuranceCompany + ", city=" + this.city + ", state=" + this.state + ", zip=" + this.zip + ", claimNumber=" + this.claimNumber + ", adjusterFirstName=" + this.adjusterFirstName + ", adjusterLastName=" + this.adjusterLastName + ", adjusterEmail=" + this.adjusterEmail + ", adjusterPhoneNumber=" + this.adjusterPhoneNumber + ", phoneType=" + this.phoneType + ", lossType=" + this.lossType + ", lossDate=" + this.lossDate + ", lossTime=" + this.lossTime + ", insuranceContact=" + this.insuranceContact + ", adjusterContact=" + this.adjusterContact + ")";
    }

    public /* synthetic */ TLValuationClaimModel(int i, String str, boolean z, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, FormFieldProperty formFieldProperty9, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty10, FormFieldProperty formFieldProperty11, FormFieldProperty formFieldProperty12, InsuranceContact insuranceContact, StandardContact standardContact, SerializationConstructorMarker serializationConstructorMarker) {
        if (131068 != (i & 131068)) {
            PluginExceptionsKt.throwMissingFieldException(i, 131068, TLValuationClaimModel$$serializer.INSTANCE.getDescriptor());
        }
        this.title = (i & 1) == 0 ? "Insurance Information" : str;
        if ((i & 2) == 0) {
            this.isCompleted = false;
        } else {
            this.isCompleted = z;
        }
        this.insuranceCompany = formFieldProperty;
        this.city = formFieldProperty2;
        this.state = formFieldProperty3;
        this.zip = formFieldProperty4;
        this.claimNumber = formFieldProperty5;
        this.adjusterFirstName = formFieldProperty6;
        this.adjusterLastName = formFieldProperty7;
        this.adjusterEmail = formFieldProperty8;
        this.adjusterPhoneNumber = formFieldProperty9;
        this.phoneType = dropDownFieldProperty;
        this.lossType = formFieldProperty10;
        this.lossDate = formFieldProperty11;
        this.lossTime = formFieldProperty12;
        this.insuranceContact = insuranceContact;
        this.adjusterContact = standardContact;
    }

    public TLValuationClaimModel(String title, boolean z, FormFieldProperty<String> insuranceCompany, FormFieldProperty<String> city, FormFieldProperty<String> state, FormFieldProperty<String> zip, FormFieldProperty<String> claimNumber, FormFieldProperty<String> adjusterFirstName, FormFieldProperty<String> adjusterLastName, FormFieldProperty<String> adjusterEmail, FormFieldProperty<String> adjusterPhoneNumber, DropDownFieldProperty<ModernPhoneType> phoneType, FormFieldProperty<String> lossType, FormFieldProperty<LocalDateTime> lossDate, FormFieldProperty<LocalDateTime> lossTime, InsuranceContact insuranceContact, StandardContact standardContact) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(insuranceCompany, "insuranceCompany");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(zip, "zip");
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        Intrinsics.checkNotNullParameter(adjusterFirstName, "adjusterFirstName");
        Intrinsics.checkNotNullParameter(adjusterLastName, "adjusterLastName");
        Intrinsics.checkNotNullParameter(adjusterEmail, "adjusterEmail");
        Intrinsics.checkNotNullParameter(adjusterPhoneNumber, "adjusterPhoneNumber");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        Intrinsics.checkNotNullParameter(lossType, "lossType");
        Intrinsics.checkNotNullParameter(lossDate, "lossDate");
        Intrinsics.checkNotNullParameter(lossTime, "lossTime");
        this.title = title;
        this.isCompleted = z;
        this.insuranceCompany = insuranceCompany;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.claimNumber = claimNumber;
        this.adjusterFirstName = adjusterFirstName;
        this.adjusterLastName = adjusterLastName;
        this.adjusterEmail = adjusterEmail;
        this.adjusterPhoneNumber = adjusterPhoneNumber;
        this.phoneType = phoneType;
        this.lossType = lossType;
        this.lossDate = lossDate;
        this.lossTime = lossTime;
        this.insuranceContact = insuranceContact;
        this.adjusterContact = standardContact;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationClaimModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.title, "Insurance Information")) {
            output.encodeStringElement(serialDesc, 0, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isCompleted) {
            output.encodeBooleanElement(serialDesc, 1, self.isCompleted);
        }
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.insuranceCompany);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.city);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.state);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.zip);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.claimNumber);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.adjusterFirstName);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.adjusterLastName);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.adjusterEmail);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.adjusterPhoneNumber);
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.phoneType);
        output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.lossType);
        output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.lossDate);
        output.encodeSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.lossTime);
        output.encodeNullableSerializableElement(serialDesc, 15, InsuranceContact$$serializer.INSTANCE, self.insuranceContact);
        output.encodeNullableSerializableElement(serialDesc, 16, StandardContact$$serializer.INSTANCE, self.adjusterContact);
    }

    public /* synthetic */ TLValuationClaimModel(String str, boolean z, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, FormFieldProperty formFieldProperty9, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty10, FormFieldProperty formFieldProperty11, FormFieldProperty formFieldProperty12, InsuranceContact insuranceContact, StandardContact standardContact, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Insurance Information" : str, (i & 2) != 0 ? false : z, formFieldProperty, formFieldProperty2, formFieldProperty3, formFieldProperty4, formFieldProperty5, formFieldProperty6, formFieldProperty7, formFieldProperty8, formFieldProperty9, dropDownFieldProperty, formFieldProperty10, formFieldProperty11, formFieldProperty12, insuranceContact, standardContact);
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final FormFieldProperty<String> getInsuranceCompany() {
        return this.insuranceCompany;
    }

    public final FormFieldProperty<String> getCity() {
        return this.city;
    }

    public final FormFieldProperty<String> getState() {
        return this.state;
    }

    public final FormFieldProperty<String> getZip() {
        return this.zip;
    }

    public final FormFieldProperty<String> getClaimNumber() {
        return this.claimNumber;
    }

    public final FormFieldProperty<String> getAdjusterFirstName() {
        return this.adjusterFirstName;
    }

    public final FormFieldProperty<String> getAdjusterLastName() {
        return this.adjusterLastName;
    }

    public final FormFieldProperty<String> getAdjusterEmail() {
        return this.adjusterEmail;
    }

    public final FormFieldProperty<String> getAdjusterPhoneNumber() {
        return this.adjusterPhoneNumber;
    }

    public final DropDownFieldProperty<ModernPhoneType> getPhoneType() {
        return this.phoneType;
    }

    public final FormFieldProperty<String> getLossType() {
        return this.lossType;
    }

    public final FormFieldProperty<LocalDateTime> getLossDate() {
        return this.lossDate;
    }

    public final FormFieldProperty<LocalDateTime> getLossTime() {
        return this.lossTime;
    }

    public final InsuranceContact getInsuranceContact() {
        return this.insuranceContact;
    }

    public final StandardContact getAdjusterContact() {
        return this.adjusterContact;
    }

    public final LocalDateTime getLossDateTime() {
        if (this.lossDate.getValue() != null && this.lossTime.getValue() != null) {
            LocalDateTime value = this.lossTime.getValue();
            Intrinsics.checkNotNull(value);
            LocalTime time = value.getTime();
            LocalDateTime value2 = this.lossDate.getValue();
            Intrinsics.checkNotNull(value2);
            return new LocalDateTime(value2.getDate(), new LocalTime(time.getHour(), time.getMinute(), 0, 0, 12, null));
        }
        return this.lossDate.getValue();
    }

    /* JADX INFO: compiled from: TLValuationClaimModel.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel$Companion;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationClaimModel> serializer() {
            return TLValuationClaimModel$$serializer.INSTANCE;
        }
    }

    static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final String toJson() {
        return json.encodeToString(INSTANCE.serializer(), this);
    }

    public final TLValuationClaimModel updateReadOnly$tlvaluation(boolean isReadOnly) {
        return copy$default(this, null, false, null, null, null, null, null, FormFieldProperty.copy$default(this.adjusterFirstName, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), FormFieldProperty.copy$default(this.adjusterLastName, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), FormFieldProperty.copy$default(this.adjusterEmail, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), FormFieldProperty.copy$default(this.adjusterPhoneNumber, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), DropDownFieldProperty.copy$default(this.phoneType, null, null, null, null, null, false, !isReadOnly, isReadOnly, false, false, null, 1855, null), FormFieldProperty.copy$default(this.lossType, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), FormFieldProperty.copy$default(this.lossDate, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), FormFieldProperty.copy$default(this.lossTime, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), null, null, 98431, null);
    }
}
