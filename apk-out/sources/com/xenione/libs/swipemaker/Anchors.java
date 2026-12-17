package com.xenione.libs.swipemaker;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class Anchors {
    Anchor anchor;

    private float distance(int i, int i2, int i3) {
        return (i - i3) / (i2 - i3);
    }

    private static class Anchor {
        private Integer[] anchors;

        public Anchor(Integer[] numArr) {
            this.anchors = numArr;
        }

        public int next(int i) {
            return this.anchors[i + 1].intValue();
        }

        public int prev(int i) {
            return this.anchors[i - 1].intValue();
        }

        public int pos(int i) {
            return this.anchors[i].intValue();
        }

        public int size() {
            return this.anchors.length;
        }

        public int getSupLimit() {
            Integer[] numArr = this.anchors;
            return numArr[numArr.length - 1].intValue();
        }

        public int getInfLimit() {
            return this.anchors[0].intValue();
        }

        public static int distance(int i, int i2) {
            return Math.abs(i - i2);
        }
    }

    private Anchors(Anchor anchor) {
        this.anchor = anchor;
    }

    public static Anchors make(Integer[] numArr) {
        if (numArr.length < 2) {
            throw new IllegalArgumentException("Amount of anchor points provided to SwipeLayout have to be bigger than 2");
        }
        Arrays.sort(numArr);
        return new Anchors(new Anchor(numArr));
    }

    public int size() {
        return this.anchor.size();
    }

    public float distance(int i) {
        return distance(i, this.anchor.getSupLimit(), this.anchor.getInfLimit());
    }

    public float distance(int i, int i2) {
        return distance(i2, this.anchor.next(i), this.anchor.pos(i));
    }

    public int anchorFor(int i) {
        return this.anchor.pos(i);
    }

    public int closeTo(int i, int i2) {
        int iDistance = Anchor.distance(i2, this.anchor.pos(i));
        int iDistance2 = Anchor.distance(i2, this.anchor.next(i));
        Anchor anchor = this.anchor;
        if (iDistance < iDistance2) {
            return anchor.pos(i);
        }
        return anchor.next(i);
    }

    public int cropInLimits(int i) {
        int infLimit = this.anchor.getInfLimit();
        Anchor anchor = this.anchor;
        if (i < infLimit) {
            return anchor.getInfLimit();
        }
        return i > anchor.getSupLimit() ? this.anchor.getSupLimit() : i;
    }
}
