package com.cccis.cccone.views.home.viewModels;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
interface ITileLayoutViewModel {
    <T> T getTile(Class<?> cls);

    List<TileViewModel> getTiles();

    void setTiles(List<TileViewModel> list);
}
