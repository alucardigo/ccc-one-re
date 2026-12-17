package com.cccis.cccone.app.ui.viewControllers;

import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.cccis.cccone.databinding.ActivityMainLayoutBinding;
import com.cccis.cccone.events.CloseNavigationDrawerEvent;
import com.cccis.cccone.events.LogoutEvent;
import com.cccis.cccone.events.OpenDrawerEvent;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.framework.core.android.base.LifecycleLoggingKt;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.ViewController;
import com.cccis.framework.ui.widget.IDrawerController;
import com.squareup.otto.Subscribe;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class SlideMenuController<TActivity extends BaseActivity, TView extends View> extends NavigationViewController<TActivity, TView> implements IDrawerController, DrawerLayout.DrawerListener {
    protected Object annonymousBusListener;
    private final ActivityMainLayoutBinding binding;
    protected ViewController<?> centerViewController;
    protected ViewController<?> leftViewController;
    protected ViewController<?> rightViewController;

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerClosed(View view) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerOpened(View view) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerSlide(View view, float f) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerStateChanged(int i) {
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController
    public FrameLayout getContentFrame() {
        return this.binding.contentFrame;
    }

    public SlideMenuController(TActivity tactivity, TView tview) {
        super(tactivity, tview);
        this.binding = ActivityMainLayoutBinding.bind(tview);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.framework.ui.android.ViewController
    protected void run() throws IOException {
        super.run();
        this.binding.drawer.addDrawerListener(this);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onPostExecute() {
        try {
            super.onPostExecute();
            registerSubscriptions();
        } catch (RuntimeException unused) {
            if (this instanceof MainLayoutViewController) {
                ((MainLayoutViewController) this).onForcedLogout(LogoutEvent.INSTANCE);
            }
        }
        ActionBar supportActionBar = ((BaseActivity) this.activity).getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onOptionsMenuItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332 && getNavigationStack().size() <= 1) {
            toggle();
            return true;
        }
        return super.onOptionsMenuItemSelected(menuItem);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void pushDrawerViewController(ViewController<?> viewController, ViewController<?> viewController2, ViewController<?> viewController3) {
        if (viewController != null) {
            this.leftViewController = viewController;
            pushDrawerViewController(viewController, this.binding.contentFrameLeft);
        }
        if (viewController2 != null) {
            this.centerViewController = viewController2;
            pushViewController(viewController2, false);
        }
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void replaceCenterViewController(ViewController<?> viewController) {
        ViewController<?> viewController2 = this.centerViewController;
        if (viewController2 != null) {
            viewController2.deactivate();
            this.centerViewController.hideView();
        }
        this.centerViewController = viewController;
        pushDrawerViewController(viewController, this.binding.contentFrame);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void closeDrawer(int i) {
        this.binding.drawer.closeDrawer(i);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void openDrawer(int i) {
        this.binding.drawer.openDrawer(i);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void lockDrawer(int i) {
        this.binding.drawer.setDrawerLockMode(1, i);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void lockDrawers() {
        this.binding.drawer.setDrawerLockMode(1);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void unlockDrawers() {
        this.binding.drawer.setDrawerLockMode(0);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void unlockDrawer(int i) {
        this.binding.drawer.setDrawerLockMode(0, i);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void addDrawerListener(DrawerLayout.DrawerListener drawerListener) {
        this.binding.drawer.addDrawerListener(drawerListener);
    }

    @Override // com.cccis.framework.ui.widget.IDrawerController
    public void removeDrawerListener(DrawerLayout.DrawerListener drawerListener) {
        this.binding.drawer.removeDrawerListener(drawerListener);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        super.onDispose();
        if (this.eventBus != null && this.annonymousBusListener != null) {
            this.eventBus.unregister(this.annonymousBusListener);
        }
        this.binding.drawer.removeDrawerListener(this);
    }

    private void pushDrawerViewController(ViewController<?> viewController, FrameLayout frameLayout) {
        if (viewController.execute()) {
            if (viewController.getView().getParent() != null) {
                ((ViewGroup) viewController.getView().getParent()).removeView(viewController.getView());
            }
            frameLayout.addView(viewController.getView());
        }
    }

    private void toggle() {
        int drawerLockMode = this.binding.drawer.getDrawerLockMode(GravityCompat.START);
        if (this.binding.drawer.isDrawerVisible(GravityCompat.START) && drawerLockMode != 2) {
            this.binding.drawer.closeDrawer(GravityCompat.START);
        } else if (drawerLockMode != 1) {
            this.binding.drawer.openDrawer(GravityCompat.START);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int i, int i2, Intent intent) throws Exception {
        ViewController<?> viewController;
        ViewController<?> viewController2;
        if (this.binding.drawer.isDrawerVisible(GravityCompat.START) && (viewController2 = this.leftViewController) != null) {
            ((ActivityViewController) viewController2).onActivityResult(i, i2, intent);
            return;
        }
        if (this.binding.drawer.isDrawerVisible(GravityCompat.END) && (viewController = this.rightViewController) != null) {
            ((ActivityViewController) viewController).onActivityResult(i, i2, intent);
            return;
        }
        ViewController<?> viewController3 = this.centerViewController;
        if (viewController3 != null) {
            ((ActivityViewController) viewController3).onActivityResult(i, i2, intent);
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) throws Exception {
        ViewController<?> viewController;
        ViewController<?> viewController2;
        LifecycleLoggingKt.onRequestPermissionsResult(this.simpleClassName, i, strArr, iArr);
        if (this.binding.drawer.isDrawerVisible(GravityCompat.START) && (viewController2 = this.leftViewController) != null) {
            ((ActivityViewController) viewController2).onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        if (this.binding.drawer.isDrawerVisible(GravityCompat.END) && (viewController = this.rightViewController) != null) {
            ((ActivityViewController) viewController).onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        ViewController<?> viewController3 = this.centerViewController;
        if (viewController3 != null) {
            ((ActivityViewController) viewController3).onRequestPermissionsResult(i, strArr, iArr);
        } else {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    private void registerSubscriptions() {
        this.annonymousBusListener = new Object() { // from class: com.cccis.cccone.app.ui.viewControllers.SlideMenuController.1
            @Subscribe
            public void onOpenDrawerEvent(OpenDrawerEvent openDrawerEvent) {
                SlideMenuController.this.binding.drawer.openDrawer(openDrawerEvent.getDrawerGravity().intValue());
            }

            @Subscribe
            public void onCloseNavigationDrawerEvent(CloseNavigationDrawerEvent closeNavigationDrawerEvent) {
                View drawerView = closeNavigationDrawerEvent.getDrawerView();
                SlideMenuController slideMenuController = SlideMenuController.this;
                if (drawerView != null) {
                    slideMenuController.binding.drawer.closeDrawer(closeNavigationDrawerEvent.getDrawerView());
                } else {
                    slideMenuController.binding.drawer.closeDrawer(closeNavigationDrawerEvent.getDrawerGravity().intValue());
                }
            }
        };
        this.eventBus.register(this.annonymousBusListener);
    }
}
