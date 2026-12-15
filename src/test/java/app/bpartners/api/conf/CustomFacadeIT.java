package app.bpartners.api.conf;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

/**
 * Test properties that bpartners needs on top of the POJA generated {@link FacadeIT}, which POJA
 * overwrites on each import. Integration tests extend this class instead of {@link FacadeIT}.
 */
public class CustomFacadeIT extends FacadeIT {

  @DynamicPropertySource
  static void configureStripeProperties(DynamicPropertyRegistry registry) {
    registry.add("stripe.private.api.key", () -> "dummy");
    registry.add("stripe.webhook.secret", () -> "dummy");
  }
}
