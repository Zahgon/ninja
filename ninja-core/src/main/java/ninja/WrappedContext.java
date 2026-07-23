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
package ninja;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import ninja.session.FlashScope;
import ninja.session.Session;
import ninja.uploads.FileItem;
import ninja.utils.ResponseStreams;
import ninja.validation.Validation;
import org.apache.commons.fileupload.FileItemIterator;

/**
 * A wrapped context. Useful if filters want to modify the context before
 * sending it on.
 *
 * @author James Roper
 */
public class WrappedContext implements Context {

    private final Context wrapped;

    public WrappedContext(Context wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String getRequestUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRequestParameterString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHostname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getScheme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRemoteAddr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FlashScope getFlashCookie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Session getSessionCookie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FlashScope getFlashScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Session getSession() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getParameterValues(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getParameter(String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getParameterAsInteger(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getParameterAsInteger(String key, Integer defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FileItem getParameterAsFileItem(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FileItem> getParameterAsFileItems(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<FileItem>> getParameterFileItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getParameterAs(String key, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getParameterAs(String key, Class<T> clazz, T defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPathParameter(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getPathParameterAsInteger(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String[]> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHeader(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getHeaders(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<String>> getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCookieValue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T parseBody(Class<T> classOfT) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void handleAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void returnResultAsync(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void asyncRequestComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result controllerReturned() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResponseStreams finalizeHeaders(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResponseStreams finalizeHeadersWithoutFlashAndSessionCookie(Result result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public InputStream getInputStream() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BufferedReader getReader() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRequestContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Route getRoute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMultipart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FileItemIterator getFileItemIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRequestPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Validation getValidation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getPathParameterEncoded(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAcceptContentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAcceptEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAcceptLanguage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAcceptCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cookie getCookie(String cookieName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasCookie(String cookieName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Cookie> getCookies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getAttribute(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T getAttribute(String name, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAttribute(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContextPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRequestJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRequestXml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addCookie(Cookie cookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unsetCookie(Cookie cookie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cleanup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
