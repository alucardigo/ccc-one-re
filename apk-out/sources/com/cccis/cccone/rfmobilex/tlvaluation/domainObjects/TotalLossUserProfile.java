package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.view.InputDeviceCompat;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.estimating.EstimatingTotalLossConditionCommentsType;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TotalLossUserProfile.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bs\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ¾\u00012\u00020\u0001:\u0004½\u0001¾\u0001B÷\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\t\u0012\b\b\u0002\u0010\u0017\u001a\u00020\t\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u0012\b\b\u0002\u0010\u001d\u001a\u00020\t\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001f\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\t\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\b\b\u0002\u0010&\u001a\u00020\t\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020%\u0012\b\b\u0002\u0010*\u001a\u00020\t\u0012\b\b\u0002\u0010+\u001a\u00020\t\u0012\b\b\u0002\u0010,\u001a\u00020\t\u0012\b\b\u0002\u0010-\u001a\u00020.\u0012\b\b\u0002\u0010/\u001a\u00020\t\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u0003\u0012\b\b\u0002\u00102\u001a\u00020\t\u0012\b\b\u0002\u00103\u001a\u00020\t\u0012\b\b\u0002\u00104\u001a\u00020\t\u0012\b\b\u0002\u00105\u001a\u00020\t\u0012\b\b\u0002\u00106\u001a\u00020%\u0012\b\b\u0002\u00107\u001a\u00020\t\u0012\b\b\u0002\u00108\u001a\u00020%\u0012\b\b\u0002\u00109\u001a\u00020\t\u0012\b\b\u0002\u0010:\u001a\u00020\t\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<¢\u0006\u0004\b=\u0010>BË\u0003\b\u0010\u0012\u0006\u0010?\u001a\u00020%\u0012\u0006\u0010@\u001a\u00020%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\t\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\u0006\u0010\u0017\u001a\u00020\t\u0012\u0006\u0010\u0018\u001a\u00020\t\u0012\u0006\u0010\u0019\u001a\u00020\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001b\u001a\u00020\t\u0012\u0006\u0010\u001c\u001a\u00020\t\u0012\u0006\u0010\u001d\u001a\u00020\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\u0006\u0010 \u001a\u00020\t\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010#\u001a\u00020\t\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020\t\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010)\u001a\u00020%\u0012\u0006\u0010*\u001a\u00020\t\u0012\u0006\u0010+\u001a\u00020\t\u0012\u0006\u0010,\u001a\u00020\t\u0012\b\u0010-\u001a\u0004\u0018\u00010.\u0012\u0006\u0010/\u001a\u00020\t\u0012\b\u00100\u001a\u0004\u0018\u00010\u0003\u0012\b\u00101\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u00102\u001a\u00020\t\u0012\u0006\u00103\u001a\u00020\t\u0012\u0006\u00104\u001a\u00020\t\u0012\u0006\u00105\u001a\u00020\t\u0012\u0006\u00106\u001a\u00020%\u0012\u0006\u00107\u001a\u00020\t\u0012\u0006\u00108\u001a\u00020%\u0012\u0006\u00109\u001a\u00020\t\u0012\u0006\u0010:\u001a\u00020\t\u0012\b\u0010;\u001a\u0004\u0018\u00010<\u0012\b\u0010A\u001a\u0004\u0018\u00010B¢\u0006\u0004\b=\u0010CJ\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u000bHÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\tHÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0010HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u008b\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0094\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0095\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0096\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010\u0097\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u0098\u0001\u001a\u00020\"HÆ\u0003J\n\u0010\u0099\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u009a\u0001\u001a\u00020%HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\tHÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020%HÆ\u0003J\n\u0010\u009f\u0001\u001a\u00020\tHÆ\u0003J\n\u0010 \u0001\u001a\u00020\tHÆ\u0003J\n\u0010¡\u0001\u001a\u00020\tHÆ\u0003J\n\u0010¢\u0001\u001a\u00020.HÆ\u0003J\n\u0010£\u0001\u001a\u00020\tHÆ\u0003J\n\u0010¤\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¥\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010¦\u0001\u001a\u00020\tHÆ\u0003J\n\u0010§\u0001\u001a\u00020\tHÆ\u0003J\n\u0010¨\u0001\u001a\u00020\tHÆ\u0003J\n\u0010©\u0001\u001a\u00020\tHÆ\u0003J\n\u0010ª\u0001\u001a\u00020%HÆ\u0003J\n\u0010«\u0001\u001a\u00020\tHÆ\u0003J\n\u0010¬\u0001\u001a\u00020%HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020\tHÆ\u0003J\n\u0010®\u0001\u001a\u00020\tHÆ\u0003J\f\u0010¯\u0001\u001a\u0004\u0018\u00010<HÆ\u0003Jþ\u0003\u0010°\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\t2\b\b\u0002\u0010\u001d\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\t2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020\t2\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020\t2\b\b\u0002\u0010+\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020\t2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\t2\b\b\u0002\u00100\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u00020\t2\b\b\u0002\u00103\u001a\u00020\t2\b\b\u0002\u00104\u001a\u00020\t2\b\b\u0002\u00105\u001a\u00020\t2\b\b\u0002\u00106\u001a\u00020%2\b\b\u0002\u00107\u001a\u00020\t2\b\b\u0002\u00108\u001a\u00020%2\b\b\u0002\u00109\u001a\u00020\t2\b\b\u0002\u0010:\u001a\u00020\t2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<HÆ\u0001J\u0016\u0010±\u0001\u001a\u00020\t2\t\u0010²\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010³\u0001\u001a\u00020%HÖ\u0081\u0004J\u000b\u0010´\u0001\u001a\u00020\u0003HÖ\u0081\u0004J-\u0010µ\u0001\u001a\u00030¶\u00012\u0007\u0010·\u0001\u001a\u00020\u00002\b\u0010¸\u0001\u001a\u00030¹\u00012\b\u0010º\u0001\u001a\u00030»\u0001H\u0001¢\u0006\u0003\b¼\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010ER\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010ER\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bN\u0010KR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010ER\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010ER\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bS\u0010KR\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bT\u0010KR\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bU\u0010KR\u0011\u0010\u0014\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bV\u0010KR\u0011\u0010\u0015\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bW\u0010KR\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bX\u0010KR\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bY\u0010KR\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010KR\u0011\u0010\u0019\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b[\u0010KR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010ER\u0011\u0010\u001b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b]\u0010KR\u0011\u0010\u001c\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b^\u0010KR\u0011\u0010\u001d\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b_\u0010KR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b`\u0010aR\u0011\u0010 \u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bb\u0010KR\u0011\u0010!\u001a\u00020\"¢\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0011\u0010#\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\be\u0010KR\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u0011\u0010&\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bh\u0010KR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010ER\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010ER\u0011\u0010)\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\bk\u0010gR\u0011\u0010*\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bl\u0010KR\u0011\u0010+\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bm\u0010KR\u0011\u0010,\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bn\u0010KR\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u0011\u0010/\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bq\u0010KR\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010ER\u0011\u00101\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010ER\u0011\u00102\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bt\u0010KR\u0011\u00103\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bu\u0010KR\u0011\u00104\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bv\u0010KR\u0011\u00105\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bw\u0010KR\u0011\u00106\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\bx\u0010gR\u0011\u00107\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\by\u0010KR\u0011\u00108\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\bz\u0010gR\u0011\u00109\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b{\u0010KR\u0011\u0010:\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b|\u0010KR\u0013\u0010;\u001a\u0004\u0018\u00010<¢\u0006\b\n\u0000\u001a\u0004\b}\u0010~¨\u0006¿\u0001"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;", "", "userId", "", "companyCode", "officeShortName", "conditionAvailable", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionType;", "conditionAvailableSpecified", "", "conditionAvailableOrig", "", "conditionAvailableOrigSpecified", "ecaCategoryType", "ecaRatingType", "conditionComments", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/estimating/EstimatingTotalLossConditionCommentsType;", "conditionCommentsSpecified", "inputOnNewVehicles", "inputOnNewVehiclesSpecified", "inputOnOlderVehicles", "inputOnOlderVehiclesSpecified", "refurbishmentAvailable", "refurbishmentAvailableSpecified", "allowInputOfSalvageInfo", "allowInputOfSalvageInfoSpecified", "aspaPoolID", "printVehicleHistorySpecified", "printVehicleRecallsSpecified", "printPriceTrendsGraphSpecified", "prePostTaxOption", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossPrePostTaxType;", "prePostTaxOptionSpecified", "locatorServicePrompt", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/RequirementType;", "locatorServicePromptSpecified", "locatorPromptYears", "", "locatorPromptYearsSpecified", "superGroupCarsCode", "superGroupTrucksCode", "region", "regionSpecified", "conditionDescFlag", "conditionDescFlagSpecified", "conditionGenericDescFlag", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossGenericConditionDescriptionType;", "conditionGenericDescFlagSpecified", "unUsed", "lastUpdatedDate", "lastUpdatedDateSpecified", "quickComUser", "quickComUserSpecified", "returnRespSpecified", "oldECARatingType", "oldECARatingTypeSpecified", "oldECACategoryType", "oldECACategoryTypeSpecified", "productTypeSpecified", "calculationTaxType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionType;ZSZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/estimating/EstimatingTotalLossConditionCommentsType;ZZZZZZZZZLjava/lang/String;ZZZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossPrePostTaxType;ZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/RequirementType;ZIZLjava/lang/String;Ljava/lang/String;IZZZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossGenericConditionDescriptionType;ZLjava/lang/String;Ljava/lang/String;ZZZZIZIZZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;)V", "seen0", "seen1", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionType;ZSZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/estimating/EstimatingTotalLossConditionCommentsType;ZZZZZZZZZLjava/lang/String;ZZZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossPrePostTaxType;ZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/RequirementType;ZIZLjava/lang/String;Ljava/lang/String;IZZZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossGenericConditionDescriptionType;ZLjava/lang/String;Ljava/lang/String;ZZZZIZIZZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUserId", "()Ljava/lang/String;", "getCompanyCode", "getOfficeShortName", "getConditionAvailable", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionType;", "getConditionAvailableSpecified", "()Z", "getConditionAvailableOrig", "()S", "getConditionAvailableOrigSpecified", "getEcaCategoryType", "getEcaRatingType", "getConditionComments", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/estimating/EstimatingTotalLossConditionCommentsType;", "getConditionCommentsSpecified", "getInputOnNewVehicles", "getInputOnNewVehiclesSpecified", "getInputOnOlderVehicles", "getInputOnOlderVehiclesSpecified", "getRefurbishmentAvailable", "getRefurbishmentAvailableSpecified", "getAllowInputOfSalvageInfo", "getAllowInputOfSalvageInfoSpecified", "getAspaPoolID", "getPrintVehicleHistorySpecified", "getPrintVehicleRecallsSpecified", "getPrintPriceTrendsGraphSpecified", "getPrePostTaxOption", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossPrePostTaxType;", "getPrePostTaxOptionSpecified", "getLocatorServicePrompt", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/RequirementType;", "getLocatorServicePromptSpecified", "getLocatorPromptYears", "()I", "getLocatorPromptYearsSpecified", "getSuperGroupCarsCode", "getSuperGroupTrucksCode", "getRegion", "getRegionSpecified", "getConditionDescFlag", "getConditionDescFlagSpecified", "getConditionGenericDescFlag", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossGenericConditionDescriptionType;", "getConditionGenericDescFlagSpecified", "getUnUsed", "getLastUpdatedDate", "getLastUpdatedDateSpecified", "getQuickComUser", "getQuickComUserSpecified", "getReturnRespSpecified", "getOldECARatingType", "getOldECARatingTypeSpecified", "getOldECACategoryType", "getOldECACategoryTypeSpecified", "getProductTypeSpecified", "getCalculationTaxType", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TotalLossUserProfile {
    private final boolean allowInputOfSalvageInfo;
    private final boolean allowInputOfSalvageInfoSpecified;
    private final String aspaPoolID;
    private final TotalLossCalculationTaxType calculationTaxType;
    private final String companyCode;
    private final TotalLossConditionType conditionAvailable;
    private final short conditionAvailableOrig;
    private final boolean conditionAvailableOrigSpecified;
    private final boolean conditionAvailableSpecified;
    private final EstimatingTotalLossConditionCommentsType conditionComments;
    private final boolean conditionCommentsSpecified;
    private final boolean conditionDescFlag;
    private final boolean conditionDescFlagSpecified;
    private final TotalLossGenericConditionDescriptionType conditionGenericDescFlag;
    private final boolean conditionGenericDescFlagSpecified;
    private final String ecaCategoryType;
    private final String ecaRatingType;
    private final boolean inputOnNewVehicles;
    private final boolean inputOnNewVehiclesSpecified;
    private final boolean inputOnOlderVehicles;
    private final boolean inputOnOlderVehiclesSpecified;
    private final String lastUpdatedDate;
    private final boolean lastUpdatedDateSpecified;
    private final int locatorPromptYears;
    private final boolean locatorPromptYearsSpecified;
    private final RequirementType locatorServicePrompt;
    private final boolean locatorServicePromptSpecified;
    private final String officeShortName;
    private final int oldECACategoryType;
    private final boolean oldECACategoryTypeSpecified;
    private final int oldECARatingType;
    private final boolean oldECARatingTypeSpecified;
    private final TotalLossPrePostTaxType prePostTaxOption;
    private final boolean prePostTaxOptionSpecified;
    private final boolean printPriceTrendsGraphSpecified;
    private final boolean printVehicleHistorySpecified;
    private final boolean printVehicleRecallsSpecified;
    private final boolean productTypeSpecified;
    private final boolean quickComUser;
    private final boolean quickComUserSpecified;
    private final boolean refurbishmentAvailable;
    private final boolean refurbishmentAvailableSpecified;
    private final int region;
    private final boolean regionSpecified;
    private final boolean returnRespSpecified;
    private final String superGroupCarsCode;
    private final String superGroupTrucksCode;
    private final String unUsed;
    private final String userId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossUserProfile._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossUserProfile._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossUserProfile._childSerializers$_anonymous_$1();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossUserProfile._childSerializers$_anonymous_$2();
        }
    }), null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossUserProfile._childSerializers$_anonymous_$3();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossUserProfile._childSerializers$_anonymous_$4();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TotalLossConditionType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EstimatingTotalLossConditionCommentsType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return TotalLossPrePostTaxType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return RequirementType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return TotalLossGenericConditionDescriptionType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return TotalLossCalculationTaxType.INSTANCE.serializer();
    }

    public static /* synthetic */ TotalLossUserProfile copy$default(TotalLossUserProfile totalLossUserProfile, String str, String str2, String str3, TotalLossConditionType totalLossConditionType, boolean z, short s, boolean z2, String str4, String str5, EstimatingTotalLossConditionCommentsType estimatingTotalLossConditionCommentsType, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String str6, boolean z12, boolean z13, boolean z14, TotalLossPrePostTaxType totalLossPrePostTaxType, boolean z15, RequirementType requirementType, boolean z16, int i, boolean z17, String str7, String str8, int i2, boolean z18, boolean z19, boolean z20, TotalLossGenericConditionDescriptionType totalLossGenericConditionDescriptionType, boolean z21, String str9, String str10, boolean z22, boolean z23, boolean z24, boolean z25, int i3, boolean z26, int i4, boolean z27, boolean z28, TotalLossCalculationTaxType totalLossCalculationTaxType, int i5, int i6, Object obj) {
        String str11 = (i5 & 1) != 0 ? totalLossUserProfile.userId : str;
        return totalLossUserProfile.copy(str11, (i5 & 2) != 0 ? totalLossUserProfile.companyCode : str2, (i5 & 4) != 0 ? totalLossUserProfile.officeShortName : str3, (i5 & 8) != 0 ? totalLossUserProfile.conditionAvailable : totalLossConditionType, (i5 & 16) != 0 ? totalLossUserProfile.conditionAvailableSpecified : z, (i5 & 32) != 0 ? totalLossUserProfile.conditionAvailableOrig : s, (i5 & 64) != 0 ? totalLossUserProfile.conditionAvailableOrigSpecified : z2, (i5 & 128) != 0 ? totalLossUserProfile.ecaCategoryType : str4, (i5 & 256) != 0 ? totalLossUserProfile.ecaRatingType : str5, (i5 & 512) != 0 ? totalLossUserProfile.conditionComments : estimatingTotalLossConditionCommentsType, (i5 & 1024) != 0 ? totalLossUserProfile.conditionCommentsSpecified : z3, (i5 & 2048) != 0 ? totalLossUserProfile.inputOnNewVehicles : z4, (i5 & 4096) != 0 ? totalLossUserProfile.inputOnNewVehiclesSpecified : z5, (i5 & 8192) != 0 ? totalLossUserProfile.inputOnOlderVehicles : z6, (i5 & 16384) != 0 ? totalLossUserProfile.inputOnOlderVehiclesSpecified : z7, (i5 & 32768) != 0 ? totalLossUserProfile.refurbishmentAvailable : z8, (i5 & 65536) != 0 ? totalLossUserProfile.refurbishmentAvailableSpecified : z9, (i5 & 131072) != 0 ? totalLossUserProfile.allowInputOfSalvageInfo : z10, (i5 & 262144) != 0 ? totalLossUserProfile.allowInputOfSalvageInfoSpecified : z11, (i5 & 524288) != 0 ? totalLossUserProfile.aspaPoolID : str6, (i5 & 1048576) != 0 ? totalLossUserProfile.printVehicleHistorySpecified : z12, (i5 & 2097152) != 0 ? totalLossUserProfile.printVehicleRecallsSpecified : z13, (i5 & 4194304) != 0 ? totalLossUserProfile.printPriceTrendsGraphSpecified : z14, (i5 & 8388608) != 0 ? totalLossUserProfile.prePostTaxOption : totalLossPrePostTaxType, (i5 & 16777216) != 0 ? totalLossUserProfile.prePostTaxOptionSpecified : z15, (i5 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? totalLossUserProfile.locatorServicePrompt : requirementType, (i5 & 67108864) != 0 ? totalLossUserProfile.locatorServicePromptSpecified : z16, (i5 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? totalLossUserProfile.locatorPromptYears : i, (i5 & 268435456) != 0 ? totalLossUserProfile.locatorPromptYearsSpecified : z17, (i5 & GroupFlagsKt.HasMovableContentFlag) != 0 ? totalLossUserProfile.superGroupCarsCode : str7, (i5 & 1073741824) != 0 ? totalLossUserProfile.superGroupTrucksCode : str8, (i5 & Integer.MIN_VALUE) != 0 ? totalLossUserProfile.region : i2, (i6 & 1) != 0 ? totalLossUserProfile.regionSpecified : z18, (i6 & 2) != 0 ? totalLossUserProfile.conditionDescFlag : z19, (i6 & 4) != 0 ? totalLossUserProfile.conditionDescFlagSpecified : z20, (i6 & 8) != 0 ? totalLossUserProfile.conditionGenericDescFlag : totalLossGenericConditionDescriptionType, (i6 & 16) != 0 ? totalLossUserProfile.conditionGenericDescFlagSpecified : z21, (i6 & 32) != 0 ? totalLossUserProfile.unUsed : str9, (i6 & 64) != 0 ? totalLossUserProfile.lastUpdatedDate : str10, (i6 & 128) != 0 ? totalLossUserProfile.lastUpdatedDateSpecified : z22, (i6 & 256) != 0 ? totalLossUserProfile.quickComUser : z23, (i6 & 512) != 0 ? totalLossUserProfile.quickComUserSpecified : z24, (i6 & 1024) != 0 ? totalLossUserProfile.returnRespSpecified : z25, (i6 & 2048) != 0 ? totalLossUserProfile.oldECARatingType : i3, (i6 & 4096) != 0 ? totalLossUserProfile.oldECARatingTypeSpecified : z26, (i6 & 8192) != 0 ? totalLossUserProfile.oldECACategoryType : i4, (i6 & 16384) != 0 ? totalLossUserProfile.oldECACategoryTypeSpecified : z27, (i6 & 32768) != 0 ? totalLossUserProfile.productTypeSpecified : z28, (i6 & 65536) != 0 ? totalLossUserProfile.calculationTaxType : totalLossCalculationTaxType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final EstimatingTotalLossConditionCommentsType getConditionComments() {
        return this.conditionComments;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getConditionCommentsSpecified() {
        return this.conditionCommentsSpecified;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getInputOnNewVehicles() {
        return this.inputOnNewVehicles;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getInputOnNewVehiclesSpecified() {
        return this.inputOnNewVehiclesSpecified;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getInputOnOlderVehicles() {
        return this.inputOnOlderVehicles;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getInputOnOlderVehiclesSpecified() {
        return this.inputOnOlderVehiclesSpecified;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getRefurbishmentAvailable() {
        return this.refurbishmentAvailable;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getRefurbishmentAvailableSpecified() {
        return this.refurbishmentAvailableSpecified;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getAllowInputOfSalvageInfo() {
        return this.allowInputOfSalvageInfo;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getAllowInputOfSalvageInfoSpecified() {
        return this.allowInputOfSalvageInfoSpecified;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCompanyCode() {
        return this.companyCode;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAspaPoolID() {
        return this.aspaPoolID;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getPrintVehicleHistorySpecified() {
        return this.printVehicleHistorySpecified;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getPrintVehicleRecallsSpecified() {
        return this.printVehicleRecallsSpecified;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getPrintPriceTrendsGraphSpecified() {
        return this.printPriceTrendsGraphSpecified;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final TotalLossPrePostTaxType getPrePostTaxOption() {
        return this.prePostTaxOption;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getPrePostTaxOptionSpecified() {
        return this.prePostTaxOptionSpecified;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final RequirementType getLocatorServicePrompt() {
        return this.locatorServicePrompt;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getLocatorServicePromptSpecified() {
        return this.locatorServicePromptSpecified;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getLocatorPromptYears() {
        return this.locatorPromptYears;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getLocatorPromptYearsSpecified() {
        return this.locatorPromptYearsSpecified;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfficeShortName() {
        return this.officeShortName;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getSuperGroupCarsCode() {
        return this.superGroupCarsCode;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getSuperGroupTrucksCode() {
        return this.superGroupTrucksCode;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final int getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final boolean getRegionSpecified() {
        return this.regionSpecified;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final boolean getConditionDescFlag() {
        return this.conditionDescFlag;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final boolean getConditionDescFlagSpecified() {
        return this.conditionDescFlagSpecified;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final TotalLossGenericConditionDescriptionType getConditionGenericDescFlag() {
        return this.conditionGenericDescFlag;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final boolean getConditionGenericDescFlagSpecified() {
        return this.conditionGenericDescFlagSpecified;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getUnUsed() {
        return this.unUsed;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getLastUpdatedDate() {
        return this.lastUpdatedDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TotalLossConditionType getConditionAvailable() {
        return this.conditionAvailable;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final boolean getLastUpdatedDateSpecified() {
        return this.lastUpdatedDateSpecified;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final boolean getQuickComUser() {
        return this.quickComUser;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final boolean getQuickComUserSpecified() {
        return this.quickComUserSpecified;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final boolean getReturnRespSpecified() {
        return this.returnRespSpecified;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final int getOldECARatingType() {
        return this.oldECARatingType;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final boolean getOldECARatingTypeSpecified() {
        return this.oldECARatingTypeSpecified;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final int getOldECACategoryType() {
        return this.oldECACategoryType;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final boolean getOldECACategoryTypeSpecified() {
        return this.oldECACategoryTypeSpecified;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final boolean getProductTypeSpecified() {
        return this.productTypeSpecified;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final TotalLossCalculationTaxType getCalculationTaxType() {
        return this.calculationTaxType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getConditionAvailableSpecified() {
        return this.conditionAvailableSpecified;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final short getConditionAvailableOrig() {
        return this.conditionAvailableOrig;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getConditionAvailableOrigSpecified() {
        return this.conditionAvailableOrigSpecified;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEcaCategoryType() {
        return this.ecaCategoryType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getEcaRatingType() {
        return this.ecaRatingType;
    }

    public final TotalLossUserProfile copy(String userId, String companyCode, String officeShortName, TotalLossConditionType conditionAvailable, boolean conditionAvailableSpecified, short conditionAvailableOrig, boolean conditionAvailableOrigSpecified, String ecaCategoryType, String ecaRatingType, EstimatingTotalLossConditionCommentsType conditionComments, boolean conditionCommentsSpecified, boolean inputOnNewVehicles, boolean inputOnNewVehiclesSpecified, boolean inputOnOlderVehicles, boolean inputOnOlderVehiclesSpecified, boolean refurbishmentAvailable, boolean refurbishmentAvailableSpecified, boolean allowInputOfSalvageInfo, boolean allowInputOfSalvageInfoSpecified, String aspaPoolID, boolean printVehicleHistorySpecified, boolean printVehicleRecallsSpecified, boolean printPriceTrendsGraphSpecified, TotalLossPrePostTaxType prePostTaxOption, boolean prePostTaxOptionSpecified, RequirementType locatorServicePrompt, boolean locatorServicePromptSpecified, int locatorPromptYears, boolean locatorPromptYearsSpecified, String superGroupCarsCode, String superGroupTrucksCode, int region, boolean regionSpecified, boolean conditionDescFlag, boolean conditionDescFlagSpecified, TotalLossGenericConditionDescriptionType conditionGenericDescFlag, boolean conditionGenericDescFlagSpecified, String unUsed, String lastUpdatedDate, boolean lastUpdatedDateSpecified, boolean quickComUser, boolean quickComUserSpecified, boolean returnRespSpecified, int oldECARatingType, boolean oldECARatingTypeSpecified, int oldECACategoryType, boolean oldECACategoryTypeSpecified, boolean productTypeSpecified, TotalLossCalculationTaxType calculationTaxType) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(companyCode, "companyCode");
        Intrinsics.checkNotNullParameter(conditionComments, "conditionComments");
        Intrinsics.checkNotNullParameter(aspaPoolID, "aspaPoolID");
        Intrinsics.checkNotNullParameter(prePostTaxOption, "prePostTaxOption");
        Intrinsics.checkNotNullParameter(locatorServicePrompt, "locatorServicePrompt");
        Intrinsics.checkNotNullParameter(superGroupCarsCode, "superGroupCarsCode");
        Intrinsics.checkNotNullParameter(superGroupTrucksCode, "superGroupTrucksCode");
        Intrinsics.checkNotNullParameter(conditionGenericDescFlag, "conditionGenericDescFlag");
        Intrinsics.checkNotNullParameter(unUsed, "unUsed");
        Intrinsics.checkNotNullParameter(lastUpdatedDate, "lastUpdatedDate");
        return new TotalLossUserProfile(userId, companyCode, officeShortName, conditionAvailable, conditionAvailableSpecified, conditionAvailableOrig, conditionAvailableOrigSpecified, ecaCategoryType, ecaRatingType, conditionComments, conditionCommentsSpecified, inputOnNewVehicles, inputOnNewVehiclesSpecified, inputOnOlderVehicles, inputOnOlderVehiclesSpecified, refurbishmentAvailable, refurbishmentAvailableSpecified, allowInputOfSalvageInfo, allowInputOfSalvageInfoSpecified, aspaPoolID, printVehicleHistorySpecified, printVehicleRecallsSpecified, printPriceTrendsGraphSpecified, prePostTaxOption, prePostTaxOptionSpecified, locatorServicePrompt, locatorServicePromptSpecified, locatorPromptYears, locatorPromptYearsSpecified, superGroupCarsCode, superGroupTrucksCode, region, regionSpecified, conditionDescFlag, conditionDescFlagSpecified, conditionGenericDescFlag, conditionGenericDescFlagSpecified, unUsed, lastUpdatedDate, lastUpdatedDateSpecified, quickComUser, quickComUserSpecified, returnRespSpecified, oldECARatingType, oldECARatingTypeSpecified, oldECACategoryType, oldECACategoryTypeSpecified, productTypeSpecified, calculationTaxType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalLossUserProfile)) {
            return false;
        }
        TotalLossUserProfile totalLossUserProfile = (TotalLossUserProfile) other;
        return Intrinsics.areEqual(this.userId, totalLossUserProfile.userId) && Intrinsics.areEqual(this.companyCode, totalLossUserProfile.companyCode) && Intrinsics.areEqual(this.officeShortName, totalLossUserProfile.officeShortName) && this.conditionAvailable == totalLossUserProfile.conditionAvailable && this.conditionAvailableSpecified == totalLossUserProfile.conditionAvailableSpecified && this.conditionAvailableOrig == totalLossUserProfile.conditionAvailableOrig && this.conditionAvailableOrigSpecified == totalLossUserProfile.conditionAvailableOrigSpecified && Intrinsics.areEqual(this.ecaCategoryType, totalLossUserProfile.ecaCategoryType) && Intrinsics.areEqual(this.ecaRatingType, totalLossUserProfile.ecaRatingType) && this.conditionComments == totalLossUserProfile.conditionComments && this.conditionCommentsSpecified == totalLossUserProfile.conditionCommentsSpecified && this.inputOnNewVehicles == totalLossUserProfile.inputOnNewVehicles && this.inputOnNewVehiclesSpecified == totalLossUserProfile.inputOnNewVehiclesSpecified && this.inputOnOlderVehicles == totalLossUserProfile.inputOnOlderVehicles && this.inputOnOlderVehiclesSpecified == totalLossUserProfile.inputOnOlderVehiclesSpecified && this.refurbishmentAvailable == totalLossUserProfile.refurbishmentAvailable && this.refurbishmentAvailableSpecified == totalLossUserProfile.refurbishmentAvailableSpecified && this.allowInputOfSalvageInfo == totalLossUserProfile.allowInputOfSalvageInfo && this.allowInputOfSalvageInfoSpecified == totalLossUserProfile.allowInputOfSalvageInfoSpecified && Intrinsics.areEqual(this.aspaPoolID, totalLossUserProfile.aspaPoolID) && this.printVehicleHistorySpecified == totalLossUserProfile.printVehicleHistorySpecified && this.printVehicleRecallsSpecified == totalLossUserProfile.printVehicleRecallsSpecified && this.printPriceTrendsGraphSpecified == totalLossUserProfile.printPriceTrendsGraphSpecified && this.prePostTaxOption == totalLossUserProfile.prePostTaxOption && this.prePostTaxOptionSpecified == totalLossUserProfile.prePostTaxOptionSpecified && this.locatorServicePrompt == totalLossUserProfile.locatorServicePrompt && this.locatorServicePromptSpecified == totalLossUserProfile.locatorServicePromptSpecified && this.locatorPromptYears == totalLossUserProfile.locatorPromptYears && this.locatorPromptYearsSpecified == totalLossUserProfile.locatorPromptYearsSpecified && Intrinsics.areEqual(this.superGroupCarsCode, totalLossUserProfile.superGroupCarsCode) && Intrinsics.areEqual(this.superGroupTrucksCode, totalLossUserProfile.superGroupTrucksCode) && this.region == totalLossUserProfile.region && this.regionSpecified == totalLossUserProfile.regionSpecified && this.conditionDescFlag == totalLossUserProfile.conditionDescFlag && this.conditionDescFlagSpecified == totalLossUserProfile.conditionDescFlagSpecified && this.conditionGenericDescFlag == totalLossUserProfile.conditionGenericDescFlag && this.conditionGenericDescFlagSpecified == totalLossUserProfile.conditionGenericDescFlagSpecified && Intrinsics.areEqual(this.unUsed, totalLossUserProfile.unUsed) && Intrinsics.areEqual(this.lastUpdatedDate, totalLossUserProfile.lastUpdatedDate) && this.lastUpdatedDateSpecified == totalLossUserProfile.lastUpdatedDateSpecified && this.quickComUser == totalLossUserProfile.quickComUser && this.quickComUserSpecified == totalLossUserProfile.quickComUserSpecified && this.returnRespSpecified == totalLossUserProfile.returnRespSpecified && this.oldECARatingType == totalLossUserProfile.oldECARatingType && this.oldECARatingTypeSpecified == totalLossUserProfile.oldECARatingTypeSpecified && this.oldECACategoryType == totalLossUserProfile.oldECACategoryType && this.oldECACategoryTypeSpecified == totalLossUserProfile.oldECACategoryTypeSpecified && this.productTypeSpecified == totalLossUserProfile.productTypeSpecified && this.calculationTaxType == totalLossUserProfile.calculationTaxType;
    }

    public int hashCode() {
        int iHashCode = ((this.userId.hashCode() * 31) + this.companyCode.hashCode()) * 31;
        String str = this.officeShortName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TotalLossConditionType totalLossConditionType = this.conditionAvailable;
        int iHashCode3 = (((((((iHashCode2 + (totalLossConditionType == null ? 0 : totalLossConditionType.hashCode())) * 31) + Boolean.hashCode(this.conditionAvailableSpecified)) * 31) + Short.hashCode(this.conditionAvailableOrig)) * 31) + Boolean.hashCode(this.conditionAvailableOrigSpecified)) * 31;
        String str2 = this.ecaCategoryType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ecaRatingType;
        int iHashCode5 = (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.conditionComments.hashCode()) * 31) + Boolean.hashCode(this.conditionCommentsSpecified)) * 31) + Boolean.hashCode(this.inputOnNewVehicles)) * 31) + Boolean.hashCode(this.inputOnNewVehiclesSpecified)) * 31) + Boolean.hashCode(this.inputOnOlderVehicles)) * 31) + Boolean.hashCode(this.inputOnOlderVehiclesSpecified)) * 31) + Boolean.hashCode(this.refurbishmentAvailable)) * 31) + Boolean.hashCode(this.refurbishmentAvailableSpecified)) * 31) + Boolean.hashCode(this.allowInputOfSalvageInfo)) * 31) + Boolean.hashCode(this.allowInputOfSalvageInfoSpecified)) * 31) + this.aspaPoolID.hashCode()) * 31) + Boolean.hashCode(this.printVehicleHistorySpecified)) * 31) + Boolean.hashCode(this.printVehicleRecallsSpecified)) * 31) + Boolean.hashCode(this.printPriceTrendsGraphSpecified)) * 31) + this.prePostTaxOption.hashCode()) * 31) + Boolean.hashCode(this.prePostTaxOptionSpecified)) * 31) + this.locatorServicePrompt.hashCode()) * 31) + Boolean.hashCode(this.locatorServicePromptSpecified)) * 31) + Integer.hashCode(this.locatorPromptYears)) * 31) + Boolean.hashCode(this.locatorPromptYearsSpecified)) * 31) + this.superGroupCarsCode.hashCode()) * 31) + this.superGroupTrucksCode.hashCode()) * 31) + Integer.hashCode(this.region)) * 31) + Boolean.hashCode(this.regionSpecified)) * 31) + Boolean.hashCode(this.conditionDescFlag)) * 31) + Boolean.hashCode(this.conditionDescFlagSpecified)) * 31) + this.conditionGenericDescFlag.hashCode()) * 31) + Boolean.hashCode(this.conditionGenericDescFlagSpecified)) * 31) + this.unUsed.hashCode()) * 31) + this.lastUpdatedDate.hashCode()) * 31) + Boolean.hashCode(this.lastUpdatedDateSpecified)) * 31) + Boolean.hashCode(this.quickComUser)) * 31) + Boolean.hashCode(this.quickComUserSpecified)) * 31) + Boolean.hashCode(this.returnRespSpecified)) * 31) + Integer.hashCode(this.oldECARatingType)) * 31) + Boolean.hashCode(this.oldECARatingTypeSpecified)) * 31) + Integer.hashCode(this.oldECACategoryType)) * 31) + Boolean.hashCode(this.oldECACategoryTypeSpecified)) * 31) + Boolean.hashCode(this.productTypeSpecified)) * 31;
        TotalLossCalculationTaxType totalLossCalculationTaxType = this.calculationTaxType;
        return iHashCode5 + (totalLossCalculationTaxType != null ? totalLossCalculationTaxType.hashCode() : 0);
    }

    public String toString() {
        String str = this.userId;
        String str2 = this.companyCode;
        String str3 = this.officeShortName;
        TotalLossConditionType totalLossConditionType = this.conditionAvailable;
        boolean z = this.conditionAvailableSpecified;
        short s = this.conditionAvailableOrig;
        return "TotalLossUserProfile(userId=" + str + ", companyCode=" + str2 + ", officeShortName=" + str3 + ", conditionAvailable=" + totalLossConditionType + ", conditionAvailableSpecified=" + z + ", conditionAvailableOrig=" + ((int) s) + ", conditionAvailableOrigSpecified=" + this.conditionAvailableOrigSpecified + ", ecaCategoryType=" + this.ecaCategoryType + ", ecaRatingType=" + this.ecaRatingType + ", conditionComments=" + this.conditionComments + ", conditionCommentsSpecified=" + this.conditionCommentsSpecified + ", inputOnNewVehicles=" + this.inputOnNewVehicles + ", inputOnNewVehiclesSpecified=" + this.inputOnNewVehiclesSpecified + ", inputOnOlderVehicles=" + this.inputOnOlderVehicles + ", inputOnOlderVehiclesSpecified=" + this.inputOnOlderVehiclesSpecified + ", refurbishmentAvailable=" + this.refurbishmentAvailable + ", refurbishmentAvailableSpecified=" + this.refurbishmentAvailableSpecified + ", allowInputOfSalvageInfo=" + this.allowInputOfSalvageInfo + ", allowInputOfSalvageInfoSpecified=" + this.allowInputOfSalvageInfoSpecified + ", aspaPoolID=" + this.aspaPoolID + ", printVehicleHistorySpecified=" + this.printVehicleHistorySpecified + ", printVehicleRecallsSpecified=" + this.printVehicleRecallsSpecified + ", printPriceTrendsGraphSpecified=" + this.printPriceTrendsGraphSpecified + ", prePostTaxOption=" + this.prePostTaxOption + ", prePostTaxOptionSpecified=" + this.prePostTaxOptionSpecified + ", locatorServicePrompt=" + this.locatorServicePrompt + ", locatorServicePromptSpecified=" + this.locatorServicePromptSpecified + ", locatorPromptYears=" + this.locatorPromptYears + ", locatorPromptYearsSpecified=" + this.locatorPromptYearsSpecified + ", superGroupCarsCode=" + this.superGroupCarsCode + ", superGroupTrucksCode=" + this.superGroupTrucksCode + ", region=" + this.region + ", regionSpecified=" + this.regionSpecified + ", conditionDescFlag=" + this.conditionDescFlag + ", conditionDescFlagSpecified=" + this.conditionDescFlagSpecified + ", conditionGenericDescFlag=" + this.conditionGenericDescFlag + ", conditionGenericDescFlagSpecified=" + this.conditionGenericDescFlagSpecified + ", unUsed=" + this.unUsed + ", lastUpdatedDate=" + this.lastUpdatedDate + ", lastUpdatedDateSpecified=" + this.lastUpdatedDateSpecified + ", quickComUser=" + this.quickComUser + ", quickComUserSpecified=" + this.quickComUserSpecified + ", returnRespSpecified=" + this.returnRespSpecified + ", oldECARatingType=" + this.oldECARatingType + ", oldECARatingTypeSpecified=" + this.oldECARatingTypeSpecified + ", oldECACategoryType=" + this.oldECACategoryType + ", oldECACategoryTypeSpecified=" + this.oldECACategoryTypeSpecified + ", productTypeSpecified=" + this.productTypeSpecified + ", calculationTaxType=" + this.calculationTaxType + ")";
    }

    /* JADX INFO: compiled from: TotalLossUserProfile.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TotalLossUserProfile> serializer() {
            return TotalLossUserProfile$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TotalLossUserProfile(int i, int i2, String str, String str2, String str3, TotalLossConditionType totalLossConditionType, boolean z, short s, boolean z2, String str4, String str5, EstimatingTotalLossConditionCommentsType estimatingTotalLossConditionCommentsType, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String str6, boolean z12, boolean z13, boolean z14, TotalLossPrePostTaxType totalLossPrePostTaxType, boolean z15, RequirementType requirementType, boolean z16, int i3, boolean z17, String str7, String str8, int i4, boolean z18, boolean z19, boolean z20, TotalLossGenericConditionDescriptionType totalLossGenericConditionDescriptionType, boolean z21, String str9, String str10, boolean z22, boolean z23, boolean z24, boolean z25, int i5, boolean z26, int i6, boolean z27, boolean z28, TotalLossCalculationTaxType totalLossCalculationTaxType, SerializationConstructorMarker serializationConstructorMarker) {
        if (513 != (i & InputDeviceCompat.SOURCE_DPAD)) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{InputDeviceCompat.SOURCE_DPAD, 0}, TotalLossUserProfile$$serializer.INSTANCE.getDescriptor());
        }
        this.userId = str;
        if ((i & 2) == 0) {
            this.companyCode = "";
        } else {
            this.companyCode = str2;
        }
        if ((i & 4) == 0) {
            this.officeShortName = null;
        } else {
            this.officeShortName = str3;
        }
        if ((i & 8) == 0) {
            this.conditionAvailable = null;
        } else {
            this.conditionAvailable = totalLossConditionType;
        }
        if ((i & 16) == 0) {
            this.conditionAvailableSpecified = false;
        } else {
            this.conditionAvailableSpecified = z;
        }
        if ((i & 32) == 0) {
            this.conditionAvailableOrig = (short) 0;
        } else {
            this.conditionAvailableOrig = s;
        }
        if ((i & 64) == 0) {
            this.conditionAvailableOrigSpecified = false;
        } else {
            this.conditionAvailableOrigSpecified = z2;
        }
        if ((i & 128) == 0) {
            this.ecaCategoryType = null;
        } else {
            this.ecaCategoryType = str4;
        }
        if ((i & 256) == 0) {
            this.ecaRatingType = null;
        } else {
            this.ecaRatingType = str5;
        }
        this.conditionComments = estimatingTotalLossConditionCommentsType;
        if ((i & 1024) == 0) {
            this.conditionCommentsSpecified = false;
        } else {
            this.conditionCommentsSpecified = z3;
        }
        if ((i & 2048) == 0) {
            this.inputOnNewVehicles = false;
        } else {
            this.inputOnNewVehicles = z4;
        }
        if ((i & 4096) == 0) {
            this.inputOnNewVehiclesSpecified = false;
        } else {
            this.inputOnNewVehiclesSpecified = z5;
        }
        if ((i & 8192) == 0) {
            this.inputOnOlderVehicles = false;
        } else {
            this.inputOnOlderVehicles = z6;
        }
        if ((i & 16384) == 0) {
            this.inputOnOlderVehiclesSpecified = false;
        } else {
            this.inputOnOlderVehiclesSpecified = z7;
        }
        if ((i & 32768) == 0) {
            this.refurbishmentAvailable = false;
        } else {
            this.refurbishmentAvailable = z8;
        }
        if ((i & 65536) == 0) {
            this.refurbishmentAvailableSpecified = false;
        } else {
            this.refurbishmentAvailableSpecified = z9;
        }
        if ((131072 & i) == 0) {
            this.allowInputOfSalvageInfo = false;
        } else {
            this.allowInputOfSalvageInfo = z10;
        }
        if ((262144 & i) == 0) {
            this.allowInputOfSalvageInfoSpecified = false;
        } else {
            this.allowInputOfSalvageInfoSpecified = z11;
        }
        if ((524288 & i) == 0) {
            this.aspaPoolID = "";
        } else {
            this.aspaPoolID = str6;
        }
        if ((1048576 & i) == 0) {
            this.printVehicleHistorySpecified = false;
        } else {
            this.printVehicleHistorySpecified = z12;
        }
        if ((2097152 & i) == 0) {
            this.printVehicleRecallsSpecified = false;
        } else {
            this.printVehicleRecallsSpecified = z13;
        }
        if ((4194304 & i) == 0) {
            this.printPriceTrendsGraphSpecified = false;
        } else {
            this.printPriceTrendsGraphSpecified = z14;
        }
        this.prePostTaxOption = (8388608 & i) == 0 ? TotalLossPrePostTaxType.NONE : totalLossPrePostTaxType;
        if ((16777216 & i) == 0) {
            this.prePostTaxOptionSpecified = false;
        } else {
            this.prePostTaxOptionSpecified = z15;
        }
        this.locatorServicePrompt = (33554432 & i) == 0 ? RequirementType.NONE : requirementType;
        if ((67108864 & i) == 0) {
            this.locatorServicePromptSpecified = false;
        } else {
            this.locatorServicePromptSpecified = z16;
        }
        if ((134217728 & i) == 0) {
            this.locatorPromptYears = 0;
        } else {
            this.locatorPromptYears = i3;
        }
        if ((268435456 & i) == 0) {
            this.locatorPromptYearsSpecified = false;
        } else {
            this.locatorPromptYearsSpecified = z17;
        }
        if ((536870912 & i) == 0) {
            this.superGroupCarsCode = "";
        } else {
            this.superGroupCarsCode = str7;
        }
        if ((1073741824 & i) == 0) {
            this.superGroupTrucksCode = "";
        } else {
            this.superGroupTrucksCode = str8;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.region = 0;
        } else {
            this.region = i4;
        }
        if ((i2 & 1) == 0) {
            this.regionSpecified = false;
        } else {
            this.regionSpecified = z18;
        }
        if ((i2 & 2) == 0) {
            this.conditionDescFlag = false;
        } else {
            this.conditionDescFlag = z19;
        }
        if ((i2 & 4) == 0) {
            this.conditionDescFlagSpecified = false;
        } else {
            this.conditionDescFlagSpecified = z20;
        }
        this.conditionGenericDescFlag = (i2 & 8) == 0 ? TotalLossGenericConditionDescriptionType.NONE : totalLossGenericConditionDescriptionType;
        if ((i2 & 16) == 0) {
            this.conditionGenericDescFlagSpecified = false;
        } else {
            this.conditionGenericDescFlagSpecified = z21;
        }
        if ((i2 & 32) == 0) {
            this.unUsed = "";
        } else {
            this.unUsed = str9;
        }
        if ((i2 & 64) == 0) {
            this.lastUpdatedDate = "";
        } else {
            this.lastUpdatedDate = str10;
        }
        if ((i2 & 128) == 0) {
            this.lastUpdatedDateSpecified = false;
        } else {
            this.lastUpdatedDateSpecified = z22;
        }
        if ((i2 & 256) == 0) {
            this.quickComUser = false;
        } else {
            this.quickComUser = z23;
        }
        if ((i2 & 512) == 0) {
            this.quickComUserSpecified = false;
        } else {
            this.quickComUserSpecified = z24;
        }
        if ((i2 & 1024) == 0) {
            this.returnRespSpecified = false;
        } else {
            this.returnRespSpecified = z25;
        }
        if ((i2 & 2048) == 0) {
            this.oldECARatingType = 0;
        } else {
            this.oldECARatingType = i5;
        }
        if ((i2 & 4096) == 0) {
            this.oldECARatingTypeSpecified = false;
        } else {
            this.oldECARatingTypeSpecified = z26;
        }
        if ((i2 & 8192) == 0) {
            this.oldECACategoryType = 0;
        } else {
            this.oldECACategoryType = i6;
        }
        if ((i2 & 16384) == 0) {
            this.oldECACategoryTypeSpecified = false;
        } else {
            this.oldECACategoryTypeSpecified = z27;
        }
        if ((i2 & 32768) == 0) {
            this.productTypeSpecified = false;
        } else {
            this.productTypeSpecified = z28;
        }
        if ((i2 & 65536) == 0) {
            this.calculationTaxType = null;
        } else {
            this.calculationTaxType = totalLossCalculationTaxType;
        }
    }

    public TotalLossUserProfile(String userId, String companyCode, String str, TotalLossConditionType totalLossConditionType, boolean z, short s, boolean z2, String str2, String str3, EstimatingTotalLossConditionCommentsType conditionComments, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String aspaPoolID, boolean z12, boolean z13, boolean z14, TotalLossPrePostTaxType prePostTaxOption, boolean z15, RequirementType locatorServicePrompt, boolean z16, int i, boolean z17, String superGroupCarsCode, String superGroupTrucksCode, int i2, boolean z18, boolean z19, boolean z20, TotalLossGenericConditionDescriptionType conditionGenericDescFlag, boolean z21, String unUsed, String lastUpdatedDate, boolean z22, boolean z23, boolean z24, boolean z25, int i3, boolean z26, int i4, boolean z27, boolean z28, TotalLossCalculationTaxType totalLossCalculationTaxType) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(companyCode, "companyCode");
        Intrinsics.checkNotNullParameter(conditionComments, "conditionComments");
        Intrinsics.checkNotNullParameter(aspaPoolID, "aspaPoolID");
        Intrinsics.checkNotNullParameter(prePostTaxOption, "prePostTaxOption");
        Intrinsics.checkNotNullParameter(locatorServicePrompt, "locatorServicePrompt");
        Intrinsics.checkNotNullParameter(superGroupCarsCode, "superGroupCarsCode");
        Intrinsics.checkNotNullParameter(superGroupTrucksCode, "superGroupTrucksCode");
        Intrinsics.checkNotNullParameter(conditionGenericDescFlag, "conditionGenericDescFlag");
        Intrinsics.checkNotNullParameter(unUsed, "unUsed");
        Intrinsics.checkNotNullParameter(lastUpdatedDate, "lastUpdatedDate");
        this.userId = userId;
        this.companyCode = companyCode;
        this.officeShortName = str;
        this.conditionAvailable = totalLossConditionType;
        this.conditionAvailableSpecified = z;
        this.conditionAvailableOrig = s;
        this.conditionAvailableOrigSpecified = z2;
        this.ecaCategoryType = str2;
        this.ecaRatingType = str3;
        this.conditionComments = conditionComments;
        this.conditionCommentsSpecified = z3;
        this.inputOnNewVehicles = z4;
        this.inputOnNewVehiclesSpecified = z5;
        this.inputOnOlderVehicles = z6;
        this.inputOnOlderVehiclesSpecified = z7;
        this.refurbishmentAvailable = z8;
        this.refurbishmentAvailableSpecified = z9;
        this.allowInputOfSalvageInfo = z10;
        this.allowInputOfSalvageInfoSpecified = z11;
        this.aspaPoolID = aspaPoolID;
        this.printVehicleHistorySpecified = z12;
        this.printVehicleRecallsSpecified = z13;
        this.printPriceTrendsGraphSpecified = z14;
        this.prePostTaxOption = prePostTaxOption;
        this.prePostTaxOptionSpecified = z15;
        this.locatorServicePrompt = locatorServicePrompt;
        this.locatorServicePromptSpecified = z16;
        this.locatorPromptYears = i;
        this.locatorPromptYearsSpecified = z17;
        this.superGroupCarsCode = superGroupCarsCode;
        this.superGroupTrucksCode = superGroupTrucksCode;
        this.region = i2;
        this.regionSpecified = z18;
        this.conditionDescFlag = z19;
        this.conditionDescFlagSpecified = z20;
        this.conditionGenericDescFlag = conditionGenericDescFlag;
        this.conditionGenericDescFlagSpecified = z21;
        this.unUsed = unUsed;
        this.lastUpdatedDate = lastUpdatedDate;
        this.lastUpdatedDateSpecified = z22;
        this.quickComUser = z23;
        this.quickComUserSpecified = z24;
        this.returnRespSpecified = z25;
        this.oldECARatingType = i3;
        this.oldECARatingTypeSpecified = z26;
        this.oldECACategoryType = i4;
        this.oldECACategoryTypeSpecified = z27;
        this.productTypeSpecified = z28;
        this.calculationTaxType = totalLossCalculationTaxType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TotalLossUserProfile self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.userId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.companyCode, "")) {
            output.encodeStringElement(serialDesc, 1, self.companyCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.officeShortName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.officeShortName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.conditionAvailable != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.conditionAvailable);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.conditionAvailableSpecified) {
            output.encodeBooleanElement(serialDesc, 4, self.conditionAvailableSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.conditionAvailableOrig != 0) {
            output.encodeShortElement(serialDesc, 5, self.conditionAvailableOrig);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.conditionAvailableOrigSpecified) {
            output.encodeBooleanElement(serialDesc, 6, self.conditionAvailableOrigSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.ecaCategoryType != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.ecaCategoryType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.ecaRatingType != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.ecaRatingType);
        }
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.conditionComments);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.conditionCommentsSpecified) {
            output.encodeBooleanElement(serialDesc, 10, self.conditionCommentsSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.inputOnNewVehicles) {
            output.encodeBooleanElement(serialDesc, 11, self.inputOnNewVehicles);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.inputOnNewVehiclesSpecified) {
            output.encodeBooleanElement(serialDesc, 12, self.inputOnNewVehiclesSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.inputOnOlderVehicles) {
            output.encodeBooleanElement(serialDesc, 13, self.inputOnOlderVehicles);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.inputOnOlderVehiclesSpecified) {
            output.encodeBooleanElement(serialDesc, 14, self.inputOnOlderVehiclesSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.refurbishmentAvailable) {
            output.encodeBooleanElement(serialDesc, 15, self.refurbishmentAvailable);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.refurbishmentAvailableSpecified) {
            output.encodeBooleanElement(serialDesc, 16, self.refurbishmentAvailableSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.allowInputOfSalvageInfo) {
            output.encodeBooleanElement(serialDesc, 17, self.allowInputOfSalvageInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.allowInputOfSalvageInfoSpecified) {
            output.encodeBooleanElement(serialDesc, 18, self.allowInputOfSalvageInfoSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || !Intrinsics.areEqual(self.aspaPoolID, "")) {
            output.encodeStringElement(serialDesc, 19, self.aspaPoolID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.printVehicleHistorySpecified) {
            output.encodeBooleanElement(serialDesc, 20, self.printVehicleHistorySpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.printVehicleRecallsSpecified) {
            output.encodeBooleanElement(serialDesc, 21, self.printVehicleRecallsSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.printPriceTrendsGraphSpecified) {
            output.encodeBooleanElement(serialDesc, 22, self.printPriceTrendsGraphSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.prePostTaxOption != TotalLossPrePostTaxType.NONE) {
            output.encodeSerializableElement(serialDesc, 23, lazyArr[23].getValue(), self.prePostTaxOption);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.prePostTaxOptionSpecified) {
            output.encodeBooleanElement(serialDesc, 24, self.prePostTaxOptionSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.locatorServicePrompt != RequirementType.NONE) {
            output.encodeSerializableElement(serialDesc, 25, lazyArr[25].getValue(), self.locatorServicePrompt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.locatorServicePromptSpecified) {
            output.encodeBooleanElement(serialDesc, 26, self.locatorServicePromptSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.locatorPromptYears != 0) {
            output.encodeIntElement(serialDesc, 27, self.locatorPromptYears);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 28) || self.locatorPromptYearsSpecified) {
            output.encodeBooleanElement(serialDesc, 28, self.locatorPromptYearsSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 29) || !Intrinsics.areEqual(self.superGroupCarsCode, "")) {
            output.encodeStringElement(serialDesc, 29, self.superGroupCarsCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 30) || !Intrinsics.areEqual(self.superGroupTrucksCode, "")) {
            output.encodeStringElement(serialDesc, 30, self.superGroupTrucksCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 31) || self.region != 0) {
            output.encodeIntElement(serialDesc, 31, self.region);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 32) || self.regionSpecified) {
            output.encodeBooleanElement(serialDesc, 32, self.regionSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 33) || self.conditionDescFlag) {
            output.encodeBooleanElement(serialDesc, 33, self.conditionDescFlag);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 34) || self.conditionDescFlagSpecified) {
            output.encodeBooleanElement(serialDesc, 34, self.conditionDescFlagSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 35) || self.conditionGenericDescFlag != TotalLossGenericConditionDescriptionType.NONE) {
            output.encodeSerializableElement(serialDesc, 35, lazyArr[35].getValue(), self.conditionGenericDescFlag);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 36) || self.conditionGenericDescFlagSpecified) {
            output.encodeBooleanElement(serialDesc, 36, self.conditionGenericDescFlagSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 37) || !Intrinsics.areEqual(self.unUsed, "")) {
            output.encodeStringElement(serialDesc, 37, self.unUsed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 38) || !Intrinsics.areEqual(self.lastUpdatedDate, "")) {
            output.encodeStringElement(serialDesc, 38, self.lastUpdatedDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 39) || self.lastUpdatedDateSpecified) {
            output.encodeBooleanElement(serialDesc, 39, self.lastUpdatedDateSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 40) || self.quickComUser) {
            output.encodeBooleanElement(serialDesc, 40, self.quickComUser);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 41) || self.quickComUserSpecified) {
            output.encodeBooleanElement(serialDesc, 41, self.quickComUserSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 42) || self.returnRespSpecified) {
            output.encodeBooleanElement(serialDesc, 42, self.returnRespSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 43) || self.oldECARatingType != 0) {
            output.encodeIntElement(serialDesc, 43, self.oldECARatingType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 44) || self.oldECARatingTypeSpecified) {
            output.encodeBooleanElement(serialDesc, 44, self.oldECARatingTypeSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 45) || self.oldECACategoryType != 0) {
            output.encodeIntElement(serialDesc, 45, self.oldECACategoryType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 46) || self.oldECACategoryTypeSpecified) {
            output.encodeBooleanElement(serialDesc, 46, self.oldECACategoryTypeSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 47) || self.productTypeSpecified) {
            output.encodeBooleanElement(serialDesc, 47, self.productTypeSpecified);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 48) && self.calculationTaxType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 48, lazyArr[48].getValue(), self.calculationTaxType);
    }

    public /* synthetic */ TotalLossUserProfile(String str, String str2, String str3, TotalLossConditionType totalLossConditionType, boolean z, short s, boolean z2, String str4, String str5, EstimatingTotalLossConditionCommentsType estimatingTotalLossConditionCommentsType, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String str6, boolean z12, boolean z13, boolean z14, TotalLossPrePostTaxType totalLossPrePostTaxType, boolean z15, RequirementType requirementType, boolean z16, int i, boolean z17, String str7, String str8, int i2, boolean z18, boolean z19, boolean z20, TotalLossGenericConditionDescriptionType totalLossGenericConditionDescriptionType, boolean z21, String str9, String str10, boolean z22, boolean z23, boolean z24, boolean z25, int i3, boolean z26, int i4, boolean z27, boolean z28, TotalLossCalculationTaxType totalLossCalculationTaxType, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? null : str3, (i5 & 8) != 0 ? null : totalLossConditionType, (i5 & 16) != 0 ? false : z, (i5 & 32) != 0 ? (short) 0 : s, (i5 & 64) != 0 ? false : z2, (i5 & 128) != 0 ? null : str4, (i5 & 256) != 0 ? null : str5, estimatingTotalLossConditionCommentsType, (i5 & 1024) != 0 ? false : z3, (i5 & 2048) != 0 ? false : z4, (i5 & 4096) != 0 ? false : z5, (i5 & 8192) != 0 ? false : z6, (i5 & 16384) != 0 ? false : z7, (i5 & 32768) != 0 ? false : z8, (i5 & 65536) != 0 ? false : z9, (i5 & 131072) != 0 ? false : z10, (i5 & 262144) != 0 ? false : z11, (i5 & 524288) != 0 ? "" : str6, (i5 & 1048576) != 0 ? false : z12, (i5 & 2097152) != 0 ? false : z13, (i5 & 4194304) != 0 ? false : z14, (i5 & 8388608) != 0 ? TotalLossPrePostTaxType.NONE : totalLossPrePostTaxType, (i5 & 16777216) != 0 ? false : z15, (i5 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? RequirementType.NONE : requirementType, (i5 & 67108864) != 0 ? false : z16, (i5 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? 0 : i, (i5 & 268435456) != 0 ? false : z17, (i5 & GroupFlagsKt.HasMovableContentFlag) != 0 ? "" : str7, (i5 & 1073741824) != 0 ? "" : str8, (i5 & Integer.MIN_VALUE) != 0 ? 0 : i2, (i6 & 1) != 0 ? false : z18, (i6 & 2) != 0 ? false : z19, (i6 & 4) != 0 ? false : z20, (i6 & 8) != 0 ? TotalLossGenericConditionDescriptionType.NONE : totalLossGenericConditionDescriptionType, (i6 & 16) != 0 ? false : z21, (i6 & 32) != 0 ? "" : str9, (i6 & 64) != 0 ? "" : str10, (i6 & 128) != 0 ? false : z22, (i6 & 256) != 0 ? false : z23, (i6 & 512) != 0 ? false : z24, (i6 & 1024) != 0 ? false : z25, (i6 & 2048) != 0 ? 0 : i3, (i6 & 4096) != 0 ? false : z26, (i6 & 8192) != 0 ? 0 : i4, (i6 & 16384) != 0 ? false : z27, (i6 & 32768) != 0 ? false : z28, (i6 & 65536) != 0 ? null : totalLossCalculationTaxType);
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getCompanyCode() {
        return this.companyCode;
    }

    public final String getOfficeShortName() {
        return this.officeShortName;
    }

    public final TotalLossConditionType getConditionAvailable() {
        return this.conditionAvailable;
    }

    public final boolean getConditionAvailableSpecified() {
        return this.conditionAvailableSpecified;
    }

    public final short getConditionAvailableOrig() {
        return this.conditionAvailableOrig;
    }

    public final boolean getConditionAvailableOrigSpecified() {
        return this.conditionAvailableOrigSpecified;
    }

    public final String getEcaCategoryType() {
        return this.ecaCategoryType;
    }

    public final String getEcaRatingType() {
        return this.ecaRatingType;
    }

    public final EstimatingTotalLossConditionCommentsType getConditionComments() {
        return this.conditionComments;
    }

    public final boolean getConditionCommentsSpecified() {
        return this.conditionCommentsSpecified;
    }

    public final boolean getInputOnNewVehicles() {
        return this.inputOnNewVehicles;
    }

    public final boolean getInputOnNewVehiclesSpecified() {
        return this.inputOnNewVehiclesSpecified;
    }

    public final boolean getInputOnOlderVehicles() {
        return this.inputOnOlderVehicles;
    }

    public final boolean getInputOnOlderVehiclesSpecified() {
        return this.inputOnOlderVehiclesSpecified;
    }

    public final boolean getRefurbishmentAvailable() {
        return this.refurbishmentAvailable;
    }

    public final boolean getRefurbishmentAvailableSpecified() {
        return this.refurbishmentAvailableSpecified;
    }

    public final boolean getAllowInputOfSalvageInfo() {
        return this.allowInputOfSalvageInfo;
    }

    public final boolean getAllowInputOfSalvageInfoSpecified() {
        return this.allowInputOfSalvageInfoSpecified;
    }

    public final String getAspaPoolID() {
        return this.aspaPoolID;
    }

    public final boolean getPrintVehicleHistorySpecified() {
        return this.printVehicleHistorySpecified;
    }

    public final boolean getPrintVehicleRecallsSpecified() {
        return this.printVehicleRecallsSpecified;
    }

    public final boolean getPrintPriceTrendsGraphSpecified() {
        return this.printPriceTrendsGraphSpecified;
    }

    public final TotalLossPrePostTaxType getPrePostTaxOption() {
        return this.prePostTaxOption;
    }

    public final boolean getPrePostTaxOptionSpecified() {
        return this.prePostTaxOptionSpecified;
    }

    public final RequirementType getLocatorServicePrompt() {
        return this.locatorServicePrompt;
    }

    public final boolean getLocatorServicePromptSpecified() {
        return this.locatorServicePromptSpecified;
    }

    public final int getLocatorPromptYears() {
        return this.locatorPromptYears;
    }

    public final boolean getLocatorPromptYearsSpecified() {
        return this.locatorPromptYearsSpecified;
    }

    public final String getSuperGroupCarsCode() {
        return this.superGroupCarsCode;
    }

    public final String getSuperGroupTrucksCode() {
        return this.superGroupTrucksCode;
    }

    public final int getRegion() {
        return this.region;
    }

    public final boolean getRegionSpecified() {
        return this.regionSpecified;
    }

    public final boolean getConditionDescFlag() {
        return this.conditionDescFlag;
    }

    public final boolean getConditionDescFlagSpecified() {
        return this.conditionDescFlagSpecified;
    }

    public final TotalLossGenericConditionDescriptionType getConditionGenericDescFlag() {
        return this.conditionGenericDescFlag;
    }

    public final boolean getConditionGenericDescFlagSpecified() {
        return this.conditionGenericDescFlagSpecified;
    }

    public final String getUnUsed() {
        return this.unUsed;
    }

    public final String getLastUpdatedDate() {
        return this.lastUpdatedDate;
    }

    public final boolean getLastUpdatedDateSpecified() {
        return this.lastUpdatedDateSpecified;
    }

    public final boolean getQuickComUser() {
        return this.quickComUser;
    }

    public final boolean getQuickComUserSpecified() {
        return this.quickComUserSpecified;
    }

    public final boolean getReturnRespSpecified() {
        return this.returnRespSpecified;
    }

    public final int getOldECARatingType() {
        return this.oldECARatingType;
    }

    public final boolean getOldECARatingTypeSpecified() {
        return this.oldECARatingTypeSpecified;
    }

    public final int getOldECACategoryType() {
        return this.oldECACategoryType;
    }

    public final boolean getOldECACategoryTypeSpecified() {
        return this.oldECACategoryTypeSpecified;
    }

    public final boolean getProductTypeSpecified() {
        return this.productTypeSpecified;
    }

    public final TotalLossCalculationTaxType getCalculationTaxType() {
        return this.calculationTaxType;
    }
}
