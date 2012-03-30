/*******************************************************************************
 * Copyright (c) 2005 Jean-Michel Lemieux, Jeff McAffer and others.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Hyperbola is an RCP application developed for the book
 *     Eclipse Rich Client Platform - 
 *         Designing, Coding, and Packaging Java Applications
 * See http://eclipsercp.org
 *
 * Contributors:
 *     Jean-Michel Lemieux and Jeff McAffer - initial API and implementation
 *******************************************************************************/
package org.eclipsercp.hyperbola;

import org.eclipse.jface.action.Action;
import org.eclipse.jface.action.ContributionItem;
import org.eclipse.jface.action.ICoolBarManager;
import org.eclipse.jface.action.IMenuManager;
import org.eclipse.jface.action.IStatusLineManager;
import org.eclipse.jface.action.IToolBarManager;
import org.eclipse.jface.action.MenuManager;
import org.eclipse.jface.action.Separator;
import org.eclipse.jface.action.ToolBarManager;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.actions.ActionFactory;
import org.eclipse.ui.actions.ActionFactory.IWorkbenchAction;
import org.eclipse.ui.application.ActionBarAdvisor;
import org.eclipse.ui.application.IActionBarConfigurer;
import org.eclipsercp.hyperbola.actions.AddContactAction;
import org.eclipsercp.hyperbola.actions.ChatAction;
import org.eclipsercp.hyperbola.actions.DummyAction;
import org.eclipsercp.hyperbola.actions.SampleContribution;

public class ApplicationActionBarAdvisor extends ActionBarAdvisor {

	public ApplicationActionBarAdvisor(IActionBarConfigurer configurer) {
		super(configurer);
	}

	public IWorkbenchAction exitAction = null;
	private IWorkbenchAction aboutAction = null;
	private AddContactAction addContactAction;
	private ChatAction chatAction;
	private IWorkbenchAction preferencesAction = null;
	private Action dummyAction;
	private SampleContribution sampleContributionItem;
	
	protected void makeActions(IWorkbenchWindow window) {
		exitAction = ActionFactory.QUIT.create(window);
		register(exitAction);
		aboutAction = ActionFactory.ABOUT.create(window);
		register(aboutAction);
		addContactAction = new AddContactAction(window);
		register(addContactAction);
		chatAction = new ChatAction(window);
		register(chatAction);
		preferencesAction = ActionFactory.PREFERENCES.create(window);
		register(preferencesAction);
		
		dummyAction = new DummyAction();
		register(dummyAction);
		
		sampleContributionItem = new SampleContribution(null);
//		register(sampleContributionItem);
	}

	protected void fillMenuBar(IMenuManager menuBar) {
		MenuManager hyperbolaMenu = new MenuManager("&Hyperbola", "hyperbola");
		MenuManager optionMenu = new MenuManager("&Options", "options");
		MenuManager helpMenu = new MenuManager("&Help", "help");
		
//		hyperbolaMenu.add(new GroupMarker("other-actions"));
		hyperbolaMenu.add(addContactAction);
		hyperbolaMenu.add(chatAction);
		hyperbolaMenu.add(new Separator());
		hyperbolaMenu.add(exitAction);
//		hyperbolaMenu.appendToGroup("other-actions", aboutAction);
		
		optionMenu.add(preferencesAction);
		
		helpMenu.add(aboutAction);
		
		menuBar.add(hyperbolaMenu);
		menuBar.add(optionMenu);
		menuBar.add(helpMenu);
	}

	protected void fillCoolBar(ICoolBarManager coolBar) {
		IToolBarManager toolbar = new ToolBarManager(coolBar.getStyle());
//		IToolBarManager quitToolbar = new ToolBarManager(coolBar.getStyle());
		
		coolBar.add(toolbar);
//		coolBar.add(quitToolbar);
		
		toolbar.add(addContactAction);
		toolbar.add(chatAction);
		toolbar.add(dummyAction);
		toolbar.add(sampleContributionItem);
//		toolbar.add(new Separator());
//		toolbar.add(aboutAction);
//		quitToolbar.add(exitAction);
	}

	protected void fillStatusLine(IStatusLineManager statusLine) {
		super.fillStatusLine(statusLine);
	}
	
	protected void fillTrayItem(IMenuManager trayItem) {
		trayItem.add(aboutAction);
		trayItem.add(exitAction);
	}
	
	protected void fillTrayItem(IMenuManager trayItem, IWorkbenchWindow window) {
		if (aboutAction == null)
			this.makeActions(window);
		trayItem.add(aboutAction);
		trayItem.add(exitAction);
	}
	
	
}
