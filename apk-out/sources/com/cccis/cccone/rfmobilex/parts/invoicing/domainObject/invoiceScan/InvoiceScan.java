package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.user.User;
import com.cccis.cccone.domainObjects.rfcloud.user.User$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor$$serializer;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoiceScan.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u0093\u00012\u00020\u0001:\u0004\u0092\u0001\u0093\u0001Bí\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010'¢\u0006\u0004\b,\u0010-BÏ\u0002\b\u0010\u0012\u0006\u0010.\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\n\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010$\u001a\u0004\u0018\u00010\"\u0012\b\u0010%\u001a\u0004\u0018\u00010\"\u0012\b\u0010&\u001a\u0004\u0018\u00010'\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010)\u001a\u0004\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010'\u0012\b\u0010+\u001a\u0004\u0018\u00010'\u0012\b\u0010/\u001a\u0004\u0018\u000100¢\u0006\u0004\b,\u00101J\u0014\u0010c\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010dJ\u0010\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\t\u0010h\u001a\u00020\u0007HÆ\u0003J\u0010\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010j\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010l\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010m\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u0011\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000eHÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010p\u001a\u00020\u0015HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010t\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010KJ\u000b\u0010u\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010v\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010KJ\u0010\u0010w\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010KJ\u0010\u0010x\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010KJ\u000b\u0010y\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\"HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\"HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\"HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\"HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010'HÆ\u0003J\t\u0010\u007f\u001a\u00020'HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010'HÆ\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010'HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010'HÆ\u0003Jü\u0002\u0010\u0083\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010(\u001a\u00020'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010'HÆ\u0001¢\u0006\u0003\u0010\u0084\u0001J\u0017\u0010\u0085\u0001\u001a\u00030\u0086\u00012\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010\u0088\u0001\u001a\u00020\u0007HÖ\u0081\u0004J\u000b\u0010\u0089\u0001\u001a\u00020\nHÖ\u0081\u0004J-\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u008c\u0001\u001a\u00020\u00002\b\u0010\u008d\u0001\u001a\u00030\u008e\u00012\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H\u0001¢\u0006\u0003\b\u0091\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b7\u00103R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b:\u00103R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00104\u001a\u0004\b=\u00103R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010@R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bF\u0010<R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bI\u0010<R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010L\u001a\u0004\bJ\u0010KR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bM\u0010<R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010L\u001a\u0004\bN\u0010KR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010L\u001a\u0004\bO\u0010KR\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010L\u001a\u0004\bP\u0010KR\u0013\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010<R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0013\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bT\u0010SR\u0013\u0010$\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bU\u0010SR\u0013\u0010%\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bV\u0010SR\u001e\u0010&\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001c\u0010(\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b[\u0010X\u001a\u0004\b\\\u0010ZR\u001e\u0010)\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b]\u0010X\u001a\u0004\b^\u0010ZR\u001e\u0010*\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b_\u0010X\u001a\u0004\b`\u0010ZR\u001e\u0010+\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\ba\u0010X\u001a\u0004\bb\u0010Z¨\u0006\u0094\u0001"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "", "invoiceScanID", "", "invoiceExtractID", "procurementInvoiceID", "repairFacilityID", "", "invoiceID", "repairOrderNumber", "", "repairOrderID", "vehicleVin", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", FirebaseAnalytics.Param.ITEMS, "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "vendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanStatus;", "statusMessage", "paymentType", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "checkNumber", "vendorDiscountPercent", "", "invoiceNumber", "totalAmount", "freightAmount", "taxAmount", "procurementSource", "createdByUser", "Lcom/cccis/cccone/domainObjects/rfcloud/user/User;", "modifiedByUser", "reviewedByUser", "removedByUser", "receivedDate", "Lkotlinx/datetime/LocalDateTime;", "createdDateTime", "modifiedDateTime", "reviewedDateTime", "removedDateTime", "<init>", "(Ljava/lang/Long;JLjava/lang/Long;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanStatus;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;JLjava/lang/Long;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanStatus;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceScanID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceExtractID", "()J", "getProcurementInvoiceID", "getRepairFacilityID", "()I", "getInvoiceID", "getRepairOrderNumber", "()Ljava/lang/String;", "getRepairOrderID", "getVehicleVin", "getAttachments", "()Ljava/util/List;", "getItems", "getVendor", "()Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "getStatus", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanStatus;", "getStatusMessage", "getPaymentType", "()Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "getCheckNumber", "getVendorDiscountPercent", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getInvoiceNumber", "getTotalAmount", "getFreightAmount", "getTaxAmount", "getProcurementSource", "getCreatedByUser", "()Lcom/cccis/cccone/domainObjects/rfcloud/user/User;", "getModifiedByUser", "getReviewedByUser", "getRemovedByUser", "getReceivedDate$annotations", "()V", "getReceivedDate", "()Lkotlinx/datetime/LocalDateTime;", "getCreatedDateTime$annotations", "getCreatedDateTime", "getModifiedDateTime$annotations", "getModifiedDateTime", "getReviewedDateTime$annotations", "getReviewedDateTime", "getRemovedDateTime$annotations", "getRemovedDateTime", "getInvoiceScanAttachmentInfo", "Lkotlin/Pair;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(Ljava/lang/Long;JLjava/lang/Long;ILjava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanStatus;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lcom/cccis/cccone/domainObjects/rfcloud/user/User;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceScan {
    private final List<AttachmentHeader> attachments;
    private final String checkNumber;
    private final User createdByUser;
    private final LocalDateTime createdDateTime;
    private final Double freightAmount;
    private final long invoiceExtractID;
    private final Long invoiceID;
    private final String invoiceNumber;
    private final Long invoiceScanID;
    private final List<InvoiceScanItem> items;
    private final User modifiedByUser;
    private final LocalDateTime modifiedDateTime;
    private final InvoicePaymentType paymentType;
    private final Long procurementInvoiceID;
    private final String procurementSource;
    private final LocalDateTime receivedDate;
    private final User removedByUser;
    private final LocalDateTime removedDateTime;
    private final int repairFacilityID;
    private final Long repairOrderID;
    private final String repairOrderNumber;
    private final User reviewedByUser;
    private final LocalDateTime reviewedDateTime;
    private final InvoiceScanStatus status;
    private final String statusMessage;
    private final Double taxAmount;
    private final Double totalAmount;
    private final String vehicleVin;
    private final Vendor vendor;
    private final Double vendorDiscountPercent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$0();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$1();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$2();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$5();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$6();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScan._childSerializers$_anonymous_$7();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(AttachmentHeader$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(InvoiceScanItem$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return InvoiceScanStatus.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return InvoicePaymentType.INSTANCE.serializer();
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
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvoiceScan copy$default(InvoiceScan invoiceScan, Long l, long j, Long l2, int i, Long l3, String str, Long l4, String str2, List list, List list2, Vendor vendor, InvoiceScanStatus invoiceScanStatus, String str3, InvoicePaymentType invoicePaymentType, String str4, Double d, String str5, Double d2, Double d3, Double d4, String str6, User user, User user2, User user3, User user4, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, LocalDateTime localDateTime4, LocalDateTime localDateTime5, int i2, Object obj) {
        LocalDateTime localDateTime6;
        LocalDateTime localDateTime7;
        Long l5 = (i2 & 1) != 0 ? invoiceScan.invoiceScanID : l;
        long j2 = (i2 & 2) != 0 ? invoiceScan.invoiceExtractID : j;
        Long l6 = (i2 & 4) != 0 ? invoiceScan.procurementInvoiceID : l2;
        int i3 = (i2 & 8) != 0 ? invoiceScan.repairFacilityID : i;
        Long l7 = (i2 & 16) != 0 ? invoiceScan.invoiceID : l3;
        String str7 = (i2 & 32) != 0 ? invoiceScan.repairOrderNumber : str;
        Long l8 = (i2 & 64) != 0 ? invoiceScan.repairOrderID : l4;
        String str8 = (i2 & 128) != 0 ? invoiceScan.vehicleVin : str2;
        List list3 = (i2 & 256) != 0 ? invoiceScan.attachments : list;
        List list4 = (i2 & 512) != 0 ? invoiceScan.items : list2;
        Vendor vendor2 = (i2 & 1024) != 0 ? invoiceScan.vendor : vendor;
        InvoiceScanStatus invoiceScanStatus2 = (i2 & 2048) != 0 ? invoiceScan.status : invoiceScanStatus;
        String str9 = (i2 & 4096) != 0 ? invoiceScan.statusMessage : str3;
        Long l9 = l5;
        InvoicePaymentType invoicePaymentType2 = (i2 & 8192) != 0 ? invoiceScan.paymentType : invoicePaymentType;
        String str10 = (i2 & 16384) != 0 ? invoiceScan.checkNumber : str4;
        Double d5 = (i2 & 32768) != 0 ? invoiceScan.vendorDiscountPercent : d;
        String str11 = (i2 & 65536) != 0 ? invoiceScan.invoiceNumber : str5;
        Double d6 = (i2 & 131072) != 0 ? invoiceScan.totalAmount : d2;
        Double d7 = (i2 & 262144) != 0 ? invoiceScan.freightAmount : d3;
        Double d8 = (i2 & 524288) != 0 ? invoiceScan.taxAmount : d4;
        String str12 = (i2 & 1048576) != 0 ? invoiceScan.procurementSource : str6;
        User user5 = (i2 & 2097152) != 0 ? invoiceScan.createdByUser : user;
        User user6 = (i2 & 4194304) != 0 ? invoiceScan.modifiedByUser : user2;
        User user7 = (i2 & 8388608) != 0 ? invoiceScan.reviewedByUser : user3;
        User user8 = (i2 & 16777216) != 0 ? invoiceScan.removedByUser : user4;
        LocalDateTime localDateTime8 = (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? invoiceScan.receivedDate : localDateTime;
        LocalDateTime localDateTime9 = (i2 & 67108864) != 0 ? invoiceScan.createdDateTime : localDateTime2;
        LocalDateTime localDateTime10 = (i2 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? invoiceScan.modifiedDateTime : localDateTime3;
        LocalDateTime localDateTime11 = (i2 & 268435456) != 0 ? invoiceScan.reviewedDateTime : localDateTime4;
        if ((i2 & GroupFlagsKt.HasMovableContentFlag) != 0) {
            localDateTime7 = localDateTime11;
            localDateTime6 = invoiceScan.removedDateTime;
        } else {
            localDateTime6 = localDateTime5;
            localDateTime7 = localDateTime11;
        }
        return invoiceScan.copy(l9, j2, l6, i3, l7, str7, l8, str8, list3, list4, vendor2, invoiceScanStatus2, str9, invoicePaymentType2, str10, d5, str11, d6, d7, d8, str12, user5, user6, user7, user8, localDateTime8, localDateTime9, localDateTime10, localDateTime7, localDateTime6);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCreatedDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getModifiedDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getReceivedDate$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getRemovedDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getReviewedDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
    }

    public final List<InvoiceScanItem> component10() {
        return this.items;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Vendor getVendor() {
        return this.vendor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final InvoiceScanStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final InvoicePaymentType getPaymentType() {
        return this.paymentType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCheckNumber() {
        return this.checkNumber;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Double getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Double getFreightAmount() {
        return this.freightAmount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getTaxAmount() {
        return this.taxAmount;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getProcurementSource() {
        return this.procurementSource;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final User getCreatedByUser() {
        return this.createdByUser;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final User getModifiedByUser() {
        return this.modifiedByUser;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final User getReviewedByUser() {
        return this.reviewedByUser;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final User getRemovedByUser() {
        return this.removedByUser;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final LocalDateTime getReviewedDateTime() {
        return this.reviewedDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getProcurementInvoiceID() {
        return this.procurementInvoiceID;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final LocalDateTime getRemovedDateTime() {
        return this.removedDateTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final List<AttachmentHeader> component9() {
        return this.attachments;
    }

    public final InvoiceScan copy(Long invoiceScanID, long invoiceExtractID, Long procurementInvoiceID, int repairFacilityID, Long invoiceID, String repairOrderNumber, Long repairOrderID, String vehicleVin, List<AttachmentHeader> attachments, List<InvoiceScanItem> items, Vendor vendor, InvoiceScanStatus status, String statusMessage, InvoicePaymentType paymentType, String checkNumber, Double vendorDiscountPercent, String invoiceNumber, Double totalAmount, Double freightAmount, Double taxAmount, String procurementSource, User createdByUser, User modifiedByUser, User reviewedByUser, User removedByUser, LocalDateTime receivedDate, LocalDateTime createdDateTime, LocalDateTime modifiedDateTime, LocalDateTime reviewedDateTime, LocalDateTime removedDateTime) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        return new InvoiceScan(invoiceScanID, invoiceExtractID, procurementInvoiceID, repairFacilityID, invoiceID, repairOrderNumber, repairOrderID, vehicleVin, attachments, items, vendor, status, statusMessage, paymentType, checkNumber, vendorDiscountPercent, invoiceNumber, totalAmount, freightAmount, taxAmount, procurementSource, createdByUser, modifiedByUser, reviewedByUser, removedByUser, receivedDate, createdDateTime, modifiedDateTime, reviewedDateTime, removedDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceScan)) {
            return false;
        }
        InvoiceScan invoiceScan = (InvoiceScan) other;
        return Intrinsics.areEqual(this.invoiceScanID, invoiceScan.invoiceScanID) && this.invoiceExtractID == invoiceScan.invoiceExtractID && Intrinsics.areEqual(this.procurementInvoiceID, invoiceScan.procurementInvoiceID) && this.repairFacilityID == invoiceScan.repairFacilityID && Intrinsics.areEqual(this.invoiceID, invoiceScan.invoiceID) && Intrinsics.areEqual(this.repairOrderNumber, invoiceScan.repairOrderNumber) && Intrinsics.areEqual(this.repairOrderID, invoiceScan.repairOrderID) && Intrinsics.areEqual(this.vehicleVin, invoiceScan.vehicleVin) && Intrinsics.areEqual(this.attachments, invoiceScan.attachments) && Intrinsics.areEqual(this.items, invoiceScan.items) && Intrinsics.areEqual(this.vendor, invoiceScan.vendor) && this.status == invoiceScan.status && Intrinsics.areEqual(this.statusMessage, invoiceScan.statusMessage) && this.paymentType == invoiceScan.paymentType && Intrinsics.areEqual(this.checkNumber, invoiceScan.checkNumber) && Intrinsics.areEqual((Object) this.vendorDiscountPercent, (Object) invoiceScan.vendorDiscountPercent) && Intrinsics.areEqual(this.invoiceNumber, invoiceScan.invoiceNumber) && Intrinsics.areEqual((Object) this.totalAmount, (Object) invoiceScan.totalAmount) && Intrinsics.areEqual((Object) this.freightAmount, (Object) invoiceScan.freightAmount) && Intrinsics.areEqual((Object) this.taxAmount, (Object) invoiceScan.taxAmount) && Intrinsics.areEqual(this.procurementSource, invoiceScan.procurementSource) && Intrinsics.areEqual(this.createdByUser, invoiceScan.createdByUser) && Intrinsics.areEqual(this.modifiedByUser, invoiceScan.modifiedByUser) && Intrinsics.areEqual(this.reviewedByUser, invoiceScan.reviewedByUser) && Intrinsics.areEqual(this.removedByUser, invoiceScan.removedByUser) && Intrinsics.areEqual(this.receivedDate, invoiceScan.receivedDate) && Intrinsics.areEqual(this.createdDateTime, invoiceScan.createdDateTime) && Intrinsics.areEqual(this.modifiedDateTime, invoiceScan.modifiedDateTime) && Intrinsics.areEqual(this.reviewedDateTime, invoiceScan.reviewedDateTime) && Intrinsics.areEqual(this.removedDateTime, invoiceScan.removedDateTime);
    }

    public int hashCode() {
        Long l = this.invoiceScanID;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + Long.hashCode(this.invoiceExtractID)) * 31;
        Long l2 = this.procurementInvoiceID;
        int iHashCode2 = (((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31) + Integer.hashCode(this.repairFacilityID)) * 31;
        Long l3 = this.invoiceID;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.repairOrderNumber;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l4 = this.repairOrderID;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str2 = this.vehicleVin;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<AttachmentHeader> list = this.attachments;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<InvoiceScanItem> list2 = this.items;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Vendor vendor = this.vendor;
        int iHashCode9 = (((iHashCode8 + (vendor == null ? 0 : vendor.hashCode())) * 31) + this.status.hashCode()) * 31;
        String str3 = this.statusMessage;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        InvoicePaymentType invoicePaymentType = this.paymentType;
        int iHashCode11 = (iHashCode10 + (invoicePaymentType == null ? 0 : invoicePaymentType.hashCode())) * 31;
        String str4 = this.checkNumber;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d = this.vendorDiscountPercent;
        int iHashCode13 = (iHashCode12 + (d == null ? 0 : d.hashCode())) * 31;
        String str5 = this.invoiceNumber;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d2 = this.totalAmount;
        int iHashCode15 = (iHashCode14 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.freightAmount;
        int iHashCode16 = (iHashCode15 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.taxAmount;
        int iHashCode17 = (iHashCode16 + (d4 == null ? 0 : d4.hashCode())) * 31;
        String str6 = this.procurementSource;
        int iHashCode18 = (iHashCode17 + (str6 == null ? 0 : str6.hashCode())) * 31;
        User user = this.createdByUser;
        int iHashCode19 = (iHashCode18 + (user == null ? 0 : user.hashCode())) * 31;
        User user2 = this.modifiedByUser;
        int iHashCode20 = (iHashCode19 + (user2 == null ? 0 : user2.hashCode())) * 31;
        User user3 = this.reviewedByUser;
        int iHashCode21 = (iHashCode20 + (user3 == null ? 0 : user3.hashCode())) * 31;
        User user4 = this.removedByUser;
        int iHashCode22 = (iHashCode21 + (user4 == null ? 0 : user4.hashCode())) * 31;
        LocalDateTime localDateTime = this.receivedDate;
        int iHashCode23 = (((iHashCode22 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + this.createdDateTime.hashCode()) * 31;
        LocalDateTime localDateTime2 = this.modifiedDateTime;
        int iHashCode24 = (iHashCode23 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        LocalDateTime localDateTime3 = this.reviewedDateTime;
        int iHashCode25 = (iHashCode24 + (localDateTime3 == null ? 0 : localDateTime3.hashCode())) * 31;
        LocalDateTime localDateTime4 = this.removedDateTime;
        return iHashCode25 + (localDateTime4 != null ? localDateTime4.hashCode() : 0);
    }

    public String toString() {
        return "InvoiceScan(invoiceScanID=" + this.invoiceScanID + ", invoiceExtractID=" + this.invoiceExtractID + ", procurementInvoiceID=" + this.procurementInvoiceID + ", repairFacilityID=" + this.repairFacilityID + ", invoiceID=" + this.invoiceID + ", repairOrderNumber=" + this.repairOrderNumber + ", repairOrderID=" + this.repairOrderID + ", vehicleVin=" + this.vehicleVin + ", attachments=" + this.attachments + ", items=" + this.items + ", vendor=" + this.vendor + ", status=" + this.status + ", statusMessage=" + this.statusMessage + ", paymentType=" + this.paymentType + ", checkNumber=" + this.checkNumber + ", vendorDiscountPercent=" + this.vendorDiscountPercent + ", invoiceNumber=" + this.invoiceNumber + ", totalAmount=" + this.totalAmount + ", freightAmount=" + this.freightAmount + ", taxAmount=" + this.taxAmount + ", procurementSource=" + this.procurementSource + ", createdByUser=" + this.createdByUser + ", modifiedByUser=" + this.modifiedByUser + ", reviewedByUser=" + this.reviewedByUser + ", removedByUser=" + this.removedByUser + ", receivedDate=" + this.receivedDate + ", createdDateTime=" + this.createdDateTime + ", modifiedDateTime=" + this.modifiedDateTime + ", reviewedDateTime=" + this.reviewedDateTime + ", removedDateTime=" + this.removedDateTime + ")";
    }

    /* JADX INFO: compiled from: InvoiceScan.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceScan> serializer() {
            return InvoiceScan$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoiceScan(int i, Long l, long j, Long l2, int i2, Long l3, String str, Long l4, String str2, List list, List list2, Vendor vendor, InvoiceScanStatus invoiceScanStatus, String str3, InvoicePaymentType invoicePaymentType, String str4, Double d, String str5, Double d2, Double d3, Double d4, String str6, User user, User user2, User user3, User user4, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, LocalDateTime localDateTime4, LocalDateTime localDateTime5, SerializationConstructorMarker serializationConstructorMarker) {
        if (2058 != (i & 2058)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2058, InvoiceScan$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.invoiceScanID = null;
        } else {
            this.invoiceScanID = l;
        }
        this.invoiceExtractID = j;
        if ((i & 4) == 0) {
            this.procurementInvoiceID = null;
        } else {
            this.procurementInvoiceID = l2;
        }
        this.repairFacilityID = i2;
        if ((i & 16) == 0) {
            this.invoiceID = null;
        } else {
            this.invoiceID = l3;
        }
        if ((i & 32) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str;
        }
        if ((i & 64) == 0) {
            this.repairOrderID = null;
        } else {
            this.repairOrderID = l4;
        }
        if ((i & 128) == 0) {
            this.vehicleVin = null;
        } else {
            this.vehicleVin = str2;
        }
        if ((i & 256) == 0) {
            this.attachments = null;
        } else {
            this.attachments = list;
        }
        if ((i & 512) == 0) {
            this.items = null;
        } else {
            this.items = list2;
        }
        if ((i & 1024) == 0) {
            this.vendor = null;
        } else {
            this.vendor = vendor;
        }
        this.status = invoiceScanStatus;
        if ((i & 4096) == 0) {
            this.statusMessage = null;
        } else {
            this.statusMessage = str3;
        }
        if ((i & 8192) == 0) {
            this.paymentType = null;
        } else {
            this.paymentType = invoicePaymentType;
        }
        if ((i & 16384) == 0) {
            this.checkNumber = null;
        } else {
            this.checkNumber = str4;
        }
        if ((32768 & i) == 0) {
            this.vendorDiscountPercent = null;
        } else {
            this.vendorDiscountPercent = d;
        }
        if ((65536 & i) == 0) {
            this.invoiceNumber = null;
        } else {
            this.invoiceNumber = str5;
        }
        if ((131072 & i) == 0) {
            this.totalAmount = null;
        } else {
            this.totalAmount = d2;
        }
        if ((262144 & i) == 0) {
            this.freightAmount = null;
        } else {
            this.freightAmount = d3;
        }
        if ((524288 & i) == 0) {
            this.taxAmount = null;
        } else {
            this.taxAmount = d4;
        }
        if ((1048576 & i) == 0) {
            this.procurementSource = null;
        } else {
            this.procurementSource = str6;
        }
        if ((2097152 & i) == 0) {
            this.createdByUser = null;
        } else {
            this.createdByUser = user;
        }
        if ((4194304 & i) == 0) {
            this.modifiedByUser = null;
        } else {
            this.modifiedByUser = user2;
        }
        if ((8388608 & i) == 0) {
            this.reviewedByUser = null;
        } else {
            this.reviewedByUser = user3;
        }
        if ((16777216 & i) == 0) {
            this.removedByUser = null;
        } else {
            this.removedByUser = user4;
        }
        if ((33554432 & i) == 0) {
            this.receivedDate = null;
        } else {
            this.receivedDate = localDateTime;
        }
        this.createdDateTime = (67108864 & i) == 0 ? DateTime_ExtKt.now(LocalDateTime.INSTANCE) : localDateTime2;
        if ((134217728 & i) == 0) {
            this.modifiedDateTime = null;
        } else {
            this.modifiedDateTime = localDateTime3;
        }
        if ((268435456 & i) == 0) {
            this.reviewedDateTime = null;
        } else {
            this.reviewedDateTime = localDateTime4;
        }
        if ((i & GroupFlagsKt.HasMovableContentFlag) == 0) {
            this.removedDateTime = null;
        } else {
            this.removedDateTime = localDateTime5;
        }
    }

    public InvoiceScan(Long l, long j, Long l2, int i, Long l3, String str, Long l4, String str2, List<AttachmentHeader> list, List<InvoiceScanItem> list2, Vendor vendor, InvoiceScanStatus status, String str3, InvoicePaymentType invoicePaymentType, String str4, Double d, String str5, Double d2, Double d3, Double d4, String str6, User user, User user2, User user3, User user4, LocalDateTime localDateTime, LocalDateTime createdDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, LocalDateTime localDateTime4) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        this.invoiceScanID = l;
        this.invoiceExtractID = j;
        this.procurementInvoiceID = l2;
        this.repairFacilityID = i;
        this.invoiceID = l3;
        this.repairOrderNumber = str;
        this.repairOrderID = l4;
        this.vehicleVin = str2;
        this.attachments = list;
        this.items = list2;
        this.vendor = vendor;
        this.status = status;
        this.statusMessage = str3;
        this.paymentType = invoicePaymentType;
        this.checkNumber = str4;
        this.vendorDiscountPercent = d;
        this.invoiceNumber = str5;
        this.totalAmount = d2;
        this.freightAmount = d3;
        this.taxAmount = d4;
        this.procurementSource = str6;
        this.createdByUser = user;
        this.modifiedByUser = user2;
        this.reviewedByUser = user3;
        this.removedByUser = user4;
        this.receivedDate = localDateTime;
        this.createdDateTime = createdDateTime;
        this.modifiedDateTime = localDateTime2;
        this.reviewedDateTime = localDateTime3;
        this.removedDateTime = localDateTime4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceScan self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.invoiceScanID != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.invoiceScanID);
        }
        output.encodeLongElement(serialDesc, 1, self.invoiceExtractID);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.procurementInvoiceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.procurementInvoiceID);
        }
        output.encodeIntElement(serialDesc, 3, self.repairFacilityID);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.invoiceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.invoiceID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.repairOrderID != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, LongSerializer.INSTANCE, self.repairOrderID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.vehicleVin != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.vehicleVin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.attachments != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.attachments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.items != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.items);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.vendor != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, Vendor$$serializer.INSTANCE, self.vendor);
        }
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.status);
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.statusMessage != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.statusMessage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.paymentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.paymentType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.checkNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.checkNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.vendorDiscountPercent != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, DoubleSerializer.INSTANCE, self.vendorDiscountPercent);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.invoiceNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.invoiceNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.totalAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, DoubleSerializer.INSTANCE, self.totalAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.freightAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, DoubleSerializer.INSTANCE, self.freightAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.taxAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, DoubleSerializer.INSTANCE, self.taxAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.procurementSource != null) {
            output.encodeNullableSerializableElement(serialDesc, 20, StringSerializer.INSTANCE, self.procurementSource);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.createdByUser != null) {
            output.encodeNullableSerializableElement(serialDesc, 21, User$$serializer.INSTANCE, self.createdByUser);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.modifiedByUser != null) {
            output.encodeNullableSerializableElement(serialDesc, 22, User$$serializer.INSTANCE, self.modifiedByUser);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.reviewedByUser != null) {
            output.encodeNullableSerializableElement(serialDesc, 23, User$$serializer.INSTANCE, self.reviewedByUser);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.removedByUser != null) {
            output.encodeNullableSerializableElement(serialDesc, 24, User$$serializer.INSTANCE, self.removedByUser);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.receivedDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, lazyArr[25].getValue(), self.receivedDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || !Intrinsics.areEqual(self.createdDateTime, DateTime_ExtKt.now(LocalDateTime.INSTANCE))) {
            output.encodeSerializableElement(serialDesc, 26, lazyArr[26].getValue(), self.createdDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.modifiedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 27, lazyArr[27].getValue(), self.modifiedDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 28) || self.reviewedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 28, lazyArr[28].getValue(), self.reviewedDateTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 29) && self.removedDateTime == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 29, lazyArr[29].getValue(), self.removedDateTime);
    }

    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
    }

    public final long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    public final Long getProcurementInvoiceID() {
        return this.procurementInvoiceID;
    }

    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final List<AttachmentHeader> getAttachments() {
        return this.attachments;
    }

    public final List<InvoiceScanItem> getItems() {
        return this.items;
    }

    public final Vendor getVendor() {
        return this.vendor;
    }

    public final InvoiceScanStatus getStatus() {
        return this.status;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final InvoicePaymentType getPaymentType() {
        return this.paymentType;
    }

    public final String getCheckNumber() {
        return this.checkNumber;
    }

    public final Double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final Double getTotalAmount() {
        return this.totalAmount;
    }

    public final Double getFreightAmount() {
        return this.freightAmount;
    }

    public final Double getTaxAmount() {
        return this.taxAmount;
    }

    public final String getProcurementSource() {
        return this.procurementSource;
    }

    public final User getCreatedByUser() {
        return this.createdByUser;
    }

    public final User getModifiedByUser() {
        return this.modifiedByUser;
    }

    public final User getReviewedByUser() {
        return this.reviewedByUser;
    }

    public final User getRemovedByUser() {
        return this.removedByUser;
    }

    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    public /* synthetic */ InvoiceScan(Long l, long j, Long l2, int i, Long l3, String str, Long l4, String str2, List list, List list2, Vendor vendor, InvoiceScanStatus invoiceScanStatus, String str3, InvoicePaymentType invoicePaymentType, String str4, Double d, String str5, Double d2, Double d3, Double d4, String str6, User user, User user2, User user3, User user4, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, LocalDateTime localDateTime4, LocalDateTime localDateTime5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, j, (i2 & 4) != 0 ? null : l2, i, (i2 & 16) != 0 ? null : l3, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? null : l4, (i2 & 128) != 0 ? null : str2, (i2 & 256) != 0 ? null : list, (i2 & 512) != 0 ? null : list2, (i2 & 1024) != 0 ? null : vendor, invoiceScanStatus, (i2 & 4096) != 0 ? null : str3, (i2 & 8192) != 0 ? null : invoicePaymentType, (i2 & 16384) != 0 ? null : str4, (32768 & i2) != 0 ? null : d, (65536 & i2) != 0 ? null : str5, (131072 & i2) != 0 ? null : d2, (262144 & i2) != 0 ? null : d3, (524288 & i2) != 0 ? null : d4, (1048576 & i2) != 0 ? null : str6, (2097152 & i2) != 0 ? null : user, (4194304 & i2) != 0 ? null : user2, (8388608 & i2) != 0 ? null : user3, (16777216 & i2) != 0 ? null : user4, (33554432 & i2) != 0 ? null : localDateTime, (67108864 & i2) != 0 ? DateTime_ExtKt.now(LocalDateTime.INSTANCE) : localDateTime2, (134217728 & i2) != 0 ? null : localDateTime3, (268435456 & i2) != 0 ? null : localDateTime4, (i2 & GroupFlagsKt.HasMovableContentFlag) != 0 ? null : localDateTime5);
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final LocalDateTime getReviewedDateTime() {
        return this.reviewedDateTime;
    }

    public final LocalDateTime getRemovedDateTime() {
        return this.removedDateTime;
    }

    public final Pair<String, String> getInvoiceScanAttachmentInfo() {
        AttachmentHeader attachmentHeader;
        Object next;
        String lowerCase;
        String notes;
        List<AttachmentHeader> list = this.attachments;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AttachmentHeader attachmentHeader2 = (AttachmentHeader) next;
                String extension = attachmentHeader2.getExtension();
                if (extension != null) {
                    lowerCase = extension.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (Intrinsics.areEqual(lowerCase, "pdf") && (notes = attachmentHeader2.getNotes()) != null) {
                    String lowerCase2 = notes.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 != null && StringsKt.startsWith$default(lowerCase2, "attachment for invoice", false, 2, (Object) null)) {
                        break;
                    }
                }
            }
            attachmentHeader = (AttachmentHeader) next;
        } else {
            attachmentHeader = null;
        }
        if (attachmentHeader == null) {
            return null;
        }
        String guid = attachmentHeader.getGuid();
        String originalFileName = attachmentHeader.getOriginalFileName();
        if (originalFileName == null) {
            originalFileName = attachmentHeader.getDescription() + "." + attachmentHeader.getExtension();
        }
        return new Pair<>(guid, originalFileName);
    }
}
