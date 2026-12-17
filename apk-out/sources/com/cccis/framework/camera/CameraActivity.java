package com.cccis.framework.camera;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import com.cccis.framework.camera.CameraFragment;
import com.cccis.framework.core.android.base.Activity_UtilKt;
import com.cccis.framework.core.android.tools.AndroidUtil;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u001a\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u00020'H\u0016J\u0010\u00100\u001a\u00020\u00172\u0006\u0010/\u001a\u00020'H\u0016J\u0010\u00101\u001a\u00020\u00172\u0006\u00102\u001a\u00020'H\u0016J\u0010\u00103\u001a\u00020\u00172\u0006\u0010/\u001a\u00020'H\u0016J\b\u00104\u001a\u00020\u0013H\u0002J\b\u00105\u001a\u00020\u0017H\u0014J\b\u00106\u001a\u00020\u0017H\u0014J\b\u00107\u001a\u00020\u0017H\u0014J\u0010\u00108\u001a\u00020\u00172\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u00172\u0006\u0010<\u001a\u00020=H\u0014J\b\u0010>\u001a\u00020\u0017H\u0016J\u001a\u0010?\u001a\u00020\u00172\b\u0010@\u001a\u0004\u0018\u00010\u00112\u0006\u0010A\u001a\u00020\u0013H\u0016J\u0010\u0010B\u001a\u00020\u00172\u0006\u0010)\u001a\u00020CH\u0016R\u001e\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0084\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010\"\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006D"}, d2 = {"Lcom/cccis/framework/camera/CameraActivity;", "TFragment", "Lcom/cccis/framework/camera/CameraFragment;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/framework/camera/ICameraToolbarHost;", "Landroid/hardware/SensorEventListener;", "<init>", "()V", "camFragment", "getCamFragment", "()Lcom/cccis/framework/camera/CameraFragment;", "setCamFragment", "(Lcom/cccis/framework/camera/CameraFragment;)V", "Lcom/cccis/framework/camera/CameraFragment;", "sensorManager", "Landroid/hardware/SensorManager;", "lightSensor", "Landroid/hardware/Sensor;", "layoutResourceID", "", "getLayoutResourceID", "()I", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "photoCountLabel", "Landroid/widget/TextView;", "getPhotoCountLabel", "()Landroid/widget/TextView;", "doneButton", "Landroid/widget/Button;", "getDoneButton", "()Landroid/widget/Button;", "selfieFlash", "Landroid/widget/ImageView;", "getSelfieFlash", "()Landroid/widget/ImageView;", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "setPhotoCountText", "text", "", "setPhotoCountLabelVisible", "isVisible", "setDoneButtonVisible", "setDoneButtonEnabled", Constants.ENABLE_DISABLE, "setSelfieFlashVisible", "provideBeigeFlash", "onResume", "onPause", "onDonePressed", "onAttachFragment", "fragment", "Landroidx/fragment/app/Fragment;", "onConfigureActionBar", "actionBar", "Landroidx/appcompat/app/ActionBar;", "finishAfterTransition", "onAccuracyChanged", "sensor", "accuracy", "onSensorChanged", "Landroid/hardware/SensorEvent;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CameraActivity<TFragment extends CameraFragment> extends BaseActivity implements ICameraToolbarHost, SensorEventListener {
    private TFragment camFragment;
    private Sensor lightSensor;
    private SensorManager sensorManager;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    protected final TFragment getCamFragment() {
        return this.camFragment;
    }

    protected final void setCamFragment(TFragment tfragment) {
        this.camFragment = tfragment;
    }

    protected int getLayoutResourceID() {
        return R.layout.activity_camera;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_bottom, com.cccis.framework.ui.R.anim.hold);
        super.onCreate(savedInstanceState);
        setContentView(getLayoutResourceID());
        AndroidUtil.setSystemBarTheme(this, false);
        Button doneButton = getDoneButton();
        if (doneButton != null) {
            doneButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.camera.CameraActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onDonePressed();
                }
            });
        }
        Object systemService = getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.sensorManager = sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        this.lightSensor = sensorManager.getDefaultSensor(5);
    }

    public TextView getPhotoCountLabel() {
        return (TextView) findViewById(R.id.photoCountLabel);
    }

    public Button getDoneButton() {
        return (Button) findViewById(R.id.doneButton);
    }

    public ImageView getSelfieFlash() {
        return (ImageView) findViewById(R.id.selfieFlash);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 24 || keyCode == 25) {
            TFragment tfragment = this.camFragment;
            if (tfragment == null) {
                return true;
            }
            tfragment.onVolumePressed();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // com.cccis.framework.camera.ICameraToolbarHost
    public void setPhotoCountText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView photoCountLabel = getPhotoCountLabel();
        if (photoCountLabel != null) {
            photoCountLabel.setText(text);
        }
    }

    @Override // com.cccis.framework.camera.ICameraToolbarHost
    public void setPhotoCountLabelVisible(boolean isVisible) {
        TextView photoCountLabel = getPhotoCountLabel();
        if (photoCountLabel != null) {
            photoCountLabel.setVisibility(CameraActivityKt.toVisibility(isVisible));
        }
    }

    @Override // com.cccis.framework.camera.ICameraToolbarHost
    public void setDoneButtonVisible(boolean isVisible) {
        Button doneButton = getDoneButton();
        if (doneButton != null) {
            doneButton.setVisibility(CameraActivityKt.toVisibility(isVisible));
        }
    }

    @Override // com.cccis.framework.camera.ICameraToolbarHost
    public void setDoneButtonEnabled(boolean isEnabled) {
        Button doneButton = getDoneButton();
        if (doneButton != null) {
            doneButton.setEnabled(isEnabled);
        }
    }

    @Override // com.cccis.framework.camera.ICameraToolbarHost
    public void setSelfieFlashVisible(boolean isVisible) {
        ImageView selfieFlash;
        if (isVisible && (selfieFlash = getSelfieFlash()) != null) {
            selfieFlash.setBackgroundColor(provideBeigeFlash());
        }
        ImageView selfieFlash2 = getSelfieFlash();
        if (selfieFlash2 != null) {
            selfieFlash2.setVisibility(CameraActivityKt.toVisibility(isVisible));
        }
    }

    private final int provideBeigeFlash() {
        return getColor(R.color.beige_flash);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        sensorManager.registerListener(this, this.lightSensor, 3);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        sensorManager.unregisterListener(this);
        Activity_UtilKt.resetScreenBrightness(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onDonePressed() {
        setResult(0);
        finishAfterTransition();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onAttachFragment(fragment);
        if (fragment instanceof CameraFragment) {
            TFragment tfragment = (TFragment) fragment;
            this.camFragment = tfragment;
            Intrinsics.checkNotNull(tfragment);
            inject(tfragment, getDaggerComponent());
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                tfragment.setMultiShot(extras.getBoolean(CameraActivityKt.EXTRA_MULTI_SHOT));
                tfragment.setShouldDisplayThumbnails(extras.getBoolean(CameraActivityKt.EXTRA_DISPLAY_THUMBNAILS));
                tfragment.setPhotoTitle(extras.getString(CameraActivityKt.EXTRA_PHOTO_TITLE));
                tfragment.setImageOutputUri((Uri) extras.get("output"));
            }
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity
    protected void onConfigureActionBar(ActionBar actionBar) {
        Intrinsics.checkNotNullParameter(actionBar, "actionBar");
        actionBar.setDisplayShowTitleEnabled(false);
        actionBar.setDisplayHomeAsUpEnabled(false);
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TFragment tfragment = this.camFragment;
        if (tfragment != null) {
            tfragment.onLuxChanged(event.values[0]);
        }
    }
}
