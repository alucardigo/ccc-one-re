package com.cccis.cccone.rfmobilex.parts.invoicing.service;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceScanHeaderResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.GetInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanUploadRecord;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceUploadAsyncResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceUploadRequest;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.UpsertInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IPartsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H¦@¢\u0006\u0002\u0010\"JL\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010&\u001a\u0004\u0018\u00010\u00142\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(H¦@¢\u0006\u0002\u0010+J\u001c\u0010,\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020.0(H¦@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015¨\u00061À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "", "uploadInvoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadAsyncResponse;", "request", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequest;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceUploadRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordInvoiceScan", "", "record", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoices", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceScanHeaderResponse;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/GetInvoiceScanResponse;", "invoiceExtractId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceResponse;", "invoiceId", "updateInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "invoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finalizeInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse;", "saveAsDraft", "", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchPartInfo", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResponse;", "invoiceID", "repairOrderId", "ocrData", "", "", "barcodeData", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmParts", "invoicePartItems", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "archiveInvoiceScan", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPartsService {
    Object archiveInvoiceScan(long j, Continuation<? super Unit> continuation) throws Exception;

    Object confirmParts(List<WorkfileInvoiceItem> list, Continuation<? super Unit> continuation) throws Exception;

    Object finalizeInvoiceScan(InvoiceScan invoiceScan, boolean z, Continuation<? super FinalizeInvoiceScanResponse> continuation) throws Exception;

    Object getInvoice(long j, Continuation<? super GetInvoiceResponse> continuation) throws Exception;

    Object getInvoiceScan(long j, Continuation<? super GetInvoiceScanResponse> continuation) throws Exception;

    Object getInvoices(int i, Continuation<? super GetInvoiceScanHeaderResponse> continuation) throws Exception;

    Object recordInvoiceScan(InvoiceScanUploadRecord invoiceScanUploadRecord, Continuation<? super Unit> continuation) throws Exception;

    Object searchPartInfo(Long l, Long l2, Long l3, List<String> list, List<String> list2, Continuation<? super InvoicePartScanSearchResponse> continuation) throws Exception;

    Object updateInvoiceScan(InvoiceScan invoiceScan, Continuation<? super UpsertInvoiceScanResponse> continuation) throws Exception;

    Object uploadInvoice(InvoiceUploadRequest invoiceUploadRequest, Continuation<? super InvoiceUploadAsyncResponse> continuation) throws Exception;
}
