package com.cccis.cccone.views.home.timeclock.punchFlow;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TimeClockSelectLaborPreviews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\rJ&\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096@¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/punchFlow/PreviewAttachmentService;", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "<init>", "()V", "downloadImage", "", "guid", "", "isThumbnail", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadBitmap", "downloadPDFAttachment", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAttachments", "", "workFileId", "", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "(Ljava/lang/Long;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class PreviewAttachmentService implements IAttachmentService {
    public static final PreviewAttachmentService INSTANCE = new PreviewAttachmentService();

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object downloadBitmap(String str, boolean z, Continuation<? super byte[]> continuation) {
        return new byte[0];
    }

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object downloadImage(String str, boolean z, Continuation<? super byte[]> continuation) {
        return new byte[0];
    }

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object downloadPDFAttachment(String str, Continuation<? super byte[]> continuation) {
        return new byte[0];
    }

    private PreviewAttachmentService() {
    }

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object updateAttachments(Long l, List<AttachmentHeader> list, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
