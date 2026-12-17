package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import com.cccis.cccone.constants.Strings;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationStabilizer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001 B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J:\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ+\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationStabilizer;", "", "graph", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;", "config", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/TemporalValidatorConfig;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/TemporalValidatorConfig;)V", "anchorLocation", "", "anchorPanels", "", "anchorSide", "heldFrames", "", "zoomHeldFrames", "reset", "", "step", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationStabilizer$Output;", FirebaseAnalytics.Param.LOCATION, "confidence", "", "panels", "", "lateralBelief", "isVeryZoomed", "", "frameDistance", "a", "b", "(Ljava/util/Set;Ljava/util/Set;)Ljava/lang/Integer;", "Output", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LocationStabilizer {
    private String anchorLocation;
    private Set<String> anchorPanels;
    private String anchorSide;
    private final TemporalValidatorConfig config;
    private final IGraphDistanceProviding graph;
    private int heldFrames;
    private int zoomHeldFrames;

    public LocationStabilizer(IGraphDistanceProviding graph, TemporalValidatorConfig config) {
        Intrinsics.checkNotNullParameter(graph, "graph");
        Intrinsics.checkNotNullParameter(config, "config");
        this.graph = graph;
        this.config = config;
        this.anchorPanels = SetsKt.emptySet();
    }

    public /* synthetic */ LocationStabilizer(IGraphDistanceProviding iGraphDistanceProviding, TemporalValidatorConfig temporalValidatorConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iGraphDistanceProviding, (i & 2) != 0 ? new TemporalValidatorConfig(0.0f, 0, 0, 0, 0, 31, null) : temporalValidatorConfig);
    }

    /* JADX INFO: compiled from: LocationStabilizer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationStabilizer$Output;", "", FirebaseAnalytics.Param.LOCATION, "", "wasHeld", "", "reason", "coarseSide", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "getWasHeld", "()Z", "getReason", "getCoarseSide", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Output {
        private final String coarseSide;
        private final String location;
        private final String reason;
        private final boolean wasHeld;

        public static /* synthetic */ Output copy$default(Output output, String str, boolean z, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = output.location;
            }
            if ((i & 2) != 0) {
                z = output.wasHeld;
            }
            if ((i & 4) != 0) {
                str2 = output.reason;
            }
            if ((i & 8) != 0) {
                str3 = output.coarseSide;
            }
            return output.copy(str, z, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getWasHeld() {
            return this.wasHeld;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCoarseSide() {
            return this.coarseSide;
        }

        public final Output copy(String location, boolean wasHeld, String reason, String coarseSide) {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Output(location, wasHeld, reason, coarseSide);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Output)) {
                return false;
            }
            Output output = (Output) other;
            return Intrinsics.areEqual(this.location, output.location) && this.wasHeld == output.wasHeld && Intrinsics.areEqual(this.reason, output.reason) && Intrinsics.areEqual(this.coarseSide, output.coarseSide);
        }

        public int hashCode() {
            int iHashCode = ((((this.location.hashCode() * 31) + Boolean.hashCode(this.wasHeld)) * 31) + this.reason.hashCode()) * 31;
            String str = this.coarseSide;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Output(location=" + this.location + ", wasHeld=" + this.wasHeld + ", reason=" + this.reason + ", coarseSide=" + this.coarseSide + ")";
        }

        public Output(String location, boolean z, String reason, String str) {
            Intrinsics.checkNotNullParameter(location, "location");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.location = location;
            this.wasHeld = z;
            this.reason = reason;
            this.coarseSide = str;
        }

        public final String getLocation() {
            return this.location;
        }

        public final boolean getWasHeld() {
            return this.wasHeld;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getCoarseSide() {
            return this.coarseSide;
        }
    }

    public final void reset() {
        this.anchorLocation = null;
        this.anchorPanels = SetsKt.emptySet();
        this.anchorSide = null;
        this.heldFrames = 0;
        this.zoomHeldFrames = 0;
    }

    public static /* synthetic */ Output step$default(LocationStabilizer locationStabilizer, String str, float f, List list, String str2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i & 16) != 0) {
            z = false;
        }
        return locationStabilizer.step(str, f, list, str3, z);
    }

    public final Output step(String location, float confidence, List<String> panels, String lateralBelief, boolean isVeryZoomed) {
        boolean z;
        String str;
        Integer numFrameDistance;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(panels, "panels");
        ArrayList arrayList = new ArrayList();
        for (Object obj : panels) {
            if (this.graph.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set<String> set = CollectionsKt.toSet(arrayList);
        if (!Intrinsics.areEqual(location, Strings.UNKNOWN_STRING)) {
            this.anchorLocation = location;
            this.anchorPanels = set;
            this.anchorSide = LateralBeliefKt.panelLaterality(location);
            this.heldFrames = 0;
            this.zoomHeldFrames = 0;
            return new Output(location, false, "confident location", lateralBelief);
        }
        String str2 = this.anchorLocation;
        if (str2 == null) {
            return new Output(Strings.UNKNOWN_STRING, false, "no anchor", lateralBelief);
        }
        boolean z2 = set.isEmpty() && isVeryZoomed;
        if (!z2 ? this.heldFrames >= this.config.getHoldWindow() : this.zoomHeldFrames >= this.config.getZoomHoldCeiling()) {
            this.anchorLocation = null;
            return new Output(Strings.UNKNOWN_STRING, false, "hold window exhausted", lateralBelief);
        }
        boolean z3 = set.isEmpty() || this.anchorPanels.isEmpty() || ((numFrameDistance = frameDistance(this.anchorPanels, set)) != null && numFrameDistance.intValue() <= this.config.getMaxGraphDistance());
        String str3 = this.anchorSide;
        if (!z3 || str3 == null || lateralBelief == null || Intrinsics.areEqual(lateralBelief, str3)) {
            z = false;
        } else {
            z3 = false;
            z = true;
        }
        if (z3) {
            if (z2) {
                this.zoomHeldFrames++;
            } else {
                this.heldFrames++;
            }
            if (set.isEmpty()) {
                str = z2 ? "held (very_zoom, no panels)" : "held (no panels visible)";
            } else {
                str = "held (panels consistent)";
            }
            return new Output(str2, true, str, lateralBelief);
        }
        this.anchorLocation = null;
        return new Output(Strings.UNKNOWN_STRING, false, z ? "released (laterality contradiction)" : "released (panels moved)", lateralBelief);
    }

    private final Integer frameDistance(Set<String> a, Set<String> b) {
        if (!CollectionsKt.intersect(a, b).isEmpty()) {
            return 0;
        }
        Integer numValueOf = null;
        for (String str : a) {
            Iterator<String> it = b.iterator();
            while (it.hasNext()) {
                Integer numDistance = this.graph.distance(str, it.next());
                if (numDistance != null) {
                    numValueOf = numValueOf != null ? Integer.valueOf(Math.min(numValueOf.intValue(), numDistance.intValue())) : numDistance;
                }
            }
        }
        return numValueOf;
    }
}
