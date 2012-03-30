package org.eclipsercp.hyperbola;

import org.eclipse.ui.IPageLayout;
import org.eclipse.ui.IPerspectiveFactory;
import org.eclipsercp.hyperbola.views.ContactsView;

public class Perspective implements IPerspectiveFactory {

	public void createInitialLayout(IPageLayout layout) {
		layout.setEditorAreaVisible(false);
		// Add the view. Tab will be shown
//		layout.addView(ContactsView.ID, IPageLayout.LEFT, 
//				1.0f, layout.getEditorArea());
		layout.addStandaloneView(ContactsView.ID, false, IPageLayout.LEFT, 
				0.5f, layout.getEditorArea());
	}
}
