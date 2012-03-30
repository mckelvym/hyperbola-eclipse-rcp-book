package org.eclipsercp.hyperbola.util;

import org.eclipse.core.runtime.IAdapterFactory;
import org.eclipse.jface.resource.ImageDescriptor;
import org.eclipse.ui.model.IWorkbenchAdapter;
import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.eclipsercp.hyperbola.Application;
import org.eclipsercp.hyperbola.model.*;

public class HyperbolaAdapterFactory implements IAdapterFactory {

	private IWorkbenchAdapter groupAdapter = new IWorkbenchAdapter(){

		@Override
		public Object[] getChildren(Object arg0) {
			return ((ContactsGroup) arg0).getEntries();
		}

		@Override
		public ImageDescriptor getImageDescriptor(Object arg0) {
			return AbstractUIPlugin.imageDescriptorFromPlugin(
					Application.PLUGIN_ID, IImageKeys.GROUP);
		}

		@Override
		public String getLabel(Object arg0) {
//			return ((ContactsGroup) arg0).getName();
			ContactsGroup group = (ContactsGroup) arg0;
			int available = 0;
			for (Contact contact : group.getEntries()){
				if (contact instanceof ContactsEntry &&
						((ContactsEntry) contact).getPresence() != Presence.INVISIBLE)
					available++;
			}
			return ((ContactsGroup) arg0).getName() + 
				"(" + available + "/" + group.getEntries().length + ")";
		}

		@Override
		public Object getParent(Object arg0) {
			return ((ContactsGroup) arg0).getParent();
		}
		
	};
	
	private IWorkbenchAdapter entryAdapter = new IWorkbenchAdapter(){

		@Override
		public Object[] getChildren(Object arg0) {
			return new Object[0];
		}

		@Override
		public ImageDescriptor getImageDescriptor(Object arg0) {
			ContactsEntry contact = (ContactsEntry) arg0;
			String key = presenceToKey(contact.getPresence());
			return AbstractUIPlugin.imageDescriptorFromPlugin(
					Application.PLUGIN_ID, key);
		}

		@Override
		public String getLabel(Object arg0) {
			ContactsEntry entry = (ContactsEntry) arg0;
			return entry.getName() + "-" + entry.getServer();
		}

		@Override
		public Object getParent(Object arg0) {
			return ((ContactsEntry) arg0).getParent();
		}
		
	};
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getAdapter(Object adaptableObject, Class adapterType) {
		if (adapterType == IWorkbenchAdapter.class &&
				adaptableObject instanceof ContactsGroup)
			return groupAdapter;
		if (adapterType == IWorkbenchAdapter.class &&
				adaptableObject instanceof ContactsEntry)
			return entryAdapter;
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Class[] getAdapterList() {
		return new Class[] {IWorkbenchAdapter.class};
	}

	private String presenceToKey(Presence p){
		if (p == Presence.ONLINE)
			return IImageKeys.ONLINE;
		if (p == Presence.AWAY)
			return IImageKeys.AWAY;
		if (p == Presence.DO_NOT_DISTURB)
			return IImageKeys.DO_NOT_DISTURB;
		if (p == Presence.INVISIBLE)
			return IImageKeys.OFFLINE;
		return IImageKeys.OFFLINE;
	}
}
