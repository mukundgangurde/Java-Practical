package edu.met.p1;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

public class DateTag extends TagSupport 
{
	@Override
	public int doStartTag() throws JspException
	{
		try
		{
			pageContext.getOut().println("Current Date and Time");
		} catch (Exception ex) { }
		return SKIP_BODY;
	}
	
	public int doEndTag() throws JspException
	{
		try
		{
			pageContext.getOut().println(new java.util.Date());
		} catch (Exception ex) { }
		return EVAL_PAGE;
	}
}
