package com.cccis.cccone.views.home.home_main.ccc_news;

import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.google.android.gms.common.internal.ImagesContract;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: compiled from: CCCNewsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/ccc_news/CCCNewsViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "<init>", "()V", ImagesContract.URL, "", "getUrl", "()Ljava/lang/String;", "text", "getText", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCNewsViewModel extends TileViewModel {
    public static final int $stable = 8;
    private final String url = "https://www.cccis.com/news-and-insights/";
    private final String text = "Tap here to get news from CCC";

    @Inject
    public CCCNewsViewModel() {
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getText() {
        return this.text;
    }
}
