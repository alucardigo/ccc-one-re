package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NoteType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b=\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010>\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010?R\u000e\u0010\u0004\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=¨\u0006@"}, d2 = {"Lcom/cccis/cccone/domainobjects/NoteCategoryType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "enumVal", "<init>", "(Ljava/lang/String;II)V", "Undefined", "IncomingCommunication", "OutgoingCommunication", "StatusUpdate", "InternalMemo", "InsuranceMessage", "EstimateReview", "CustomerMessage", "ContactCenter", "WebCustomerMessage", "WebReply", "CallSellRepair", "CallUpdateStatus", "CallRepairDelayed", "CallRepairComplete", "CallGeneral", "EmailAutomaticStatusUpdate", "EmailReply", "EmailCustomerMessage", "TextAutomaticStatusUpdate", "TextReply", "TextCustomerMessage", "CsiSurveyReceived", "HotSheetAcknowledged", "EmailCsiSurveySent", "EmailPostDeliverySurveySent", "PostDeliveryFeedbackReceived", "TextCsiSurveySent", "TextPostDeliverySurveySent", "EmailRepairDelayed", "EmailRepairComplete", "EmailStatusUpdate", "EmailGeneral", "TextRepairDelayed", "TextRepairComplete", "TextStatusUpdate", "TextGeneral", "EmailOptOut", "TextOptOut", "ServiceRecoverySent", "CarwiseAppointment", "TextAutoReply", "EmailAutoReply", "InsuranceAppointment", "DuplicateRepair", "MaxLimitReached", "PhotoEstimate", "PhotoEstimateSentViaEmail", "PhotoEstimateSentViaText", "PhotoEstimateViewed", "PositiveMidrepairSurvey", "NegativeMidrepairSurvey", "VeryPositiveMidrepairSurvey", "NeutralMidrepairSurvey", "VeryNegativeMidrepairSurvey", "getId", "()Ljava/lang/Integer;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum NoteCategoryType implements Identifiable<Integer> {
    Undefined(0),
    IncomingCommunication(1),
    OutgoingCommunication(2),
    StatusUpdate(3),
    InternalMemo(4),
    InsuranceMessage(5),
    EstimateReview(6),
    CustomerMessage(7),
    ContactCenter(8),
    WebCustomerMessage(9),
    WebReply(10),
    CallSellRepair(11),
    CallUpdateStatus(12),
    CallRepairDelayed(13),
    CallRepairComplete(14),
    CallGeneral(15),
    EmailAutomaticStatusUpdate(16),
    EmailReply(17),
    EmailCustomerMessage(18),
    TextAutomaticStatusUpdate(19),
    TextReply(20),
    TextCustomerMessage(21),
    CsiSurveyReceived(22),
    HotSheetAcknowledged(23),
    EmailCsiSurveySent(24),
    EmailPostDeliverySurveySent(25),
    PostDeliveryFeedbackReceived(26),
    TextCsiSurveySent(27),
    TextPostDeliverySurveySent(28),
    EmailRepairDelayed(29),
    EmailRepairComplete(30),
    EmailStatusUpdate(31),
    EmailGeneral(32),
    TextRepairDelayed(33),
    TextRepairComplete(34),
    TextStatusUpdate(35),
    TextGeneral(36),
    EmailOptOut(37),
    TextOptOut(38),
    ServiceRecoverySent(39),
    CarwiseAppointment(40),
    TextAutoReply(41),
    EmailAutoReply(42),
    InsuranceAppointment(43),
    DuplicateRepair(44),
    MaxLimitReached(45),
    PhotoEstimate(46),
    PhotoEstimateSentViaEmail(47),
    PhotoEstimateSentViaText(48),
    PhotoEstimateViewed(49),
    PositiveMidrepairSurvey(50),
    NegativeMidrepairSurvey(51),
    VeryPositiveMidrepairSurvey(52),
    NeutralMidrepairSurvey(53),
    VeryNegativeMidrepairSurvey(54);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int enumVal;

    public static EnumEntries<NoteCategoryType> getEntries() {
        return $ENTRIES;
    }

    NoteCategoryType(int i) {
        this.enumVal = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return Integer.valueOf(this.enumVal);
    }
}
