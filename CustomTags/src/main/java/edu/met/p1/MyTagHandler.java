package edu.met.p1;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.SimpleTagSupport;

public class MyTagHandler extends SimpleTagSupport {
	
	@Override
	public void doTag() throws JspException, IOException 
	{
		//purpose is to print message
		JspWriter out = getJspContext().getOut();
		out.println("<h1>Mumbai Educational Trust</h1>");
	}
}
