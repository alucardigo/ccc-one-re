package sdk.pendo.io.views.custom;

/* JADX INFO: loaded from: classes10.dex */
public interface IBackgroundRenderView extends PendoCustomView {
    String getImageBackgroundUrl();

    String getImageFillType();

    void renderBackground();

    void setImageBackgroundURL(String str);

    void setImageFillType(String str);
}
