package sdk.pendo.io.models;

import sdk.pendo.io.b0.c;
import sdk.pendo.io.w7.g0;

/* JADX INFO: loaded from: classes10.dex */
public class StepLocationModel {

    @c("featureLocationId")
    private String mFeatureLocationId;

    @c("featureSelector")
    private String mFeatureSelector;

    @c("gravity")
    private String mGravity;

    @c("pageLocationId")
    private String mPageLocationId;

    @c("pageSelector")
    private String mPageSelector;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            StepLocationModel stepLocationModel = (StepLocationModel) obj;
            if (g0.a(this.mPageSelector, stepLocationModel.mPageSelector) && g0.a(this.mFeatureSelector, stepLocationModel.mFeatureSelector) && g0.a(this.mFeatureLocationId, stepLocationModel.mFeatureLocationId) && g0.a(this.mPageLocationId, stepLocationModel.mPageLocationId) && g0.a(this.mGravity, stepLocationModel.mGravity)) {
                return true;
            }
        }
        return false;
    }

    public String getFeatureSelector() {
        return this.mFeatureSelector;
    }

    public String getGravity() {
        return this.mGravity;
    }

    public int hashCode() {
        return g0.a(this.mPageSelector, this.mFeatureSelector, this.mFeatureLocationId, this.mPageLocationId, this.mGravity);
    }

    public void setFeatureSelector(String str) {
        this.mFeatureSelector = str;
    }
}
