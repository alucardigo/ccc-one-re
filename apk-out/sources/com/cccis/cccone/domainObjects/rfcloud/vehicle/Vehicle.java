package com.cccis.cccone.domainObjects.rfcloud.vehicle;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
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
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: Vehicle.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0003\b\u0096\u0001\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Õ\u00012\u00020\u0001:\u0004Ô\u0001Õ\u0001Bû\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'\u0012\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030)\u0012\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'\u0012\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b1\u00102BÉ\u0003\b\u0010\u0012\u0006\u00103\u001a\u00020\u0007\u0012\u0006\u00104\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'\u0012\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010)\u0012\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'\u0012\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010-\u001a\u0004\u0018\u00010.\u0012\b\u0010/\u001a\u0004\u0018\u00010.\u0012\b\u00100\u001a\u0004\u0018\u00010\u0003\u0012\b\u00105\u001a\u0004\u0018\u000106¢\u0006\u0004\b1\u00107J\u0007\u0010\u009d\u0001\u001a\u00020\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010¡\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010AJ\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¦\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010«\u0001\u001a\u00020\u0012HÆ\u0003J\u0011\u0010¬\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010ZJ\u0011\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010AJ\u0011\u0010®\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010AJ\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010AJ\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010AJ\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010µ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¶\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010·\u0001\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0002\u0010sJ\f\u0010¸\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010º\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010»\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¼\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010½\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010¾\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'HÆ\u0003J\u0010\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030)HÆ\u0003J\u0012\u0010À\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'HÆ\u0003J\u0012\u0010Á\u0001\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'HÆ\u0003J\f\u0010Â\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ã\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010Ä\u0001\u001a\u0004\u0018\u00010.HÆ\u0003J\f\u0010Å\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0084\u0004\u0010Æ\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'2\u000e\b\u0002\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030)2\u0010\b\u0002\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0003\u0010Ç\u0001J\u0016\u0010È\u0001\u001a\u00020\u00122\t\u0010É\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010Ê\u0001\u001a\u00020\u0007HÖ\u0081\u0004J\u000b\u0010Ë\u0001\u001a\u00020\u0003HÖ\u0081\u0004J-\u0010Ì\u0001\u001a\u00030Í\u00012\u0007\u0010Î\u0001\u001a\u00020\u00002\b\u0010Ï\u0001\u001a\u00030Ð\u00012\b\u0010Ñ\u0001\u001a\u00030Ò\u0001H\u0001¢\u0006\u0003\bÓ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00109\"\u0004\b=\u0010;R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00109\"\u0004\bF\u0010;R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u00109\"\u0004\bH\u0010;R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u00109\"\u0004\bJ\u0010;R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u00109\"\u0004\bL\u0010;R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u00109\"\u0004\bN\u0010;R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u00109\"\u0004\bP\u0010;R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u00109\"\u0004\bR\u0010;R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u00109\"\u0004\bT\u0010;R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u00109\"\u0004\bV\u0010;R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010W\"\u0004\bX\u0010YR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010]\u001a\u0004\b\u0013\u0010Z\"\u0004\b[\u0010\\R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b^\u0010A\"\u0004\b_\u0010CR\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b`\u0010A\"\u0004\ba\u0010CR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\bb\u0010A\"\u0004\bc\u0010CR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\bd\u0010A\"\u0004\be\u0010CR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u00109\"\u0004\bg\u0010;R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u00109\"\u0004\bi\u0010;R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u00109\"\u0004\bk\u0010;R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u00109\"\u0004\bm\u0010;R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00109\"\u0004\bo\u0010;R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u00109\"\u0004\bq\u0010;R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010v\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001c\u0010 \u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u00109\"\u0004\bx\u0010;R\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u00109\"\u0004\bz\u0010;R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u00109\"\u0004\b|\u0010;R\u001c\u0010#\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u00109\"\u0004\b~\u0010;R\u001d\u0010$\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u00109\"\u0005\b\u0080\u0001\u0010;R\u001e\u0010%\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u00109\"\u0005\b\u0082\u0001\u0010;R&\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R$\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030)X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0084\u0001\"\u0006\b\u0088\u0001\u0010\u0086\u0001R&\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0089\u0001\u0010\u0084\u0001\"\u0006\b\u008a\u0001\u0010\u0086\u0001R&\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010'X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008b\u0001\u0010\u0084\u0001\"\u0006\b\u008c\u0001\u0010\u0086\u0001R\u001e\u0010,\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u00109\"\u0005\b\u008e\u0001\u0010;R,\u0010-\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0000\u0012\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0000\u0012\u0006\b\u0095\u0001\u0010\u0090\u0001\u001a\u0006\b\u0096\u0001\u0010\u0092\u0001\"\u0006\b\u0097\u0001\u0010\u0094\u0001R\u001e\u00100\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u00109\"\u0005\b\u0099\u0001\u0010;R\u0013\u0010\u009a\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010WR\u0013\u0010\u009b\u0001\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u00109¨\u0006Ö\u0001"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "", "typeCode", "", "vin", "cccRefID", "year", "", "makeName", "makeCode", "modelName", "modelCode", "modelNumber", "bodyStyleName", "bodyStyleCode", "engineName", "engineCode", "isVehicleDecodedFromVin", "", "isDrivable", "primaryPOI", "secondaryPOI", "condition", "fuelLevel", "interiorColor", "exteriorColor", "trimCode", "paintCode", "licensePlateStateCode", "licensePlateNumber", "mileageIn", "", "motorChapterID", "motorSubID", "options", "optionSetCode", "package1", "package2", "selectedPackages", "", "selectedOptionCodes", "", "installedOptions", "installedPackages", "impactNote", "productionDate", "Lkotlinx/datetime/LocalDateTime;", "licensePlateExpirationDate", "unrelatedPriorDamageNote", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;)V", "seen0", "seen1", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTypeCode", "()Ljava/lang/String;", "setTypeCode", "(Ljava/lang/String;)V", "getVin", "setVin", "getCccRefID", "setCccRefID", "getYear", "()Ljava/lang/Integer;", "setYear", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMakeName", "setMakeName", "getMakeCode", "setMakeCode", "getModelName", "setModelName", "getModelCode", "setModelCode", "getModelNumber", "setModelNumber", "getBodyStyleName", "setBodyStyleName", "getBodyStyleCode", "setBodyStyleCode", "getEngineName", "setEngineName", "getEngineCode", "setEngineCode", "()Z", "setVehicleDecodedFromVin", "(Z)V", "()Ljava/lang/Boolean;", "setDrivable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getPrimaryPOI", "setPrimaryPOI", "getSecondaryPOI", "setSecondaryPOI", "getCondition", "setCondition", "getFuelLevel", "setFuelLevel", "getInteriorColor", "setInteriorColor", "getExteriorColor", "setExteriorColor", "getTrimCode", "setTrimCode", "getPaintCode", "setPaintCode", "getLicensePlateStateCode", "setLicensePlateStateCode", "getLicensePlateNumber", "setLicensePlateNumber", "getMileageIn", "()Ljava/lang/Long;", "setMileageIn", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getMotorChapterID", "setMotorChapterID", "getMotorSubID", "setMotorSubID", "getOptions", "setOptions", "getOptionSetCode", "setOptionSetCode", "getPackage1", "setPackage1", "getPackage2", "setPackage2", "getSelectedPackages", "()Ljava/util/List;", "setSelectedPackages", "(Ljava/util/List;)V", "getSelectedOptionCodes", "setSelectedOptionCodes", "getInstalledOptions", "setInstalledOptions", "getInstalledPackages", "setInstalledPackages", "getImpactNote", "setImpactNote", "getProductionDate$annotations", "()V", "getProductionDate", "()Lkotlinx/datetime/LocalDateTime;", "setProductionDate", "(Lkotlinx/datetime/LocalDateTime;)V", "getLicensePlateExpirationDate$annotations", "getLicensePlateExpirationDate", "setLicensePlateExpirationDate", "getUnrelatedPriorDamageNote", "setUnrelatedPriorDamageNote", "isValid", "vehicleDescription", "getVehicleDescription", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;)Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Vehicle {
    private String bodyStyleCode;
    private String bodyStyleName;
    private String cccRefID;
    private Integer condition;
    private String engineCode;
    private String engineName;
    private String exteriorColor;
    private Integer fuelLevel;
    private String impactNote;
    private List<String> installedOptions;
    private List<String> installedPackages;
    private String interiorColor;
    private Boolean isDrivable;
    private boolean isVehicleDecodedFromVin;
    private LocalDateTime licensePlateExpirationDate;
    private String licensePlateNumber;
    private String licensePlateStateCode;
    private String makeCode;
    private String makeName;
    private Long mileageIn;
    private String modelCode;
    private String modelName;
    private String modelNumber;
    private String motorChapterID;
    private String motorSubID;
    private String optionSetCode;
    private String options;
    private String package1;
    private String package2;
    private String paintCode;
    private Integer primaryPOI;
    private LocalDateTime productionDate;
    private Integer secondaryPOI;
    private List<String> selectedOptionCodes;
    private List<String> selectedPackages;
    private String trimCode;
    private String typeCode;
    private String unrelatedPriorDamageNote;
    private String vin;
    private Integer year;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Vehicle._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Vehicle._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Vehicle._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Vehicle._childSerializers$_anonymous_$2();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Vehicle._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Vehicle._childSerializers$_anonymous_$4();
        }
    }), null};

    public Vehicle() {
        this((String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (String) null, -1, 255, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Vehicle copy$default(Vehicle vehicle, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, String str13, String str14, String str15, String str16, String str17, String str18, Long l, String str19, String str20, String str21, String str22, String str23, String str24, List list, List list2, List list3, List list4, String str25, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str26, int i, int i2, Object obj) {
        String str27 = (i & 1) != 0 ? vehicle.typeCode : str;
        return vehicle.copy(str27, (i & 2) != 0 ? vehicle.vin : str2, (i & 4) != 0 ? vehicle.cccRefID : str3, (i & 8) != 0 ? vehicle.year : num, (i & 16) != 0 ? vehicle.makeName : str4, (i & 32) != 0 ? vehicle.makeCode : str5, (i & 64) != 0 ? vehicle.modelName : str6, (i & 128) != 0 ? vehicle.modelCode : str7, (i & 256) != 0 ? vehicle.modelNumber : str8, (i & 512) != 0 ? vehicle.bodyStyleName : str9, (i & 1024) != 0 ? vehicle.bodyStyleCode : str10, (i & 2048) != 0 ? vehicle.engineName : str11, (i & 4096) != 0 ? vehicle.engineCode : str12, (i & 8192) != 0 ? vehicle.isVehicleDecodedFromVin : z, (i & 16384) != 0 ? vehicle.isDrivable : bool, (i & 32768) != 0 ? vehicle.primaryPOI : num2, (i & 65536) != 0 ? vehicle.secondaryPOI : num3, (i & 131072) != 0 ? vehicle.condition : num4, (i & 262144) != 0 ? vehicle.fuelLevel : num5, (i & 524288) != 0 ? vehicle.interiorColor : str13, (i & 1048576) != 0 ? vehicle.exteriorColor : str14, (i & 2097152) != 0 ? vehicle.trimCode : str15, (i & 4194304) != 0 ? vehicle.paintCode : str16, (i & 8388608) != 0 ? vehicle.licensePlateStateCode : str17, (i & 16777216) != 0 ? vehicle.licensePlateNumber : str18, (i & GroupFlagsKt.HasAuxSlotFlag) != 0 ? vehicle.mileageIn : l, (i & 67108864) != 0 ? vehicle.motorChapterID : str19, (i & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? vehicle.motorSubID : str20, (i & 268435456) != 0 ? vehicle.options : str21, (i & GroupFlagsKt.HasMovableContentFlag) != 0 ? vehicle.optionSetCode : str22, (i & 1073741824) != 0 ? vehicle.package1 : str23, (i & Integer.MIN_VALUE) != 0 ? vehicle.package2 : str24, (i2 & 1) != 0 ? vehicle.selectedPackages : list, (i2 & 2) != 0 ? vehicle.selectedOptionCodes : list2, (i2 & 4) != 0 ? vehicle.installedOptions : list3, (i2 & 8) != 0 ? vehicle.installedPackages : list4, (i2 & 16) != 0 ? vehicle.impactNote : str25, (i2 & 32) != 0 ? vehicle.productionDate : localDateTime, (i2 & 64) != 0 ? vehicle.licensePlateExpirationDate : localDateTime2, (i2 & 128) != 0 ? vehicle.unrelatedPriorDamageNote : str26);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getLicensePlateExpirationDate$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getProductionDate$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTypeCode() {
        return this.typeCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBodyStyleCode() {
        return this.bodyStyleCode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEngineName() {
        return this.engineName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEngineCode() {
        return this.engineCode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsVehicleDecodedFromVin() {
        return this.isVehicleDecodedFromVin;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsDrivable() {
        return this.isDrivable;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getPrimaryPOI() {
        return this.primaryPOI;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getSecondaryPOI() {
        return this.secondaryPOI;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getCondition() {
        return this.condition;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getFuelLevel() {
        return this.fuelLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getInteriorColor() {
        return this.interiorColor;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getTrimCode() {
        return this.trimCode;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPaintCode() {
        return this.paintCode;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getLicensePlateStateCode() {
        return this.licensePlateStateCode;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Long getMileageIn() {
        return this.mileageIn;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getMotorChapterID() {
        return this.motorChapterID;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getMotorSubID() {
        return this.motorSubID;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCccRefID() {
        return this.cccRefID;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getOptionSetCode() {
        return this.optionSetCode;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getPackage1() {
        return this.package1;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getPackage2() {
        return this.package2;
    }

    public final List<String> component33() {
        return this.selectedPackages;
    }

    public final List<String> component34() {
        return this.selectedOptionCodes;
    }

    public final List<String> component35() {
        return this.installedOptions;
    }

    public final List<String> component36() {
        return this.installedPackages;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getImpactNote() {
        return this.impactNote;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final LocalDateTime getProductionDate() {
        return this.productionDate;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final LocalDateTime getLicensePlateExpirationDate() {
        return this.licensePlateExpirationDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getUnrelatedPriorDamageNote() {
        return this.unrelatedPriorDamageNote;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMakeName() {
        return this.makeName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMakeCode() {
        return this.makeCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getModelCode() {
        return this.modelCode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModelNumber() {
        return this.modelNumber;
    }

    public final Vehicle copy(String typeCode, String vin, String cccRefID, Integer year, String makeName, String makeCode, String modelName, String modelCode, String modelNumber, String bodyStyleName, String bodyStyleCode, String engineName, String engineCode, boolean isVehicleDecodedFromVin, Boolean isDrivable, Integer primaryPOI, Integer secondaryPOI, Integer condition, Integer fuelLevel, String interiorColor, String exteriorColor, String trimCode, String paintCode, String licensePlateStateCode, String licensePlateNumber, Long mileageIn, String motorChapterID, String motorSubID, String options, String optionSetCode, String package1, String package2, List<String> selectedPackages, List<String> selectedOptionCodes, List<String> installedOptions, List<String> installedPackages, String impactNote, LocalDateTime productionDate, LocalDateTime licensePlateExpirationDate, String unrelatedPriorDamageNote) {
        Intrinsics.checkNotNullParameter(selectedOptionCodes, "selectedOptionCodes");
        return new Vehicle(typeCode, vin, cccRefID, year, makeName, makeCode, modelName, modelCode, modelNumber, bodyStyleName, bodyStyleCode, engineName, engineCode, isVehicleDecodedFromVin, isDrivable, primaryPOI, secondaryPOI, condition, fuelLevel, interiorColor, exteriorColor, trimCode, paintCode, licensePlateStateCode, licensePlateNumber, mileageIn, motorChapterID, motorSubID, options, optionSetCode, package1, package2, selectedPackages, selectedOptionCodes, installedOptions, installedPackages, impactNote, productionDate, licensePlateExpirationDate, unrelatedPriorDamageNote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Vehicle)) {
            return false;
        }
        Vehicle vehicle = (Vehicle) other;
        return Intrinsics.areEqual(this.typeCode, vehicle.typeCode) && Intrinsics.areEqual(this.vin, vehicle.vin) && Intrinsics.areEqual(this.cccRefID, vehicle.cccRefID) && Intrinsics.areEqual(this.year, vehicle.year) && Intrinsics.areEqual(this.makeName, vehicle.makeName) && Intrinsics.areEqual(this.makeCode, vehicle.makeCode) && Intrinsics.areEqual(this.modelName, vehicle.modelName) && Intrinsics.areEqual(this.modelCode, vehicle.modelCode) && Intrinsics.areEqual(this.modelNumber, vehicle.modelNumber) && Intrinsics.areEqual(this.bodyStyleName, vehicle.bodyStyleName) && Intrinsics.areEqual(this.bodyStyleCode, vehicle.bodyStyleCode) && Intrinsics.areEqual(this.engineName, vehicle.engineName) && Intrinsics.areEqual(this.engineCode, vehicle.engineCode) && this.isVehicleDecodedFromVin == vehicle.isVehicleDecodedFromVin && Intrinsics.areEqual(this.isDrivable, vehicle.isDrivable) && Intrinsics.areEqual(this.primaryPOI, vehicle.primaryPOI) && Intrinsics.areEqual(this.secondaryPOI, vehicle.secondaryPOI) && Intrinsics.areEqual(this.condition, vehicle.condition) && Intrinsics.areEqual(this.fuelLevel, vehicle.fuelLevel) && Intrinsics.areEqual(this.interiorColor, vehicle.interiorColor) && Intrinsics.areEqual(this.exteriorColor, vehicle.exteriorColor) && Intrinsics.areEqual(this.trimCode, vehicle.trimCode) && Intrinsics.areEqual(this.paintCode, vehicle.paintCode) && Intrinsics.areEqual(this.licensePlateStateCode, vehicle.licensePlateStateCode) && Intrinsics.areEqual(this.licensePlateNumber, vehicle.licensePlateNumber) && Intrinsics.areEqual(this.mileageIn, vehicle.mileageIn) && Intrinsics.areEqual(this.motorChapterID, vehicle.motorChapterID) && Intrinsics.areEqual(this.motorSubID, vehicle.motorSubID) && Intrinsics.areEqual(this.options, vehicle.options) && Intrinsics.areEqual(this.optionSetCode, vehicle.optionSetCode) && Intrinsics.areEqual(this.package1, vehicle.package1) && Intrinsics.areEqual(this.package2, vehicle.package2) && Intrinsics.areEqual(this.selectedPackages, vehicle.selectedPackages) && Intrinsics.areEqual(this.selectedOptionCodes, vehicle.selectedOptionCodes) && Intrinsics.areEqual(this.installedOptions, vehicle.installedOptions) && Intrinsics.areEqual(this.installedPackages, vehicle.installedPackages) && Intrinsics.areEqual(this.impactNote, vehicle.impactNote) && Intrinsics.areEqual(this.productionDate, vehicle.productionDate) && Intrinsics.areEqual(this.licensePlateExpirationDate, vehicle.licensePlateExpirationDate) && Intrinsics.areEqual(this.unrelatedPriorDamageNote, vehicle.unrelatedPriorDamageNote);
    }

    public int hashCode() {
        String str = this.typeCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vin;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cccRefID;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.year;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.makeName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.makeCode;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.modelName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.modelCode;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.modelNumber;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.bodyStyleName;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.bodyStyleCode;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.engineName;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.engineCode;
        int iHashCode13 = (((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + Boolean.hashCode(this.isVehicleDecodedFromVin)) * 31;
        Boolean bool = this.isDrivable;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.primaryPOI;
        int iHashCode15 = (iHashCode14 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.secondaryPOI;
        int iHashCode16 = (iHashCode15 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.condition;
        int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.fuelLevel;
        int iHashCode18 = (iHashCode17 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str13 = this.interiorColor;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.exteriorColor;
        int iHashCode20 = (iHashCode19 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.trimCode;
        int iHashCode21 = (iHashCode20 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.paintCode;
        int iHashCode22 = (iHashCode21 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.licensePlateStateCode;
        int iHashCode23 = (iHashCode22 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.licensePlateNumber;
        int iHashCode24 = (iHashCode23 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Long l = this.mileageIn;
        int iHashCode25 = (iHashCode24 + (l == null ? 0 : l.hashCode())) * 31;
        String str19 = this.motorChapterID;
        int iHashCode26 = (iHashCode25 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.motorSubID;
        int iHashCode27 = (iHashCode26 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.options;
        int iHashCode28 = (iHashCode27 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.optionSetCode;
        int iHashCode29 = (iHashCode28 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.package1;
        int iHashCode30 = (iHashCode29 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.package2;
        int iHashCode31 = (iHashCode30 + (str24 == null ? 0 : str24.hashCode())) * 31;
        List<String> list = this.selectedPackages;
        int iHashCode32 = (((iHashCode31 + (list == null ? 0 : list.hashCode())) * 31) + this.selectedOptionCodes.hashCode()) * 31;
        List<String> list2 = this.installedOptions;
        int iHashCode33 = (iHashCode32 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.installedPackages;
        int iHashCode34 = (iHashCode33 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str25 = this.impactNote;
        int iHashCode35 = (iHashCode34 + (str25 == null ? 0 : str25.hashCode())) * 31;
        LocalDateTime localDateTime = this.productionDate;
        int iHashCode36 = (iHashCode35 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.licensePlateExpirationDate;
        int iHashCode37 = (iHashCode36 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        String str26 = this.unrelatedPriorDamageNote;
        return iHashCode37 + (str26 != null ? str26.hashCode() : 0);
    }

    public String toString() {
        return "Vehicle(typeCode=" + this.typeCode + ", vin=" + this.vin + ", cccRefID=" + this.cccRefID + ", year=" + this.year + ", makeName=" + this.makeName + ", makeCode=" + this.makeCode + ", modelName=" + this.modelName + ", modelCode=" + this.modelCode + ", modelNumber=" + this.modelNumber + ", bodyStyleName=" + this.bodyStyleName + ", bodyStyleCode=" + this.bodyStyleCode + ", engineName=" + this.engineName + ", engineCode=" + this.engineCode + ", isVehicleDecodedFromVin=" + this.isVehicleDecodedFromVin + ", isDrivable=" + this.isDrivable + ", primaryPOI=" + this.primaryPOI + ", secondaryPOI=" + this.secondaryPOI + ", condition=" + this.condition + ", fuelLevel=" + this.fuelLevel + ", interiorColor=" + this.interiorColor + ", exteriorColor=" + this.exteriorColor + ", trimCode=" + this.trimCode + ", paintCode=" + this.paintCode + ", licensePlateStateCode=" + this.licensePlateStateCode + ", licensePlateNumber=" + this.licensePlateNumber + ", mileageIn=" + this.mileageIn + ", motorChapterID=" + this.motorChapterID + ", motorSubID=" + this.motorSubID + ", options=" + this.options + ", optionSetCode=" + this.optionSetCode + ", package1=" + this.package1 + ", package2=" + this.package2 + ", selectedPackages=" + this.selectedPackages + ", selectedOptionCodes=" + this.selectedOptionCodes + ", installedOptions=" + this.installedOptions + ", installedPackages=" + this.installedPackages + ", impactNote=" + this.impactNote + ", productionDate=" + this.productionDate + ", licensePlateExpirationDate=" + this.licensePlateExpirationDate + ", unrelatedPriorDamageNote=" + this.unrelatedPriorDamageNote + ")";
    }

    /* JADX INFO: compiled from: Vehicle.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Vehicle> serializer() {
            return Vehicle$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Vehicle(int i, int i2, String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, String str13, String str14, String str15, String str16, String str17, String str18, Long l, String str19, String str20, String str21, String str22, String str23, String str24, List list, List list2, List list3, List list4, String str25, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str26, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.typeCode = null;
        } else {
            this.typeCode = str;
        }
        if ((i & 2) == 0) {
            this.vin = null;
        } else {
            this.vin = str2;
        }
        if ((i & 4) == 0) {
            this.cccRefID = null;
        } else {
            this.cccRefID = str3;
        }
        if ((i & 8) == 0) {
            this.year = null;
        } else {
            this.year = num;
        }
        if ((i & 16) == 0) {
            this.makeName = null;
        } else {
            this.makeName = str4;
        }
        if ((i & 32) == 0) {
            this.makeCode = null;
        } else {
            this.makeCode = str5;
        }
        if ((i & 64) == 0) {
            this.modelName = null;
        } else {
            this.modelName = str6;
        }
        if ((i & 128) == 0) {
            this.modelCode = null;
        } else {
            this.modelCode = str7;
        }
        if ((i & 256) == 0) {
            this.modelNumber = null;
        } else {
            this.modelNumber = str8;
        }
        if ((i & 512) == 0) {
            this.bodyStyleName = null;
        } else {
            this.bodyStyleName = str9;
        }
        if ((i & 1024) == 0) {
            this.bodyStyleCode = null;
        } else {
            this.bodyStyleCode = str10;
        }
        if ((i & 2048) == 0) {
            this.engineName = null;
        } else {
            this.engineName = str11;
        }
        if ((i & 4096) == 0) {
            this.engineCode = null;
        } else {
            this.engineCode = str12;
        }
        this.isVehicleDecodedFromVin = (i & 8192) == 0 ? false : z;
        if ((i & 16384) == 0) {
            this.isDrivable = null;
        } else {
            this.isDrivable = bool;
        }
        if ((32768 & i) == 0) {
            this.primaryPOI = null;
        } else {
            this.primaryPOI = num2;
        }
        if ((65536 & i) == 0) {
            this.secondaryPOI = null;
        } else {
            this.secondaryPOI = num3;
        }
        if ((131072 & i) == 0) {
            this.condition = null;
        } else {
            this.condition = num4;
        }
        if ((262144 & i) == 0) {
            this.fuelLevel = null;
        } else {
            this.fuelLevel = num5;
        }
        if ((524288 & i) == 0) {
            this.interiorColor = null;
        } else {
            this.interiorColor = str13;
        }
        if ((1048576 & i) == 0) {
            this.exteriorColor = null;
        } else {
            this.exteriorColor = str14;
        }
        if ((2097152 & i) == 0) {
            this.trimCode = null;
        } else {
            this.trimCode = str15;
        }
        if ((4194304 & i) == 0) {
            this.paintCode = null;
        } else {
            this.paintCode = str16;
        }
        if ((8388608 & i) == 0) {
            this.licensePlateStateCode = null;
        } else {
            this.licensePlateStateCode = str17;
        }
        if ((16777216 & i) == 0) {
            this.licensePlateNumber = null;
        } else {
            this.licensePlateNumber = str18;
        }
        if ((33554432 & i) == 0) {
            this.mileageIn = null;
        } else {
            this.mileageIn = l;
        }
        if ((67108864 & i) == 0) {
            this.motorChapterID = null;
        } else {
            this.motorChapterID = str19;
        }
        if ((134217728 & i) == 0) {
            this.motorSubID = null;
        } else {
            this.motorSubID = str20;
        }
        if ((268435456 & i) == 0) {
            this.options = null;
        } else {
            this.options = str21;
        }
        if ((536870912 & i) == 0) {
            this.optionSetCode = null;
        } else {
            this.optionSetCode = str22;
        }
        if ((1073741824 & i) == 0) {
            this.package1 = null;
        } else {
            this.package1 = str23;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.package2 = null;
        } else {
            this.package2 = str24;
        }
        if ((i2 & 1) == 0) {
            this.selectedPackages = null;
        } else {
            this.selectedPackages = list;
        }
        this.selectedOptionCodes = (i2 & 2) == 0 ? new ArrayList() : list2;
        this.installedOptions = (i2 & 4) == 0 ? CollectionsKt.emptyList() : list3;
        this.installedPackages = (i2 & 8) == 0 ? CollectionsKt.emptyList() : list4;
        if ((i2 & 16) == 0) {
            this.impactNote = null;
        } else {
            this.impactNote = str25;
        }
        if ((i2 & 32) == 0) {
            this.productionDate = null;
        } else {
            this.productionDate = localDateTime;
        }
        if ((i2 & 64) == 0) {
            this.licensePlateExpirationDate = null;
        } else {
            this.licensePlateExpirationDate = localDateTime2;
        }
        if ((i2 & 128) == 0) {
            this.unrelatedPriorDamageNote = null;
        } else {
            this.unrelatedPriorDamageNote = str26;
        }
    }

    public Vehicle(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, String str13, String str14, String str15, String str16, String str17, String str18, Long l, String str19, String str20, String str21, String str22, String str23, String str24, List<String> list, List<String> selectedOptionCodes, List<String> list2, List<String> list3, String str25, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str26) {
        Intrinsics.checkNotNullParameter(selectedOptionCodes, "selectedOptionCodes");
        this.typeCode = str;
        this.vin = str2;
        this.cccRefID = str3;
        this.year = num;
        this.makeName = str4;
        this.makeCode = str5;
        this.modelName = str6;
        this.modelCode = str7;
        this.modelNumber = str8;
        this.bodyStyleName = str9;
        this.bodyStyleCode = str10;
        this.engineName = str11;
        this.engineCode = str12;
        this.isVehicleDecodedFromVin = z;
        this.isDrivable = bool;
        this.primaryPOI = num2;
        this.secondaryPOI = num3;
        this.condition = num4;
        this.fuelLevel = num5;
        this.interiorColor = str13;
        this.exteriorColor = str14;
        this.trimCode = str15;
        this.paintCode = str16;
        this.licensePlateStateCode = str17;
        this.licensePlateNumber = str18;
        this.mileageIn = l;
        this.motorChapterID = str19;
        this.motorSubID = str20;
        this.options = str21;
        this.optionSetCode = str22;
        this.package1 = str23;
        this.package2 = str24;
        this.selectedPackages = list;
        this.selectedOptionCodes = selectedOptionCodes;
        this.installedOptions = list2;
        this.installedPackages = list3;
        this.impactNote = str25;
        this.productionDate = localDateTime;
        this.licensePlateExpirationDate = localDateTime2;
        this.unrelatedPriorDamageNote = str26;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(Vehicle self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.typeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.typeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.vin != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.vin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.cccRefID != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.cccRefID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.year != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.year);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.makeName != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.makeName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.makeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.makeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.modelName != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.modelName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.modelCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.modelCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.modelNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.modelNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.bodyStyleName != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.bodyStyleName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.bodyStyleCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.bodyStyleCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.engineName != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.engineName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.engineCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.engineCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.isVehicleDecodedFromVin) {
            output.encodeBooleanElement(serialDesc, 13, self.isVehicleDecodedFromVin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.isDrivable != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, BooleanSerializer.INSTANCE, self.isDrivable);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.primaryPOI != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, IntSerializer.INSTANCE, self.primaryPOI);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.secondaryPOI != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, IntSerializer.INSTANCE, self.secondaryPOI);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.condition != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, IntSerializer.INSTANCE, self.condition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.fuelLevel != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, IntSerializer.INSTANCE, self.fuelLevel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.interiorColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, StringSerializer.INSTANCE, self.interiorColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.exteriorColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 20, StringSerializer.INSTANCE, self.exteriorColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.trimCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 21, StringSerializer.INSTANCE, self.trimCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.paintCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 22, StringSerializer.INSTANCE, self.paintCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.licensePlateStateCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 23, StringSerializer.INSTANCE, self.licensePlateStateCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.licensePlateNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 24, StringSerializer.INSTANCE, self.licensePlateNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.mileageIn != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, LongSerializer.INSTANCE, self.mileageIn);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.motorChapterID != null) {
            output.encodeNullableSerializableElement(serialDesc, 26, StringSerializer.INSTANCE, self.motorChapterID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.motorSubID != null) {
            output.encodeNullableSerializableElement(serialDesc, 27, StringSerializer.INSTANCE, self.motorSubID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 28) || self.options != null) {
            output.encodeNullableSerializableElement(serialDesc, 28, StringSerializer.INSTANCE, self.options);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 29) || self.optionSetCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 29, StringSerializer.INSTANCE, self.optionSetCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 30) || self.package1 != null) {
            output.encodeNullableSerializableElement(serialDesc, 30, StringSerializer.INSTANCE, self.package1);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 31) || self.package2 != null) {
            output.encodeNullableSerializableElement(serialDesc, 31, StringSerializer.INSTANCE, self.package2);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 32) || self.selectedPackages != null) {
            output.encodeNullableSerializableElement(serialDesc, 32, lazyArr[32].getValue(), self.selectedPackages);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 33) || !Intrinsics.areEqual(self.selectedOptionCodes, new ArrayList())) {
            output.encodeSerializableElement(serialDesc, 33, lazyArr[33].getValue(), self.selectedOptionCodes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 34) || !Intrinsics.areEqual(self.installedOptions, CollectionsKt.emptyList())) {
            output.encodeNullableSerializableElement(serialDesc, 34, lazyArr[34].getValue(), self.installedOptions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 35) || !Intrinsics.areEqual(self.installedPackages, CollectionsKt.emptyList())) {
            output.encodeNullableSerializableElement(serialDesc, 35, lazyArr[35].getValue(), self.installedPackages);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 36) || self.impactNote != null) {
            output.encodeNullableSerializableElement(serialDesc, 36, StringSerializer.INSTANCE, self.impactNote);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 37) || self.productionDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 37, lazyArr[37].getValue(), self.productionDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 38) || self.licensePlateExpirationDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 38, lazyArr[38].getValue(), self.licensePlateExpirationDate);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 39) && self.unrelatedPriorDamageNote == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 39, StringSerializer.INSTANCE, self.unrelatedPriorDamageNote);
    }

    public final String getTypeCode() {
        return this.typeCode;
    }

    public final void setTypeCode(String str) {
        this.typeCode = str;
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        this.vin = str;
    }

    public final String getCccRefID() {
        return this.cccRefID;
    }

    public final void setCccRefID(String str) {
        this.cccRefID = str;
    }

    public final Integer getYear() {
        return this.year;
    }

    public final void setYear(Integer num) {
        this.year = num;
    }

    public final String getMakeName() {
        return this.makeName;
    }

    public final void setMakeName(String str) {
        this.makeName = str;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final void setMakeCode(String str) {
        this.makeCode = str;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final void setModelName(String str) {
        this.modelName = str;
    }

    public final String getModelCode() {
        return this.modelCode;
    }

    public final void setModelCode(String str) {
        this.modelCode = str;
    }

    public final String getModelNumber() {
        return this.modelNumber;
    }

    public final void setModelNumber(String str) {
        this.modelNumber = str;
    }

    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    public final void setBodyStyleName(String str) {
        this.bodyStyleName = str;
    }

    public final String getBodyStyleCode() {
        return this.bodyStyleCode;
    }

    public final void setBodyStyleCode(String str) {
        this.bodyStyleCode = str;
    }

    public final String getEngineName() {
        return this.engineName;
    }

    public final void setEngineName(String str) {
        this.engineName = str;
    }

    public final String getEngineCode() {
        return this.engineCode;
    }

    public final void setEngineCode(String str) {
        this.engineCode = str;
    }

    public final boolean isVehicleDecodedFromVin() {
        return this.isVehicleDecodedFromVin;
    }

    public final void setVehicleDecodedFromVin(boolean z) {
        this.isVehicleDecodedFromVin = z;
    }

    public final Boolean isDrivable() {
        return this.isDrivable;
    }

    public final void setDrivable(Boolean bool) {
        this.isDrivable = bool;
    }

    public final Integer getPrimaryPOI() {
        return this.primaryPOI;
    }

    public final void setPrimaryPOI(Integer num) {
        this.primaryPOI = num;
    }

    public final Integer getSecondaryPOI() {
        return this.secondaryPOI;
    }

    public final void setSecondaryPOI(Integer num) {
        this.secondaryPOI = num;
    }

    public final Integer getCondition() {
        return this.condition;
    }

    public final void setCondition(Integer num) {
        this.condition = num;
    }

    public final Integer getFuelLevel() {
        return this.fuelLevel;
    }

    public final void setFuelLevel(Integer num) {
        this.fuelLevel = num;
    }

    public final String getInteriorColor() {
        return this.interiorColor;
    }

    public final void setInteriorColor(String str) {
        this.interiorColor = str;
    }

    public final String getExteriorColor() {
        return this.exteriorColor;
    }

    public final void setExteriorColor(String str) {
        this.exteriorColor = str;
    }

    public final String getTrimCode() {
        return this.trimCode;
    }

    public final void setTrimCode(String str) {
        this.trimCode = str;
    }

    public final String getPaintCode() {
        return this.paintCode;
    }

    public final void setPaintCode(String str) {
        this.paintCode = str;
    }

    public final String getLicensePlateStateCode() {
        return this.licensePlateStateCode;
    }

    public final void setLicensePlateStateCode(String str) {
        this.licensePlateStateCode = str;
    }

    public final String getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    public final void setLicensePlateNumber(String str) {
        this.licensePlateNumber = str;
    }

    public final Long getMileageIn() {
        return this.mileageIn;
    }

    public final void setMileageIn(Long l) {
        this.mileageIn = l;
    }

    public final String getMotorChapterID() {
        return this.motorChapterID;
    }

    public final void setMotorChapterID(String str) {
        this.motorChapterID = str;
    }

    public final String getMotorSubID() {
        return this.motorSubID;
    }

    public final void setMotorSubID(String str) {
        this.motorSubID = str;
    }

    public final String getOptions() {
        return this.options;
    }

    public final void setOptions(String str) {
        this.options = str;
    }

    public final String getOptionSetCode() {
        return this.optionSetCode;
    }

    public final void setOptionSetCode(String str) {
        this.optionSetCode = str;
    }

    public final String getPackage1() {
        return this.package1;
    }

    public final void setPackage1(String str) {
        this.package1 = str;
    }

    public final String getPackage2() {
        return this.package2;
    }

    public final void setPackage2(String str) {
        this.package2 = str;
    }

    public final List<String> getSelectedPackages() {
        return this.selectedPackages;
    }

    public final void setSelectedPackages(List<String> list) {
        this.selectedPackages = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Vehicle(String str, String str2, String str3, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, Boolean bool, Integer num2, Integer num3, Integer num4, Integer num5, String str13, String str14, String str15, String str16, String str17, String str18, Long l, String str19, String str20, String str21, String str22, String str23, String str24, List list, List list2, List list3, List list4, String str25, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str26, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str27 = (i & 1) != 0 ? null : str;
        String str28 = (i & 2) != 0 ? null : str2;
        String str29 = (i & 4) != 0 ? null : str3;
        Integer num6 = (i & 8) != 0 ? null : num;
        String str30 = (i & 16) != 0 ? null : str4;
        String str31 = (i & 32) != 0 ? null : str5;
        String str32 = (i & 64) != 0 ? null : str6;
        String str33 = (i & 128) != 0 ? null : str7;
        String str34 = (i & 256) != 0 ? null : str8;
        String str35 = (i & 512) != 0 ? null : str9;
        String str36 = (i & 1024) != 0 ? null : str10;
        String str37 = (i & 2048) != 0 ? null : str11;
        String str38 = (i & 4096) != 0 ? null : str12;
        boolean z2 = (i & 8192) != 0 ? false : z;
        String str39 = str27;
        Boolean bool2 = (i & 16384) != 0 ? null : bool;
        String str40 = str28;
        String str41 = str29;
        Integer num7 = num6;
        String str42 = str30;
        String str43 = str31;
        String str44 = str32;
        String str45 = str33;
        String str46 = str34;
        String str47 = str35;
        String str48 = str36;
        String str49 = str37;
        String str50 = str38;
        this(str39, str40, str41, num7, str42, str43, str44, str45, str46, str47, str48, str49, str50, z2, bool2, (i & 32768) != 0 ? null : num2, (i & 65536) != 0 ? null : num3, (i & 131072) != 0 ? null : num4, (i & 262144) != 0 ? null : num5, (i & 524288) != 0 ? null : str13, (i & 1048576) != 0 ? null : str14, (i & 2097152) != 0 ? null : str15, (i & 4194304) != 0 ? null : str16, (i & 8388608) != 0 ? null : str17, (i & 16777216) != 0 ? null : str18, (i & GroupFlagsKt.HasAuxSlotFlag) != 0 ? null : l, (i & 67108864) != 0 ? null : str19, (i & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? null : str20, (i & 268435456) != 0 ? null : str21, (i & GroupFlagsKt.HasMovableContentFlag) != 0 ? null : str22, (i & 1073741824) != 0 ? null : str23, (i & Integer.MIN_VALUE) != 0 ? null : str24, (i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? new ArrayList() : list2, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 16) != 0 ? null : str25, (i2 & 32) != 0 ? null : localDateTime, (i2 & 64) != 0 ? null : localDateTime2, (i2 & 128) != 0 ? null : str26);
    }

    public final List<String> getSelectedOptionCodes() {
        return this.selectedOptionCodes;
    }

    public final void setSelectedOptionCodes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedOptionCodes = list;
    }

    public final List<String> getInstalledOptions() {
        return this.installedOptions;
    }

    public final void setInstalledOptions(List<String> list) {
        this.installedOptions = list;
    }

    public final List<String> getInstalledPackages() {
        return this.installedPackages;
    }

    public final void setInstalledPackages(List<String> list) {
        this.installedPackages = list;
    }

    public final String getImpactNote() {
        return this.impactNote;
    }

    public final void setImpactNote(String str) {
        this.impactNote = str;
    }

    public final LocalDateTime getProductionDate() {
        return this.productionDate;
    }

    public final void setProductionDate(LocalDateTime localDateTime) {
        this.productionDate = localDateTime;
    }

    public final LocalDateTime getLicensePlateExpirationDate() {
        return this.licensePlateExpirationDate;
    }

    public final void setLicensePlateExpirationDate(LocalDateTime localDateTime) {
        this.licensePlateExpirationDate = localDateTime;
    }

    public final String getUnrelatedPriorDamageNote() {
        return this.unrelatedPriorDamageNote;
    }

    public final void setUnrelatedPriorDamageNote(String str) {
        this.unrelatedPriorDamageNote = str;
    }

    public final boolean isValid() {
        String str;
        String str2;
        return (this.year == null || (str = this.modelName) == null || str.length() <= 0 || (str2 = this.makeName) == null || str2.length() <= 0) ? false : true;
    }

    public final String getVehicleDescription() {
        Object obj = this.year;
        if (obj == null) {
            obj = "";
        }
        String str = this.makeName;
        String strValueOf = str != null ? String.valueOf(str) : "";
        String str2 = this.modelName;
        return obj + ServerSentEventKt.SPACE + strValueOf + ServerSentEventKt.SPACE + (str2 != null ? str2 : "");
    }

    public final String toJson() {
        Json.Companion r0 = Json.INSTANCE;
        r0.getSerializersModule();
        return r0.encodeToString(INSTANCE.serializer(), this);
    }
}
