package org.eclipsercp.hyperbola.editors.chat;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.jface.text.IDocument;
import org.eclipse.swt.*;
import org.eclipse.swt.events.*;
import org.eclipse.swt.layout.*;
import org.eclipse.swt.widgets.*;
import org.eclipse.ui.*;
import org.eclipse.ui.editors.text.TextEditor;
import org.eclipsercp.hyperbola.util.ChatDocumentProvider;

public class ChatEditor extends TextEditor {
	public static String ID = "org.eclipsercp.hyperbola.editors.chat";
	private Text transcript;
	private Text entry;
	
	public ChatEditor() {
		// Needed to be added to prevent error
		this.setDocumentProvider(new ChatDocumentProvider()); 
	}
	
	public void init(IEditorSite site, IEditorInput input)
	    throws PartInitException {
	  this.setSite(site);
	  this.setInput(input);
	  this.setPartName(getUser());
	  
	}
	
	public void createPartControl(Composite parent) {
	  Composite top = new Composite(parent, SWT.NONE);
	  GridLayout layout = new GridLayout();
	  layout.marginWidth = 0;
	  layout.marginHeight = 0;
	  top.setLayout(layout);
	
	  transcript = new Text(top, SWT.BORDER | SWT.MULTI | SWT.WRAP);
	  transcript.setLayoutData(new GridData(
	      GridData.FILL, GridData.FILL, true, true));
	  transcript.setEditable(false);
	  transcript.setBackground(transcript.getDisplay().getSystemColor(
	      SWT.COLOR_INFO_BACKGROUND));
	  transcript.setForeground(transcript.getDisplay().getSystemColor(
	      SWT.COLOR_INFO_FOREGROUND));
	
	  entry = new Text(top, SWT.BORDER | SWT.WRAP);
	  GridData gridData = new GridData(
	      GridData.FILL, GridData.FILL, true, false);
	  gridData.heightHint = entry.getLineHeight() * 2;
	  entry.setLayoutData(gridData);
	  entry.addKeyListener(new KeyAdapter() {
	    public void keyPressed(KeyEvent event) {
	      if (event.character == SWT.CR) {
	        sendMessage();
	        // ignore the CR and don't add to text control
	        event.doit = false;
	      }
	    }
	  });
	}
	
	public void setFocus() {
	  if (entry != null && !entry.isDisposed()) {
	    entry.setFocus();
	  }
	}
	
	private String getUser() {
	  return ((ChatEditorInput) getEditorInput()).getName();
	}
	
	private String renderMessage(String from, String body) {
	  if (from == null)
	    return body;
	  int j = from.indexOf('@');
	  if (j > 0)
	    from = from.substring(0, j);
	  return "<" + from + "> " + body;
	}
	
	private void scrollToEnd() {
	  int n = transcript.getCharCount();
	  transcript.setSelection(n, n);
	  transcript.showSelection();
	}
	
	private void sendMessage() {
	  String body = entry.getText();
	  if (body.length() == 0)
	    return;
	  transcript.append(renderMessage(getUser(), body));
	  transcript.append("\n");
	  scrollToEnd();
	  entry.setText("");
	}

	/**
	 * When the editor is closed, if the contents need to be saved this method is called.
	 */
	public void doSave(IProgressMonitor progressMonitor) {
		// TODO Auto-generated method stub
		super.doSave(progressMonitor);
	}
	
	public void dispose() {
	}

}
