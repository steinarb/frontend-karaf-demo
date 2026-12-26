package no.priv.bang.demos.frontendkarafdemo;

import java.io.IOException;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.servlet.whiteboard.propertytypes.HttpWhiteboardContextSelect;
import org.osgi.service.servlet.whiteboard.propertytypes.HttpWhiteboardServletPattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

import static org.osgi.service.servlet.whiteboard.HttpWhiteboardConstants.*;

@Component(service={Servlet.class})
@HttpWhiteboardContextSelect("(" + HTTP_WHITEBOARD_CONTEXT_NAME + "=frontend-demo)")
@HttpWhiteboardServletPattern("/api/increment")
public class IncrementerServlet extends HttpServlet {
    private static final long serialVersionUID = 103245292629129445L;
    private static final Logger logger = LoggerFactory.getLogger(IncrementerServlet.class);
    static final ObjectMapper mapper = new ObjectMapper();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        try {
            try(var postBody = request.getInputStream()) {
                var incrementedCounter = increment(mapper.readValue(postBody, Counter.class));
                response.setStatus(HttpServletResponse.SC_OK);
                try(var responseBody = response.getWriter()) {
                    mapper.writeValue(responseBody, incrementedCounter);
                }
            }
        } catch (Exception e) {
            logger.error("Failed to increment the counter value", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            try(var responseBody = response.getWriter()) {
                mapper.writeValue(responseBody, Error.with().status(HttpServletResponse.SC_INTERNAL_SERVER_ERROR).message(e.getMessage()).build());
            } catch (Exception e2) {
                // Swallow exception quietly and just return the error code
            }
        }
    }

    Counter increment(Counter counter) {
        var delta = counter.delta();
        return Counter.with()
            .value(counter.value() + delta)
            .delta(delta)
            .build();
    }

}
