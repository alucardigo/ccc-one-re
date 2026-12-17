package androidx.camera.viewfinder.core;

import androidx.camera.viewfinder.core.impl.ImplementationModeCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: ViewfinderDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/camera/viewfinder/core/ViewfinderDefaults;", "", "<init>", "()V", "implementationMode", "Landroidx/camera/viewfinder/core/ImplementationMode;", "getImplementationMode$annotations", "getImplementationMode", "()Landroidx/camera/viewfinder/core/ImplementationMode;", "viewfinder-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewfinderDefaults {
    public static final ViewfinderDefaults INSTANCE = new ViewfinderDefaults();

    @JvmStatic
    public static /* synthetic */ void getImplementationMode$annotations() {
    }

    private ViewfinderDefaults() {
    }

    public static final ImplementationMode getImplementationMode() {
        return ImplementationModeCompat.INSTANCE.chooseCompatibleMode();
    }
}
