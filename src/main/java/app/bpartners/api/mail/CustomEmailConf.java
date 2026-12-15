package app.bpartners.api.mail;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ses.SesClient;

/**
 * Keeps the SES sender (aws.ses.source) out of the generated {@link EmailConf}, which POJA
 * overwrites on each import (with its own default sender). The {@link Primary} bean wins over the
 * generated one wherever an {@link EmailConf} is injected.
 */
@Configuration
public class CustomEmailConf {
  private static final Region REGION = Region.EU_WEST_3;

  @Bean
  @Primary
  public EmailConf bpartnersEmailConf(@Value("${aws.ses.source}") String sesSource) {
    return new BpartnersEmailConf(sesSource);
  }

  /**
   * {@link EmailConf#getSesClient()} builds a new client on each call when the instance is not
   * proxied by Spring, so the client is built once here.
   */
  private static class BpartnersEmailConf extends EmailConf {
    private final SesClient sesClient = SesClient.builder().region(REGION).build();

    BpartnersEmailConf(String sesSource) {
      super(sesSource, REGION);
    }

    @Override
    public SesClient getSesClient() {
      return sesClient;
    }
  }
}
