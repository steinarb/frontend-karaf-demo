package no.priv.bang.demos.frontendkarafdemo;

import static org.osgi.service.servlet.whiteboard.HttpWhiteboardConstants.HTTP_WHITEBOARD_CONTEXT_NAME;

import jakarta.servlet.Servlet;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.servlet.whiteboard.propertytypes.HttpWhiteboardContextSelect;
import org.osgi.service.servlet.whiteboard.propertytypes.HttpWhiteboardServletName;
import org.osgi.service.servlet.whiteboard.propertytypes.HttpWhiteboardServletPattern;
import no.priv.bang.servlet.frontend.FrontendServlet;


@Component(service={Servlet.class})
@HttpWhiteboardContextSelect("(" + HTTP_WHITEBOARD_CONTEXT_NAME + "=frontend-demo)")
@HttpWhiteboardServletName("frontend-demo")
@HttpWhiteboardServletPattern("/*")
public class ReactServlet extends FrontendServlet {
    private static final long serialVersionUID = 250817058831319271L;

    public ReactServlet() {
        super(ReactServlet.class);
    }

}
