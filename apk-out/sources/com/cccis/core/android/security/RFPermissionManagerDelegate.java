package com.cccis.core.android.security;

import android.content.DialogInterface;
import com.cccis.framework.core.android.security.PermissionManagerDelegate;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.ApplicationDialog;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFPermissionManagerDelegate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/core/android/security/RFPermissionManagerDelegate;", "Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "<init>", "(Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "showPermissionsErrorNotice", "", "reason", "", LinkHeader.Parameters.Title, "rerequestAction", "Lkotlin/Function0;", "libCCCAppKit"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFPermissionManagerDelegate implements PermissionManagerDelegate {
    private final ApplicationDialog appDialog;

    public RFPermissionManagerDelegate(ApplicationDialog appDialog) {
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        this.appDialog = appDialog;
    }

    @Override // com.cccis.framework.core.android.security.PermissionManagerDelegate
    public void showPermissionsErrorNotice(String reason, String title, final Function0<Unit> rerequestAction) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(rerequestAction, "rerequestAction");
        this.appDialog.displayOkAlert(reason, title, new DialogInterface.OnClickListener() { // from class: com.cccis.core.android.security.RFPermissionManagerDelegate$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                RFPermissionManagerDelegate.showPermissionsErrorNotice$lambda$0(rerequestAction, dialogInterface, i);
            }
        });
    }

    static final void showPermissionsErrorNotice$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        if (i == -1) {
            Tracer.traceDebug("Requesting permission again...", new Object[0]);
            function0.invoke();
        }
    }
}
