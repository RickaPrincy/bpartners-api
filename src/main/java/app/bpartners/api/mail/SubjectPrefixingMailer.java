package app.bpartners.api.mail;

import app.bpartners.api.file.zip.FileTyper;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Prefixes the subject of every email with the environment (see {@link EmailSubjectPrefixer}).
 *
 * <p>It lives outside of the POJA generated {@link Mailer} so that a POJA import, which rewrites
 * {@link Mailer}, does not drop this customization. It is {@link Primary} so that everything
 * injecting a {@link Mailer} (e.g. the generated health check) gets this one.
 */
@Component
@Primary
public class SubjectPrefixingMailer extends Mailer {
  private final EmailSubjectPrefixer subjectPrefixer;

  public SubjectPrefixingMailer(
      EmailConf emailConf, FileTyper fileTyper, EmailSubjectPrefixer subjectPrefixer) {
    super(emailConf, fileTyper);
    this.subjectPrefixer = subjectPrefixer;
  }

  @Override
  public void accept(Email email) {
    super.accept(
        new Email(
            email.to(),
            email.cc(),
            email.bcc(),
            subjectPrefixer.apply(email.subject()),
            email.htmlBody(),
            email.attachments()));
  }
}
