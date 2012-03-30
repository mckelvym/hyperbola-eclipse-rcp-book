package org.eclipsercp.hyperbola.util;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.jface.text.IDocument;
import org.eclipse.ui.editors.text.FileDocumentProvider;

public class ChatDocumentProvider extends FileDocumentProvider{
	protected IDocument createDocument(Object element) throws CoreException {
		return super.createDocument(element);
	}
}
