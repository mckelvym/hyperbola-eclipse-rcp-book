package org.eclipsercp.hyperbola.actions;

import org.eclipse.jface.action.ControlContribution;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;
import org.eclipse.swt.widgets.Scale;

public class SampleContribution extends ControlContribution {

	public SampleContribution(String id) {
		super(id);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected Control createControl(Composite parent) {
		Scale animationSpeedScale = new Scale(parent, SWT.NONE);
		animationSpeedScale.setToolTipText("Control animation speed.");
		animationSpeedScale.addListener(SWT.Selection, new Listener()
		{
			public void handleEvent(Event p_Event) 
			{
				Scale scale = (Scale) p_Event.widget;
				Integer speed = scale.getSelection();
				System.out.println(speed);
			}
		});
		animationSpeedScale.setMinimum(0);
		animationSpeedScale.setIncrement(5);
		animationSpeedScale.setSelection(20);
		
		return animationSpeedScale;
	}

}
