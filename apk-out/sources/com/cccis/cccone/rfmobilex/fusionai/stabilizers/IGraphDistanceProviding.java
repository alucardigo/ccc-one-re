package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: IGraphDistanceProviding.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/IGraphDistanceProviding;", "", "contains", "", "panel", "", "distance", "", "from", TypedValues.TransitionType.S_TO, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IGraphDistanceProviding {
    boolean contains(String panel);

    Integer distance(String from, String to);
}
