package com.cccis.framework.ui.widget.alerts;

import com.cccis.framework.ui.widget.alerts.error.ErrorAlertType;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlertTypes.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\u0005H&J.\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H&J\f\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/widget/alerts/IAlertControllerFactory;", "", "createLoadingAlertController", "Lcom/cccis/framework/ui/widget/alerts/ILoadingAlertViewController;", LinkHeader.Parameters.Title, "", "createLongTitleController", "Lcom/cccis/framework/ui/widget/alerts/ILongTitleAlertViewController;", "longTitle", "createErrorAlertController", "Lcom/cccis/framework/ui/widget/alerts/IErrorAlertViewController;", "errorType", "Lcom/cccis/framework/ui/widget/alerts/error/ErrorAlertType;", "message", "createSessionErrorAlertController", "Lcom/cccis/framework/ui/widget/alerts/ISessionErrorAlertViewController;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAlertControllerFactory {
    IErrorAlertViewController<?> createErrorAlertController(ErrorAlertType errorType, String title, String message);

    ILoadingAlertViewController<?> createLoadingAlertController(String title);

    ILongTitleAlertViewController<?> createLongTitleController(String longTitle);

    ISessionErrorAlertViewController<?> createSessionErrorAlertController();

    /* JADX INFO: compiled from: AlertTypes.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ IErrorAlertViewController createErrorAlertController$default(IAlertControllerFactory iAlertControllerFactory, ErrorAlertType errorAlertType, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createErrorAlertController");
        }
        if ((i & 1) != 0) {
            errorAlertType = ErrorAlertType.Generic;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return iAlertControllerFactory.createErrorAlertController(errorAlertType, str, str2);
    }
}
