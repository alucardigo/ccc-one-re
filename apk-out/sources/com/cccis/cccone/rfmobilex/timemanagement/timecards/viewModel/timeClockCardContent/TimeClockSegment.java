package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ClockedInContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\u00020\u0001:\u0002/0B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0005HÖ\u0083\u0004J\n\u0010$\u001a\u00020\rHÖ\u0081\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u00061"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockSegment;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/IRingSegment;", "punchCategoryType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "id", "", "startPosition", "", "endPosition", "length", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Object;DDD)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Object;DDDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPunchCategoryType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "getId$annotations", "()V", "getId", "()Ljava/lang/Object;", "getStartPosition", "()D", "getEndPosition", "getLength", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockSegment implements IRingSegment {
    private final double endPosition;
    private final Object id;
    private final double length;
    private final PunchType punchCategoryType;
    private final double startPosition;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockSegment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSegment._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockSegment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockSegment._childSerializers$_anonymous_$0();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PunchType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Object.class), null, new KSerializer[0]);
    }

    public static /* synthetic */ TimeClockSegment copy$default(TimeClockSegment timeClockSegment, PunchType punchType, Object obj, double d, double d2, double d3, int i, Object obj2) {
        if ((i & 1) != 0) {
            punchType = timeClockSegment.punchCategoryType;
        }
        if ((i & 2) != 0) {
            obj = timeClockSegment.id;
        }
        if ((i & 4) != 0) {
            d = timeClockSegment.startPosition;
        }
        if ((i & 8) != 0) {
            d2 = timeClockSegment.endPosition;
        }
        if ((i & 16) != 0) {
            d3 = timeClockSegment.length;
        }
        double d4 = d3;
        double d5 = d2;
        return timeClockSegment.copy(punchType, obj, d, d5, d4);
    }

    public static /* synthetic */ void getId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PunchType getPunchCategoryType() {
        return this.punchCategoryType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getStartPosition() {
        return this.startPosition;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getEndPosition() {
        return this.endPosition;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getLength() {
        return this.length;
    }

    public final TimeClockSegment copy(PunchType punchCategoryType, Object id, double startPosition, double endPosition, double length) {
        Intrinsics.checkNotNullParameter(punchCategoryType, "punchCategoryType");
        Intrinsics.checkNotNullParameter(id, "id");
        return new TimeClockSegment(punchCategoryType, id, startPosition, endPosition, length);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockSegment)) {
            return false;
        }
        TimeClockSegment timeClockSegment = (TimeClockSegment) other;
        return this.punchCategoryType == timeClockSegment.punchCategoryType && Intrinsics.areEqual(this.id, timeClockSegment.id) && Double.compare(this.startPosition, timeClockSegment.startPosition) == 0 && Double.compare(this.endPosition, timeClockSegment.endPosition) == 0 && Double.compare(this.length, timeClockSegment.length) == 0;
    }

    public int hashCode() {
        return (((((((this.punchCategoryType.hashCode() * 31) + this.id.hashCode()) * 31) + Double.hashCode(this.startPosition)) * 31) + Double.hashCode(this.endPosition)) * 31) + Double.hashCode(this.length);
    }

    public String toString() {
        return "TimeClockSegment(punchCategoryType=" + this.punchCategoryType + ", id=" + this.id + ", startPosition=" + this.startPosition + ", endPosition=" + this.endPosition + ", length=" + this.length + ")";
    }

    /* JADX INFO: compiled from: ClockedInContentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockSegment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockSegment;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockSegment> serializer() {
            return TimeClockSegment$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimeClockSegment(int i, PunchType punchType, Object obj, double d, double d2, double d3, SerializationConstructorMarker serializationConstructorMarker) {
        if (19 != (i & 19)) {
            PluginExceptionsKt.throwMissingFieldException(i, 19, TimeClockSegment$$serializer.INSTANCE.getDescriptor());
        }
        this.punchCategoryType = punchType;
        this.id = obj;
        if ((i & 4) == 0) {
            this.startPosition = 0.0d;
        } else {
            this.startPosition = d;
        }
        if ((i & 8) == 0) {
            this.endPosition = 0.0d;
        } else {
            this.endPosition = d2;
        }
        this.length = d3;
    }

    public TimeClockSegment(PunchType punchCategoryType, Object id, double d, double d2, double d3) {
        Intrinsics.checkNotNullParameter(punchCategoryType, "punchCategoryType");
        Intrinsics.checkNotNullParameter(id, "id");
        this.punchCategoryType = punchCategoryType;
        this.id = id;
        this.startPosition = d;
        this.endPosition = d2;
        this.length = d3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockSegment self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.punchCategoryType);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.getId());
        if (output.shouldEncodeElementDefault(serialDesc, 2) || Double.compare(self.getStartPosition(), 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 2, self.getStartPosition());
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || Double.compare(self.getEndPosition(), 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 3, self.getEndPosition());
        }
        output.encodeDoubleElement(serialDesc, 4, self.getLength());
    }

    public /* synthetic */ TimeClockSegment(PunchType punchType, Object obj, double d, double d2, double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(punchType, obj, (i & 4) != 0 ? 0.0d : d, (i & 8) != 0 ? 0.0d : d2, d3);
    }

    public final PunchType getPunchCategoryType() {
        return this.punchCategoryType;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.IRingSegment
    public Object getId() {
        return this.id;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.IRingSegment
    public double getStartPosition() {
        return this.startPosition;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.IRingSegment
    public double getEndPosition() {
        return this.endPosition;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.IRingSegment
    public double getLength() {
        return this.length;
    }
}
