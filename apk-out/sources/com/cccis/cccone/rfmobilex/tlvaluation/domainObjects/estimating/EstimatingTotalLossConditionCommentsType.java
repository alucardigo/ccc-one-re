package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.estimating;

import com.cccis.cccone.p002domainobjects.ChecklistActions;
import java.lang.annotation.Annotation;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: EstimatingTotalLossConditionCommentsType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/estimating/EstimatingTotalLossConditionCommentsType;", "", "<init>", "(Ljava/lang/String;I)V", ChecklistActions.No, ChecklistActions.Yes, "MANDATORY", "COMMENT1", "COMMENT2", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum EstimatingTotalLossConditionCommentsType {
    NO,
    YES,
    MANDATORY,
    COMMENT1,
    COMMENT2;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.estimating.EstimatingTotalLossConditionCommentsType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EstimatingTotalLossConditionCommentsType._init_$_anonymous_();
        }
    });

    public static EnumEntries<EstimatingTotalLossConditionCommentsType> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: EstimatingTotalLossConditionCommentsType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/estimating/EstimatingTotalLossConditionCommentsType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/estimating/EstimatingTotalLossConditionCommentsType;", "value", "", "fromValue$tlvaluation", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) EstimatingTotalLossConditionCommentsType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<EstimatingTotalLossConditionCommentsType> serializer() {
            return get$cachedSerializer();
        }

        public final EstimatingTotalLossConditionCommentsType fromValue$tlvaluation(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            for (EstimatingTotalLossConditionCommentsType estimatingTotalLossConditionCommentsType : EstimatingTotalLossConditionCommentsType.getEntries()) {
                if (StringsKt.equals(estimatingTotalLossConditionCommentsType.name(), value, true)) {
                    return estimatingTotalLossConditionCommentsType;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.estimating.EstimatingTotalLossConditionCommentsType", values(), new String[]{"No", "Yes", "Mandatory", "Comment1", "Comment2"}, new Annotation[][]{null, null, null, null, null}, null);
    }
}
