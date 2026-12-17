package androidx.compose.material3.adaptive.navigationsuite;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000f\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldState;", "", "isAnimating", "", "()Z", "targetValue", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;", "getTargetValue", "()Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;", "currentValue", "getCurrentValue", "hide", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "toggle", "snapTo", "(Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NavigationSuiteScaffoldState {
    NavigationSuiteScaffoldValue getCurrentValue();

    NavigationSuiteScaffoldValue getTargetValue();

    Object hide(Continuation<? super Unit> continuation);

    boolean isAnimating();

    Object show(Continuation<? super Unit> continuation);

    Object snapTo(NavigationSuiteScaffoldValue navigationSuiteScaffoldValue, Continuation<? super Unit> continuation);

    Object toggle(Continuation<? super Unit> continuation);
}
