package smack.testing;

import org.jivesoftware.smack.*;
import org.jivesoftware.smack.packet.*;
import org.eclipse.equinox.app.IApplication;
import org.eclipse.equinox.app.IApplicationContext;
import org.eclipse.swt.widgets.Display;
import org.eclipse.ui.IWorkbench;
import org.eclipse.ui.PlatformUI;

/**
 * This class controls all aspects of the application's execution
 */
public class Application implements IApplication {

	/* (non-Javadoc)
	 * @see org.eclipse.equinox.app.IApplication#start(org.eclipse.equinox.app.IApplicationContext)
	 */
	public Object start(IApplicationContext context) throws Exception {
//		Display display = PlatformUI.createDisplay();
//		try {
//			int returnCode = PlatformUI.createAndRunWorkbench(display, new ApplicationWorkbenchAdvisor());
//			if (returnCode == PlatformUI.RETURN_RESTART)
//				return IApplication.EXIT_RESTART;
//			else
//				return IApplication.EXIT_OK;
//		} finally {
//			display.dispose();
//		}
		try {
			ConnectionConfiguration config = new ConnectionConfiguration("eclipsercp.org");
			config.setCompressionEnabled(true);
			config.setSASLAuthenticationEnabled(true);
			final XMPPConnection connection = new XMPPConnection(config);
		    connection.connect();
			connection.login("reader", "secret",
		        Long.toString(System.currentTimeMillis()));
			
			ChatManager chatmanager = connection.getChatManager();
			Chat newChat = chatmanager.createChat("eliza@eclipsercp.org", new MessageListener(){
				public void processMessage(Chat chat, Message message){
					System.out.println("Received message: '" + message + "' of type: " + message.getType());
					connection.disconnect();
				}
			});
			
			newChat.sendMessage("Hi There!");
		    
		} catch (XMPPException e) {
			e.printStackTrace();
		}
		  
		return IApplication.EXIT_OK;
	}

	/* (non-Javadoc)
	 * @see org.eclipse.equinox.app.IApplication#stop()
	 */
	public void stop() {
		final IWorkbench workbench = PlatformUI.getWorkbench();
		if (workbench == null)
			return;
		final Display display = workbench.getDisplay();
		display.syncExec(new Runnable() {
			public void run() {
				if (!display.isDisposed())
					workbench.close();
			}
		});
	}
}
