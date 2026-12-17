package androidx.savedstate;

import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateRegistryOwnerFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"SavedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "savedStateRegistry", "Landroidx/savedstate/SavedStateRegistry;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "create", "savedstate"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SavedStateRegistryOwnerFactory {
    public static final SavedStateRegistryOwner create(final SavedStateRegistry savedStateRegistry, final Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        return new SavedStateRegistryOwner() { // from class: androidx.savedstate.SavedStateRegistryOwnerFactory$SavedStateRegistryOwner$1
            @Override // androidx.savedstate.SavedStateRegistryOwner
            /* JADX INFO: renamed from: getSavedStateRegistry, reason: from getter */
            public SavedStateRegistry get$savedStateRegistry() {
                return savedStateRegistry;
            }

            @Override // androidx.lifecycle.LifecycleOwner
            /* JADX INFO: renamed from: getLifecycle, reason: from getter */
            public Lifecycle get$lifecycle() {
                return lifecycle;
            }
        };
    }
}
