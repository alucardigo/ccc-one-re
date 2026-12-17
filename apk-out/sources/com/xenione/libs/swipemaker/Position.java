package com.xenione.libs.swipemaker;

/* JADX INFO: loaded from: classes9.dex */
public class Position {
    public Anchors anchors;
    public int currX;
    public float global;
    public float relative;
    public int section;

    public void updatePosition(int i) {
        if (this.currX == i) {
            return;
        }
        updateSection(i);
        this.currX = i;
        this.relative = relative(i);
        this.global = global(i);
    }

    private void decSection() {
        int i = this.section;
        if (i == 0) {
            return;
        }
        this.section = i - 1;
    }

    private void incSection() {
        if (this.section == this.anchors.size() - 1) {
            return;
        }
        this.section++;
    }

    private boolean moveToLeft(int i) {
        return this.currX > i;
    }

    private void updateSection(int i) {
        if (moveToLeft(i) && i <= this.anchors.anchorFor(this.section)) {
            decSection();
        } else if (i > this.anchors.anchorFor(this.section + 1)) {
            incSection();
        }
    }

    public float global(int i) {
        return this.anchors.distance(i);
    }

    public float relative(int i) {
        return this.anchors.distance(this.section, i);
    }

    public int closeTo(int i) {
        return this.anchors.closeTo(this.section, i);
    }

    public int cropInLimits(int i) {
        return this.anchors.cropInLimits(i);
    }
}
