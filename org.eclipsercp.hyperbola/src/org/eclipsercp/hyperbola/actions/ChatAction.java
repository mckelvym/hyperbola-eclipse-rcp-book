package org.eclipsercp.hyperbola.actions;

import org.eclipse.jface.action.Action;
import org.eclipse.jface.viewers.ISelection;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.ui.ISelectionListener;
import org.eclipse.ui.IWorkbenchPage;
import org.eclipse.ui.IWorkbenchPart;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.PartInitException;
import org.eclipse.ui.actions.ActionFactory.IWorkbenchAction;
import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.eclipsercp.hyperbola.Application;
import org.eclipsercp.hyperbola.editors.chat.ChatEditor;
import org.eclipsercp.hyperbola.editors.chat.ChatEditorInput;
import org.eclipsercp.hyperbola.model.*;
import org.eclipsercp.hyperbola.util.IImageKeys;

public class ChatAction extends Action implements ISelectionListener,
		IWorkbenchAction {
	
	private final IWorkbenchWindow window;
	public final static String ID = "org.eclipsercp.hyperbola.chat";
	private IStructuredSelection selection;

	public ChatAction(IWorkbenchWindow window) {
	  this.window = window;
	  setId(ID);
	  setText("&Chat");
	  setToolTipText("Chat with the selected contact.");
	  setImageDescriptor(AbstractUIPlugin.imageDescriptorFromPlugin(
	      Application.PLUGIN_ID, IImageKeys.CHAT));
	  window.getSelectionService().addSelectionListener(this);
	}

	@Override
	public void selectionChanged(IWorkbenchPart part, ISelection incoming) {
		// Selection containing elements
		if (incoming instanceof IStructuredSelection) {
			selection = (IStructuredSelection) incoming;
			setEnabled(selection.size() == 1
					&& selection.getFirstElement() instanceof ContactsEntry);
		} else {
			// Other selections, for example containing text or of other kinds.
			setEnabled(false);
		}
	}

	public void dispose() {
		window.getSelectionService().removeSelectionListener(this);
	}
	
	public void run() {
		ContactsEntry entry = (ContactsEntry) selection.getFirstElement();
		IWorkbenchPage page = window.getActivePage();
		ChatEditorInput input = new ChatEditorInput(entry.getName());
		try{
			page.openEditor(input, ChatEditor.ID);
		}
		catch(PartInitException e){
			e.printStackTrace();
		}
	}
	
	/**
	 * If you want to get fancy, you can show and hide the editor area 
	 * automatically by adding an action that uses IPartListeners to 
	 * listen for editors closing and then hides the area when the last 
	 * editor is closed using IWorkbenchPage.setEditorAreaVisible(boolean).
	 */
}
