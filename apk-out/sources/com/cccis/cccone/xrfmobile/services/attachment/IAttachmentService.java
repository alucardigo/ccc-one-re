package com.cccis.cccone.xrfmobile.services.attachment;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IAttachmentService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H¦@¢\u0006\u0002\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "", "downloadImage", "", "guid", "", "isThumbnail", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadBitmap", "downloadPDFAttachment", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAttachments", "", "workFileId", "", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "(Ljava/lang/Long;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAttachmentService {
    Object downloadBitmap(String str, boolean z, Continuation<? super byte[]> continuation) throws Exception;

    Object downloadImage(String str, boolean z, Continuation<? super byte[]> continuation) throws Exception;

    Object downloadPDFAttachment(String str, Continuation<? super byte[]> continuation) throws Exception;

    Object updateAttachments(Long l, List<AttachmentHeader> list, Continuation<? super Unit> continuation) throws Exception;
}
