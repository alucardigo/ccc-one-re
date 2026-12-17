package com.cccis.cccone.rfmobilex.parts.analytics;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.xrfmobile.common.analytics.ErrorAnalyticsLabelType;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.analytics.FirebaseAnalytics;
import external.sdk.pendo.io.mozilla.javascript.ES6Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u000200J\u000e\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TJ\u000e\u0010U\u001a\u00020R2\u0006\u0010S\u001a\u00020TJ\u000e\u0010V\u001a\u00020R2\u0006\u0010S\u001a\u00020TJ\u000e\u0010W\u001a\u00020R2\u0006\u0010S\u001a\u00020TJ\u000e\u0010X\u001a\u00020R2\u0006\u0010S\u001a\u00020TJ\u000e\u0010Y\u001a\u00020R2\u0006\u0010S\u001a\u00020TJ\u000e\u0010Z\u001a\u00020R2\u0006\u0010S\u001a\u00020TR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0011\u00101\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0011\u00103\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0007R\u0011\u00105\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u0011\u00107\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R\u0011\u00109\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007R\u0011\u0010;\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0007R\u0011\u0010=\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0007R\u0011\u0010?\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0007R\u0011\u0010A\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0007R\u0011\u0010C\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0007R\u0011\u0010E\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0007R\u0011\u0010G\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0007R\u0011\u0010I\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0007R\u0011\u0010K\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0007R\u0011\u0010M\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0007R\u0011\u0010O\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u0007¨\u0006["}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceAnalyticsEvents;", "", "<init>", "()V", "PageCaptured", "Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceAnalyticsEvent;", "getPageCaptured", "()Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceAnalyticsEvent;", "RetakePage", "getRetakePage", "DeletePage", "getDeletePage", "AddPage", "getAddPage", "PreviewDone", "getPreviewDone", "NextInvoice", "getNextInvoice", "NewInvoiceScan", "getNewInvoiceScan", "Launch", "getLaunch", "LaunchNoInvoices", "getLaunchNoInvoices", "NotificationReady", "getNotificationReady", "NotificationError", "getNotificationError", "InvoiceDetailViewed", "getInvoiceDetailViewed", "InvoiceDetailNextEdited", "getInvoiceDetailNextEdited", "InvoiceDetailNextNotEdited", "getInvoiceDetailNextNotEdited", "InvoiceDetailBackNotEdited", "getInvoiceDetailBackNotEdited", "InvoiceDetailBackSave", "getInvoiceDetailBackSave", "InvoiceDetailBackDiscard", "getInvoiceDetailBackDiscard", "InvoiceDetailDelete", "getInvoiceDetailDelete", "PartMarkedReceived", "getPartMarkedReceived", "PartMarkedPending", "getPartMarkedPending", "PartFlagged", "reason", "", "PartLinkPrompt", "getPartLinkPrompt", "AddPartSelected", "getAddPartSelected", "PartAdded", "getPartAdded", "FinishAllPartsReceived", "getFinishAllPartsReceived", "FinishBlocked", "getFinishBlocked", "FinishResultSuccess", "getFinishResultSuccess", "FinishResultPendingParts", "getFinishResultPendingParts", "FinishResultMissingParts", "getFinishResultMissingParts", "FinishResultVariance", "getFinishResultVariance", "FinishLaterPendingParts", "getFinishLaterPendingParts", "FinishLaterMissingParts", "getFinishLaterMissingParts", "FinishDraftMissingParts", "getFinishDraftMissingParts", "FinishDraftVariance", "getFinishDraftVariance", "PartDetailViewed", "getPartDetailViewed", "PartLinkedToRO", "getPartLinkedToRO", "PartDeleted", "getPartDeleted", "ErrorInvoiceList", "Lcom/cccis/cccone/rfmobilex/parts/analytics/InvoiceErrorAnalyticsEvent;", "label", "Lcom/cccis/cccone/xrfmobile/common/analytics/ErrorAnalyticsLabelType;", "ErrorInvoiceUpload", "ErrorInvoiceUpsert", "ErrorInvoiceDetail", "ErrorInvoiceArchive", "ErrorInvoiceFinalize", "ErrorInvoiceSaveAsDraft", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceAnalyticsEvents {
    public static final InvoiceAnalyticsEvents INSTANCE = new InvoiceAnalyticsEvents();
    private static final InvoiceAnalyticsEvent PageCaptured = new InvoiceAnalyticsEvent("is_capture", null, 2, null);
    private static final InvoiceAnalyticsEvent RetakePage = new InvoiceAnalyticsEvent("is_prev_action", "retake");
    private static final InvoiceAnalyticsEvent DeletePage = new InvoiceAnalyticsEvent("is_prev_action", "delete");
    private static final InvoiceAnalyticsEvent AddPage = new InvoiceAnalyticsEvent("is_prev_action", ProductAction.ACTION_ADD);
    private static final InvoiceAnalyticsEvent PreviewDone = new InvoiceAnalyticsEvent("is_prev_upload", ES6Iterator.DONE_PROPERTY);
    private static final InvoiceAnalyticsEvent NextInvoice = new InvoiceAnalyticsEvent("is_prev_upload", "next");
    private static final InvoiceAnalyticsEvent NewInvoiceScan = new InvoiceAnalyticsEvent("is_list_add", null, 2, null);
    private static final InvoiceAnalyticsEvent Launch = new InvoiceAnalyticsEvent("is_launch", null, 2, null);
    private static final InvoiceAnalyticsEvent LaunchNoInvoices = new InvoiceAnalyticsEvent("is_launch", "empty");
    private static final InvoiceAnalyticsEvent NotificationReady = new InvoiceAnalyticsEvent("is_notif_ready", null, 2, null);
    private static final InvoiceAnalyticsEvent NotificationError = new InvoiceAnalyticsEvent("is_notif_error", null, 2, null);
    private static final InvoiceAnalyticsEvent InvoiceDetailViewed = new InvoiceAnalyticsEvent("is_detail", null, 2, null);
    private static final InvoiceAnalyticsEvent InvoiceDetailNextEdited = new InvoiceAnalyticsEvent("is_detail_next", "edited");
    private static final InvoiceAnalyticsEvent InvoiceDetailNextNotEdited = new InvoiceAnalyticsEvent("is_detail_next", "not_edited");
    private static final InvoiceAnalyticsEvent InvoiceDetailBackNotEdited = new InvoiceAnalyticsEvent("is_detail_back", "not_edited");
    private static final InvoiceAnalyticsEvent InvoiceDetailBackSave = new InvoiceAnalyticsEvent("is_detail_back", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT);
    private static final InvoiceAnalyticsEvent InvoiceDetailBackDiscard = new InvoiceAnalyticsEvent("is_detail_back", "discard");
    private static final InvoiceAnalyticsEvent InvoiceDetailDelete = new InvoiceAnalyticsEvent("is_detail_delete", null, 2, null);
    private static final InvoiceAnalyticsEvent PartMarkedReceived = new InvoiceAnalyticsEvent("is_parts_rec", null, 2, null);
    private static final InvoiceAnalyticsEvent PartMarkedPending = new InvoiceAnalyticsEvent("is_parts_pen", null, 2, null);
    private static final InvoiceAnalyticsEvent PartLinkPrompt = new InvoiceAnalyticsEvent("is_parts_link", null, 2, null);
    private static final InvoiceAnalyticsEvent AddPartSelected = new InvoiceAnalyticsEvent("is_parts_add", null, 2, null);
    private static final InvoiceAnalyticsEvent PartAdded = new InvoiceAnalyticsEvent("is_part_added", null, 2, null);
    private static final InvoiceAnalyticsEvent FinishAllPartsReceived = new InvoiceAnalyticsEvent("is_finish", "elec");
    private static final InvoiceAnalyticsEvent FinishBlocked = new InvoiceAnalyticsEvent("is_finish", "non_elec");
    private static final InvoiceAnalyticsEvent FinishResultSuccess = new InvoiceAnalyticsEvent("is_finish_result", FirebaseAnalytics.Param.SUCCESS);
    private static final InvoiceAnalyticsEvent FinishResultPendingParts = new InvoiceAnalyticsEvent("is_finish_result", "pending_parts");
    private static final InvoiceAnalyticsEvent FinishResultMissingParts = new InvoiceAnalyticsEvent("is_finish_result", "missing_parts");
    private static final InvoiceAnalyticsEvent FinishResultVariance = new InvoiceAnalyticsEvent("is_finish_result", "variance");
    private static final InvoiceAnalyticsEvent FinishLaterPendingParts = new InvoiceAnalyticsEvent("is_finish_later", "pending_parts");
    private static final InvoiceAnalyticsEvent FinishLaterMissingParts = new InvoiceAnalyticsEvent("is_finish_later", "missing_parts");
    private static final InvoiceAnalyticsEvent FinishDraftMissingParts = new InvoiceAnalyticsEvent("is_finish_draft", "missing_parts");
    private static final InvoiceAnalyticsEvent FinishDraftVariance = new InvoiceAnalyticsEvent("is_finish_draft", "variance");
    private static final InvoiceAnalyticsEvent PartDetailViewed = new InvoiceAnalyticsEvent("is_part_detail", null, 2, null);
    private static final InvoiceAnalyticsEvent PartLinkedToRO = new InvoiceAnalyticsEvent("is_part_link", null, 2, null);
    private static final InvoiceAnalyticsEvent PartDeleted = new InvoiceAnalyticsEvent("is_part_delete", null, 2, null);

    private InvoiceAnalyticsEvents() {
    }

    public final InvoiceAnalyticsEvent getPageCaptured() {
        return PageCaptured;
    }

    public final InvoiceAnalyticsEvent getRetakePage() {
        return RetakePage;
    }

    public final InvoiceAnalyticsEvent getDeletePage() {
        return DeletePage;
    }

    public final InvoiceAnalyticsEvent getAddPage() {
        return AddPage;
    }

    public final InvoiceAnalyticsEvent getPreviewDone() {
        return PreviewDone;
    }

    public final InvoiceAnalyticsEvent getNextInvoice() {
        return NextInvoice;
    }

    public final InvoiceAnalyticsEvent getNewInvoiceScan() {
        return NewInvoiceScan;
    }

    public final InvoiceAnalyticsEvent getLaunch() {
        return Launch;
    }

    public final InvoiceAnalyticsEvent getLaunchNoInvoices() {
        return LaunchNoInvoices;
    }

    public final InvoiceAnalyticsEvent getNotificationReady() {
        return NotificationReady;
    }

    public final InvoiceAnalyticsEvent getNotificationError() {
        return NotificationError;
    }

    public final InvoiceAnalyticsEvent getInvoiceDetailViewed() {
        return InvoiceDetailViewed;
    }

    public final InvoiceAnalyticsEvent getInvoiceDetailNextEdited() {
        return InvoiceDetailNextEdited;
    }

    public final InvoiceAnalyticsEvent getInvoiceDetailNextNotEdited() {
        return InvoiceDetailNextNotEdited;
    }

    public final InvoiceAnalyticsEvent getInvoiceDetailBackNotEdited() {
        return InvoiceDetailBackNotEdited;
    }

    public final InvoiceAnalyticsEvent getInvoiceDetailBackSave() {
        return InvoiceDetailBackSave;
    }

    public final InvoiceAnalyticsEvent getInvoiceDetailBackDiscard() {
        return InvoiceDetailBackDiscard;
    }

    public final InvoiceAnalyticsEvent getInvoiceDetailDelete() {
        return InvoiceDetailDelete;
    }

    public final InvoiceAnalyticsEvent getPartMarkedReceived() {
        return PartMarkedReceived;
    }

    public final InvoiceAnalyticsEvent getPartMarkedPending() {
        return PartMarkedPending;
    }

    public final InvoiceAnalyticsEvent PartFlagged(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new InvoiceAnalyticsEvent("is_parts_flag", reason);
    }

    public final InvoiceAnalyticsEvent getPartLinkPrompt() {
        return PartLinkPrompt;
    }

    public final InvoiceAnalyticsEvent getAddPartSelected() {
        return AddPartSelected;
    }

    public final InvoiceAnalyticsEvent getPartAdded() {
        return PartAdded;
    }

    public final InvoiceAnalyticsEvent getFinishAllPartsReceived() {
        return FinishAllPartsReceived;
    }

    public final InvoiceAnalyticsEvent getFinishBlocked() {
        return FinishBlocked;
    }

    public final InvoiceAnalyticsEvent getFinishResultSuccess() {
        return FinishResultSuccess;
    }

    public final InvoiceAnalyticsEvent getFinishResultPendingParts() {
        return FinishResultPendingParts;
    }

    public final InvoiceAnalyticsEvent getFinishResultMissingParts() {
        return FinishResultMissingParts;
    }

    public final InvoiceAnalyticsEvent getFinishResultVariance() {
        return FinishResultVariance;
    }

    public final InvoiceAnalyticsEvent getFinishLaterPendingParts() {
        return FinishLaterPendingParts;
    }

    public final InvoiceAnalyticsEvent getFinishLaterMissingParts() {
        return FinishLaterMissingParts;
    }

    public final InvoiceAnalyticsEvent getFinishDraftMissingParts() {
        return FinishDraftMissingParts;
    }

    public final InvoiceAnalyticsEvent getFinishDraftVariance() {
        return FinishDraftVariance;
    }

    public final InvoiceAnalyticsEvent getPartDetailViewed() {
        return PartDetailViewed;
    }

    public final InvoiceAnalyticsEvent getPartLinkedToRO() {
        return PartLinkedToRO;
    }

    public final InvoiceAnalyticsEvent getPartDeleted() {
        return PartDeleted;
    }

    public final InvoiceErrorAnalyticsEvent ErrorInvoiceList(ErrorAnalyticsLabelType label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new InvoiceErrorAnalyticsEvent("is_error_list", label);
    }

    public final InvoiceErrorAnalyticsEvent ErrorInvoiceUpload(ErrorAnalyticsLabelType label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new InvoiceErrorAnalyticsEvent("is_error_upload", label);
    }

    public final InvoiceErrorAnalyticsEvent ErrorInvoiceUpsert(ErrorAnalyticsLabelType label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new InvoiceErrorAnalyticsEvent("is_error_upsert", label);
    }

    public final InvoiceErrorAnalyticsEvent ErrorInvoiceDetail(ErrorAnalyticsLabelType label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new InvoiceErrorAnalyticsEvent("is_error_detail", label);
    }

    public final InvoiceErrorAnalyticsEvent ErrorInvoiceArchive(ErrorAnalyticsLabelType label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new InvoiceErrorAnalyticsEvent("is_error_archive", label);
    }

    public final InvoiceErrorAnalyticsEvent ErrorInvoiceFinalize(ErrorAnalyticsLabelType label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new InvoiceErrorAnalyticsEvent("is_error_finalize", label);
    }

    public final InvoiceErrorAnalyticsEvent ErrorInvoiceSaveAsDraft(ErrorAnalyticsLabelType label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new InvoiceErrorAnalyticsEvent("is_error_save_as_draft", label);
    }
}
