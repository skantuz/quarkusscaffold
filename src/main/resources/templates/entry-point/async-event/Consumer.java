package {{basePackage}}.consumer;

import io.smallrye.reactive.messaging.annotations.Blocking;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.jboss.logging.Logger;

@ApplicationScoped
public class {{name}}Consumer {

    private static final Logger LOG = Logger.getLogger({{name}}Consumer.class);

    // Inject your use case here:
    // @Inject
    // SomeUseCase someUseCase;

    @Incoming("{{nameLower}}-in")
    @Blocking
    public void consume(String message) {
        LOG.infof("Mensaje recibido en {{nameLower}}-in: %s", message);
        // TODO: deserialize and call use case
    }
}
