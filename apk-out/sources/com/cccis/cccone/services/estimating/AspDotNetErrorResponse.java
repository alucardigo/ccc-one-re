package com.cccis.cccone.services.estimating;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0011\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/services/estimating/AspDotNetErrorResponse;", "", "type", "", LinkHeader.Parameters.Title, NotificationCompat.CATEGORY_STATUS, "", "errors", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Map;)V", "getType", "()Ljava/lang/String;", "getTitle", "getStatus", "()I", "getErrors", "()Ljava/util/Map;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AspDotNetErrorResponse {
    public static final int $stable = 8;

    @SerializedName(alternate = {"errors"}, value = "Errors")
    private final Map<String, String[]> errors;

    @SerializedName(alternate = {NotificationCompat.CATEGORY_STATUS}, value = "Status")
    private final int status;

    @SerializedName(alternate = {LinkHeader.Parameters.Title}, value = "Title")
    private final String title;

    @SerializedName(alternate = {"type"}, value = "Type")
    private final String type;

    public AspDotNetErrorResponse(String type, String title, int i, Map<String, String[]> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.type = type;
        this.title = title;
        this.status = i;
        this.errors = map;
    }

    public final String getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getStatus() {
        return this.status;
    }

    public final Map<String, String[]> getErrors() {
        return this.errors;
    }
}
