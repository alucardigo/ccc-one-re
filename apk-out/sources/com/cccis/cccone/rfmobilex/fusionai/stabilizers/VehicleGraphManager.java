package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: VehicleGraphManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0007\u001a\u001b\u001c\u001d\u001e\u001f B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00072\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0006\u0010\u0013\u001a\u00020\u0003J\u001f\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u0018J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\bR \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006!"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;", "graphJson", "", "<init>", "(Ljava/lang/String;)V", "adjacency", "", "", "nodeCount", "", "getNodeCount", "()I", "edgeCount", "getEdgeCount", "loadGraph", "json", "contains", "", "panel", "neighbors", "distance", "from", TypedValues.TransitionType.S_TO, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "anomalousPanels", "VehicleGraph", "Graphml", "Key", "Graph", "Node", "Edge", "Data", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleGraphManager implements IGraphDistanceProviding {
    private final Map<String, Set<String>> adjacency;

    /* JADX WARN: Multi-variable type inference failed */
    public VehicleGraphManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VehicleGraphManager.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$VehicleGraph;", "", "graphml", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graphml;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graphml;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graphml;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGraphml", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graphml;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    static final /* data */ class VehicleGraph {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Graphml graphml;

        public static /* synthetic */ VehicleGraph copy$default(VehicleGraph vehicleGraph, Graphml graphml, int i, Object obj) {
            if ((i & 1) != 0) {
                graphml = vehicleGraph.graphml;
            }
            return vehicleGraph.copy(graphml);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Graphml getGraphml() {
            return this.graphml;
        }

        public final VehicleGraph copy(Graphml graphml) {
            Intrinsics.checkNotNullParameter(graphml, "graphml");
            return new VehicleGraph(graphml);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VehicleGraph) && Intrinsics.areEqual(this.graphml, ((VehicleGraph) other).graphml);
        }

        public int hashCode() {
            return this.graphml.hashCode();
        }

        public String toString() {
            return "VehicleGraph(graphml=" + this.graphml + ")";
        }

        /* JADX INFO: compiled from: VehicleGraphManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$VehicleGraph$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$VehicleGraph;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<VehicleGraph> serializer() {
                return VehicleGraphManager$VehicleGraph$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ VehicleGraph(int i, Graphml graphml, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, VehicleGraphManager$VehicleGraph$$serializer.INSTANCE.getDescriptor());
            }
            this.graphml = graphml;
        }

        public VehicleGraph(Graphml graphml) {
            Intrinsics.checkNotNullParameter(graphml, "graphml");
            this.graphml = graphml;
        }

        public final Graphml getGraphml() {
            return this.graphml;
        }
    }

    public VehicleGraphManager(String graphJson) {
        Intrinsics.checkNotNullParameter(graphJson, "graphJson");
        this.adjacency = loadGraph(graphJson);
    }

    public /* synthetic */ VehicleGraphManager(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? VehicleGraphDataKt.VEHICLE_GRAPH_JSON : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VehicleGraphManager.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 12\u00020\u0001:\u000201B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020\rHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u00062"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graphml;", "", "key", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Key;", "graph", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graph;", "xmlns", "", "xmlnsXsi", "xsiSchemaLocation", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Key;Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graph;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Key;Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graph;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKey", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Key;", "getGraph", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graph;", "getXmlns$annotations", "()V", "getXmlns", "()Ljava/lang/String;", "getXmlnsXsi$annotations", "getXmlnsXsi", "getXsiSchemaLocation$annotations", "getXsiSchemaLocation", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    static final /* data */ class Graphml {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Graph graph;
        private final Key key;
        private final String xmlns;
        private final String xmlnsXsi;
        private final String xsiSchemaLocation;

        public static /* synthetic */ Graphml copy$default(Graphml graphml, Key key, Graph graph, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                key = graphml.key;
            }
            if ((i & 2) != 0) {
                graph = graphml.graph;
            }
            if ((i & 4) != 0) {
                str = graphml.xmlns;
            }
            if ((i & 8) != 0) {
                str2 = graphml.xmlnsXsi;
            }
            if ((i & 16) != 0) {
                str3 = graphml.xsiSchemaLocation;
            }
            String str4 = str3;
            String str5 = str;
            return graphml.copy(key, graph, str5, str2, str4);
        }

        @SerialName("_xmlns")
        public static /* synthetic */ void getXmlns$annotations() {
        }

        @SerialName("_xmlns:xsi")
        public static /* synthetic */ void getXmlnsXsi$annotations() {
        }

        @SerialName("_xsi:schemaLocation")
        public static /* synthetic */ void getXsiSchemaLocation$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Key getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Graph getGraph() {
            return this.graph;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getXmlns() {
            return this.xmlns;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getXmlnsXsi() {
            return this.xmlnsXsi;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getXsiSchemaLocation() {
            return this.xsiSchemaLocation;
        }

        public final Graphml copy(Key key, Graph graph, String xmlns, String xmlnsXsi, String xsiSchemaLocation) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(graph, "graph");
            Intrinsics.checkNotNullParameter(xmlns, "xmlns");
            Intrinsics.checkNotNullParameter(xmlnsXsi, "xmlnsXsi");
            Intrinsics.checkNotNullParameter(xsiSchemaLocation, "xsiSchemaLocation");
            return new Graphml(key, graph, xmlns, xmlnsXsi, xsiSchemaLocation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Graphml)) {
                return false;
            }
            Graphml graphml = (Graphml) other;
            return Intrinsics.areEqual(this.key, graphml.key) && Intrinsics.areEqual(this.graph, graphml.graph) && Intrinsics.areEqual(this.xmlns, graphml.xmlns) && Intrinsics.areEqual(this.xmlnsXsi, graphml.xmlnsXsi) && Intrinsics.areEqual(this.xsiSchemaLocation, graphml.xsiSchemaLocation);
        }

        public int hashCode() {
            return (((((((this.key.hashCode() * 31) + this.graph.hashCode()) * 31) + this.xmlns.hashCode()) * 31) + this.xmlnsXsi.hashCode()) * 31) + this.xsiSchemaLocation.hashCode();
        }

        public String toString() {
            return "Graphml(key=" + this.key + ", graph=" + this.graph + ", xmlns=" + this.xmlns + ", xmlnsXsi=" + this.xmlnsXsi + ", xsiSchemaLocation=" + this.xsiSchemaLocation + ")";
        }

        /* JADX INFO: compiled from: VehicleGraphManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graphml$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graphml;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Graphml> serializer() {
                return VehicleGraphManager$Graphml$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Graphml(int i, Key key, Graph graph, String str, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (i & 31)) {
                PluginExceptionsKt.throwMissingFieldException(i, 31, VehicleGraphManager$Graphml$$serializer.INSTANCE.getDescriptor());
            }
            this.key = key;
            this.graph = graph;
            this.xmlns = str;
            this.xmlnsXsi = str2;
            this.xsiSchemaLocation = str3;
        }

        public Graphml(Key key, Graph graph, String xmlns, String xmlnsXsi, String xsiSchemaLocation) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(graph, "graph");
            Intrinsics.checkNotNullParameter(xmlns, "xmlns");
            Intrinsics.checkNotNullParameter(xmlnsXsi, "xmlnsXsi");
            Intrinsics.checkNotNullParameter(xsiSchemaLocation, "xsiSchemaLocation");
            this.key = key;
            this.graph = graph;
            this.xmlns = xmlns;
            this.xmlnsXsi = xmlnsXsi;
            this.xsiSchemaLocation = xsiSchemaLocation;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$fusionai(Graphml self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, VehicleGraphManager$Key$$serializer.INSTANCE, self.key);
            output.encodeSerializableElement(serialDesc, 1, VehicleGraphManager$Graph$$serializer.INSTANCE, self.graph);
            output.encodeStringElement(serialDesc, 2, self.xmlns);
            output.encodeStringElement(serialDesc, 3, self.xmlnsXsi);
            output.encodeStringElement(serialDesc, 4, self.xsiSchemaLocation);
        }

        public final Key getKey() {
            return this.key;
        }

        public final Graph getGraph() {
            return this.graph;
        }

        public final String getXmlns() {
            return this.xmlns;
        }

        public final String getXmlnsXsi() {
            return this.xmlnsXsi;
        }

        public final String getXsiSchemaLocation() {
            return this.xsiSchemaLocation;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VehicleGraphManager.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 +2\u00020\u0001:\u0002*+B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\nHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0017\u0010\u0011¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Key;", "", "id", "", "forField", "attrName", "attrType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getForField$annotations", "getForField", "getAttrName$annotations", "getAttrName", "getAttrType$annotations", "getAttrType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    static final /* data */ class Key {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String attrName;
        private final String attrType;
        private final String forField;
        private final String id;

        public static /* synthetic */ Key copy$default(Key key, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = key.id;
            }
            if ((i & 2) != 0) {
                str2 = key.forField;
            }
            if ((i & 4) != 0) {
                str3 = key.attrName;
            }
            if ((i & 8) != 0) {
                str4 = key.attrType;
            }
            return key.copy(str, str2, str3, str4);
        }

        @SerialName("_attr.name")
        public static /* synthetic */ void getAttrName$annotations() {
        }

        @SerialName("_attr.type")
        public static /* synthetic */ void getAttrType$annotations() {
        }

        @SerialName("_for")
        public static /* synthetic */ void getForField$annotations() {
        }

        @SerialName("_id")
        public static /* synthetic */ void getId$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getForField() {
            return this.forField;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAttrName() {
            return this.attrName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAttrType() {
            return this.attrType;
        }

        public final Key copy(String id, String forField, String attrName, String attrType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(forField, "forField");
            Intrinsics.checkNotNullParameter(attrName, "attrName");
            Intrinsics.checkNotNullParameter(attrType, "attrType");
            return new Key(id, forField, attrName, attrType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return Intrinsics.areEqual(this.id, key.id) && Intrinsics.areEqual(this.forField, key.forField) && Intrinsics.areEqual(this.attrName, key.attrName) && Intrinsics.areEqual(this.attrType, key.attrType);
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + this.forField.hashCode()) * 31) + this.attrName.hashCode()) * 31) + this.attrType.hashCode();
        }

        public String toString() {
            return "Key(id=" + this.id + ", forField=" + this.forField + ", attrName=" + this.attrName + ", attrType=" + this.attrType + ")";
        }

        /* JADX INFO: compiled from: VehicleGraphManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Key$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Key;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Key> serializer() {
                return VehicleGraphManager$Key$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Key(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
            if (15 != (i & 15)) {
                PluginExceptionsKt.throwMissingFieldException(i, 15, VehicleGraphManager$Key$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
            this.forField = str2;
            this.attrName = str3;
            this.attrType = str4;
        }

        public Key(String id, String forField, String attrName, String attrType) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(forField, "forField");
            Intrinsics.checkNotNullParameter(attrName, "attrName");
            Intrinsics.checkNotNullParameter(attrType, "attrType");
            this.id = id;
            this.forField = forField;
            this.attrName = attrName;
            this.attrType = attrType;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$fusionai(Key self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.id);
            output.encodeStringElement(serialDesc, 1, self.forField);
            output.encodeStringElement(serialDesc, 2, self.attrName);
            output.encodeStringElement(serialDesc, 3, self.attrType);
        }

        public final String getId() {
            return this.id;
        }

        public final String getForField() {
            return this.forField;
        }

        public final String getAttrName() {
            return this.attrName;
        }

        public final String getAttrType() {
            return this.attrType;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VehicleGraphManager.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 )2\u00020\u0001:\u0002()B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBE\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\bHÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graph;", "", "node", "", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Node;", "edge", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Edge;", "edgedefault", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNode", "()Ljava/util/List;", "getEdge", "getEdgedefault$annotations", "()V", "getEdgedefault", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    static final /* data */ class Graph {
        private final List<Edge> edge;
        private final String edgedefault;
        private final List<Node> node;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.stabilizers.VehicleGraphManager$Graph$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehicleGraphManager.Graph._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.stabilizers.VehicleGraphManager$Graph$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VehicleGraphManager.Graph._childSerializers$_anonymous_$0();
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(VehicleGraphManager$Node$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(VehicleGraphManager$Edge$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Graph copy$default(Graph graph, List list, List list2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = graph.node;
            }
            if ((i & 2) != 0) {
                list2 = graph.edge;
            }
            if ((i & 4) != 0) {
                str = graph.edgedefault;
            }
            return graph.copy(list, list2, str);
        }

        @SerialName("_edgedefault")
        public static /* synthetic */ void getEdgedefault$annotations() {
        }

        public final List<Node> component1() {
            return this.node;
        }

        public final List<Edge> component2() {
            return this.edge;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEdgedefault() {
            return this.edgedefault;
        }

        public final Graph copy(List<Node> node, List<Edge> edge, String edgedefault) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(edge, "edge");
            Intrinsics.checkNotNullParameter(edgedefault, "edgedefault");
            return new Graph(node, edge, edgedefault);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Graph)) {
                return false;
            }
            Graph graph = (Graph) other;
            return Intrinsics.areEqual(this.node, graph.node) && Intrinsics.areEqual(this.edge, graph.edge) && Intrinsics.areEqual(this.edgedefault, graph.edgedefault);
        }

        public int hashCode() {
            return (((this.node.hashCode() * 31) + this.edge.hashCode()) * 31) + this.edgedefault.hashCode();
        }

        public String toString() {
            return "Graph(node=" + this.node + ", edge=" + this.edge + ", edgedefault=" + this.edgedefault + ")";
        }

        /* JADX INFO: compiled from: VehicleGraphManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graph$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Graph;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Graph> serializer() {
                return VehicleGraphManager$Graph$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Graph(int i, List list, List list2, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, VehicleGraphManager$Graph$$serializer.INSTANCE.getDescriptor());
            }
            this.node = list;
            this.edge = list2;
            this.edgedefault = str;
        }

        public Graph(List<Node> node, List<Edge> edge, String edgedefault) {
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(edge, "edge");
            Intrinsics.checkNotNullParameter(edgedefault, "edgedefault");
            this.node = node;
            this.edge = edge;
            this.edgedefault = edgedefault;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$fusionai(Graph self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.node);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.edge);
            output.encodeStringElement(serialDesc, 2, self.edgedefault);
        }

        public final List<Node> getNode() {
            return this.node;
        }

        public final List<Edge> getEdge() {
            return this.edge;
        }

        public final String getEdgedefault() {
            return this.edgedefault;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VehicleGraphManager.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0001¢\u0006\u0002\b\u001dR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Node;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    static final /* data */ class Node {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String id;

        public static /* synthetic */ Node copy$default(Node node, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = node.id;
            }
            return node.copy(str);
        }

        @SerialName("_id")
        public static /* synthetic */ void getId$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Node copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Node(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Node) && Intrinsics.areEqual(this.id, ((Node) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Node(id=" + this.id + ")";
        }

        /* JADX INFO: compiled from: VehicleGraphManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Node$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Node;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Node> serializer() {
                return VehicleGraphManager$Node$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Node(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, VehicleGraphManager$Node$$serializer.INSTANCE.getDescriptor());
            }
            this.id = str;
        }

        public Node(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VehicleGraphManager.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 (2\u00020\u0001:\u0002'(B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Edge;", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Data;", "source", "", TypedValues.AttributesType.S_TARGET, "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Data;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Data;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Data;", "getSource$annotations", "()V", "getSource", "()Ljava/lang/String;", "getTarget$annotations", "getTarget", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    static final /* data */ class Edge {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Data data;
        private final String source;
        private final String target;

        public static /* synthetic */ Edge copy$default(Edge edge, Data data, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                data = edge.data;
            }
            if ((i & 2) != 0) {
                str = edge.source;
            }
            if ((i & 4) != 0) {
                str2 = edge.target;
            }
            return edge.copy(data, str, str2);
        }

        @SerialName("_source")
        public static /* synthetic */ void getSource$annotations() {
        }

        @SerialName("_target")
        public static /* synthetic */ void getTarget$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Data getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTarget() {
            return this.target;
        }

        public final Edge copy(Data data, String source, String target) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(target, "target");
            return new Edge(data, source, target);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Edge)) {
                return false;
            }
            Edge edge = (Edge) other;
            return Intrinsics.areEqual(this.data, edge.data) && Intrinsics.areEqual(this.source, edge.source) && Intrinsics.areEqual(this.target, edge.target);
        }

        public int hashCode() {
            return (((this.data.hashCode() * 31) + this.source.hashCode()) * 31) + this.target.hashCode();
        }

        public String toString() {
            return "Edge(data=" + this.data + ", source=" + this.source + ", target=" + this.target + ")";
        }

        /* JADX INFO: compiled from: VehicleGraphManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Edge$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Edge;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Edge> serializer() {
                return VehicleGraphManager$Edge$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Edge(int i, Data data, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, VehicleGraphManager$Edge$$serializer.INSTANCE.getDescriptor());
            }
            this.data = data;
            this.source = str;
            this.target = str2;
        }

        public Edge(Data data, String source, String target) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(target, "target");
            this.data = data;
            this.source = source;
            this.target = target;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$fusionai(Edge self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeSerializableElement(serialDesc, 0, VehicleGraphManager$Data$$serializer.INSTANCE, self.data);
            output.encodeStringElement(serialDesc, 1, self.source);
            output.encodeStringElement(serialDesc, 2, self.target);
        }

        public final Data getData() {
            return this.data;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getTarget() {
            return this.target;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VehicleGraphManager.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Data;", "", "key", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKey$annotations", "()V", "getKey", "()Ljava/lang/String;", "getText$annotations", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    static final /* data */ class Data {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String key;
        private final String text;

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = data.key;
            }
            if ((i & 2) != 0) {
                str2 = data.text;
            }
            return data.copy(str, str2);
        }

        @SerialName("_key")
        public static /* synthetic */ void getKey$annotations() {
        }

        @SerialName("__text")
        public static /* synthetic */ void getText$annotations() {
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Data copy(String key, String text) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Data(key, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(this.key, data.key) && Intrinsics.areEqual(this.text, data.text);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Data(key=" + this.key + ", text=" + this.text + ")";
        }

        /* JADX INFO: compiled from: VehicleGraphManager.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Data$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/VehicleGraphManager$Data;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Data> serializer() {
                return VehicleGraphManager$Data$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Data(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, VehicleGraphManager$Data$$serializer.INSTANCE.getDescriptor());
            }
            this.key = str;
            this.text = str2;
        }

        public Data(String key, String text) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(text, "text");
            this.key = key;
            this.text = text;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$fusionai(Data self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.key);
            output.encodeStringElement(serialDesc, 1, self.text);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getText() {
            return this.text;
        }
    }

    public final int getNodeCount() {
        return this.adjacency.size();
    }

    public final int getEdgeCount() {
        Iterator<T> it = this.adjacency.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((Set) it.next()).size();
        }
        return size / 2;
    }

    private final Map<String, Set<String>> loadGraph(String json) {
        Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.stabilizers.VehicleGraphManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VehicleGraphManager.loadGraph$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        jsonJson$default.getSerializersModule();
        VehicleGraph vehicleGraph = (VehicleGraph) jsonJson$default.decodeFromString(VehicleGraph.INSTANCE.serializer(), json);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = vehicleGraph.getGraphml().getGraph().getNode().iterator();
        while (it.hasNext()) {
            String id = ((Node) it.next()).getId();
            if (linkedHashMap.get(id) == null) {
                linkedHashMap.put(id, new LinkedHashSet());
            }
        }
        for (Edge edge : vehicleGraph.getGraphml().getGraph().getEdge()) {
            String source = edge.getSource();
            Object obj = linkedHashMap.get(source);
            if (obj == null) {
                obj = (Set) new LinkedHashSet();
                linkedHashMap.put(source, obj);
            }
            ((Set) obj).add(edge.getTarget());
            String target = edge.getTarget();
            Object obj2 = linkedHashMap.get(target);
            if (obj2 == null) {
                obj2 = (Set) new LinkedHashSet();
                linkedHashMap.put(target, obj2);
            }
            ((Set) obj2).add(edge.getSource());
        }
        return linkedHashMap;
    }

    static final Unit loadGraph$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.IGraphDistanceProviding
    public boolean contains(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        return this.adjacency.containsKey(panel);
    }

    public final Set<String> neighbors(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Set<String> set = this.adjacency.get(panel);
        return set == null ? SetsKt.emptySet() : set;
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.stabilizers.IGraphDistanceProviding
    public Integer distance(String from, String to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (contains(from) && contains(to)) {
            if (Intrinsics.areEqual(from, to)) {
                return 0;
            }
            Set setMutableSetOf = SetsKt.mutableSetOf(from);
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(TuplesKt.to(from, 0));
            while (!arrayDeque.isEmpty()) {
                Pair pair = (Pair) arrayDeque.removeFirst();
                String str = (String) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                Set<String> setEmptySet = this.adjacency.get(str);
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                for (String str2 : setEmptySet) {
                    if (Intrinsics.areEqual(str2, to)) {
                        return Integer.valueOf(iIntValue + 1);
                    }
                    if (setMutableSetOf.add(str2)) {
                        arrayDeque.add(TuplesKt.to(str2, Integer.valueOf(iIntValue + 1)));
                    }
                }
            }
        }
        return null;
    }

    public final Set<String> anomalousPanels() {
        Object obj;
        if (this.adjacency.isEmpty()) {
            return SetsKt.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        Set mutableSet = CollectionsKt.toMutableSet(this.adjacency.keySet());
        while (!mutableSet.isEmpty()) {
            String str = (String) CollectionsKt.first(mutableSet);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(str);
            linkedHashSet.add(str);
            while (!arrayDeque.isEmpty()) {
                Set<String> setEmptySet = this.adjacency.get((String) arrayDeque.removeFirst());
                if (setEmptySet == null) {
                    setEmptySet = SetsKt.emptySet();
                }
                for (String str2 : setEmptySet) {
                    if (linkedHashSet.add(str2)) {
                        arrayDeque.add(str2);
                    }
                }
            }
            mutableSet.removeAll(linkedHashSet);
            arrayList.add(linkedHashSet);
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int size = ((Set) next).size();
                do {
                    Object next2 = it.next();
                    int size2 = ((Set) next2).size();
                    if (size < size2) {
                        next = next2;
                        size = size2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Set set = (Set) obj;
        if (set == null) {
            return SetsKt.emptySet();
        }
        Set<String> setKeySet = this.adjacency.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setKeySet) {
            if (!set.contains((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        return CollectionsKt.toSet(arrayList2);
    }
}
