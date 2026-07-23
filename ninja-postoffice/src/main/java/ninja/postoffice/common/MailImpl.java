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
package ninja.postoffice.common;

import ninja.postoffice.Mail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Simple implementation of Mail.
 *
 * Does nothing special. In particular it does NOT validate any content.
 *
 * @author rbauer
 */
public class MailImpl implements Mail {

    private String subject;

    private String from;

    private final Collection<String> replyTos;

    private String charset;

    private final Map<String, String> headers;

    private final Collection<String> tos;

    private final Collection<String> ccs;

    private final Collection<String> bccs;

    private String bodyText;

    private String bodyHtml;

    public MailImpl() {
        // make sure stuff gets initialized
        headers = new HashMap<String, String>();
        tos = new ArrayList<String>();
        ccs = new ArrayList<String>();
        bccs = new ArrayList<String>();
        replyTos = new ArrayList<String>();
    }

    @Override
    public void setSubject(String subject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setFrom(String from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addReplyTo(String... replyTos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCharset(String charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addHeader(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCc(String... ccs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addBcc(String... bccs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addTo(String... tos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSubject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<String> getReplyTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<String> getCcs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<String> getBccs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<String> getTos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBodyHtml(String bodyHtml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBodyHtml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBodyText(String bodyText) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getBodyText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
