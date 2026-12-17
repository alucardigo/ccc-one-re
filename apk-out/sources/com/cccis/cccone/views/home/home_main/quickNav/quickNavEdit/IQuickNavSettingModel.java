package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import com.google.firebase.perf.util.Constants;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: QuickNavSettingModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0015\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u0018\u0010\u0017\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IQuickNavSettingModel;", "", "id", "", "getId", "()I", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "iconInfo", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IconInfo;", "getIconInfo", "()Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IconInfo;", "isNew", "", "()Z", "setNew", "(Z)V", "isFavorite", "setFavorite", Constants.ENABLE_DISABLE, "setEnabled", "isAvailable", "setAvailable", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IQuickNavSettingModel {
    IconInfo getIconInfo();

    int getId();

    String getTitle();

    boolean isAvailable();

    boolean isEnabled();

    boolean isFavorite();

    boolean isNew();

    void setAvailable(boolean z);

    void setEnabled(boolean z);

    void setFavorite(boolean z);

    void setNew(boolean z);
}
