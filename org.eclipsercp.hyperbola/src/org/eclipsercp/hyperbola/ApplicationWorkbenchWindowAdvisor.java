package org.eclipsercp.hyperbola;

import org.eclipse.jface.action.IStatusLineManager;
import org.eclipse.jface.action.MenuManager;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.ShellAdapter;
import org.eclipse.swt.events.ShellEvent;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;
import org.eclipse.swt.widgets.Menu;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Tray;
import org.eclipse.swt.widgets.TrayItem;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.application.ActionBarAdvisor;
import org.eclipse.ui.application.IActionBarConfigurer;
import org.eclipse.ui.application.IWorkbenchWindowConfigurer;
import org.eclipse.ui.application.WorkbenchWindowAdvisor;
import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.eclipsercp.hyperbola.util.IImageKeys;

/** 
 * Every window has one of these that guides UI rendering of the window. 
 * This customizes the Hyperbola windows. 
 * @author mckelvym
 *
 */
public class ApplicationWorkbenchWindowAdvisor extends WorkbenchWindowAdvisor {

	private Image statusImage;
	private Image trayImage;
	private TrayItem trayItem;
	protected ApplicationActionBarAdvisor actionBarAdvisor = null;
	
    public ApplicationWorkbenchWindowAdvisor(IWorkbenchWindowConfigurer configurer) {
        super(configurer);
    }

    public ActionBarAdvisor createActionBarAdvisor(IActionBarConfigurer configurer) {
    	actionBarAdvisor = new ApplicationActionBarAdvisor(configurer);
        return new ApplicationActionBarAdvisor(configurer);
    }
    
    /**
     * Set initial size and title of the window, hide status line and toolbar.
     */
    public void preWindowOpen() {
        IWorkbenchWindowConfigurer configurer = getWindowConfigurer();
        configurer.setInitialSize(new Point(400, 400));
        configurer.setShowCoolBar(true);
        configurer.setShowStatusLine(true);
//        configurer.setShowProgressIndicator(true);
//        configurer.setTitle("Hyperbola");
    }
    
    public void postWindowOpen(){
    	initStatusLine();
    	
    	// set up the system tray 
    	final IWorkbenchWindow window = this.getWindowConfigurer().getWindow();
    	trayItem = initTaskItem(window);
    	if (trayItem != null){
//    		System.out.println("trayItem not null");
    		hookPopupMenu(window);
    		hookMinimize(window);
    	}
//    	else
//    		System.out.println("trayItem is null");
    }
    
    public void initStatusLine(){
    	statusImage = 
    		AbstractUIPlugin.imageDescriptorFromPlugin(
    				Application.PLUGIN_ID, IImageKeys.ONLINE).createImage();
    	IStatusLineManager statusline = getWindowConfigurer().
    		getActionBarConfigurer().getStatusLineManager();
    	statusline.setMessage(statusImage, "Online");
//    	statusline.add(item)
    }
    
    /**
     * Initialize the system tray item.
     * @param window
     * @return
     */
    private TrayItem initTaskItem(IWorkbenchWindow window){
    	final Tray tray = window.getShell().getDisplay().getSystemTray();
    	
    	// some systems may not have a system tray.
    	if (tray == null)
    		return null;
    	TrayItem trayItem = new TrayItem(tray, SWT.NONE);
    	trayImage = AbstractUIPlugin.imageDescriptorFromPlugin(
    			Application.PLUGIN_ID, IImageKeys.HYPERBOLA).createImage();
    	trayItem.setImage(trayImage);
    	trayItem.setToolTipText("Hyperbola");
    	return trayItem;
    }
    
    /**
     * Tray icon to minimize
     * @param window
     */
    private void hookMinimize(final IWorkbenchWindow window) {
		window.getShell().addShellListener(new ShellAdapter(){
			public void shellIconified(ShellEvent e){
				System.out.println("hookMinimize shellIconified");
				window.getShell().setVisible(false);
			}
		});
		trayItem.addListener(SWT.DefaultSelection, new Listener(){
			public void handleEvent(Event e){
				System.out.println("hookMinimize trayItem handleEvent");
				Shell shell = window.getShell();
				if (!shell.isVisible()){
					shell.setVisible(true);
					shell.setActive(); // so that shell is at the forefront.
					shell.setFocus();
					window.getShell().setMinimized(false);
					// could do a trayItem.dispose() and image.dispose() for hiding icon.
				}
			}
		});
	}

    /**
     * Tray popup menu.
     * @param window
     */
	private void hookPopupMenu(final IWorkbenchWindow window) {
		trayItem.addListener(SWT.MenuDetect, new Listener(){
			public void handleEvent(Event e){
				MenuManager trayMenu = new MenuManager();
				Menu menu = trayMenu.createContextMenu(window.getShell());
				actionBarAdvisor.fillTrayItem(trayMenu, window);
				menu.setVisible(true);
				
				// alternative method
//				Menu menu = new Menu(window.getShell(), SWT.POP_UP);
//				MenuItem exit = new MenuItem(menu, SWT.NONE);
//				exit.setText("ADIOS!");
//				menu.setVisible(true);
			}
		});
	}
	
	/**
	 * Minimize to tray when close button is clicked.
	 */
	public boolean preWindowShellClose(){
		this.getWindowConfigurer().getWindow().getShell().setVisible(false);
		return false;
	}
	
    public void dispose(){
    	if(statusImage != null)
			statusImage.dispose();
		if(trayImage != null)
			trayImage.dispose();
		if(trayItem != null)
			trayItem.dispose();
    }
    
}
