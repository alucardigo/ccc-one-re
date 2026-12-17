package sdk.pendo.io.x5;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import sdk.pendo.io.R;

/* JADX INFO: loaded from: classes10.dex */
public class a extends DialogFragment {
    private static final int b = R.color.pnd_colorTransparent;
    private Dialog a = null;

    /* JADX INFO: renamed from: sdk.pendo.io.x5.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0405a implements View.OnClickListener {
        ViewOnClickListenerC0405a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.a.dismiss();
        }
    }

    public static a a(int i, int i2) {
        a aVar = new a();
        Bundle bundle = new Bundle();
        bundle.putInt("layoutID", i);
        bundle.putInt("imageID", i2);
        aVar.setArguments(bundle);
        return aVar;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i = R.layout.pnd_capture_fail;
        int i2 = R.id.imageViewFail;
        if (getArguments() != null) {
            i = getArguments().getInt("layoutID");
            i2 = getArguments().getInt("imageID");
        }
        setRetainInstance(true);
        setCancelable(true);
        Dialog dialog = new Dialog(getActivity());
        this.a = dialog;
        dialog.requestWindowFeature(1);
        this.a.setContentView(i);
        ((View) ((ImageView) this.a.findViewById(i2)).getParent()).setOnClickListener(new ViewOnClickListenerC0405a());
        Window window = this.a.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(getResources().getColor(b)));
        }
        return this.a;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        if (getDialog() != null && getRetainInstance()) {
            getDialog().setDismissMessage(null);
        }
        super.onDestroyView();
    }
}
