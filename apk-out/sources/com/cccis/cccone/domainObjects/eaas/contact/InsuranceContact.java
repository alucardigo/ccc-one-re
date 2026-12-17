package com.cccis.cccone.domainObjects.eaas.contact;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.cccis.cccone.domainObjects.eaas.assignment.AssignmentType;
import com.cccis.cccone.domainObjects.eaas.insurance.AuthorizedToPay;
import com.cccis.cccone.domainObjects.eaas.insurance.InsuranceDeductibleType;
import com.cccis.cccone.domainObjects.eaas.insurance.PayerType;
import com.cccis.cccone.domainObjects.eaas.loss.InjuryIndicator;
import com.cccis.cccone.domainObjects.eaas.loss.LossType;
import com.cccis.cccone.domainObjects.eaas.workfile.ClaimType;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InsuranceContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\bn\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ·\u00012\u00020\u0001:\u0004¶\u0001·\u0001Bù\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b;\u0010<BÁ\u0003\b\u0010\u0012\u0006\u0010=\u001a\u00020\u0003\u0012\u0006\u0010>\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010!\u001a\u0004\u0018\u00010\t\u0012\b\u0010\"\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\b\u0010%\u001a\u0004\u0018\u00010\t\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010(\u001a\u0004\u0018\u00010)\u0012\b\u0010*\u001a\u0004\u0018\u00010+\u0012\b\u0010,\u001a\u0004\u0018\u00010\t\u0012\b\u0010-\u001a\u0004\u0018\u00010\t\u0012\b\u0010.\u001a\u0004\u0018\u00010\t\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0007\u0012\b\u00100\u001a\u0004\u0018\u00010\t\u0012\b\u00101\u001a\u0004\u0018\u00010\u0007\u0012\b\u00102\u001a\u0004\u0018\u00010\t\u0012\b\u00103\u001a\u0004\u0018\u00010\t\u0012\b\u00104\u001a\u0004\u0018\u00010\t\u0012\b\u00105\u001a\u0004\u0018\u00010\t\u0012\b\u00106\u001a\u0004\u0018\u000107\u0012\b\u00108\u001a\u0004\u0018\u00010 \u0012\b\u00109\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010:\u001a\u0004\u0018\u00010\t\u0012\b\u0010?\u001a\u0004\u0018\u00010@¢\u0006\u0004\b;\u0010AJ\t\u0010~\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0007HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0007HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010WJ\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010WJ\u0011\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010WJ\f\u0010\u0098\u0001\u001a\u0004\u0018\u00010)HÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010+HÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010rJ\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010rJ\f\u0010 \u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010¡\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010¢\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u000107HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010 HÆ\u0003J\u0011\u0010¦\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010rJ\f\u0010§\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0082\u0004\u0010¨\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u00102\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\n\b\u0002\u00108\u001a\u0004\u0018\u00010 2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0003\u0010©\u0001J\u0016\u0010ª\u0001\u001a\u00020\u00072\t\u0010«\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010¬\u0001\u001a\u00020\u0003HÖ\u0081\u0004J\u000b\u0010\u00ad\u0001\u001a\u00020\tHÖ\u0081\u0004J-\u0010®\u0001\u001a\u00030¯\u00012\u0007\u0010°\u0001\u001a\u00020\u00002\b\u0010±\u0001\u001a\u00030²\u00012\b\u0010³\u0001\u001a\u00030´\u0001H\u0001¢\u0006\u0003\bµ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010FR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010FR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bI\u0010HR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010HR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bM\u0010LR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bP\u0010HR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010HR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010X\u001a\u0004\bV\u0010WR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b[\u0010HR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010HR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b]\u0010HR\u001e\u0010\u001f\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0013\u0010!\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bb\u0010HR\u001e\u0010\"\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bc\u0010_\u001a\u0004\bd\u0010aR\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0013\u0010%\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bg\u0010HR\u0015\u0010&\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010X\u001a\u0004\bh\u0010WR\u0015\u0010'\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010X\u001a\u0004\bi\u0010WR\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0013\u0010*\u001a\u0004\u0018\u00010+¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0013\u0010,\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bn\u0010HR\u0013\u0010-\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bo\u0010HR\u0013\u0010.\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bp\u0010HR\u0015\u0010/\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010s\u001a\u0004\bq\u0010rR\u0013\u00100\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bt\u0010HR\u0015\u00101\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010s\u001a\u0004\b1\u0010rR\u0013\u00102\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bu\u0010HR\u0013\u00103\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bv\u0010HR\u0013\u00104\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bw\u0010HR\u0013\u00105\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bx\u0010HR\u0013\u00106\u001a\u0004\u0018\u000107¢\u0006\b\n\u0000\u001a\u0004\by\u0010zR\u001e\u00108\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b{\u0010_\u001a\u0004\b|\u0010aR\u0015\u00109\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010s\u001a\u0004\b9\u0010rR\u0013\u0010:\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b}\u0010H¨\u0006¸\u0001"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "", "id", "", "contactType", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactType;", "isPreferred", "", "clientId", "", "isAssignment", "insuranceCompanyName", "claimOfficeName", "primaryPhoneNumber", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;", "alternatePhoneNumber", "claimOfficeAddress", "Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;", "claimNumber", "claimReferenceId", "claimType", "Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType;", "payerType", "Lcom/cccis/cccone/domainObjects/eaas/insurance/PayerType;", "insurerPrepaidAmount", "", "lossType", "Lcom/cccis/cccone/domainObjects/eaas/loss/LossType;", "lossTypeCode", "lossTypeCategory", "lossTypeDescription", "lossDate", "Lkotlinx/datetime/LocalDateTime;", "lossState", "assignedDate", "okToPay", "Lcom/cccis/cccone/domainObjects/eaas/insurance/AuthorizedToPay;", "insuranceCompanyCode", "deductibleAmount", "deductibleCreditAmount", "deductibleType", "Lcom/cccis/cccone/domainObjects/eaas/insurance/InsuranceDeductibleType;", "insuranceAssignmentType", "Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;", "routingCompanyCode", "routingCompanyName", "claimOfficeCode", "replacementCostOption", "estimatorNotes", "isLossDateTimeInUtc", "underwritingCompany", "cccMailboxId", "lossNotes", "catastropheCode", "injuryIndicator", "Lcom/cccis/cccone/domainObjects/eaas/loss/InjuryIndicator;", "lossReportedDate", "isLossReportedDateTimeInUtc", "claimSummaryNote", "<init>", "(ILcom/cccis/cccone/domainObjects/eaas/contact/ContactType;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType;Lcom/cccis/cccone/domainObjects/eaas/insurance/PayerType;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/eaas/loss/LossType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lcom/cccis/cccone/domainObjects/eaas/insurance/AuthorizedToPay;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/eaas/insurance/InsuranceDeductibleType;Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/loss/InjuryIndicator;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/String;)V", "seen0", "seen1", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILcom/cccis/cccone/domainObjects/eaas/contact/ContactType;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType;Lcom/cccis/cccone/domainObjects/eaas/insurance/PayerType;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/eaas/loss/LossType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lcom/cccis/cccone/domainObjects/eaas/insurance/AuthorizedToPay;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/eaas/insurance/InsuranceDeductibleType;Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/loss/InjuryIndicator;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "getContactType", "()Lcom/cccis/cccone/domainObjects/eaas/contact/ContactType;", "()Z", "getClientId", "()Ljava/lang/String;", "getInsuranceCompanyName", "getClaimOfficeName", "getPrimaryPhoneNumber", "()Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;", "getAlternatePhoneNumber", "getClaimOfficeAddress", "()Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;", "getClaimNumber", "getClaimReferenceId", "getClaimType", "()Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType;", "getPayerType", "()Lcom/cccis/cccone/domainObjects/eaas/insurance/PayerType;", "getInsurerPrepaidAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLossType", "()Lcom/cccis/cccone/domainObjects/eaas/loss/LossType;", "getLossTypeCode", "getLossTypeCategory", "getLossTypeDescription", "getLossDate$annotations", "()V", "getLossDate", "()Lkotlinx/datetime/LocalDateTime;", "getLossState", "getAssignedDate$annotations", "getAssignedDate", "getOkToPay", "()Lcom/cccis/cccone/domainObjects/eaas/insurance/AuthorizedToPay;", "getInsuranceCompanyCode", "getDeductibleAmount", "getDeductibleCreditAmount", "getDeductibleType", "()Lcom/cccis/cccone/domainObjects/eaas/insurance/InsuranceDeductibleType;", "getInsuranceAssignmentType", "()Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;", "getRoutingCompanyCode", "getRoutingCompanyName", "getClaimOfficeCode", "getReplacementCostOption", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEstimatorNotes", "getUnderwritingCompany", "getCccMailboxId", "getLossNotes", "getCatastropheCode", "getInjuryIndicator", "()Lcom/cccis/cccone/domainObjects/eaas/loss/InjuryIndicator;", "getLossReportedDate$annotations", "getLossReportedDate", "getClaimSummaryNote", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "copy", "(ILcom/cccis/cccone/domainObjects/eaas/contact/ContactType;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactPhoneInformation;Lcom/cccis/cccone/domainObjects/eaas/contact/ContactAddress;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/workfile/ClaimType;Lcom/cccis/cccone/domainObjects/eaas/insurance/PayerType;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/eaas/loss/LossType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lcom/cccis/cccone/domainObjects/eaas/insurance/AuthorizedToPay;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/eaas/insurance/InsuranceDeductibleType;Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/eaas/loss/InjuryIndicator;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InsuranceContact {
    private final ContactPhoneInformation alternatePhoneNumber;
    private final LocalDateTime assignedDate;
    private final String catastropheCode;
    private final String cccMailboxId;
    private final String claimNumber;
    private final ContactAddress claimOfficeAddress;
    private final String claimOfficeCode;
    private final String claimOfficeName;
    private final String claimReferenceId;
    private final String claimSummaryNote;
    private final ClaimType claimType;
    private final String clientId;
    private final ContactType contactType;
    private final Double deductibleAmount;
    private final Double deductibleCreditAmount;
    private final InsuranceDeductibleType deductibleType;
    private final String estimatorNotes;
    private final int id;
    private final InjuryIndicator injuryIndicator;
    private final AssignmentType insuranceAssignmentType;
    private final String insuranceCompanyCode;
    private final String insuranceCompanyName;
    private final Double insurerPrepaidAmount;
    private final boolean isAssignment;
    private final Boolean isLossDateTimeInUtc;
    private final Boolean isLossReportedDateTimeInUtc;
    private final boolean isPreferred;
    private final LocalDateTime lossDate;
    private final String lossNotes;
    private final LocalDateTime lossReportedDate;
    private final String lossState;
    private final LossType lossType;
    private final String lossTypeCategory;
    private final String lossTypeCode;
    private final String lossTypeDescription;
    private final AuthorizedToPay okToPay;
    private final PayerType payerType;
    private final ContactPhoneInformation primaryPhoneNumber;
    private final Boolean replacementCostOption;
    private final String routingCompanyCode;
    private final String routingCompanyName;
    private final String underwritingCompany;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$1();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$2();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$3();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$5();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$6();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$7();
        }
    }), null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$8();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InsuranceContact._childSerializers$_anonymous_$9();
        }
    }), null, null};

    public InsuranceContact() {
        this(0, (ContactType) null, false, (String) null, false, (String) null, (String) null, (ContactPhoneInformation) null, (ContactPhoneInformation) null, (ContactAddress) null, (String) null, (String) null, (ClaimType) null, (PayerType) null, (Double) null, (LossType) null, (String) null, (String) null, (String) null, (LocalDateTime) null, (String) null, (LocalDateTime) null, (AuthorizedToPay) null, (String) null, (Double) null, (Double) null, (InsuranceDeductibleType) null, (AssignmentType) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (InjuryIndicator) null, (LocalDateTime) null, (Boolean) null, (String) null, -1, 1023, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ContactType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return ClaimType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return PayerType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return LossType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return AuthorizedToPay.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return InsuranceDeductibleType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return AssignmentType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
        return InjuryIndicator.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$9() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ InsuranceContact copy$default(InsuranceContact insuranceContact, int i, ContactType contactType, boolean z, String str, boolean z2, String str2, String str3, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactAddress contactAddress, String str4, String str5, ClaimType claimType, PayerType payerType, Double d, LossType lossType, String str6, String str7, String str8, LocalDateTime localDateTime, String str9, LocalDateTime localDateTime2, AuthorizedToPay authorizedToPay, String str10, Double d2, Double d3, InsuranceDeductibleType insuranceDeductibleType, AssignmentType assignmentType, String str11, String str12, String str13, Boolean bool, String str14, Boolean bool2, String str15, String str16, String str17, String str18, InjuryIndicator injuryIndicator, LocalDateTime localDateTime3, Boolean bool3, String str19, int i2, int i3, Object obj) {
        int i4 = (i2 & 1) != 0 ? insuranceContact.id : i;
        return insuranceContact.copy(i4, (i2 & 2) != 0 ? insuranceContact.contactType : contactType, (i2 & 4) != 0 ? insuranceContact.isPreferred : z, (i2 & 8) != 0 ? insuranceContact.clientId : str, (i2 & 16) != 0 ? insuranceContact.isAssignment : z2, (i2 & 32) != 0 ? insuranceContact.insuranceCompanyName : str2, (i2 & 64) != 0 ? insuranceContact.claimOfficeName : str3, (i2 & 128) != 0 ? insuranceContact.primaryPhoneNumber : contactPhoneInformation, (i2 & 256) != 0 ? insuranceContact.alternatePhoneNumber : contactPhoneInformation2, (i2 & 512) != 0 ? insuranceContact.claimOfficeAddress : contactAddress, (i2 & 1024) != 0 ? insuranceContact.claimNumber : str4, (i2 & 2048) != 0 ? insuranceContact.claimReferenceId : str5, (i2 & 4096) != 0 ? insuranceContact.claimType : claimType, (i2 & 8192) != 0 ? insuranceContact.payerType : payerType, (i2 & 16384) != 0 ? insuranceContact.insurerPrepaidAmount : d, (i2 & 32768) != 0 ? insuranceContact.lossType : lossType, (i2 & 65536) != 0 ? insuranceContact.lossTypeCode : str6, (i2 & 131072) != 0 ? insuranceContact.lossTypeCategory : str7, (i2 & 262144) != 0 ? insuranceContact.lossTypeDescription : str8, (i2 & 524288) != 0 ? insuranceContact.lossDate : localDateTime, (i2 & 1048576) != 0 ? insuranceContact.lossState : str9, (i2 & 2097152) != 0 ? insuranceContact.assignedDate : localDateTime2, (i2 & 4194304) != 0 ? insuranceContact.okToPay : authorizedToPay, (i2 & 8388608) != 0 ? insuranceContact.insuranceCompanyCode : str10, (i2 & 16777216) != 0 ? insuranceContact.deductibleAmount : d2, (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? insuranceContact.deductibleCreditAmount : d3, (i2 & 67108864) != 0 ? insuranceContact.deductibleType : insuranceDeductibleType, (i2 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? insuranceContact.insuranceAssignmentType : assignmentType, (i2 & 268435456) != 0 ? insuranceContact.routingCompanyCode : str11, (i2 & GroupFlagsKt.HasMovableContentFlag) != 0 ? insuranceContact.routingCompanyName : str12, (i2 & 1073741824) != 0 ? insuranceContact.claimOfficeCode : str13, (i2 & Integer.MIN_VALUE) != 0 ? insuranceContact.replacementCostOption : bool, (i3 & 1) != 0 ? insuranceContact.estimatorNotes : str14, (i3 & 2) != 0 ? insuranceContact.isLossDateTimeInUtc : bool2, (i3 & 4) != 0 ? insuranceContact.underwritingCompany : str15, (i3 & 8) != 0 ? insuranceContact.cccMailboxId : str16, (i3 & 16) != 0 ? insuranceContact.lossNotes : str17, (i3 & 32) != 0 ? insuranceContact.catastropheCode : str18, (i3 & 64) != 0 ? insuranceContact.injuryIndicator : injuryIndicator, (i3 & 128) != 0 ? insuranceContact.lossReportedDate : localDateTime3, (i3 & 256) != 0 ? insuranceContact.isLossReportedDateTimeInUtc : bool3, (i3 & 512) != 0 ? insuranceContact.claimSummaryNote : str19);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getAssignedDate$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getLossDate$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getLossReportedDate$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ContactAddress getClaimOfficeAddress() {
        return this.claimOfficeAddress;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getClaimNumber() {
        return this.claimNumber;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getClaimReferenceId() {
        return this.claimReferenceId;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ClaimType getClaimType() {
        return this.claimType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final PayerType getPayerType() {
        return this.payerType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Double getInsurerPrepaidAmount() {
        return this.insurerPrepaidAmount;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final LossType getLossType() {
        return this.lossType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getLossTypeCode() {
        return this.lossTypeCode;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getLossTypeCategory() {
        return this.lossTypeCategory;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getLossTypeDescription() {
        return this.lossTypeDescription;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContactType getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final LocalDateTime getLossDate() {
        return this.lossDate;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getLossState() {
        return this.lossState;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final LocalDateTime getAssignedDate() {
        return this.assignedDate;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final AuthorizedToPay getOkToPay() {
        return this.okToPay;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getInsuranceCompanyCode() {
        return this.insuranceCompanyCode;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Double getDeductibleAmount() {
        return this.deductibleAmount;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Double getDeductibleCreditAmount() {
        return this.deductibleCreditAmount;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final InsuranceDeductibleType getDeductibleType() {
        return this.deductibleType;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final AssignmentType getInsuranceAssignmentType() {
        return this.insuranceAssignmentType;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getRoutingCompanyCode() {
        return this.routingCompanyCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPreferred() {
        return this.isPreferred;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getRoutingCompanyName() {
        return this.routingCompanyName;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getClaimOfficeCode() {
        return this.claimOfficeCode;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Boolean getReplacementCostOption() {
        return this.replacementCostOption;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getEstimatorNotes() {
        return this.estimatorNotes;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Boolean getIsLossDateTimeInUtc() {
        return this.isLossDateTimeInUtc;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getUnderwritingCompany() {
        return this.underwritingCompany;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getCccMailboxId() {
        return this.cccMailboxId;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getLossNotes() {
        return this.lossNotes;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getCatastropheCode() {
        return this.catastropheCode;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final InjuryIndicator getInjuryIndicator() {
        return this.injuryIndicator;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final LocalDateTime getLossReportedDate() {
        return this.lossReportedDate;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final Boolean getIsLossReportedDateTimeInUtc() {
        return this.isLossReportedDateTimeInUtc;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getClaimSummaryNote() {
        return this.claimSummaryNote;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAssignment() {
        return this.isAssignment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClaimOfficeName() {
        return this.claimOfficeName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ContactPhoneInformation getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ContactPhoneInformation getAlternatePhoneNumber() {
        return this.alternatePhoneNumber;
    }

    public final InsuranceContact copy(int id, ContactType contactType, boolean isPreferred, String clientId, boolean isAssignment, String insuranceCompanyName, String claimOfficeName, ContactPhoneInformation primaryPhoneNumber, ContactPhoneInformation alternatePhoneNumber, ContactAddress claimOfficeAddress, String claimNumber, String claimReferenceId, ClaimType claimType, PayerType payerType, Double insurerPrepaidAmount, LossType lossType, String lossTypeCode, String lossTypeCategory, String lossTypeDescription, LocalDateTime lossDate, String lossState, LocalDateTime assignedDate, AuthorizedToPay okToPay, String insuranceCompanyCode, Double deductibleAmount, Double deductibleCreditAmount, InsuranceDeductibleType deductibleType, AssignmentType insuranceAssignmentType, String routingCompanyCode, String routingCompanyName, String claimOfficeCode, Boolean replacementCostOption, String estimatorNotes, Boolean isLossDateTimeInUtc, String underwritingCompany, String cccMailboxId, String lossNotes, String catastropheCode, InjuryIndicator injuryIndicator, LocalDateTime lossReportedDate, Boolean isLossReportedDateTimeInUtc, String claimSummaryNote) {
        return new InsuranceContact(id, contactType, isPreferred, clientId, isAssignment, insuranceCompanyName, claimOfficeName, primaryPhoneNumber, alternatePhoneNumber, claimOfficeAddress, claimNumber, claimReferenceId, claimType, payerType, insurerPrepaidAmount, lossType, lossTypeCode, lossTypeCategory, lossTypeDescription, lossDate, lossState, assignedDate, okToPay, insuranceCompanyCode, deductibleAmount, deductibleCreditAmount, deductibleType, insuranceAssignmentType, routingCompanyCode, routingCompanyName, claimOfficeCode, replacementCostOption, estimatorNotes, isLossDateTimeInUtc, underwritingCompany, cccMailboxId, lossNotes, catastropheCode, injuryIndicator, lossReportedDate, isLossReportedDateTimeInUtc, claimSummaryNote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceContact)) {
            return false;
        }
        InsuranceContact insuranceContact = (InsuranceContact) other;
        return this.id == insuranceContact.id && this.contactType == insuranceContact.contactType && this.isPreferred == insuranceContact.isPreferred && Intrinsics.areEqual(this.clientId, insuranceContact.clientId) && this.isAssignment == insuranceContact.isAssignment && Intrinsics.areEqual(this.insuranceCompanyName, insuranceContact.insuranceCompanyName) && Intrinsics.areEqual(this.claimOfficeName, insuranceContact.claimOfficeName) && Intrinsics.areEqual(this.primaryPhoneNumber, insuranceContact.primaryPhoneNumber) && Intrinsics.areEqual(this.alternatePhoneNumber, insuranceContact.alternatePhoneNumber) && Intrinsics.areEqual(this.claimOfficeAddress, insuranceContact.claimOfficeAddress) && Intrinsics.areEqual(this.claimNumber, insuranceContact.claimNumber) && Intrinsics.areEqual(this.claimReferenceId, insuranceContact.claimReferenceId) && this.claimType == insuranceContact.claimType && this.payerType == insuranceContact.payerType && Intrinsics.areEqual((Object) this.insurerPrepaidAmount, (Object) insuranceContact.insurerPrepaidAmount) && this.lossType == insuranceContact.lossType && Intrinsics.areEqual(this.lossTypeCode, insuranceContact.lossTypeCode) && Intrinsics.areEqual(this.lossTypeCategory, insuranceContact.lossTypeCategory) && Intrinsics.areEqual(this.lossTypeDescription, insuranceContact.lossTypeDescription) && Intrinsics.areEqual(this.lossDate, insuranceContact.lossDate) && Intrinsics.areEqual(this.lossState, insuranceContact.lossState) && Intrinsics.areEqual(this.assignedDate, insuranceContact.assignedDate) && this.okToPay == insuranceContact.okToPay && Intrinsics.areEqual(this.insuranceCompanyCode, insuranceContact.insuranceCompanyCode) && Intrinsics.areEqual((Object) this.deductibleAmount, (Object) insuranceContact.deductibleAmount) && Intrinsics.areEqual((Object) this.deductibleCreditAmount, (Object) insuranceContact.deductibleCreditAmount) && this.deductibleType == insuranceContact.deductibleType && this.insuranceAssignmentType == insuranceContact.insuranceAssignmentType && Intrinsics.areEqual(this.routingCompanyCode, insuranceContact.routingCompanyCode) && Intrinsics.areEqual(this.routingCompanyName, insuranceContact.routingCompanyName) && Intrinsics.areEqual(this.claimOfficeCode, insuranceContact.claimOfficeCode) && Intrinsics.areEqual(this.replacementCostOption, insuranceContact.replacementCostOption) && Intrinsics.areEqual(this.estimatorNotes, insuranceContact.estimatorNotes) && Intrinsics.areEqual(this.isLossDateTimeInUtc, insuranceContact.isLossDateTimeInUtc) && Intrinsics.areEqual(this.underwritingCompany, insuranceContact.underwritingCompany) && Intrinsics.areEqual(this.cccMailboxId, insuranceContact.cccMailboxId) && Intrinsics.areEqual(this.lossNotes, insuranceContact.lossNotes) && Intrinsics.areEqual(this.catastropheCode, insuranceContact.catastropheCode) && this.injuryIndicator == insuranceContact.injuryIndicator && Intrinsics.areEqual(this.lossReportedDate, insuranceContact.lossReportedDate) && Intrinsics.areEqual(this.isLossReportedDateTimeInUtc, insuranceContact.isLossReportedDateTimeInUtc) && Intrinsics.areEqual(this.claimSummaryNote, insuranceContact.claimSummaryNote);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        ContactType contactType = this.contactType;
        int iHashCode2 = (((iHashCode + (contactType == null ? 0 : contactType.hashCode())) * 31) + Boolean.hashCode(this.isPreferred)) * 31;
        String str = this.clientId;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isAssignment)) * 31;
        String str2 = this.insuranceCompanyName;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.claimOfficeName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ContactPhoneInformation contactPhoneInformation = this.primaryPhoneNumber;
        int iHashCode6 = (iHashCode5 + (contactPhoneInformation == null ? 0 : contactPhoneInformation.hashCode())) * 31;
        ContactPhoneInformation contactPhoneInformation2 = this.alternatePhoneNumber;
        int iHashCode7 = (iHashCode6 + (contactPhoneInformation2 == null ? 0 : contactPhoneInformation2.hashCode())) * 31;
        ContactAddress contactAddress = this.claimOfficeAddress;
        int iHashCode8 = (iHashCode7 + (contactAddress == null ? 0 : contactAddress.hashCode())) * 31;
        String str4 = this.claimNumber;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.claimReferenceId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ClaimType claimType = this.claimType;
        int iHashCode11 = (iHashCode10 + (claimType == null ? 0 : claimType.hashCode())) * 31;
        PayerType payerType = this.payerType;
        int iHashCode12 = (iHashCode11 + (payerType == null ? 0 : payerType.hashCode())) * 31;
        Double d = this.insurerPrepaidAmount;
        int iHashCode13 = (iHashCode12 + (d == null ? 0 : d.hashCode())) * 31;
        LossType lossType = this.lossType;
        int iHashCode14 = (iHashCode13 + (lossType == null ? 0 : lossType.hashCode())) * 31;
        String str6 = this.lossTypeCode;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.lossTypeCategory;
        int iHashCode16 = (iHashCode15 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.lossTypeDescription;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        LocalDateTime localDateTime = this.lossDate;
        int iHashCode18 = (iHashCode17 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str9 = this.lossState;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.assignedDate;
        int iHashCode20 = (iHashCode19 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        AuthorizedToPay authorizedToPay = this.okToPay;
        int iHashCode21 = (iHashCode20 + (authorizedToPay == null ? 0 : authorizedToPay.hashCode())) * 31;
        String str10 = this.insuranceCompanyCode;
        int iHashCode22 = (iHashCode21 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Double d2 = this.deductibleAmount;
        int iHashCode23 = (iHashCode22 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.deductibleCreditAmount;
        int iHashCode24 = (iHashCode23 + (d3 == null ? 0 : d3.hashCode())) * 31;
        InsuranceDeductibleType insuranceDeductibleType = this.deductibleType;
        int iHashCode25 = (iHashCode24 + (insuranceDeductibleType == null ? 0 : insuranceDeductibleType.hashCode())) * 31;
        AssignmentType assignmentType = this.insuranceAssignmentType;
        int iHashCode26 = (iHashCode25 + (assignmentType == null ? 0 : assignmentType.hashCode())) * 31;
        String str11 = this.routingCompanyCode;
        int iHashCode27 = (iHashCode26 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.routingCompanyName;
        int iHashCode28 = (iHashCode27 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.claimOfficeCode;
        int iHashCode29 = (iHashCode28 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool = this.replacementCostOption;
        int iHashCode30 = (iHashCode29 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str14 = this.estimatorNotes;
        int iHashCode31 = (iHashCode30 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool2 = this.isLossDateTimeInUtc;
        int iHashCode32 = (iHashCode31 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str15 = this.underwritingCompany;
        int iHashCode33 = (iHashCode32 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.cccMailboxId;
        int iHashCode34 = (iHashCode33 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.lossNotes;
        int iHashCode35 = (iHashCode34 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.catastropheCode;
        int iHashCode36 = (iHashCode35 + (str18 == null ? 0 : str18.hashCode())) * 31;
        InjuryIndicator injuryIndicator = this.injuryIndicator;
        int iHashCode37 = (iHashCode36 + (injuryIndicator == null ? 0 : injuryIndicator.hashCode())) * 31;
        LocalDateTime localDateTime3 = this.lossReportedDate;
        int iHashCode38 = (iHashCode37 + (localDateTime3 == null ? 0 : localDateTime3.hashCode())) * 31;
        Boolean bool3 = this.isLossReportedDateTimeInUtc;
        int iHashCode39 = (iHashCode38 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str19 = this.claimSummaryNote;
        return iHashCode39 + (str19 != null ? str19.hashCode() : 0);
    }

    public String toString() {
        return "InsuranceContact(id=" + this.id + ", contactType=" + this.contactType + ", isPreferred=" + this.isPreferred + ", clientId=" + this.clientId + ", isAssignment=" + this.isAssignment + ", insuranceCompanyName=" + this.insuranceCompanyName + ", claimOfficeName=" + this.claimOfficeName + ", primaryPhoneNumber=" + this.primaryPhoneNumber + ", alternatePhoneNumber=" + this.alternatePhoneNumber + ", claimOfficeAddress=" + this.claimOfficeAddress + ", claimNumber=" + this.claimNumber + ", claimReferenceId=" + this.claimReferenceId + ", claimType=" + this.claimType + ", payerType=" + this.payerType + ", insurerPrepaidAmount=" + this.insurerPrepaidAmount + ", lossType=" + this.lossType + ", lossTypeCode=" + this.lossTypeCode + ", lossTypeCategory=" + this.lossTypeCategory + ", lossTypeDescription=" + this.lossTypeDescription + ", lossDate=" + this.lossDate + ", lossState=" + this.lossState + ", assignedDate=" + this.assignedDate + ", okToPay=" + this.okToPay + ", insuranceCompanyCode=" + this.insuranceCompanyCode + ", deductibleAmount=" + this.deductibleAmount + ", deductibleCreditAmount=" + this.deductibleCreditAmount + ", deductibleType=" + this.deductibleType + ", insuranceAssignmentType=" + this.insuranceAssignmentType + ", routingCompanyCode=" + this.routingCompanyCode + ", routingCompanyName=" + this.routingCompanyName + ", claimOfficeCode=" + this.claimOfficeCode + ", replacementCostOption=" + this.replacementCostOption + ", estimatorNotes=" + this.estimatorNotes + ", isLossDateTimeInUtc=" + this.isLossDateTimeInUtc + ", underwritingCompany=" + this.underwritingCompany + ", cccMailboxId=" + this.cccMailboxId + ", lossNotes=" + this.lossNotes + ", catastropheCode=" + this.catastropheCode + ", injuryIndicator=" + this.injuryIndicator + ", lossReportedDate=" + this.lossReportedDate + ", isLossReportedDateTimeInUtc=" + this.isLossReportedDateTimeInUtc + ", claimSummaryNote=" + this.claimSummaryNote + ")";
    }

    /* JADX INFO: compiled from: InsuranceContact.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InsuranceContact> serializer() {
            return InsuranceContact$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InsuranceContact(int i, int i2, int i3, ContactType contactType, boolean z, String str, boolean z2, String str2, String str3, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactAddress contactAddress, String str4, String str5, ClaimType claimType, PayerType payerType, Double d, LossType lossType, String str6, String str7, String str8, LocalDateTime localDateTime, String str9, LocalDateTime localDateTime2, AuthorizedToPay authorizedToPay, String str10, Double d2, Double d3, InsuranceDeductibleType insuranceDeductibleType, AssignmentType assignmentType, String str11, String str12, String str13, Boolean bool, String str14, Boolean bool2, String str15, String str16, String str17, String str18, InjuryIndicator injuryIndicator, LocalDateTime localDateTime3, Boolean bool3, String str19, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = 0;
        } else {
            this.id = i3;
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
            this.isAssignment = false;
        } else {
            this.isAssignment = z2;
        }
        if ((i & 32) == 0) {
            this.insuranceCompanyName = null;
        } else {
            this.insuranceCompanyName = str2;
        }
        if ((i & 64) == 0) {
            this.claimOfficeName = null;
        } else {
            this.claimOfficeName = str3;
        }
        if ((i & 128) == 0) {
            this.primaryPhoneNumber = null;
        } else {
            this.primaryPhoneNumber = contactPhoneInformation;
        }
        if ((i & 256) == 0) {
            this.alternatePhoneNumber = null;
        } else {
            this.alternatePhoneNumber = contactPhoneInformation2;
        }
        if ((i & 512) == 0) {
            this.claimOfficeAddress = null;
        } else {
            this.claimOfficeAddress = contactAddress;
        }
        if ((i & 1024) == 0) {
            this.claimNumber = null;
        } else {
            this.claimNumber = str4;
        }
        if ((i & 2048) == 0) {
            this.claimReferenceId = null;
        } else {
            this.claimReferenceId = str5;
        }
        if ((i & 4096) == 0) {
            this.claimType = null;
        } else {
            this.claimType = claimType;
        }
        if ((i & 8192) == 0) {
            this.payerType = null;
        } else {
            this.payerType = payerType;
        }
        if ((i & 16384) == 0) {
            this.insurerPrepaidAmount = null;
        } else {
            this.insurerPrepaidAmount = d;
        }
        if ((32768 & i) == 0) {
            this.lossType = null;
        } else {
            this.lossType = lossType;
        }
        if ((65536 & i) == 0) {
            this.lossTypeCode = null;
        } else {
            this.lossTypeCode = str6;
        }
        if ((131072 & i) == 0) {
            this.lossTypeCategory = null;
        } else {
            this.lossTypeCategory = str7;
        }
        if ((262144 & i) == 0) {
            this.lossTypeDescription = null;
        } else {
            this.lossTypeDescription = str8;
        }
        if ((524288 & i) == 0) {
            this.lossDate = null;
        } else {
            this.lossDate = localDateTime;
        }
        if ((1048576 & i) == 0) {
            this.lossState = null;
        } else {
            this.lossState = str9;
        }
        if ((2097152 & i) == 0) {
            this.assignedDate = null;
        } else {
            this.assignedDate = localDateTime2;
        }
        if ((4194304 & i) == 0) {
            this.okToPay = null;
        } else {
            this.okToPay = authorizedToPay;
        }
        if ((8388608 & i) == 0) {
            this.insuranceCompanyCode = null;
        } else {
            this.insuranceCompanyCode = str10;
        }
        if ((16777216 & i) == 0) {
            this.deductibleAmount = null;
        } else {
            this.deductibleAmount = d2;
        }
        if ((33554432 & i) == 0) {
            this.deductibleCreditAmount = null;
        } else {
            this.deductibleCreditAmount = d3;
        }
        if ((67108864 & i) == 0) {
            this.deductibleType = null;
        } else {
            this.deductibleType = insuranceDeductibleType;
        }
        if ((134217728 & i) == 0) {
            this.insuranceAssignmentType = null;
        } else {
            this.insuranceAssignmentType = assignmentType;
        }
        if ((268435456 & i) == 0) {
            this.routingCompanyCode = null;
        } else {
            this.routingCompanyCode = str11;
        }
        if ((536870912 & i) == 0) {
            this.routingCompanyName = null;
        } else {
            this.routingCompanyName = str12;
        }
        if ((1073741824 & i) == 0) {
            this.claimOfficeCode = null;
        } else {
            this.claimOfficeCode = str13;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.replacementCostOption = null;
        } else {
            this.replacementCostOption = bool;
        }
        if ((i2 & 1) == 0) {
            this.estimatorNotes = null;
        } else {
            this.estimatorNotes = str14;
        }
        if ((i2 & 2) == 0) {
            this.isLossDateTimeInUtc = null;
        } else {
            this.isLossDateTimeInUtc = bool2;
        }
        if ((i2 & 4) == 0) {
            this.underwritingCompany = null;
        } else {
            this.underwritingCompany = str15;
        }
        if ((i2 & 8) == 0) {
            this.cccMailboxId = null;
        } else {
            this.cccMailboxId = str16;
        }
        if ((i2 & 16) == 0) {
            this.lossNotes = null;
        } else {
            this.lossNotes = str17;
        }
        if ((i2 & 32) == 0) {
            this.catastropheCode = null;
        } else {
            this.catastropheCode = str18;
        }
        if ((i2 & 64) == 0) {
            this.injuryIndicator = null;
        } else {
            this.injuryIndicator = injuryIndicator;
        }
        if ((i2 & 128) == 0) {
            this.lossReportedDate = null;
        } else {
            this.lossReportedDate = localDateTime3;
        }
        if ((i2 & 256) == 0) {
            this.isLossReportedDateTimeInUtc = null;
        } else {
            this.isLossReportedDateTimeInUtc = bool3;
        }
        if ((i2 & 512) == 0) {
            this.claimSummaryNote = null;
        } else {
            this.claimSummaryNote = str19;
        }
    }

    public InsuranceContact(int i, ContactType contactType, boolean z, String str, boolean z2, String str2, String str3, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactAddress contactAddress, String str4, String str5, ClaimType claimType, PayerType payerType, Double d, LossType lossType, String str6, String str7, String str8, LocalDateTime localDateTime, String str9, LocalDateTime localDateTime2, AuthorizedToPay authorizedToPay, String str10, Double d2, Double d3, InsuranceDeductibleType insuranceDeductibleType, AssignmentType assignmentType, String str11, String str12, String str13, Boolean bool, String str14, Boolean bool2, String str15, String str16, String str17, String str18, InjuryIndicator injuryIndicator, LocalDateTime localDateTime3, Boolean bool3, String str19) {
        this.id = i;
        this.contactType = contactType;
        this.isPreferred = z;
        this.clientId = str;
        this.isAssignment = z2;
        this.insuranceCompanyName = str2;
        this.claimOfficeName = str3;
        this.primaryPhoneNumber = contactPhoneInformation;
        this.alternatePhoneNumber = contactPhoneInformation2;
        this.claimOfficeAddress = contactAddress;
        this.claimNumber = str4;
        this.claimReferenceId = str5;
        this.claimType = claimType;
        this.payerType = payerType;
        this.insurerPrepaidAmount = d;
        this.lossType = lossType;
        this.lossTypeCode = str6;
        this.lossTypeCategory = str7;
        this.lossTypeDescription = str8;
        this.lossDate = localDateTime;
        this.lossState = str9;
        this.assignedDate = localDateTime2;
        this.okToPay = authorizedToPay;
        this.insuranceCompanyCode = str10;
        this.deductibleAmount = d2;
        this.deductibleCreditAmount = d3;
        this.deductibleType = insuranceDeductibleType;
        this.insuranceAssignmentType = assignmentType;
        this.routingCompanyCode = str11;
        this.routingCompanyName = str12;
        this.claimOfficeCode = str13;
        this.replacementCostOption = bool;
        this.estimatorNotes = str14;
        this.isLossDateTimeInUtc = bool2;
        this.underwritingCompany = str15;
        this.cccMailboxId = str16;
        this.lossNotes = str17;
        this.catastropheCode = str18;
        this.injuryIndicator = injuryIndicator;
        this.lossReportedDate = localDateTime3;
        this.isLossReportedDateTimeInUtc = bool3;
        this.claimSummaryNote = str19;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(InsuranceContact self, CompositeEncoder output, SerialDescriptor serialDesc) {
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
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isAssignment) {
            output.encodeBooleanElement(serialDesc, 4, self.isAssignment);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.insuranceCompanyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.insuranceCompanyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.claimOfficeName != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.claimOfficeName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.primaryPhoneNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, ContactPhoneInformation$$serializer.INSTANCE, self.primaryPhoneNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.alternatePhoneNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, ContactPhoneInformation$$serializer.INSTANCE, self.alternatePhoneNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.claimOfficeAddress != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, ContactAddress$$serializer.INSTANCE, self.claimOfficeAddress);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.claimNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.claimNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.claimReferenceId != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.claimReferenceId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.claimType != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.claimType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.payerType != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.payerType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.insurerPrepaidAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, DoubleSerializer.INSTANCE, self.insurerPrepaidAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.lossType != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.lossType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.lossTypeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.lossTypeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.lossTypeCategory != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.lossTypeCategory);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.lossTypeDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, StringSerializer.INSTANCE, self.lossTypeDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.lossDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, lazyArr[19].getValue(), self.lossDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.lossState != null) {
            output.encodeNullableSerializableElement(serialDesc, 20, StringSerializer.INSTANCE, self.lossState);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.assignedDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 21, lazyArr[21].getValue(), self.assignedDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.okToPay != null) {
            output.encodeNullableSerializableElement(serialDesc, 22, lazyArr[22].getValue(), self.okToPay);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.insuranceCompanyCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 23, StringSerializer.INSTANCE, self.insuranceCompanyCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.deductibleAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 24, DoubleSerializer.INSTANCE, self.deductibleAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.deductibleCreditAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, DoubleSerializer.INSTANCE, self.deductibleCreditAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.deductibleType != null) {
            output.encodeNullableSerializableElement(serialDesc, 26, lazyArr[26].getValue(), self.deductibleType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.insuranceAssignmentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 27, lazyArr[27].getValue(), self.insuranceAssignmentType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 28) || self.routingCompanyCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 28, StringSerializer.INSTANCE, self.routingCompanyCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 29) || self.routingCompanyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 29, StringSerializer.INSTANCE, self.routingCompanyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 30) || self.claimOfficeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 30, StringSerializer.INSTANCE, self.claimOfficeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 31) || self.replacementCostOption != null) {
            output.encodeNullableSerializableElement(serialDesc, 31, BooleanSerializer.INSTANCE, self.replacementCostOption);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 32) || self.estimatorNotes != null) {
            output.encodeNullableSerializableElement(serialDesc, 32, StringSerializer.INSTANCE, self.estimatorNotes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 33) || self.isLossDateTimeInUtc != null) {
            output.encodeNullableSerializableElement(serialDesc, 33, BooleanSerializer.INSTANCE, self.isLossDateTimeInUtc);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 34) || self.underwritingCompany != null) {
            output.encodeNullableSerializableElement(serialDesc, 34, StringSerializer.INSTANCE, self.underwritingCompany);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 35) || self.cccMailboxId != null) {
            output.encodeNullableSerializableElement(serialDesc, 35, StringSerializer.INSTANCE, self.cccMailboxId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 36) || self.lossNotes != null) {
            output.encodeNullableSerializableElement(serialDesc, 36, StringSerializer.INSTANCE, self.lossNotes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 37) || self.catastropheCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 37, StringSerializer.INSTANCE, self.catastropheCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 38) || self.injuryIndicator != null) {
            output.encodeNullableSerializableElement(serialDesc, 38, lazyArr[38].getValue(), self.injuryIndicator);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 39) || self.lossReportedDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 39, lazyArr[39].getValue(), self.lossReportedDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 40) || self.isLossReportedDateTimeInUtc != null) {
            output.encodeNullableSerializableElement(serialDesc, 40, BooleanSerializer.INSTANCE, self.isLossReportedDateTimeInUtc);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 41) && self.claimSummaryNote == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 41, StringSerializer.INSTANCE, self.claimSummaryNote);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InsuranceContact(int i, ContactType contactType, boolean z, String str, boolean z2, String str2, String str3, ContactPhoneInformation contactPhoneInformation, ContactPhoneInformation contactPhoneInformation2, ContactAddress contactAddress, String str4, String str5, ClaimType claimType, PayerType payerType, Double d, LossType lossType, String str6, String str7, String str8, LocalDateTime localDateTime, String str9, LocalDateTime localDateTime2, AuthorizedToPay authorizedToPay, String str10, Double d2, Double d3, InsuranceDeductibleType insuranceDeductibleType, AssignmentType assignmentType, String str11, String str12, String str13, Boolean bool, String str14, Boolean bool2, String str15, String str16, String str17, String str18, InjuryIndicator injuryIndicator, LocalDateTime localDateTime3, Boolean bool3, String str19, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        int i4 = (i2 & 1) != 0 ? 0 : i;
        ContactType contactType2 = (i2 & 2) != 0 ? null : contactType;
        boolean z3 = (i2 & 4) != 0 ? false : z;
        String str20 = (i2 & 8) != 0 ? null : str;
        boolean z4 = (i2 & 16) == 0 ? z2 : false;
        String str21 = (i2 & 32) != 0 ? null : str2;
        String str22 = (i2 & 64) != 0 ? null : str3;
        ContactPhoneInformation contactPhoneInformation3 = (i2 & 128) != 0 ? null : contactPhoneInformation;
        ContactPhoneInformation contactPhoneInformation4 = (i2 & 256) != 0 ? null : contactPhoneInformation2;
        ContactAddress contactAddress2 = (i2 & 512) != 0 ? null : contactAddress;
        String str23 = (i2 & 1024) != 0 ? null : str4;
        String str24 = (i2 & 2048) != 0 ? null : str5;
        ClaimType claimType2 = (i2 & 4096) != 0 ? null : claimType;
        PayerType payerType2 = (i2 & 8192) != 0 ? null : payerType;
        this(i4, contactType2, z3, str20, z4, str21, str22, contactPhoneInformation3, contactPhoneInformation4, contactAddress2, str23, str24, claimType2, payerType2, (i2 & 16384) != 0 ? null : d, (i2 & 32768) != 0 ? null : lossType, (i2 & 65536) != 0 ? null : str6, (i2 & 131072) != 0 ? null : str7, (i2 & 262144) != 0 ? null : str8, (i2 & 524288) != 0 ? null : localDateTime, (i2 & 1048576) != 0 ? null : str9, (i2 & 2097152) != 0 ? null : localDateTime2, (i2 & 4194304) != 0 ? null : authorizedToPay, (i2 & 8388608) != 0 ? null : str10, (i2 & 16777216) != 0 ? null : d2, (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? null : d3, (i2 & 67108864) != 0 ? null : insuranceDeductibleType, (i2 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? null : assignmentType, (i2 & 268435456) != 0 ? null : str11, (i2 & GroupFlagsKt.HasMovableContentFlag) != 0 ? null : str12, (i2 & 1073741824) != 0 ? null : str13, (i2 & Integer.MIN_VALUE) != 0 ? null : bool, (i3 & 1) != 0 ? null : str14, (i3 & 2) != 0 ? null : bool2, (i3 & 4) != 0 ? null : str15, (i3 & 8) != 0 ? null : str16, (i3 & 16) != 0 ? null : str17, (i3 & 32) != 0 ? null : str18, (i3 & 64) != 0 ? null : injuryIndicator, (i3 & 128) != 0 ? null : localDateTime3, (i3 & 256) != 0 ? null : bool3, (i3 & 512) != 0 ? null : str19);
    }

    public final int getId() {
        return this.id;
    }

    public final ContactType getContactType() {
        return this.contactType;
    }

    public final boolean isPreferred() {
        return this.isPreferred;
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final boolean isAssignment() {
        return this.isAssignment;
    }

    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    public final String getClaimOfficeName() {
        return this.claimOfficeName;
    }

    public final ContactPhoneInformation getPrimaryPhoneNumber() {
        return this.primaryPhoneNumber;
    }

    public final ContactPhoneInformation getAlternatePhoneNumber() {
        return this.alternatePhoneNumber;
    }

    public final ContactAddress getClaimOfficeAddress() {
        return this.claimOfficeAddress;
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final String getClaimReferenceId() {
        return this.claimReferenceId;
    }

    public final ClaimType getClaimType() {
        return this.claimType;
    }

    public final PayerType getPayerType() {
        return this.payerType;
    }

    public final Double getInsurerPrepaidAmount() {
        return this.insurerPrepaidAmount;
    }

    public final LossType getLossType() {
        return this.lossType;
    }

    public final String getLossTypeCode() {
        return this.lossTypeCode;
    }

    public final String getLossTypeCategory() {
        return this.lossTypeCategory;
    }

    public final String getLossTypeDescription() {
        return this.lossTypeDescription;
    }

    public final LocalDateTime getLossDate() {
        return this.lossDate;
    }

    public final String getLossState() {
        return this.lossState;
    }

    public final LocalDateTime getAssignedDate() {
        return this.assignedDate;
    }

    public final AuthorizedToPay getOkToPay() {
        return this.okToPay;
    }

    public final String getInsuranceCompanyCode() {
        return this.insuranceCompanyCode;
    }

    public final Double getDeductibleAmount() {
        return this.deductibleAmount;
    }

    public final Double getDeductibleCreditAmount() {
        return this.deductibleCreditAmount;
    }

    public final InsuranceDeductibleType getDeductibleType() {
        return this.deductibleType;
    }

    public final AssignmentType getInsuranceAssignmentType() {
        return this.insuranceAssignmentType;
    }

    public final String getRoutingCompanyCode() {
        return this.routingCompanyCode;
    }

    public final String getRoutingCompanyName() {
        return this.routingCompanyName;
    }

    public final String getClaimOfficeCode() {
        return this.claimOfficeCode;
    }

    public final Boolean getReplacementCostOption() {
        return this.replacementCostOption;
    }

    public final String getEstimatorNotes() {
        return this.estimatorNotes;
    }

    public final Boolean isLossDateTimeInUtc() {
        return this.isLossDateTimeInUtc;
    }

    public final String getUnderwritingCompany() {
        return this.underwritingCompany;
    }

    public final String getCccMailboxId() {
        return this.cccMailboxId;
    }

    public final String getLossNotes() {
        return this.lossNotes;
    }

    public final String getCatastropheCode() {
        return this.catastropheCode;
    }

    public final InjuryIndicator getInjuryIndicator() {
        return this.injuryIndicator;
    }

    public final LocalDateTime getLossReportedDate() {
        return this.lossReportedDate;
    }

    public final Boolean isLossReportedDateTimeInUtc() {
        return this.isLossReportedDateTimeInUtc;
    }

    public final String getClaimSummaryNote() {
        return this.claimSummaryNote;
    }
}
