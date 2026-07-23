/**
 * Copyright (C) the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package ninja.postoffice.commonsmail;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import ninja.postoffice.Mail;
import ninja.postoffice.common.Tuple;
import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.HtmlEmail;
import org.apache.commons.mail.MultiPartEmail;

public class CommonsmailHelperImpl implements CommonsmailHelper {

    @Override
    public MultiPartEmail createMultiPartEmailWithContent(Mail mail) throws EmailException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doPopulateMultipartMailWithContent(MultiPartEmail multiPartEmail, Mail mail) throws AddressException, EmailException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void doSetServerParameter(MultiPartEmail multiPartEmail, String smtpHost, Integer smtpPort, Boolean smtpSsl, Boolean smtpStartTLS, Boolean smtpStartTLSRequired, String smtpUser, String smtpPassword, Boolean smtpDebug) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Tuple<String, String>> createListOfAddresses(Collection<String> emails) throws AddressException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tuple<String, String> createValidEmailFromString(String email) throws AddressException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
