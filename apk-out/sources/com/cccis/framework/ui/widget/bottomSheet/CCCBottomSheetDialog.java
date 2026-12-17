package com.cccis.framework.ui.widget.bottomSheet;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCBottomSheetDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\tJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "ctx", "Landroid/content/Context;", "theme", "", "<init>", "(Landroid/content/Context;I)V", "touchOutsideView", "Landroid/view/View;", "initContentView", Promotion.ACTION_VIEW, "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCBottomSheetDialog extends BottomSheetDialog {
    private View touchOutsideView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CCCBottomSheetDialog(Context ctx) {
        this(ctx, 0, 2, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCBottomSheetDialog(Context ctx, int i) {
        super(ctx, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        setCancelable(false);
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                return CCCBottomSheetDialog._init_$lambda$0(this.f$0, dialogInterface, i2, keyEvent);
            }
        });
    }

    public /* synthetic */ CCCBottomSheetDialog(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 0 : i);
    }

    static final boolean _init_$lambda$0(CCCBottomSheetDialog cCCBottomSheetDialog, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        cCCBottomSheetDialog.dismiss();
        return true;
    }

    public final CCCBottomSheetDialog initContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setContentView(view);
        return this;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        View viewFindViewById = window.getDecorView().findViewById(R.id.touch_outside);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.touchOutsideView = viewFindViewById;
        if (viewFindViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("touchOutsideView");
            viewFindViewById = null;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.dismiss();
            }
        });
    }
}
