package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"updateRangeAfterDelete", "Landroidx/compose/ui/text/TextRange;", TypedValues.AttributesType.S_TARGET, "deleted", "updateRangeAfterDelete-pWDy79M", "(JJ)J", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m9011updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM8843getLengthimpl;
        int iM8845getMinimpl = TextRange.m8845getMinimpl(j);
        int iM8844getMaximpl = TextRange.m8844getMaximpl(j);
        if (TextRange.m8849intersects5zctL8(j2, j)) {
            if (TextRange.m8837contains5zctL8(j2, j)) {
                iM8845getMinimpl = TextRange.m8845getMinimpl(j2);
                iM8844getMaximpl = iM8845getMinimpl;
            } else {
                if (TextRange.m8837contains5zctL8(j, j2)) {
                    iM8843getLengthimpl = TextRange.m8843getLengthimpl(j2);
                } else if (TextRange.m8838containsimpl(j2, iM8845getMinimpl)) {
                    iM8845getMinimpl = TextRange.m8845getMinimpl(j2);
                    iM8843getLengthimpl = TextRange.m8843getLengthimpl(j2);
                } else {
                    iM8844getMaximpl = TextRange.m8845getMinimpl(j2);
                }
                iM8844getMaximpl -= iM8843getLengthimpl;
            }
        } else if (iM8844getMaximpl > TextRange.m8845getMinimpl(j2)) {
            iM8845getMinimpl -= TextRange.m8843getLengthimpl(j2);
            iM8843getLengthimpl = TextRange.m8843getLengthimpl(j2);
            iM8844getMaximpl -= iM8843getLengthimpl;
        }
        return TextRangeKt.TextRange(iM8845getMinimpl, iM8844getMaximpl);
    }
}
