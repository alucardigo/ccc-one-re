package sdk.pendo.io.v7;

import android.R;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import io.ktor.sse.ServerSentEventKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import sdk.pendo.io.PrivacyAction;
import sdk.pendo.io.d7.n;
import sdk.pendo.io.l7.d0;
import sdk.pendo.io.l7.m;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.l7.t;
import sdk.pendo.io.l7.v;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.views.custom.PendoFloatingVisualGuideView;
import sdk.pendo.io.views.listener.FloatingListenerButton;
import sdk.pendo.io.w7.g1;
import sdk.pendo.io.w7.j;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0002\u0005\u0007B\u0007¢\u0006\u0004\bU\u0010VJ\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J4\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J4\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016JP\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0016J\u001f\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0013H\u0010¢\u0006\u0004\b\u0005\u0010 J\u001f\u0010\u0007\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0007\u0010#J\u0017\u0010$\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0013H\u0001¢\u0006\u0004\b$\u0010%J\u001f\u0010\u0005\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0005\u0010#J\u0017\u0010\u0007\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0007\u0010%J4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002JT\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001d2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002JH\u0010\u0005\u001a\u00020.2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0007\u001a\u00020\"2\u0006\u0010/\u001a\u00020\bH\u0002J\u0010\u0010$\u001a\u00020\"2\u0006\u0010/\u001a\u00020\bH\u0002JP\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u001d2\u0006\u00100\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0002J \u0010\u0007\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002J(\u0010\u0005\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002JB\u0010\u0005\u001a\u00020\u00062\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010\u001f\u001a\u0002052\u0006\u0010+\u001a\u00020\u00182\b\u00106\u001a\u0004\u0018\u00010.2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u00020\u0018H\u0002J\u001e\u0010\u0005\u001a\u00020\u00182\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010;\u001a\u00020\u0018H\u0002J\u0010\u0010\u0005\u001a\u00020,2\u0006\u0010(\u001a\u00020\bH\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J8\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010<\u001a\u00020.2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u0004H\u0002J\u0010\u0010\u0005\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0010H\u0002J2\u0010\u0005\u001a\u00020\u00062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\b\u0010>\u001a\u0004\u0018\u00010.2\b\u0010<\u001a\u0004\u0018\u00010.2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J:\u0010\u0005\u001a\u0004\u0018\u00010\u00102\u0006\u0010?\u001a\u00020\u00182\u0006\u0010+\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010@\u001a\u00020\u00182\u000e\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040AH\u0002JD\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\"2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010D\u001a\u00020\"2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002R\u001b\u0010K\u001a\u00020G8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010H\u001a\u0004\bI\u0010JR\u001b\u0010N\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010H\u001a\u0004\b$\u0010MR$\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u00040Oj\b\u0012\u0004\u0012\u00020\u0004`P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010QR\u001c\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010S¨\u0006X"}, d2 = {"Lsdk/pendo/io/v7/c;", "Lsdk/pendo/io/v7/h;", "Lsdk/pendo/io/r7/a;", "", "Landroid/graphics/Rect;", "a", "", "b", "Lsdk/pendo/io/w7/g1$a;", "roots", "Lsdk/pendo/io/l7/t;", "privacyConfig", "Lsdk/pendo/io/l7/v;", "displayData", "Lsdk/pendo/io/z6/e;", "displayLayout", "Lsdk/pendo/io/n7/w;", "Lsdk/pendo/io/l7/m;", "privacyConfigFacade", "Landroid/view/View;", "rootView", "privacyFacade", "Lsdk/pendo/io/v7/f;", "result", "", "initialZIndex", "initialSRNodeId", "rootXOffset", "rootYOffset", "Lkotlin/Pair;", "currentZIndex", Promotion.ACTION_VIEW, "(ILandroid/view/View;)I", "windowBounds", "", "(Landroid/view/View;Landroid/graphics/Rect;)Z", "c", "(Landroid/view/View;)Z", "screenBounds", "rootData", "root", "currentNodeId", "nodeId", "zIndex", "", "dimAmount", "Lsdk/pendo/io/n7/d;", "rootViewData", "popupView", "node", "Lkotlin/collections/ArrayDeque;", "Lsdk/pendo/io/v7/c$b;", "stack", "Landroid/view/ViewGroup;", "parent", "Lsdk/pendo/io/PrivacyAction;", "inheritedAction", "childBlockDepth", "composeSRNodes", "startId", "parentSRNode", "rootViewBounds", "generatedContainerSRNode", "id", "blockDepth", "Lkotlin/Function0;", "locationOnScreen", "isBlocked", "isMediaSurface", "Lsdk/pendo/io/l7/s;", "resolvedPrivacy", "Lsdk/pendo/io/a7/a;", "Lkotlin/Lazy;", "d", "()Lsdk/pendo/io/a7/a;", "nodesBuilder", "Lsdk/pendo/io/b7/a;", "()Lsdk/pendo/io/b7/a;", "composeBuilder", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "scanBlockedBounds", "Ljava/util/List;", "publishedBlockedBounds", "<init>", "()V", "e", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public class c implements h, sdk.pendo.io.r7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy nodesBuilder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy composeBuilder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ArrayList<Rect> scanBlockedBounds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile List<Rect> publishedBlockedBounds;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\n\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010 \u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b!\u0010\u0017¨\u0006%"}, d2 = {"Lsdk/pendo/io/v7/c$b;", "", "Landroid/view/View;", "a", "", "b", "Lsdk/pendo/io/n7/d;", "c", "Lsdk/pendo/io/PrivacyAction;", "d", "e", "", "toString", "hashCode", "other", "", "equals", "Landroid/view/View;", "getView", "()Landroid/view/View;", Promotion.ACTION_VIEW, "I", "getZIndex", "()I", "zIndex", "Lsdk/pendo/io/n7/d;", "getParentSRNode", "()Lsdk/pendo/io/n7/d;", "parentSRNode", "Lsdk/pendo/io/PrivacyAction;", "getInheritedAction", "()Lsdk/pendo/io/PrivacyAction;", "inheritedAction", "getBlockDepth", "blockDepth", "<init>", "(Landroid/view/View;ILsdk/pendo/io/n7/d;Lsdk/pendo/io/PrivacyAction;I)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int zIndex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final sdk.pendo.io.n7.d parentSRNode;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final PrivacyAction inheritedAction;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int blockDepth;

        public b(View view, int i, sdk.pendo.io.n7.d dVar, PrivacyAction privacyAction, int i2) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            this.zIndex = i;
            this.parentSRNode = dVar;
            this.inheritedAction = privacyAction;
            this.blockDepth = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final View getView() {
            return this.view;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getZIndex() {
            return this.zIndex;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final sdk.pendo.io.n7.d getParentSRNode() {
            return this.parentSRNode;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final PrivacyAction getInheritedAction() {
            return this.inheritedAction;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getBlockDepth() {
            return this.blockDepth;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(this.view, bVar.view) && this.zIndex == bVar.zIndex && Intrinsics.areEqual(this.parentSRNode, bVar.parentSRNode) && this.inheritedAction == bVar.inheritedAction && this.blockDepth == bVar.blockDepth;
        }

        public int hashCode() {
            int iHashCode = ((this.view.hashCode() * 31) + Integer.hashCode(this.zIndex)) * 31;
            sdk.pendo.io.n7.d dVar = this.parentSRNode;
            int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
            PrivacyAction privacyAction = this.inheritedAction;
            return ((iHashCode2 + (privacyAction != null ? privacyAction.hashCode() : 0)) * 31) + Integer.hashCode(this.blockDepth);
        }

        public String toString() {
            return "ScanFrame(view=" + this.view + ", zIndex=" + this.zIndex + ", parentSRNode=" + this.parentSRNode + ", inheritedAction=" + this.inheritedAction + ", blockDepth=" + this.blockDepth + ")";
        }
    }

    /* JADX INFO: renamed from: sdk.pendo.io.v7.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Rect;", "a", "()Landroid/graphics/Rect;"}, k = 3, mv = {1, 9, 0})
    static final class C0386c extends Lambda implements Function0<Rect> {
        final /* synthetic */ View b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0386c(View view, int i, int i2) {
            super(0);
            this.b = view;
            this.c = i;
            this.d = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Rect invoke() {
            return c.this.b(this.b, this.c, this.d);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function0<sdk.pendo.io.a7.a> {
        final /* synthetic */ sdk.pendo.io.v2.a a;
        final /* synthetic */ sdk.pendo.io.d3.a b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(sdk.pendo.io.v2.a aVar, sdk.pendo.io.d3.a aVar2, Function0 function0) {
            super(0);
            this.a = aVar;
            this.b = aVar2;
            this.c = function0;
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, sdk.pendo.io.a7.a] */
        @Override // kotlin.jvm.functions.Function0
        public final sdk.pendo.io.a7.a invoke() {
            sdk.pendo.io.v2.a aVar = this.a;
            return (aVar instanceof sdk.pendo.io.v2.b ? ((sdk.pendo.io.v2.b) aVar).getScope() : aVar.getKoin().getScopeRegistry().getRootScope()).b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.a7.a.class), this.b, this.c);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function0<sdk.pendo.io.b7.a> {
        final /* synthetic */ sdk.pendo.io.v2.a a;
        final /* synthetic */ sdk.pendo.io.d3.a b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(sdk.pendo.io.v2.a aVar, sdk.pendo.io.d3.a aVar2, Function0 function0) {
            super(0);
            this.a = aVar;
            this.b = aVar2;
            this.c = function0;
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, sdk.pendo.io.b7.a] */
        @Override // kotlin.jvm.functions.Function0
        public final sdk.pendo.io.b7.a invoke() {
            sdk.pendo.io.v2.a aVar = this.a;
            return (aVar instanceof sdk.pendo.io.v2.b ? ((sdk.pendo.io.v2.b) aVar).getScope() : aVar.getKoin().getScopeRegistry().getRootScope()).b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.b7.a.class), this.b, this.c);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Rect;", "a", "()Landroid/graphics/Rect;"}, k = 3, mv = {1, 9, 0})
    static final class f extends Lambda implements Function0<Rect> {
        final /* synthetic */ View a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(View view) {
            super(0);
            this.a = view;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Rect invoke() {
            return n.a.b(this.a);
        }
    }

    public c() {
        sdk.pendo.io.i3.b bVar = sdk.pendo.io.i3.b.a;
        this.nodesBuilder = LazyKt.lazy(bVar.a(), (Function0) new d(this, null, null));
        this.composeBuilder = LazyKt.lazy(bVar.a(), (Function0) new e(this, null, null));
        this.scanBlockedBounds = new ArrayList<>();
        this.publishedBlockedBounds = CollectionsKt.emptyList();
    }

    private final List<w> b(List<? extends g1.a> roots, m privacyConfig, v displayData, sdk.pendo.io.z6.e displayLayout) {
        sdk.pendo.io.v7.f fVar;
        int i;
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        sdk.pendo.io.v7.f fVar2 = new sdk.pendo.io.v7.f();
        this.scanBlockedBounds.clear();
        try {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(roots, 10));
            Iterator<T> it = roots.iterator();
            while (it.hasNext()) {
                WeakReference<View> weakReference = ((g1.a) it.next()).a;
                arrayList.add(weakReference != null ? weakReference.get() : null);
            }
            int i3 = 101;
            int i4 = 0;
            int i5 = 0;
            for (Object obj : arrayList) {
                int i6 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View view = (View) obj;
                if (view == null) {
                    fVar = fVar2;
                } else {
                    g1.a aVar = roots.get(i4);
                    Display display = view.getDisplay();
                    int iD = displayLayout.d(display != null ? Integer.valueOf(display.getDisplayId()) : null);
                    Display display2 = view.getDisplay();
                    int iE = displayLayout.e(display2 != null ? Integer.valueOf(display2.getDisplayId()) : null);
                    float fA = a(aVar);
                    boolean z = fA > 0.0f && !fVar2.a().isEmpty();
                    int size = fVar2.a().size();
                    if (z) {
                        i = i5 + 1;
                        i2 = i;
                    } else {
                        i = 0;
                        i2 = i5;
                    }
                    Pair<Integer, Integer> pairA = a(aVar, view, privacyConfig, fVar2, i2, i3, iD, iE);
                    fVar = fVar2;
                    try {
                        int iIntValue = pairA.component1().intValue();
                        int iIntValue2 = pairA.component2().intValue();
                        int i7 = iIntValue2 + 1;
                        if (z && fVar.a().size() > size && (!b(aVar) || aVar.f())) {
                            int i8 = iIntValue2 + 2;
                            fVar.a().add(size, a(view, i8, i, fA, iD, iE, displayLayout, displayData));
                            i7 = i8;
                        }
                        i3 = i7;
                        i5 = iIntValue;
                    } catch (Throwable th) {
                        th = th;
                        PendoLogger.e("NativeSRScanner", "Failed to scan the layout hierarchy", th);
                        this.publishedBlockedBounds = CollectionsKt.toList(this.scanBlockedBounds);
                        PendoLogger.d("NativeSRScanner", "The scan of the layout hierarchy finished in " + (System.currentTimeMillis() - jCurrentTimeMillis));
                        return fVar.a();
                    }
                }
                i4 = i6;
                fVar2 = fVar;
            }
            fVar = fVar2;
        } catch (Throwable th2) {
            th = th2;
            fVar = fVar2;
        }
        this.publishedBlockedBounds = CollectionsKt.toList(this.scanBlockedBounds);
        PendoLogger.d("NativeSRScanner", "The scan of the layout hierarchy finished in " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return fVar.a();
    }

    private final sdk.pendo.io.b7.a c() {
        return (sdk.pendo.io.b7.a) this.composeBuilder.getValue();
    }

    private final sdk.pendo.io.a7.a d() {
        return (sdk.pendo.io.a7.a) this.nodesBuilder.getValue();
    }

    @Override // sdk.pendo.io.v2.a
    public sdk.pendo.io.u2.a getKoin() {
        return sdk.pendo.io.r7.a.C0337a.a(this);
    }

    private final void a(View view, int rootXOffset, int rootYOffset) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0] + rootXOffset;
            int i2 = iArr[1] + rootYOffset;
            int width = view.getWidth() + i;
            int height = view.getHeight() + i2;
            if (width <= i || height <= i2) {
                return;
            }
            this.scanBlockedBounds.add(new Rect(i, i2, width, height));
        } catch (Throwable th) {
            PendoLogger.v("NativeSRScanner", "Failed to collect blocked touch bound for " + view.getClass().getName() + ServerSentEventKt.SPACE + th.getMessage());
        }
    }

    private final boolean b(g1.a rootViewData) {
        if (rootViewData.i()) {
            return true;
        }
        WindowManager.LayoutParams layoutParamsA = rootViewData.a();
        return layoutParamsA != null && layoutParamsA.type == 1000;
    }

    public final boolean c(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id != -1) {
            try {
                String resourceEntryName = view.getResources().getResourceEntryName(id);
                if (resourceEntryName != null && resourceEntryName.equals("touch_outside") && !view.isFocusable() && view.getImportantForAccessibility() == 2) {
                    return true;
                }
            } catch (Resources.NotFoundException unused) {
            }
        }
        return false;
    }

    private final void a(List<? extends w> composeSRNodes, sdk.pendo.io.n7.d generatedContainerSRNode, sdk.pendo.io.n7.d parentSRNode, sdk.pendo.io.v7.f result) {
        for (w wVar : composeSRNodes) {
            if (generatedContainerSRNode != null) {
                result.a(wVar, generatedContainerSRNode);
            } else if (parentSRNode != null) {
                result.a(wVar, parentSRNode);
            } else {
                result.a(wVar);
            }
        }
    }

    private final boolean c(g1.a rootViewData) {
        return b(rootViewData) || rootViewData.f();
    }

    public final boolean b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return (view instanceof PendoFloatingVisualGuideView) || (view instanceof FloatingListenerButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect b(View popupView, int rootXOffset, int rootYOffset) {
        Rect rectA = n.a.a(popupView);
        if (rootXOffset != 0) {
            rectA.left += rootXOffset;
        }
        if (rootYOffset != 0) {
            rectA.top += rootYOffset;
        }
        return rectA;
    }

    @Override // sdk.pendo.io.v7.h
    public List<Rect> a() {
        return this.publishedBlockedBounds;
    }

    private final w a(int id, int zIndex, View view, int blockDepth, Function0<Rect> locationOnScreen) {
        View view2;
        try {
            view2 = view;
            try {
                return sdk.pendo.io.i7.a.a(sdk.pendo.io.i7.a.a, id, zIndex, locationOnScreen.invoke(), view2, (String) null, blockDepth, 16, (Object) null);
            } catch (Throwable th) {
                th = th;
                PendoLogger.v("NativeSRScanner", "Failed to generate BLOCK placeholder for the " + view2.getClass().getName() + ServerSentEventKt.SPACE + th.getMessage());
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            view2 = view;
        }
    }

    @Override // sdk.pendo.io.v7.h
    public void b() {
        this.publishedBlockedBounds = CollectionsKt.emptyList();
    }

    private final sdk.pendo.io.n7.d a(View root, int nodeId, int zIndex, float dimAmount, int rootXOffset, int rootYOffset, sdk.pendo.io.z6.e displayLayout, v displayData) {
        Display display = root.getDisplay();
        Integer numValueOf = display != null ? Integer.valueOf(display.getDisplayId()) : null;
        return displayLayout.c(numValueOf) ? sdk.pendo.io.i7.a.a.a(nodeId, zIndex, displayLayout.b(numValueOf), displayLayout.a(numValueOf), (16 & 16) != 0 ? -16777216 : 0, (16 & 32) != 0 ? 0.5f : dimAmount, (16 & 64) != 0 ? 0 : rootXOffset, (16 & 128) != 0 ? 0 : rootYOffset) : sdk.pendo.io.i7.a.a.a(nodeId, zIndex, displayData.getWidth() + displayData.getLeftInset(), displayData.getHeight() + displayData.getTopInset(), (16 & 16) != 0 ? -16777216 : 0, (16 & 32) != 0 ? 0.5f : dimAmount, (16 & 64) != 0 ? 0 : 0, (16 & 128) != 0 ? 0 : 0);
    }

    public boolean b(View view, Rect windowBounds) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowBounds, "windowBounds");
        return a(view, windowBounds) || c(view) || b(view);
    }

    private final Pair<Integer, Integer> a(View popupView, m privacyConfig, sdk.pendo.io.v7.f result, int initialZIndex, int initialSRNodeId, int rootXOffset, int rootYOffset) {
        int iA;
        Integer numValueOf;
        Integer numValueOf2;
        PrivacyAction privacyActionA = privacyConfig.a(sdk.pendo.io.l7.n.a(popupView), popupView.getClass(), null, m.INSTANCE.a(popupView));
        if (privacyActionA != PrivacyAction.BLOCK) {
            List<w> listA = c().a(popupView, privacyConfig, 0, true, privacyActionA);
            a(rootXOffset, rootYOffset);
            if (listA.isEmpty()) {
                numValueOf = Integer.valueOf(initialZIndex);
                numValueOf2 = Integer.valueOf(initialSRNodeId);
            } else {
                Rect rectB = b(popupView, rootXOffset, rootYOffset);
                int i = initialSRNodeId + 1;
                String simpleName = popupView.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                sdk.pendo.io.n7.d dVar = new sdk.pendo.io.n7.d(i, initialZIndex, simpleName);
                dVar.a(rectB);
                iA = a(listA, i);
                Iterator<w> it = listA.iterator();
                while (it.hasNext()) {
                    dVar.a(it.next());
                }
                result.a(dVar);
            }
            return TuplesKt.to(numValueOf, numValueOf2);
        }
        a(popupView, rootXOffset, rootYOffset);
        iA = initialSRNodeId + 1;
        w wVarA = a(iA, initialZIndex, popupView, 0, new C0386c(popupView, rootXOffset, rootYOffset));
        if (wVarA != null) {
            result.a(wVarA);
        }
        numValueOf = Integer.valueOf(initialZIndex);
        numValueOf2 = Integer.valueOf(iA);
        return TuplesKt.to(numValueOf, numValueOf2);
    }

    public Pair<Integer, Integer> b(View rootView, m privacyFacade, sdk.pendo.io.v7.f result, int initialZIndex, int initialSRNodeId, int rootXOffset, int rootYOffset) {
        PrivacyAction privacyAction;
        boolean z;
        s sVar;
        c cVar;
        View view;
        int i;
        int i2;
        w wVarB;
        int i3;
        w wVar;
        w wVar2;
        View view2;
        PrivacyAction privacyAction2;
        List<w> listEmptyList;
        sdk.pendo.io.n7.d dVar;
        ArrayDeque<b> arrayDeque;
        c cVar2 = this;
        m privacyFacade2 = privacyFacade;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(privacyFacade2, "privacyFacade");
        Intrinsics.checkNotNullParameter(result, "result");
        t backendConfig = privacyFacade2.getBackendConfig();
        Rect rectA = a(rootView);
        ArrayDeque<b> arrayDeque2 = new ArrayDeque<>();
        arrayDeque2.add(new b(rootView, initialZIndex, null, null, 0));
        int i4 = initialZIndex;
        int i5 = initialSRNodeId;
        while (!arrayDeque2.isEmpty()) {
            b bVarRemoveLast = arrayDeque2.removeLast();
            backendConfig = backendConfig;
            View view3 = bVarRemoveLast.getView();
            int zIndex = bVarRemoveLast.getZIndex();
            sdk.pendo.io.n7.d parentSRNode = bVarRemoveLast.getParentSRNode();
            PrivacyAction inheritedAction = bVarRemoveLast.getInheritedAction();
            int blockDepth = bVarRemoveLast.getBlockDepth();
            if (!cVar2.b(view3, rectA)) {
                int iMax = Math.max(i4, zIndex);
                boolean zA = m.INSTANCE.a(view3);
                PrivacyAction privacyActionA = privacyFacade2.a(sdk.pendo.io.l7.n.a(view3), view3.getClass(), inheritedAction, zA);
                boolean z2 = privacyActionA == PrivacyAction.BLOCK;
                boolean zA2 = sdk.pendo.io.d7.g.a.a(view3);
                if (z2) {
                    privacyAction = privacyActionA;
                    sVar = null;
                    z = zA2;
                } else {
                    s sVar2 = new s(privacyActionA, backendConfig, zA2, zA, false);
                    privacyAction = privacyActionA;
                    z = zA2;
                    sVar = sVar2;
                }
                boolean z3 = z2;
                cVar2.a(view3, z3, inheritedAction, z, sVar, rootXOffset, rootYOffset);
                boolean z4 = z;
                s sVar3 = sVar;
                if (!z3) {
                    cVar = this;
                    view = view3;
                    i = zIndex;
                    i2 = blockDepth;
                    if (sVar3 == null) {
                        throw new IllegalArgumentException("resolvedPrivacy must be resolved before building a non-blocked view node".toString());
                    }
                    sdk.pendo.io.a7.a aVarD = cVar.d();
                    int i6 = i5;
                    wVarB = z4 ? aVarD.b(i5, view, i, sVar3) : aVarD.a(i5, view, i, sVar3);
                    i3 = i6;
                } else if (d().a(view3)) {
                    cVar = this;
                    view = view3;
                    i3 = i5;
                    i = zIndex;
                    i2 = blockDepth;
                    wVarB = null;
                } else {
                    f fVar = new f(view3);
                    cVar = this;
                    view = view3;
                    i3 = i5 + 1;
                    w wVarA = cVar.a(i3, zIndex, view, blockDepth, fVar);
                    i = zIndex;
                    i2 = blockDepth;
                    wVarB = wVarA;
                }
                if (wVarB != null) {
                    int iA = cVar.a(wVarB);
                    if (parentSRNode == null) {
                        cVar.a(wVarB, view, rootXOffset, rootYOffset);
                        result.a(wVarB);
                        wVar = wVarB;
                        i5 = iA;
                    } else {
                        int i7 = iA + 1;
                        View view4 = view;
                        cVar.a(view4, parentSRNode, result, i7, i, rectA);
                        view = view4;
                        result.a(wVarB, parentSRNode);
                        wVar = wVarB;
                        i5 = i7;
                    }
                } else {
                    i5 = i3;
                    wVar = null;
                }
                sdk.pendo.io.n7.d dVar2 = wVar instanceof sdk.pendo.io.n7.d ? (sdk.pendo.io.n7.d) wVar : null;
                if (!j.a(view) || z3) {
                    wVar2 = wVar;
                    view2 = view;
                    privacyAction2 = privacyAction;
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    wVar2 = wVar;
                    view2 = view;
                    int i8 = i;
                    PrivacyAction privacyAction3 = privacyAction;
                    listEmptyList = cVar.c().a(view2, privacyFacade2, i8, false, privacyAction3);
                    i = i8;
                    privacyAction2 = privacyAction3;
                    cVar.a(rootXOffset, rootYOffset);
                }
                if (!listEmptyList.isEmpty()) {
                    int iA2 = cVar.a(listEmptyList, i5);
                    cVar.a(listEmptyList, dVar2, parentSRNode, result);
                    i5 = iA2;
                }
                if (dVar2 == 0) {
                    dVar = wVar2 == null ? parentSRNode : null;
                } else {
                    dVar = dVar2;
                }
                if (!(view2 instanceof ViewGroup) || ((dVar2 == 0 && wVar2 != null) || z4)) {
                    arrayDeque = arrayDeque2;
                } else {
                    arrayDeque = arrayDeque2;
                    cVar.a(arrayDeque, (ViewGroup) view2, i, dVar, privacyAction2, z3 ? i2 + 1 : 0);
                }
                cVar2 = this;
                privacyFacade2 = privacyFacade;
                arrayDeque2 = arrayDeque;
                i4 = iMax;
            }
        }
        return TuplesKt.to(Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public int a(int currentZIndex, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof AppBarLayout ? true : view instanceof BottomNavigationView) {
            return currentZIndex + 1;
        }
        if (view instanceof FloatingActionButton) {
            return currentZIndex + 2;
        }
        return view instanceof NavigationView ? currentZIndex + 3 : currentZIndex;
    }

    private final void a(View view, boolean isBlocked, PrivacyAction inheritedAction, boolean isMediaSurface, s resolvedPrivacy, int rootXOffset, int rootYOffset) {
        boolean z = false;
        boolean z2 = isBlocked && inheritedAction != PrivacyAction.BLOCK;
        if (!isBlocked && isMediaSurface && resolvedPrivacy != null && resolvedPrivacy.d()) {
            z = true;
        }
        if (z2 || z) {
            a(view, rootXOffset, rootYOffset);
        }
    }

    private final void a(int rootXOffset, int rootYOffset) {
        List<Rect> listA = c().a();
        if (listA.isEmpty()) {
            return;
        }
        for (Rect rect : listA) {
            ArrayList<Rect> arrayList = this.scanBlockedBounds;
            if (rootXOffset != 0 || rootYOffset != 0) {
                rect = new Rect(rect.left + rootXOffset, rect.top + rootYOffset, rect.right + rootXOffset, rect.bottom + rootYOffset);
            }
            arrayList.add(rect);
        }
    }

    private final float a(g1.a root) {
        WindowManager.LayoutParams layoutParamsA = root.a();
        if (layoutParamsA != null && (layoutParamsA.flags & 2) == 2) {
            return RangesKt.coerceIn(layoutParamsA.dimAmount, 0.0f, 1.0f);
        }
        return 0.0f;
    }

    private final Rect a(View rootView) {
        int[] iArr = new int[2];
        rootView.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], rootView.getWidth() + i, iArr[1] + rootView.getHeight());
    }

    private final int a(w node) {
        int id = node.getId();
        if (node instanceof sdk.pendo.io.n7.d) {
            Iterator<w> it = ((sdk.pendo.io.n7.d) node).h().iterator();
            while (it.hasNext()) {
                id = Math.max(id, a(it.next()));
            }
        }
        return id;
    }

    private final void a(View view, sdk.pendo.io.n7.d parentSRNode, sdk.pendo.io.v7.f result, int nodeId, int zIndex, Rect rootViewBounds) {
        if (view instanceof NavigationView) {
            sdk.pendo.io.d7.d dVar = sdk.pendo.io.d7.d.a;
            NavigationView navigationView = (NavigationView) view;
            ViewParent parent = navigationView.getParent();
            int iA = dVar.a(parent instanceof DrawerLayout ? (DrawerLayout) parent : null);
            ViewParent parent2 = navigationView.getParent();
            result.a(sdk.pendo.io.i7.a.a.a(nodeId, zIndex, rootViewBounds.right, rootViewBounds.bottom, (16 & 16) != 0 ? -16777216 : iA, (16 & 32) != 0 ? 0.5f : dVar.b(parent2 instanceof DrawerLayout ? (DrawerLayout) parent2 : null), (16 & 64) != 0 ? 0 : 0, (16 & 128) != 0 ? 0 : 0), parentSRNode);
        }
    }

    public final boolean a(View view, Rect screenBounds) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(screenBounds, "screenBounds");
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return true;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        return !Rect.intersects(screenBounds, new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight()));
    }

    private final void a(w node, View view, int rootXOffset, int rootYOffset) {
        Rect rectA = n.a.a(view);
        if (rootXOffset != 0) {
            rectA.left += rootXOffset;
        }
        if (rootYOffset != 0) {
            rectA.top += rootYOffset;
        }
        node.a(rectA);
    }

    private final void a(ArrayDeque<b> stack, ViewGroup view, int zIndex, sdk.pendo.io.n7.d parent, PrivacyAction inheritedAction, int childBlockDepth) {
        int childCount = view.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                return;
            }
            View childAt = view.getChildAt(childCount);
            Intrinsics.checkNotNull(childAt);
            stack.add(new b(childAt, a(zIndex, childAt), parent, inheritedAction, childBlockDepth));
        }
    }

    private final int a(List<? extends w> composeSRNodes, int startId) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int lastIndex = CollectionsKt.getLastIndex(composeSRNodes); -1 < lastIndex; lastIndex--) {
            arrayDeque.addLast(composeSRNodes.get(lastIndex));
        }
        while (!arrayDeque.isEmpty()) {
            w wVar = (w) arrayDeque.removeLast();
            startId++;
            wVar.d(startId);
            if (wVar instanceof sdk.pendo.io.n7.d) {
                List<w> listH = ((sdk.pendo.io.n7.d) wVar).h();
                for (int lastIndex2 = CollectionsKt.getLastIndex(listH); -1 < lastIndex2; lastIndex2--) {
                    arrayDeque.addLast(listH.get(lastIndex2));
                }
            }
        }
        return startId;
    }

    @Override // sdk.pendo.io.v7.h
    public List<w> a(List<? extends g1.a> roots, m privacyConfigFacade, v displayData, sdk.pendo.io.z6.e displayLayout) {
        Intrinsics.checkNotNullParameter(roots, "roots");
        Intrinsics.checkNotNullParameter(privacyConfigFacade, "privacyConfigFacade");
        Intrinsics.checkNotNullParameter(displayData, "displayData");
        Intrinsics.checkNotNullParameter(displayLayout, "displayLayout");
        return b(roots, privacyConfigFacade, displayData, displayLayout);
    }

    @Override // sdk.pendo.io.v7.h
    public List<w> a(List<? extends g1.a> roots, t privacyConfig, v displayData, sdk.pendo.io.z6.e displayLayout) {
        Intrinsics.checkNotNullParameter(roots, "roots");
        Intrinsics.checkNotNullParameter(privacyConfig, "privacyConfig");
        Intrinsics.checkNotNullParameter(displayData, "displayData");
        Intrinsics.checkNotNullParameter(displayLayout, "displayLayout");
        return b(roots, new m(new d0(), privacyConfig), displayData, displayLayout);
    }

    private final Pair<Integer, Integer> a(g1.a rootData, View root, m privacyConfig, sdk.pendo.io.v7.f result, int currentZIndex, int currentNodeId, int rootXOffset, int rootYOffset) {
        ViewGroup viewGroup;
        if (b(rootData) && j.a(root)) {
            return (root.getVisibility() != 0 || root.getAlpha() <= 0.0f) ? TuplesKt.to(Integer.valueOf(currentZIndex), Integer.valueOf(currentNodeId)) : a(root, privacyConfig, result, currentZIndex, currentNodeId, rootXOffset, rootYOffset);
        }
        return b((c(rootData) || (viewGroup = (ViewGroup) root.findViewById(R.id.content)) == null) ? root : viewGroup, privacyConfig, result, currentZIndex, currentNodeId, rootXOffset, rootYOffset);
    }
}
